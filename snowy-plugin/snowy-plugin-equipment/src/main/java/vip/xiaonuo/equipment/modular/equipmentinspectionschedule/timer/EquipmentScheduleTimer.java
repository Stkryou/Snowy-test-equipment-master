package vip.xiaonuo.equipment.modular.equipmentinspectionschedule.timer;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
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
@Slf4j
@Component
public class EquipmentScheduleTimer implements CommonTimerTaskRunner {
    @Resource
    private BizEquipmentInspectionScheduleService equipmentEquipmentInspectionScheduleService;

    @Override
    public void action(String extJson) {
        String scheduleId = null;
        equipmentEquipmentInspectionScheduleService.createTaskList(scheduleId );
    }
}
