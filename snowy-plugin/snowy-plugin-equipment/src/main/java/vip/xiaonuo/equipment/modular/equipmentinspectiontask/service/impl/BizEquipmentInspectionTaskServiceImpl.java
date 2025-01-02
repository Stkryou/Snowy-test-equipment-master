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
package vip.xiaonuo.equipment.modular.equipmentinspectiontask.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.equipment.modular.equipmentrelation.service.BizEquipmentRelationService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.entity.BizEquipmentInspectionTask;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.mapper.BizEquipmentInspectionTaskMapper;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.param.BizEquipmentInspectionTaskAddParam;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.param.BizEquipmentInspectionTaskEditParam;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.param.BizEquipmentInspectionTaskIdParam;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.param.BizEquipmentInspectionTaskPageParam;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.service.BizEquipmentInspectionTaskService;

import java.util.HashMap;
import java.util.List;

/**
 * 点巡检任务Service接口实现类
 *
 * @author wsx
 * @date  2024/12/28 13:50
 **/
@Service
public class BizEquipmentInspectionTaskServiceImpl extends ServiceImpl<BizEquipmentInspectionTaskMapper, BizEquipmentInspectionTask> implements BizEquipmentInspectionTaskService {


    @Resource
    private BizEquipmentRelationService equipmentEquipmentRelationService;
    @Override
    public Page<BizEquipmentInspectionTask> page(BizEquipmentInspectionTaskPageParam equipmentEquipmentInspectionTaskPageParam) {
        QueryWrapper<BizEquipmentInspectionTask> queryWrapper = new QueryWrapper<BizEquipmentInspectionTask>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(equipmentEquipmentInspectionTaskPageParam.getSortField(), equipmentEquipmentInspectionTaskPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(equipmentEquipmentInspectionTaskPageParam.getSortOrder());
            queryWrapper.orderBy(true, equipmentEquipmentInspectionTaskPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(equipmentEquipmentInspectionTaskPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizEquipmentInspectionTask::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizEquipmentInspectionTaskAddParam equipmentEquipmentInspectionTaskAddParam) {
        BizEquipmentInspectionTask equipmentEquipmentInspectionTask = BeanUtil.toBean(equipmentEquipmentInspectionTaskAddParam, BizEquipmentInspectionTask.class);
        this.save(equipmentEquipmentInspectionTask);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizEquipmentInspectionTaskEditParam equipmentEquipmentInspectionTaskEditParam) {
        BizEquipmentInspectionTask equipmentEquipmentInspectionTask = this.queryEntity(equipmentEquipmentInspectionTaskEditParam.getId());
        BeanUtil.copyProperties(equipmentEquipmentInspectionTaskEditParam, equipmentEquipmentInspectionTask);
        this.updateById(equipmentEquipmentInspectionTask);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizEquipmentInspectionTaskIdParam> equipmentEquipmentInspectionTaskIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(equipmentEquipmentInspectionTaskIdParamList, BizEquipmentInspectionTaskIdParam::getId));
    }

    @Override
    public BizEquipmentInspectionTask detail(BizEquipmentInspectionTaskIdParam equipmentEquipmentInspectionTaskIdParam) {
        return this.queryEntity(equipmentEquipmentInspectionTaskIdParam.getId());
    }

    @Override
    public BizEquipmentInspectionTask queryEntity(String id) {
        BizEquipmentInspectionTask equipmentEquipmentInspectionTask = this.getById(id);
        if(ObjectUtil.isEmpty(equipmentEquipmentInspectionTask)) {
            throw new CommonException("点巡检任务不存在，id值为：{}", id);
        }
        return equipmentEquipmentInspectionTask;
    }

    @Override
    public List<BizEquipmentInspectionTask> lastTask() {
        List<String> taskIds=this.baseMapper.lastTaskIds();
        QueryWrapper<BizEquipmentInspectionTask> equipmentEquipmentInspectionTaskQueryWrapper = new QueryWrapper<>();
        if (CollUtil.isNotEmpty(taskIds)){
            equipmentEquipmentInspectionTaskQueryWrapper.lambda().in(BizEquipmentInspectionTask::getId, taskIds);
        }
        return this.list(equipmentEquipmentInspectionTaskQueryWrapper);
    }
}
