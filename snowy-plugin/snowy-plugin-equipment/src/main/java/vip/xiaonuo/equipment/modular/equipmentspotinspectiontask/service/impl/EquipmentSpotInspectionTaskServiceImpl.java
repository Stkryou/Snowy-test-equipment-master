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
package vip.xiaonuo.equipment.modular.equipmentspotinspectiontask.service.impl;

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
import vip.xiaonuo.equipment.modular.equipmentspotinspectiontask.entity.EquipmentSpotInspectionTask;
import vip.xiaonuo.equipment.modular.equipmentspotinspectiontask.mapper.EquipmentSpotInspectionTaskMapper;
import vip.xiaonuo.equipment.modular.equipmentspotinspectiontask.param.EquipmentSpotInspectionTaskAddParam;
import vip.xiaonuo.equipment.modular.equipmentspotinspectiontask.param.EquipmentSpotInspectionTaskEditParam;
import vip.xiaonuo.equipment.modular.equipmentspotinspectiontask.param.EquipmentSpotInspectionTaskIdParam;
import vip.xiaonuo.equipment.modular.equipmentspotinspectiontask.param.EquipmentSpotInspectionTaskPageParam;
import vip.xiaonuo.equipment.modular.equipmentspotinspectiontask.service.EquipmentSpotInspectionTaskService;

import java.util.List;

/**
 * 点检任务Service接口实现类
 *
 * @author anran
 * @date  2025/08/30 15:02
 **/
@Service
public class EquipmentSpotInspectionTaskServiceImpl extends ServiceImpl<EquipmentSpotInspectionTaskMapper, EquipmentSpotInspectionTask> implements EquipmentSpotInspectionTaskService {


    @Override
    public Page<EquipmentSpotInspectionTask> page(EquipmentSpotInspectionTaskPageParam equipmentSpotInspectionTaskPageParam) {
        QueryWrapper<EquipmentSpotInspectionTask> queryWrapper = new QueryWrapper<EquipmentSpotInspectionTask>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(equipmentSpotInspectionTaskPageParam.getSortField(), equipmentSpotInspectionTaskPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(equipmentSpotInspectionTaskPageParam.getSortOrder());
            queryWrapper.orderBy(true, equipmentSpotInspectionTaskPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(equipmentSpotInspectionTaskPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(EquipmentSpotInspectionTask::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(EquipmentSpotInspectionTaskAddParam equipmentSpotInspectionTaskAddParam) {
        EquipmentSpotInspectionTask equipmentSpotInspectionTask = BeanUtil.toBean(equipmentSpotInspectionTaskAddParam, EquipmentSpotInspectionTask.class);
        this.save(equipmentSpotInspectionTask);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(EquipmentSpotInspectionTaskEditParam equipmentSpotInspectionTaskEditParam) {
        EquipmentSpotInspectionTask equipmentSpotInspectionTask = this.queryEntity(equipmentSpotInspectionTaskEditParam.getId());
        BeanUtil.copyProperties(equipmentSpotInspectionTaskEditParam, equipmentSpotInspectionTask);
        this.updateById(equipmentSpotInspectionTask);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<EquipmentSpotInspectionTaskIdParam> equipmentSpotInspectionTaskIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(equipmentSpotInspectionTaskIdParamList, EquipmentSpotInspectionTaskIdParam::getId));
    }

    @Override
    public EquipmentSpotInspectionTask detail(EquipmentSpotInspectionTaskIdParam equipmentSpotInspectionTaskIdParam) {
        return this.queryEntity(equipmentSpotInspectionTaskIdParam.getId());
    }

    @Override
    public EquipmentSpotInspectionTask queryEntity(String id) {
        EquipmentSpotInspectionTask equipmentSpotInspectionTask = this.getById(id);
        if(ObjectUtil.isEmpty(equipmentSpotInspectionTask)) {
            throw new CommonException("点检任务不存在，id值为：{}", id);
        }
        return equipmentSpotInspectionTask;
    }

}
