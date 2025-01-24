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
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.dev.api.DevMessageApi;
import vip.xiaonuo.dev.api.DevSmsApi;
import vip.xiaonuo.equipment.modular.autoins.service.BizAutoinsService;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.entity.BizEquipmentBasicInfo;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.service.BizEquipmentBasicInfoService;
import vip.xiaonuo.equipment.modular.equipmentclass.entity.BizEquipmentClass;
import vip.xiaonuo.equipment.modular.equipmentclass.service.BizEquipmentClassService;
import vip.xiaonuo.equipment.modular.equipmentclass.vo.UserNameVO;
import vip.xiaonuo.equipment.modular.equipmentinspectionschedule.param.*;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.dto.SendTaskMessageDTO;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.entity.BizEquipmentInspectionTask;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.service.BizEquipmentInspectionTaskService;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.entity.BizEquipmentPatrolInspectionPoint;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.service.BizEquipmentPatrolInspectionPointService;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpointdetail.entity.BizEquipmentPatrolInspectionPointDetail;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpointdetail.service.BizEquipmentPatrolInspectionPointDetailService;
import vip.xiaonuo.equipment.modular.equipmentrelation.enums.BizEquipmentRelationCategoryEnum;
import vip.xiaonuo.equipment.modular.equipmentrelation.service.BizEquipmentRelationService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.equipment.modular.equipmentinspectionschedule.entity.BizEquipmentInspectionSchedule;
import vip.xiaonuo.equipment.modular.equipmentinspectionschedule.mapper.BizEquipmentInspectionScheduleMapper;
import vip.xiaonuo.equipment.modular.equipmentinspectionschedule.service.BizEquipmentInspectionScheduleService;

