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
package vip.xiaonuo.equipment.modular.equipmentinspectionschedule.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.entity.BizEquipmentInspectionTask;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.service.BizEquipmentInspectionTaskService;
import vip.xiaonuo.equipment.modular.equipmentrelation.enums.BizEquipmentRelationCategoryEnum;
import vip.xiaonuo.equipment.modular.equipmentrelation.service.BizEquipmentRelationService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.equipment.modular.equipmentinspectionschedule.entity.BizEquipmentInspectionSchedule;
import vip.xiaonuo.equipment.modular.equipmentinspectionschedule.mapper.BizEquipmentInspectionScheduleMapper;
import vip.xiaonuo.equipment.modular.equipmentinspectionschedule.param.BizEquipmentInspectionScheduleAddParam;
import vip.xiaonuo.equipment.modular.equipmentinspectionschedule.param.BizEquipmentInspectionScheduleEditParam;
import vip.xiaonuo.equipment.modular.equipmentinspectionschedule.param.BizEquipmentInspectionScheduleIdParam;
import vip.xiaonuo.equipment.modular.equipmentinspectionschedule.param.BizEquipmentInspectionSchedulePageParam;
import vip.xiaonuo.equipment.modular.equipmentinspectionschedule.service.BizEquipmentInspectionScheduleService;

import java.util.HashMap;
import java.util.List;

/**
 * 设备计划表Service接口实现类
 *
 * @author wsx
 * @date  2024/12/28 13:50
 **/
@Service
public class BizEquipmentInspectionScheduleServiceImpl extends ServiceImpl<BizEquipmentInspectionScheduleMapper, BizEquipmentInspectionSchedule> implements BizEquipmentInspectionScheduleService {

    @Resource
    private BizEquipmentRelationService equipmentEquipmentRelationService;

    @Resource
    private BizEquipmentInspectionTaskService equipmentEquipmentInspectionTaskService;

    @Override
    public Page<BizEquipmentInspectionSchedule> page(BizEquipmentInspectionSchedulePageParam equipmentEquipmentInspectionSchedulePageParam) {
        QueryWrapper<BizEquipmentInspectionSchedule> queryWrapper = new QueryWrapper<BizEquipmentInspectionSchedule>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(equipmentEquipmentInspectionSchedulePageParam.getSortField(), equipmentEquipmentInspectionSchedulePageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(equipmentEquipmentInspectionSchedulePageParam.getSortOrder());
            queryWrapper.orderBy(true, equipmentEquipmentInspectionSchedulePageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(equipmentEquipmentInspectionSchedulePageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizEquipmentInspectionSchedule::getId);
        }
        if (ObjectUtil.isNotEmpty(equipmentEquipmentInspectionSchedulePageParam.getScheduleType())){
            queryWrapper.lambda().eq(BizEquipmentInspectionSchedule::getScheduleType, equipmentEquipmentInspectionSchedulePageParam.getScheduleType());
        }else {
            throw new CommonException("计划类型不能为空");
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizEquipmentInspectionScheduleAddParam equipmentEquipmentInspectionScheduleAddParam) {
        BizEquipmentInspectionSchedule equipmentEquipmentInspectionSchedule = BeanUtil.toBean(equipmentEquipmentInspectionScheduleAddParam, BizEquipmentInspectionSchedule.class);
        this.save(equipmentEquipmentInspectionSchedule);
        if (ObjectUtil.isNotEmpty(equipmentEquipmentInspectionScheduleAddParam.getPointIdList())){
            equipmentEquipmentRelationService.saveRelationBatchWithAppend(equipmentEquipmentInspectionSchedule.getId(),equipmentEquipmentInspectionScheduleAddParam.getPointIdList(), BizEquipmentRelationCategoryEnum.SCHEDULE_TO_POINT.getValue());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizEquipmentInspectionScheduleEditParam equipmentEquipmentInspectionScheduleEditParam) {
        BizEquipmentInspectionSchedule equipmentEquipmentInspectionSchedule = this.queryEntity(equipmentEquipmentInspectionScheduleEditParam.getId());
        BeanUtil.copyProperties(equipmentEquipmentInspectionScheduleEditParam, equipmentEquipmentInspectionSchedule);
        this.updateById(equipmentEquipmentInspectionSchedule);
        if (ObjectUtil.isNotEmpty(equipmentEquipmentInspectionScheduleEditParam.getPointIdList())){
            equipmentEquipmentRelationService.saveRelationBatchWithClear(equipmentEquipmentInspectionSchedule.getId(),equipmentEquipmentInspectionScheduleEditParam.getPointIdList(), BizEquipmentRelationCategoryEnum.SCHEDULE_TO_POINT.getValue());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizEquipmentInspectionScheduleIdParam> equipmentEquipmentInspectionScheduleIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(equipmentEquipmentInspectionScheduleIdParamList, BizEquipmentInspectionScheduleIdParam::getId));
    }

    @Override
    public BizEquipmentInspectionSchedule detail(BizEquipmentInspectionScheduleIdParam equipmentEquipmentInspectionScheduleIdParam) {
        return this.queryEntity(equipmentEquipmentInspectionScheduleIdParam.getId());
    }

    @Override
    public BizEquipmentInspectionSchedule queryEntity(String id) {
        BizEquipmentInspectionSchedule equipmentEquipmentInspectionSchedule = this.getById(id);
        if(ObjectUtil.isEmpty(equipmentEquipmentInspectionSchedule)) {
            throw new CommonException("设备计划表不存在，id值为：{}", id);
        }
        return equipmentEquipmentInspectionSchedule;
    }

    @Override
    public void createTaskList() {
        QueryWrapper<BizEquipmentInspectionSchedule> equipmentEquipmentInspectionScheduleQueryWrapper = new QueryWrapper<>();
        equipmentEquipmentInspectionScheduleQueryWrapper.lambda().eq(BizEquipmentInspectionSchedule::getStatus, 1);
        List<BizEquipmentInspectionSchedule> equipmentEquipmentInspectionSchedules = this.list(equipmentEquipmentInspectionScheduleQueryWrapper);
        List<BizEquipmentInspectionTask> equipmentEquipmentInspectionTaskList = equipmentEquipmentInspectionTaskService.lastTask();
        new HashMap<>()
        for (BizEquipmentInspectionTask bizEquipmentInspectionTask : equipmentEquipmentInspectionTaskList) {

        }
        for (BizEquipmentInspectionSchedule equipmentEquipmentInspectionSchedule : equipmentEquipmentInspectionSchedules) {

        }

    }

}
