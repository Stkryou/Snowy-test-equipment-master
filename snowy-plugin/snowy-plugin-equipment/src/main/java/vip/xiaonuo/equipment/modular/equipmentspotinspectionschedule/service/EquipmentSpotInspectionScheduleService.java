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
package vip.xiaonuo.equipment.modular.equipmentspotinspectionschedule.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.equipment.modular.equipmentspotinspectionschedule.entity.EquipmentSpotInspectionSchedule;
import vip.xiaonuo.equipment.modular.equipmentspotinspectionschedule.param.EquipmentSpotInspectionScheduleAddParam;
import vip.xiaonuo.equipment.modular.equipmentspotinspectionschedule.param.EquipmentSpotInspectionScheduleEditParam;
import vip.xiaonuo.equipment.modular.equipmentspotinspectionschedule.param.EquipmentSpotInspectionScheduleIdParam;
import vip.xiaonuo.equipment.modular.equipmentspotinspectionschedule.param.EquipmentSpotInspectionSchedulePageParam;

import java.util.List;

/**
 * 设备点检计划表Service接口
 *
 * @author anran
 * @date  2025/08/30 13:53
 **/
public interface EquipmentSpotInspectionScheduleService extends IService<EquipmentSpotInspectionSchedule> {

    /**
     * 获取设备点检计划表分页
     *
     * @author anran
     * @date  2025/08/30 13:53
     */
    Page<EquipmentSpotInspectionSchedule> page(EquipmentSpotInspectionSchedulePageParam equipmentSpotInspectionSchedulePageParam);

    /**
     * 添加设备点检计划表
     *
     * @author anran
     * @date  2025/08/30 13:53
     */
    void add(EquipmentSpotInspectionScheduleAddParam equipmentSpotInspectionScheduleAddParam);

    /**
     * 编辑设备点检计划表
     *
     * @author anran
     * @date  2025/08/30 13:53
     */
    void edit(EquipmentSpotInspectionScheduleEditParam equipmentSpotInspectionScheduleEditParam);

    /**
     * 删除设备点检计划表
     *
     * @author anran
     * @date  2025/08/30 13:53
     */
    void delete(List<EquipmentSpotInspectionScheduleIdParam> equipmentSpotInspectionScheduleIdParamList);

    /**
     * 获取设备点检计划表详情
     *
     * @author anran
     * @date  2025/08/30 13:53
     */
    EquipmentSpotInspectionSchedule detail(EquipmentSpotInspectionScheduleIdParam equipmentSpotInspectionScheduleIdParam);

    /**
     * 获取设备点检计划表详情
     *
     * @author anran
     * @date  2025/08/30 13:53
     **/
    EquipmentSpotInspectionSchedule queryEntity(String id);

    void createTaskList(String scheduleId);

}
