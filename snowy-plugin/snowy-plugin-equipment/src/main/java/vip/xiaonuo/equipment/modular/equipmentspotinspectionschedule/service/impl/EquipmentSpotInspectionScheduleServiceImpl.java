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
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.api.BizAutoinsApi;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.dev.api.DevMessageApi;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.entity.BizEquipmentBasicInfo;
import vip.xiaonuo.equipment.modular.equipmentclass.service.BizEquipmentClassService;
import vip.xiaonuo.equipment.modular.equipmentinspectionschedule.entity.BizEquipmentInspectionSchedule;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.dto.SendTaskMessageDTO;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.entity.BizEquipmentInspectionTask;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.entity.BizEquipmentPatrolInspectionPoint;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.service.BizEquipmentPatrolInspectionPointService;
import vip.xiaonuo.equipment.modular.equipmentrelation.enums.BizEquipmentRelationCategoryEnum;
import vip.xiaonuo.equipment.modular.equipmentrelation.service.BizEquipmentRelationService;
import vip.xiaonuo.equipment.modular.equipmentspotinspectionschedule.entity.EquipmentSpotInspectionSchedule;
import vip.xiaonuo.equipment.modular.equipmentspotinspectionschedule.mapper.EquipmentSpotInspectionScheduleMapper;
import vip.xiaonuo.equipment.modular.equipmentspotinspectionschedule.param.EquipmentSpotInspectionScheduleAddParam;
import vip.xiaonuo.equipment.modular.equipmentspotinspectionschedule.param.EquipmentSpotInspectionScheduleEditParam;
import vip.xiaonuo.equipment.modular.equipmentspotinspectionschedule.param.EquipmentSpotInspectionScheduleIdParam;
import vip.xiaonuo.equipment.modular.equipmentspotinspectionschedule.param.EquipmentSpotInspectionSchedulePageParam;
import vip.xiaonuo.equipment.modular.equipmentspotinspectionschedule.service.EquipmentSpotInspectionScheduleService;
import vip.xiaonuo.equipment.modular.equipmentspotinspectiontask.entity.EquipmentSpotInspectionTask;
import vip.xiaonuo.equipment.modular.equipmentspotinspectiontask.service.EquipmentSpotInspectionTaskService;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 设备点检计划表Service接口实现类
 *
 * @author anran
 * @date  2025/08/30 13:53
 **/
@Service
public class EquipmentSpotInspectionScheduleServiceImpl extends ServiceImpl<EquipmentSpotInspectionScheduleMapper, EquipmentSpotInspectionSchedule> implements EquipmentSpotInspectionScheduleService {


    @Resource
    private BizAutoinsApi autoinsService;

    @Resource
    private EquipmentSpotInspectionTaskService equipmentSpotInspectionTaskService;

    @Resource
    private BizEquipmentClassService bizEquipmentClassService;

    @Resource
    private DevMessageApi devMessageApi;

    @Resource
    private BizEquipmentRelationService equipmentEquipmentRelationService;

    @Resource
    private BizEquipmentPatrolInspectionPointService bizEquipmentPatrolInspectionPointService;