import java.util.*;
import java.util.stream.Collectors;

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
    private BizEquipmentPatrolInspectionPointService bizEquipmentPatrolInspectionPointService;

    @Resource
    private BizEquipmentPatrolInspectionPointDetailService bizEquipmentPatrolInspectionPointDetailService;

    @Resource
    private BizEquipmentInspectionTaskService equipmentEquipmentInspectionTaskService;

    @Resource
    private BizEquipmentClassService bizEquipmentClassService;

    @Resource
    private BizAutoinsService bizAutoinsService;
    @Resource
    private DevMessageApi devMessageApi;

    @Resource
    private BizAutoinsService autoinsService;

    @Resource
    private BizEquipmentBasicInfoService bizEquipmentBasicInfoService;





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
            List<Integer> type = new ArrayList<>();
            if (equipmentEquipmentInspectionSchedulePageParam.getScheduleType().contains(",")) {
                type = Arrays.stream(equipmentEquipmentInspectionSchedulePageParam.getScheduleType().split(","))
                        .map(Integer::parseInt)
                        .collect(Collectors.toList());
            }else {
                type = Collections.singletonList(Integer.parseInt(equipmentEquipmentInspectionSchedulePageParam.getScheduleType()));
            }
            queryWrapper.lambda().in(BizEquipmentInspectionSchedule::getScheduleType, type);
        }
        Page<BizEquipmentInspectionSchedule> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);
        page.getRecords().forEach(equipmentInspectionSchedule -> {
            if (equipmentInspectionSchedule.getScheduleType() == 2){
                List<String> equipmentIds = equipmentEquipmentRelationService.getRelationTargetIdListByObjectIdAndCategory(equipmentInspectionSchedule.getId(), BizEquipmentRelationCategoryEnum.SCHEDULE_TO_EQUIPMENT.getValue());
                if (CollUtil.isNotEmpty(equipmentIds)){
                    List<BizEquipmentBasicInfo> bizEquipmentBasicInfos = bizEquipmentBasicInfoService.listByIds(equipmentIds);
                    equipmentInspectionSchedule.setEquipmentList(bizEquipmentBasicInfos);
                }
            }else {
                List<String> pointIds = equipmentEquipmentRelationService.getRelationTargetIdListByObjectIdAndCategory(equipmentInspectionSchedule.getId(), BizEquipmentRelationCategoryEnum.SCHEDULE_TO_POINT.getValue());
                if (CollUtil.isNotEmpty(pointIds)){
                    List<BizEquipmentPatrolInspectionPoint> bizEquipmentPatrolInspectionPoints = bizEquipmentPatrolInspectionPointService.listByIds(pointIds);
                    if (CollUtil.isNotEmpty(bizEquipmentPatrolInspectionPoints)){
                        equipmentInspectionSchedule.setPointList(bizEquipmentPatrolInspectionPoints);
                    }
                }
            }
        });
        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizEquipmentInspectionScheduleAddParam equipmentEquipmentInspectionScheduleAddParam) {
        BizEquipmentInspectionSchedule equipmentEquipmentInspectionSchedule = BeanUtil.toBean(equipmentEquipmentInspectionScheduleAddParam, BizEquipmentInspectionSchedule.class);
        equipmentEquipmentInspectionSchedule.setScheduleNumber(autoinsService.getAutoIns("IS"));
        this.save(equipmentEquipmentInspectionSchedule);
        if (ObjectUtil.isNotEmpty(equipmentEquipmentInspectionScheduleAddParam.getPointIdList())){
            if (ObjectUtil.equal(equipmentEquipmentInspectionScheduleAddParam.getScheduleType(),2)){
                equipmentEquipmentRelationService.saveRelationBatchWithAppend(equipmentEquipmentInspectionSchedule.getId(),equipmentEquipmentInspectionScheduleAddParam.getPointIdList(), BizEquipmentRelationCategoryEnum.SCHEDULE_TO_EQUIPMENT.getValue());
            }else {
                equipmentEquipmentRelationService.saveRelationBatchWithAppend(equipmentEquipmentInspectionSchedule.getId(),equipmentEquipmentInspectionScheduleAddParam.getPointIdList(), BizEquipmentRelationCategoryEnum.SCHEDULE_TO_POINT.getValue());
            }
            this.createTaskList(equipmentEquipmentInspectionSchedule.getId());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizEquipmentInspectionScheduleEditParam equipmentEquipmentInspectionScheduleEditParam) {
        BizEquipmentInspectionSchedule equipmentEquipmentInspectionSchedule = this.queryEntity(equipmentEquipmentInspectionScheduleEditParam.getId());
        BeanUtil.copyProperties(equipmentEquipmentInspectionScheduleEditParam, equipmentEquipmentInspectionSchedule);
        this.updateById(equipmentEquipmentInspectionSchedule);
        if (ObjectUtil.isNotEmpty(equipmentEquipmentInspectionScheduleEditParam.getPointIdList())){
            if (ObjectUtil.equal(equipmentEquipmentInspectionScheduleEditParam.getScheduleType(),2)){
                equipmentEquipmentRelationService.saveRelationBatchWithClear(equipmentEquipmentInspectionSchedule.getId(),equipmentEquipmentInspectionScheduleEditParam.getPointIdList(), BizEquipmentRelationCategoryEnum.SCHEDULE_TO_EQUIPMENT.getValue());
            }else {
                equipmentEquipmentRelationService.saveRelationBatchWithClear(equipmentEquipmentInspectionSchedule.getId(),equipmentEquipmentInspectionScheduleEditParam.getPointIdList(), BizEquipmentRelationCategoryEnum.SCHEDULE_TO_POINT.getValue());
            }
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


    @Transactional(rollbackFor = Exception.class)
    @Override
    public void createTaskList(String scheduleId) {
        //查询启用计划
        QueryWrapper<BizEquipmentInspectionSchedule> equipmentEquipmentInspectionScheduleQueryWrapper = new QueryWrapper<>();
        if (ObjectUtil.isNotEmpty(scheduleId)){
            equipmentEquipmentInspectionScheduleQueryWrapper.lambda().eq(BizEquipmentInspectionSchedule::getId, scheduleId);
        }else {
            equipmentEquipmentInspectionScheduleQueryWrapper.lambda().eq(BizEquipmentInspectionSchedule::getStatus, 1);
            equipmentEquipmentInspectionScheduleQueryWrapper.lambda().gt(BizEquipmentInspectionSchedule::getScheduleDeadline, new Date())
                    .or()
                    .isNull(BizEquipmentInspectionSchedule::getScheduleDeadline);
        }
        List<BizEquipmentInspectionSchedule> equipmentEquipmentInspectionSchedules = this.list(equipmentEquipmentInspectionScheduleQueryWrapper);
        //获取当前最新任务
        List<BizEquipmentInspectionTask> equipmentEquipmentInspectionTaskList = equipmentEquipmentInspectionTaskService.lastTask();
        HashMap<String, BizEquipmentInspectionTask> equipmentInspectionTaskMap = new HashMap<>();
        //组织成Map<计划ID，任务实体>
        for (BizEquipmentInspectionTask bizEquipmentInspectionTask : equipmentEquipmentInspectionTaskList) {
            if (!equipmentInspectionTaskMap.containsKey(bizEquipmentInspectionTask.getScheduleId())) {
                equipmentInspectionTaskMap.put(bizEquipmentInspectionTask.getScheduleId(), bizEquipmentInspectionTask);
            }
        }
        List<BizEquipmentInspectionTask> bizEquipmentInspectionTasks = new ArrayList<>();
        for (BizEquipmentInspectionSchedule equipmentEquipmentInspectionSchedule : equipmentEquipmentInspectionSchedules) {
            BizEquipmentInspectionTask newBizEquipmentInspectionTask = new BizEquipmentInspectionTask();
            if (equipmentInspectionTaskMap.containsKey(equipmentEquipmentInspectionSchedule.getId())) {
                BizEquipmentInspectionTask bizEquipmentInspectionTask = equipmentInspectionTaskMap.get(equipmentEquipmentInspectionSchedule.getId());
                if (bizEquipmentInspectionTask.getTaskStatus() == 4){
                    continue;
                }
                if (bizEquipmentInspectionTask.getTaskStatus() == 0 || bizEquipmentInspectionTask.getTaskStatus() == 1 ){
                    if (DateUtil.compare(bizEquipmentInspectionTask.getStartTime(), new Date())<0){
                        bizEquipmentInspectionTask.setTaskStatus(4);
                        equipmentEquipmentInspectionTaskService.updateById(bizEquipmentInspectionTask);
                    }
                    continue;
                }
                long betweenDay = DateUtil.between(bizEquipmentInspectionTask.getEndTime(), new Date(), DateUnit.DAY);
                if (equipmentEquipmentInspectionSchedule.getExecutionCycle() <= betweenDay) {
                    newBizEquipmentInspectionTask.setTaskNumber(bizAutoinsService.getAutoIns("TS"));
                    newBizEquipmentInspectionTask.setTaskStatus(0);
                    newBizEquipmentInspectionTask.setScheduleId(equipmentEquipmentInspectionSchedule.getId());
                    newBizEquipmentInspectionTask.setScheduleName(equipmentEquipmentInspectionSchedule.getScheduleName());
                    newBizEquipmentInspectionTask.setTaskType(equipmentEquipmentInspectionSchedule.getScheduleType());
                    newBizEquipmentInspectionTask.setStartTime(DateUtil.offsetDay(bizEquipmentInspectionTask.getEndTime(), equipmentEquipmentInspectionSchedule.getExecutionCycle()));
                    bizEquipmentInspectionTasks.add(newBizEquipmentInspectionTask);
                }
            }else {
                //初始化任务
                newBizEquipmentInspectionTask.setTaskNumber(bizAutoinsService.getAutoIns("TS"));
                newBizEquipmentInspectionTask.setTaskStatus(0);
                newBizEquipmentInspectionTask.setScheduleId(equipmentEquipmentInspectionSchedule.getId());
                newBizEquipmentInspectionTask.setScheduleName(equipmentEquipmentInspectionSchedule.getScheduleName());
                newBizEquipmentInspectionTask.setTaskType(equipmentEquipmentInspectionSchedule.getScheduleType());
                newBizEquipmentInspectionTask.setStartTime(DateUtil.offsetDay(new Date(), equipmentEquipmentInspectionSchedule.getExecutionCycle()));
                bizEquipmentInspectionTasks.add(newBizEquipmentInspectionTask);
            }
        }
        if (CollUtil.isNotEmpty(bizEquipmentInspectionTasks)){
            equipmentEquipmentInspectionTaskService.createResultList(bizEquipmentInspectionTasks);
            //人员通知
            sendMessage(bizEquipmentInspectionTasks);
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void start(BizEquipmentInspectionStartParam bizEquipmentInspectionStartParam) {
        BizEquipmentInspectionSchedule bizEquipmentInspectionSchedule = queryEntity(bizEquipmentInspectionStartParam.getId());
        if (bizEquipmentInspectionStartParam.getStatus() == 1) {
            List<String> ponits = equipmentEquipmentRelationService.getRelationTargetIdListByObjectIdAndCategory(bizEquipmentInspectionStartParam.getId(), BizEquipmentRelationCategoryEnum.SCHEDULE_TO_POINT.getValue());
            List<BizEquipmentPatrolInspectionPoint> bizEquipmentPatrolInspectionPointList = bizEquipmentPatrolInspectionPointService.list(new QueryWrapper<BizEquipmentPatrolInspectionPoint>().lambda().in(BizEquipmentPatrolInspectionPoint::getId, ponits));
            if (CollUtil.isEmpty(ponits)){
                throw new CommonException("计划未关联点位，请先关联点位");
            }
            for (BizEquipmentPatrolInspectionPoint bizEquipmentPatrolInspectionPoint : bizEquipmentPatrolInspectionPointList) {
                if (bizEquipmentPatrolInspectionPointDetailService.count(new QueryWrapper<BizEquipmentPatrolInspectionPointDetail>().lambda().eq(BizEquipmentPatrolInspectionPointDetail::getPointId, bizEquipmentPatrolInspectionPoint.getId()))==0){
                    throw new CommonException(bizEquipmentPatrolInspectionPoint.getPatrolInspectionPointName() + "点位未关联巡检项，请先关联巡检项");
                }
            }

        }
        bizEquipmentInspectionSchedule.setStatus(bizEquipmentInspectionStartParam.getStatus());
        this.updateById(bizEquipmentInspectionSchedule);
        if (bizEquipmentInspectionStartParam.getStatus() == 1){
            this.createTaskList(bizEquipmentInspectionSchedule.getId());
        }else {
            QueryWrapper<BizEquipmentInspectionTask> bizEquipmentInspectionTaskQueryWrapper = new QueryWrapper<>();
            bizEquipmentInspectionTaskQueryWrapper.lambda().eq(BizEquipmentInspectionTask::getScheduleId, bizEquipmentInspectionSchedule.getId());
            bizEquipmentInspectionTaskQueryWrapper.lambda().orderByDesc(BizEquipmentInspectionTask::getId);
            bizEquipmentInspectionTaskQueryWrapper.lambda().last("limit 1");
            BizEquipmentInspectionTask lastTask = equipmentEquipmentInspectionTaskService.getOne(bizEquipmentInspectionTaskQueryWrapper);
            if (ObjectUtil.isNotNull(lastTask)){
                lastTask.setTaskStatus(3);
                equipmentEquipmentInspectionTaskService.updateById(lastTask);
            }
        }
    }


    void sendMessage(List<BizEquipmentInspectionTask> bizEquipmentInspectionTasks){
        QueryWrapper<BizEquipmentInspectionSchedule> bizEquipmentInspectionScheduleQueryWrapper = new QueryWrapper<>();
        bizEquipmentInspectionScheduleQueryWrapper.lambda().in(BizEquipmentInspectionSchedule::getId, bizEquipmentInspectionTasks.stream().map(BizEquipmentInspectionTask::getScheduleId).collect(Collectors.toList()));
        List<BizEquipmentInspectionSchedule> scheduleList = this.list(bizEquipmentInspectionScheduleQueryWrapper);
        HashMap<String, List<String>> classUserMap = bizEquipmentClassService.getUserNameMapById(scheduleList.stream().map(BizEquipmentInspectionSchedule::getInspectionClass).collect(Collectors.toList()));
        for (BizEquipmentInspectionSchedule bizEquipmentInspectionSchedule : scheduleList) {
            SendTaskMessageDTO sendTaskMessageDTO = new SendTaskMessageDTO();
            //保养
            if (ObjectUtil.equal(bizEquipmentInspectionSchedule.getScheduleType(), 2)) {
                if (classUserMap.containsKey(bizEquipmentInspectionSchedule.getInspectionClass())){
                    sendTaskMessageDTO.setTitle("保养任务通知");
                    sendTaskMessageDTO.setContent("您新增一条保养任务,请注意查收");
                    sendTaskMessageDTO.setUserIds(classUserMap.get(bizEquipmentInspectionSchedule.getInspectionClass()));
                }
            }else {
                if (classUserMap.containsKey(bizEquipmentInspectionSchedule.getInspectionClass())){
                    sendTaskMessageDTO.setTitle("巡点检任务通知");
                    sendTaskMessageDTO.setContent("您新增一条巡点检任务,请注意查收");
                    sendTaskMessageDTO.setUserIds(classUserMap.get(bizEquipmentInspectionSchedule.getInspectionClass()));
                }
            }
            devMessageApi.sendMessageWithContent(sendTaskMessageDTO.getUserIds(), sendTaskMessageDTO.getTitle(), sendTaskMessageDTO.getContent());
        }
    }

}
