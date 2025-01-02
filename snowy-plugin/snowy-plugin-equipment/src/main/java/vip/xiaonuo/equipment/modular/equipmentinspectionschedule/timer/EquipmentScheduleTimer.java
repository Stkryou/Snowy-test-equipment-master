package vip.xiaonuo.equipment.modular.equipmentinspectionschedule.timer;

import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import vip.xiaonuo.equipment.modular.equipmentinspectionschedule.service.BizEquipmentInspectionScheduleService;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.entity.BizEquipmentInspectionTask;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.service.BizEquipmentInspectionTaskService;
import vip.xiaonuo.common.timer.CommonTimerTaskRunner;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 设备计划定时器
 */
@Component
public class EquipmentScheduleTimer implements CommonTimerTaskRunner {
    @Resource
    private BizEquipmentInspectionScheduleService equipmentEquipmentInspectionScheduleService;

    @Resource
    private BizEquipmentInspectionTaskService equipmentEquipmentInspectionTaskService;
    @Override
    public void action(String extJson) {
        List<BizEquipmentInspectionTask> equipmentEquipmentInspectionTaskList = equipmentEquipmentInspectionTaskService.lastTask();
        Map<String, List<BizEquipmentInspectionTask>> taskMap = equipmentEquipmentInspectionTaskList.stream().collect(Collectors.groupingBy(BizEquipmentInspectionTask::getScheduleId));

    }
}