    @Override
    public Page<EquipmentSpotInspectionSchedule> page(EquipmentSpotInspectionSchedulePageParam equipmentSpotInspectionSchedulePageParam) {
        QueryWrapper<EquipmentSpotInspectionSchedule> queryWrapper = new QueryWrapper<EquipmentSpotInspectionSchedule>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(equipmentSpotInspectionSchedulePageParam.getScheduleName())){
            queryWrapper.lambda().like(EquipmentSpotInspectionSchedule::getScheduleName, equipmentSpotInspectionSchedulePageParam.getScheduleName());
        }
        if(ObjectUtil.isAllNotEmpty(equipmentSpotInspectionSchedulePageParam.getSortField(), equipmentSpotInspectionSchedulePageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(equipmentSpotInspectionSchedulePageParam.getSortOrder());
            queryWrapper.orderBy(true, equipmentSpotInspectionSchedulePageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(equipmentSpotInspectionSchedulePageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(EquipmentSpotInspectionSchedule::getId);
        }
        Page<EquipmentSpotInspectionSchedule> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);
        page.getRecords().forEach(equipmentInspectionSchedule -> {
                List<String> pointIds = equipmentEquipmentRelationService.getRelationTargetIdListByObjectIdAndCategory(equipmentInspectionSchedule.getId(), BizEquipmentRelationCategoryEnum.SCHEDULE_TO_POINT.getValue());
                if (CollUtil.isNotEmpty(pointIds)){
                    List<BizEquipmentPatrolInspectionPoint> bizEquipmentPatrolInspectionPoints = bizEquipmentPatrolInspectionPointService.listByIds(pointIds);
                    if (CollUtil.isNotEmpty(bizEquipmentPatrolInspectionPoints)){
                        equipmentInspectionSchedule.setPointList(bizEquipmentPatrolInspectionPoints);
                    }
                }
        });
        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(EquipmentSpotInspectionScheduleAddParam equipmentSpotInspectionScheduleAddParam) {
        EquipmentSpotInspectionSchedule equipmentSpotInspectionSchedule = BeanUtil.toBean(equipmentSpotInspectionScheduleAddParam, EquipmentSpotInspectionSchedule.class);
        equipmentSpotInspectionSchedule.setScheduleNumber(autoinsService.getAutoIns("RS"));
        this.save(equipmentSpotInspectionSchedule);
        if (ObjectUtil.isNotEmpty(equipmentSpotInspectionScheduleAddParam.getPointIdList())){
                equipmentEquipmentRelationService.saveRelationBatchWithClear(equipmentSpotInspectionSchedule.getId(),equipmentSpotInspectionScheduleAddParam.getPointIdList(), BizEquipmentRelationCategoryEnum.SCHEDULE_TO_POINT.getValue());
            this.createTaskList(equipmentSpotInspectionSchedule.getId());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(EquipmentSpotInspectionScheduleEditParam equipmentSpotInspectionScheduleEditParam) {
        EquipmentSpotInspectionSchedule equipmentSpotInspectionSchedule = this.queryEntity(equipmentSpotInspectionScheduleEditParam.getId());
        BeanUtil.copyProperties(equipmentSpotInspectionScheduleEditParam, equipmentSpotInspectionSchedule);
        this.updateById(equipmentSpotInspectionSchedule);
        if (ObjectUtil.isNotEmpty(equipmentSpotInspectionScheduleEditParam.getPointIdList())){
            equipmentEquipmentRelationService.saveRelationBatchWithClear(equipmentSpotInspectionSchedule.getId(),equipmentSpotInspectionScheduleEditParam.getPointIdList(), BizEquipmentRelationCategoryEnum.SCHEDULE_TO_POINT.getValue());
        }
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

    @Override
    public void createTaskList(String scheduleId) {
        //查询启用计划
        QueryWrapper<EquipmentSpotInspectionSchedule> equipmentSpotInspectionScheduleQueryWrapper = new QueryWrapper<>();
        if (ObjectUtil.isNotEmpty(scheduleId)){
            equipmentSpotInspectionScheduleQueryWrapper.lambda().eq(EquipmentSpotInspectionSchedule::getId, scheduleId);
        }else {
            equipmentSpotInspectionScheduleQueryWrapper.lambda().eq(EquipmentSpotInspectionSchedule::getStatus, 1);
            equipmentSpotInspectionScheduleQueryWrapper.lambda().gt(EquipmentSpotInspectionSchedule::getScheduleDeadline, new Date())
                    .or()
                    .isNull(EquipmentSpotInspectionSchedule::getScheduleDeadline);
        }
        List<EquipmentSpotInspectionSchedule> equipmentSpotInspectionSchedules = this.list(equipmentSpotInspectionScheduleQueryWrapper);
        //获取当前最新任务
        List<EquipmentSpotInspectionTask> equipmentSpotInspectionTaskList = equipmentSpotInspectionTaskService.lastTask();
        HashMap<String, EquipmentSpotInspectionTask> equipmentSpotInspectionTaskMap = new HashMap<>();
        //组织成Map<计划ID，任务实体>
        for (EquipmentSpotInspectionTask equipmentSpotInspectionTask : equipmentSpotInspectionTaskList) {
            if (!equipmentSpotInspectionTaskMap.containsKey(equipmentSpotInspectionTask.getScheduleId())) {
                equipmentSpotInspectionTaskMap.put(equipmentSpotInspectionTask.getScheduleId(), equipmentSpotInspectionTask);
            }
        }
        List<EquipmentSpotInspectionTask> equipmentSpotInspectionTasks = new ArrayList<>();
        for (EquipmentSpotInspectionSchedule equipmentSpotInspectionSchedule : equipmentSpotInspectionSchedules) {
            EquipmentSpotInspectionTask newEquipmentSpotInspectionTask = new EquipmentSpotInspectionTask();
            if (equipmentSpotInspectionTaskMap.containsKey(equipmentSpotInspectionSchedule.getId())) {
                EquipmentSpotInspectionTask equipmentSpotInspectionTask = equipmentSpotInspectionTaskMap.get(equipmentSpotInspectionSchedule.getId());
                if (equipmentSpotInspectionTask.getTaskStatus() == 4){
                    continue;
                }
                if (equipmentSpotInspectionTask.getTaskStatus() == 0 || equipmentSpotInspectionTask.getTaskStatus() == 1 ){
                    if (DateUtil.compare(equipmentSpotInspectionTask.getStartTime(), new Date())<0){
                        equipmentSpotInspectionTask.setTaskStatus(4);
                        equipmentSpotInspectionTaskService.updateById(equipmentSpotInspectionTask);
                    }
                    continue;
                }
                long betweenDay = DateUtil.between(equipmentSpotInspectionTask.getEndTime(), new Date(), DateUnit.DAY);
                if (equipmentSpotInspectionSchedule.getExecutionCycle() <= betweenDay) {
                    newEquipmentSpotInspectionTask.setTaskNumber(autoinsService.getAutoIns("TS"));
                    newEquipmentSpotInspectionTask.setTaskStatus(0);
                    newEquipmentSpotInspectionTask.setScheduleId(equipmentSpotInspectionSchedule.getId());
                    newEquipmentSpotInspectionTask.setScheduleName(equipmentSpotInspectionSchedule.getScheduleName());
                    newEquipmentSpotInspectionTask.setStartTime(DateUtil.offsetDay(equipmentSpotInspectionTask.getEndTime(), equipmentSpotInspectionSchedule.getExecutionCycle()));
                    equipmentSpotInspectionTasks.add(newEquipmentSpotInspectionTask);
                }
            }else {
                //初始化任务
                newEquipmentSpotInspectionTask.setTaskNumber(autoinsService.getAutoIns("TS"));
                newEquipmentSpotInspectionTask.setTaskStatus(0);
                newEquipmentSpotInspectionTask.setScheduleId(equipmentSpotInspectionSchedule.getId());
                newEquipmentSpotInspectionTask.setScheduleName(equipmentSpotInspectionSchedule.getScheduleName());
                newEquipmentSpotInspectionTask.setStartTime(DateUtil.offsetDay(new Date(), equipmentSpotInspectionSchedule.getExecutionCycle()));
                equipmentSpotInspectionTasks.add(newEquipmentSpotInspectionTask);
            }
        }
        if (CollUtil.isNotEmpty(equipmentSpotInspectionTasks)){
            equipmentSpotInspectionTaskService.createResultList(equipmentSpotInspectionTasks);
            //人员通知
            sendMessage(equipmentSpotInspectionTasks);
        }
    }

    void sendMessage(List<EquipmentSpotInspectionTask> equipmentSpotInspectionTasks){
        QueryWrapper<EquipmentSpotInspectionSchedule> equipmentSpotInspectionScheduleQueryWrapper = new QueryWrapper<>();
        equipmentSpotInspectionScheduleQueryWrapper.lambda().in(EquipmentSpotInspectionSchedule::getId, equipmentSpotInspectionTasks.stream().map(EquipmentSpotInspectionTask::getScheduleId).collect(Collectors.toList()));
        List<EquipmentSpotInspectionSchedule> scheduleList = this.list(equipmentSpotInspectionScheduleQueryWrapper);
        HashMap<String, List<String>> classUserMap = bizEquipmentClassService.getUserNameMapById(scheduleList.stream().map(EquipmentSpotInspectionSchedule::getSpotInspectionClass).collect(Collectors.toList()));
        for (EquipmentSpotInspectionSchedule equipmentSpotInspectionSchedule : scheduleList) {
            SendTaskMessageDTO sendTaskMessageDTO = new SendTaskMessageDTO();
            //保养
                if (classUserMap.containsKey(equipmentSpotInspectionSchedule.getSpotInspectionClass())){
                    sendTaskMessageDTO.setTitle("点检任务通知");
                    sendTaskMessageDTO.setContent("您新增一条点检任务,请注意查收");
                    sendTaskMessageDTO.setUserIds(classUserMap.get(equipmentSpotInspectionSchedule.getSpotInspectionClass()));
                }
            devMessageApi.sendMessageWithContent(sendTaskMessageDTO.getUserIds(), sendTaskMessageDTO.getTitle(), sendTaskMessageDTO.getContent());
        }
    }

}
