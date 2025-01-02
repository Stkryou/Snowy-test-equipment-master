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
package vip.xiaonuo.equipment.modular.equipmentinspectionschedule.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.equipment.modular.equipmentinspectionschedule.entity.BizEquipmentInspectionSchedule;
import vip.xiaonuo.equipment.modular.equipmentinspectionschedule.param.BizEquipmentInspectionScheduleAddParam;
import vip.xiaonuo.equipment.modular.equipmentinspectionschedule.param.BizEquipmentInspectionScheduleEditParam;
import vip.xiaonuo.equipment.modular.equipmentinspectionschedule.param.BizEquipmentInspectionScheduleIdParam;
import vip.xiaonuo.equipment.modular.equipmentinspectionschedule.param.BizEquipmentInspectionSchedulePageParam;

import java.util.List;

/**
 * 设备计划表Service接口
 *
 * @author wsx
 * @date  2024/12/28 13:50
 **/
public interface BizEquipmentInspectionScheduleService extends IService<BizEquipmentInspectionSchedule> {

    /**
     * 获取设备计划表分页
     *
     * @author wsx
     * @date  2024/12/28 13:50
     */
    Page<BizEquipmentInspectionSchedule> page(BizEquipmentInspectionSchedulePageParam equipmentEquipmentInspectionSchedulePageParam);

    /**
     * 添加设备计划表
     *
     * @author wsx
     * @date  2024/12/28 13:50
     */
    void add(BizEquipmentInspectionScheduleAddParam equipmentEquipmentInspectionScheduleAddParam);

    /**
     * 编辑设备计划表
     *
     * @author wsx
     * @date  2024/12/28 13:50
     */
    void edit(BizEquipmentInspectionScheduleEditParam equipmentEquipmentInspectionScheduleEditParam);

    /**
     * 删除设备计划表
     *
     * @author wsx
     * @date  2024/12/28 13:50
     */
    void delete(List<BizEquipmentInspectionScheduleIdParam> equipmentEquipmentInspectionScheduleIdParamList);

    /**
     * 获取设备计划表详情
     *
     * @author wsx
     * @date  2024/12/28 13:50
     */
    BizEquipmentInspectionSchedule detail(BizEquipmentInspectionScheduleIdParam equipmentEquipmentInspectionScheduleIdParam);

    /**
     * 获取设备计划表详情
     *
     * @author wsx
     * @date  2024/12/28 13:50
     **/
    BizEquipmentInspectionSchedule queryEntity(String id);

    /**
     * 创建任务清单
     *
     * @author wsx
     * @date  2024/12/28 13:50
     **/
    void createTaskList();

}
