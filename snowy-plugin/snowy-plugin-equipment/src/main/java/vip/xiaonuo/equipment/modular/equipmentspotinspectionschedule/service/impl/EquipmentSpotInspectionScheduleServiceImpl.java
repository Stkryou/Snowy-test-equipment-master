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
package vip.xiaonuo.equipment.modular.equipmentspotinspectionschedule.service.impl;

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
import vip.xiaonuo.equipment.modular.equipmentspotinspectionschedule.entity.EquipmentSpotInspectionSchedule;
import vip.xiaonuo.equipment.modular.equipmentspotinspectionschedule.mapper.EquipmentSpotInspectionScheduleMapper;
import vip.xiaonuo.equipment.modular.equipmentspotinspectionschedule.param.EquipmentSpotInspectionScheduleAddParam;
import vip.xiaonuo.equipment.modular.equipmentspotinspectionschedule.param.EquipmentSpotInspectionScheduleEditParam;
import vip.xiaonuo.equipment.modular.equipmentspotinspectionschedule.param.EquipmentSpotInspectionScheduleIdParam;
import vip.xiaonuo.equipment.modular.equipmentspotinspectionschedule.param.EquipmentSpotInspectionSchedulePageParam;
import vip.xiaonuo.equipment.modular.equipmentspotinspectionschedule.service.EquipmentSpotInspectionScheduleService;

import java.util.List;

/**
 * 设备点检计划表Service接口实现类
 *
 * @author anran
 * @date  2025/08/30 13:53
 **/
@Service
public class EquipmentSpotInspectionScheduleServiceImpl extends ServiceImpl<EquipmentSpotInspectionScheduleMapper, EquipmentSpotInspectionSchedule> implements EquipmentSpotInspectionScheduleService {


    @Override
    public Page<EquipmentSpotInspectionSchedule> page(EquipmentSpotInspectionSchedulePageParam equipmentSpotInspectionSchedulePageParam) {
        QueryWrapper<EquipmentSpotInspectionSchedule> queryWrapper = new QueryWrapper<EquipmentSpotInspectionSchedule>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(equipmentSpotInspectionSchedulePageParam.getSortField(), equipmentSpotInspectionSchedulePageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(equipmentSpotInspectionSchedulePageParam.getSortOrder());
            queryWrapper.orderBy(true, equipmentSpotInspectionSchedulePageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(equipmentSpotInspectionSchedulePageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(EquipmentSpotInspectionSchedule::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(EquipmentSpotInspectionScheduleAddParam equipmentSpotInspectionScheduleAddParam) {
        EquipmentSpotInspectionSchedule equipmentSpotInspectionSchedule = BeanUtil.toBean(equipmentSpotInspectionScheduleAddParam, EquipmentSpotInspectionSchedule.class);
        this.save(equipmentSpotInspectionSchedule);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(EquipmentSpotInspectionScheduleEditParam equipmentSpotInspectionScheduleEditParam) {
        EquipmentSpotInspectionSchedule equipmentSpotInspectionSchedule = this.queryEntity(equipmentSpotInspectionScheduleEditParam.getId());
        BeanUtil.copyProperties(equipmentSpotInspectionScheduleEditParam, equipmentSpotInspectionSchedule);
        this.updateById(equipmentSpotInspectionSchedule);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<EquipmentSpotInspectionScheduleIdParam> equipmentSpotInspectionScheduleIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(equipmentSpotInspectionScheduleIdParamList, EquipmentSpotInspectionScheduleIdParam::getId));
    }

    @Override
    public EquipmentSpotInspectionSchedule detail(EquipmentSpotInspectionScheduleIdParam equipmentSpotInspectionScheduleIdParam) {
        return this.queryEntity(equipmentSpotInspectionScheduleIdParam.getId());
    }

    @Override
    public EquipmentSpotInspectionSchedule queryEntity(String id) {
        EquipmentSpotInspectionSchedule equipmentSpotInspectionSchedule = this.getById(id);
        if(ObjectUtil.isEmpty(equipmentSpotInspectionSchedule)) {
            throw new CommonException("设备点检计划表不存在，id值为：{}", id);
        }
        return equipmentSpotInspectionSchedule;
    }

}
