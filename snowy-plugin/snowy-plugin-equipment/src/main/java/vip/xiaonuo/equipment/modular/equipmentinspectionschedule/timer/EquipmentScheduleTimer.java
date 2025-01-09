package vip.xiaonuo.equipment.modular.equipmentinspectionschedule.timer;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import vip.xiaonuo.common.cache.CommonCacheOperator;
import vip.xiaonuo.common.consts.CacheConstant;
import vip.xiaonuo.equipment.modular.equipmentinspectionschedule.service.BizEquipmentInspectionScheduleService;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.entity.BizEquipmentInspectionTask;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.service.BizEquipmentInspectionTaskService;
import vip.xiaonuo.common.timer.CommonTimerTaskRunner;
import vip.xiaonuo.ten.api.TenApi;

import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Collectors;

/**
 * 设备计划定时器
 */
@Slf4j
@Component
public class EquipmentScheduleTimer implements CommonTimerTaskRunner {

    @Resource
    private BizEquipmentInspectionScheduleService equipmentEquipmentInspectionScheduleService;
    @Resource
    private CommonCacheOperator commonCacheOperator;
    @Resource
    private TenApi tenApi;

    private static final Logger logger = LoggerFactory.getLogger(EquipmentScheduleTimer.class);
    @Override
    public void action(String extJson) {
        String currentTenId = tenApi.getCurrentTenId();
        if (commonCacheOperator.hasKey(CacheConstant.TASK_REPEAT_CLICK_CACHE_KEY+currentTenId)) {
            throw new RuntimeException("请勿重复点击");
        }
        commonCacheOperator.put(CacheConstant.TASK_REPEAT_CLICK_CACHE_KEY+currentTenId, "1", 30);
        try {
            equipmentEquipmentInspectionScheduleService.createTaskList(extJson);
        } catch (Exception e) {
            logger.error("Error occurred while creating task list: {}", e.getMessage(), e);
        } finally {
            commonCacheOperator.remove(CacheConstant.TASK_REPEAT_CLICK_CACHE_KEY+currentTenId);
        }
    }
}
