/*
 * Copyright [2022] [https://www.xiaonuo.vip]
 *
 * Snowy采用APACHE LICENSE 2.0开源协议，您在使用过程中，需要注意以下几点：
 *
 * 1.请不要删除和修改根目录下的LICENSE文件。
 * 2.请不要删除和修改Snowy源码头部的版权声明。
 * 3.本项目代码可免费商业使用，商业使用请保留源码和相关描述文件的项目出处，作者声明等。
 * 4.分发源码时候，请注明软件出处 https://www.xiaonuo.vip
 * 5.不可二次分发开源参与同类竞品，如有想法可联系团队xiaonuobase@qq.com商议合作。
 * 6.若您的项目无法满足以上几点，需要更多功能代码，获取Snowy商业授权许可，请在官网购买授权，地址为 https://www.xiaonuo.vip
 */
package vip.xiaonuo.biz.modular.equipmentinspectiontask.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.equipmentinspectiontask.entity.BizEquipmentInspectionTask;
import vip.xiaonuo.biz.modular.equipmentinspectiontask.mapper.BizEquipmentInspectionTaskMapper;
import vip.xiaonuo.biz.modular.equipmentinspectiontask.param.BizEquipmentInspectionTaskAddParam;
import vip.xiaonuo.biz.modular.equipmentinspectiontask.param.BizEquipmentInspectionTaskEditParam;
import vip.xiaonuo.biz.modular.equipmentinspectiontask.param.BizEquipmentInspectionTaskIdParam;
import vip.xiaonuo.biz.modular.equipmentinspectiontask.param.BizEquipmentInspectionTaskPageParam;
import vip.xiaonuo.biz.modular.equipmentinspectiontask.service.BizEquipmentInspectionTaskService;

import java.util.List;

/**
 * 点巡检任务Service接口实现类
 *
 * @author wsx
 * @date  2024/12/28 13:50
 **/
@Service
public class BizEquipmentInspectionTaskServiceImpl extends ServiceImpl<BizEquipmentInspectionTaskMapper, BizEquipmentInspectionTask> implements BizEquipmentInspectionTaskService {


    @Override
    public Page<BizEquipmentInspectionTask> page(BizEquipmentInspectionTaskPageParam bizEquipmentInspectionTaskPageParam) {
        QueryWrapper<BizEquipmentInspectionTask> queryWrapper = new QueryWrapper<BizEquipmentInspectionTask>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizEquipmentInspectionTaskPageParam.getSortField(), bizEquipmentInspectionTaskPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizEquipmentInspectionTaskPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizEquipmentInspectionTaskPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizEquipmentInspectionTaskPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizEquipmentInspectionTask::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizEquipmentInspectionTaskAddParam bizEquipmentInspectionTaskAddParam) {
        BizEquipmentInspectionTask bizEquipmentInspectionTask = BeanUtil.toBean(bizEquipmentInspectionTaskAddParam, BizEquipmentInspectionTask.class);
        this.save(bizEquipmentInspectionTask);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizEquipmentInspectionTaskEditParam bizEquipmentInspectionTaskEditParam) {
        BizEquipmentInspectionTask bizEquipmentInspectionTask = this.queryEntity(bizEquipmentInspectionTaskEditParam.getId());
        BeanUtil.copyProperties(bizEquipmentInspectionTaskEditParam, bizEquipmentInspectionTask);
        this.updateById(bizEquipmentInspectionTask);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizEquipmentInspectionTaskIdParam> bizEquipmentInspectionTaskIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizEquipmentInspectionTaskIdParamList, BizEquipmentInspectionTaskIdParam::getId));
    }

    @Override
    public BizEquipmentInspectionTask detail(BizEquipmentInspectionTaskIdParam bizEquipmentInspectionTaskIdParam) {
        return this.queryEntity(bizEquipmentInspectionTaskIdParam.getId());
    }

    @Override
    public BizEquipmentInspectionTask queryEntity(String id) {
        BizEquipmentInspectionTask bizEquipmentInspectionTask = this.getById(id);
        if(ObjectUtil.isEmpty(bizEquipmentInspectionTask)) {
            throw new CommonException("点巡检任务不存在，id值为：{}", id);
        }
        return bizEquipmentInspectionTask;
    }

}
