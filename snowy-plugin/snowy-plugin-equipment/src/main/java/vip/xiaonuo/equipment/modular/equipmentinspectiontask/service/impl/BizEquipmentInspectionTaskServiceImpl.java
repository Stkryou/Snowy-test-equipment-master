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
package vip.xiaonuo.equipment.modular.equipmentinspectiontask.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.entity.BizEquipmentBasicInfo;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.service.BizEquipmentBasicInfoService;
import vip.xiaonuo.equipment.modular.equipmentinspectionschedule.entity.BizEquipmentInspectionSchedule;
import vip.xiaonuo.equipment.modular.equipmentinspectionschedule.service.BizEquipmentInspectionScheduleService;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.param.*;
import vip.xiaonuo.equipment.modular.equipmentmaintenance.entity.BizEquipmentMaintenanceContents;
import vip.xiaonuo.equipment.modular.equipmentmaintenance.service.BizEquipmentMaintenanceContentsService;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.entity.BizEquipmentPatrolInspectionPoint;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.service.BizEquipmentPatrolInspectionPointService;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpointdetail.entity.BizEquipmentPatrolInspectionPointDetail;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpointdetail.service.BizEquipmentPatrolInspectionPointDetailService;
import vip.xiaonuo.equipment.modular.equipmentrelation.entity.BizEquipmentRelation;
import vip.xiaonuo.equipment.modular.equipmentrelation.enums.BizEquipmentRelationCategoryEnum;
import vip.xiaonuo.equipment.modular.equipmentrelation.service.BizEquipmentRelationService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.entity.BizEquipmentInspectionTask;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.mapper.BizEquipmentInspectionTaskMapper;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.service.BizEquipmentInspectionTaskService;
import vip.xiaonuo.equipment.modular.equipmentresult.entity.BizEquipmentResult;
import vip.xiaonuo.equipment.modular.equipmentresult.service.BizEquipmentResultService;
import vip.xiaonuo.equipment.modular.equipmentresultdetail.entity.BizEquipmentResultDetail;
import vip.xiaonuo.equipment.modular.equipmentresultdetail.service.BizEquipmentResultDetailService;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 点巡检任务Service接口实现类
 *
 * @author wsx
 * @date  2024/12/28 13:50
 **/
@Service
public class BizEquipmentInspectionTaskServiceImpl extends ServiceImpl<BizEquipmentInspectionTaskMapper, BizEquipmentInspectionTask> implements BizEquipmentInspectionTaskService {

    @Resource
    private BizEquipmentResultService bizEquipmentResultService;
    @Resource
    private BizEquipmentResultDetailService bizEquipmentResultDetailService;

    @Resource
    private BizEquipmentInspectionScheduleService bizEquipmentInspectionScheduleService;

    @Resource
    private BizEquipmentPatrolInspectionPointService bizEquipmentPatrolInspectionPointService;

    @Resource
    private BizEquipmentPatrolInspectionPointDetailService bizEquipmentPatrolInspectionPointDetailService;

    @Resource
    private BizEquipmentRelationService equipmentEquipmentRelationService;

    @Resource
    private BizEquipmentBasicInfoService bizEquipmentBasicInfoService;

    @Resource
    private BizEquipmentMaintenanceContentsService bizEquipmentMaintenanceContentsService;

    @Override
    public Page<BizEquipmentInspectionTask> page(BizEquipmentInspectionTaskPageParam equipmentEquipmentInspectionTaskPageParam) {
        QueryWrapper<BizEquipmentInspectionTask> queryWrapper = new QueryWrapper<BizEquipmentInspectionTask>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(equipmentEquipmentInspectionTaskPageParam.getSortField(), equipmentEquipmentInspectionTaskPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(equipmentEquipmentInspectionTaskPageParam.getSortOrder());
            queryWrapper.orderBy(true, equipmentEquipmentInspectionTaskPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(equipmentEquipmentInspectionTaskPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizEquipmentInspectionTask::getId);
        }
        if (ObjectUtil.isNotEmpty(equipmentEquipmentInspectionTaskPageParam.getTaskType())){
            List<Integer> type = new ArrayList<>();
            if (equipmentEquipmentInspectionTaskPageParam.getTaskType().contains(",")) {
                type = Arrays.stream(equipmentEquipmentInspectionTaskPageParam.getTaskType().split(","))
                        .map(Integer::parseInt)
                        .collect(Collectors.toList());
            }else {
                type = Collections.singletonList(Integer.parseInt(equipmentEquipmentInspectionTaskPageParam.getTaskType()));
            }
            queryWrapper.lambda().in(BizEquipmentInspectionTask::getTaskType, type);
        }
        Page<BizEquipmentInspectionTask> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);
        page.getRecords().forEach(equipmentInspectionTask -> {
            if (equipmentInspectionTask.getTaskType() == 2){
                List<String> equipmentIds = equipmentEquipmentRelationService.getRelationTargetIdListByObjectIdAndCategory(equipmentInspectionTask.getScheduleId(), BizEquipmentRelationCategoryEnum.SCHEDULE_TO_EQUIPMENT.getValue());
                if (CollUtil.isNotEmpty(equipmentIds)){
                    equipmentInspectionTask.setEquipmentList(bizEquipmentBasicInfoService.listByIds(equipmentIds));
                }
            }else {
            List<String> pointIds = equipmentEquipmentRelationService.getRelationTargetIdListByObjectIdAndCategory(equipmentInspectionTask.getScheduleId(), BizEquipmentRelationCategoryEnum.SCHEDULE_TO_POINT.getValue());
            if (CollUtil.isNotEmpty(pointIds)){
                List<BizEquipmentPatrolInspectionPoint> bizEquipmentPatrolInspectionPointList = bizEquipmentPatrolInspectionPointService.list(new QueryWrapper<BizEquipmentPatrolInspectionPoint>().lambda().in(BizEquipmentPatrolInspectionPoint::getId, pointIds));
                equipmentInspectionTask.setPointList(bizEquipmentPatrolInspectionPointList);
            }}
        });
        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizEquipmentInspectionTaskAddParam equipmentEquipmentInspectionTaskAddParam) {
        BizEquipmentInspectionTask equipmentEquipmentInspectionTask = BeanUtil.toBean(equipmentEquipmentInspectionTaskAddParam, BizEquipmentInspectionTask.class);
        this.save(equipmentEquipmentInspectionTask);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizEquipmentInspectionTaskEditParam equipmentEquipmentInspectionTaskEditParam) {
        BizEquipmentInspectionTask equipmentEquipmentInspectionTask = this.queryEntity(equipmentEquipmentInspectionTaskEditParam.getId());
        BeanUtil.copyProperties(equipmentEquipmentInspectionTaskEditParam, equipmentEquipmentInspectionTask);
        this.updateById(equipmentEquipmentInspectionTask);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizEquipmentInspectionTaskIdParam> equipmentEquipmentInspectionTaskIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(equipmentEquipmentInspectionTaskIdParamList, BizEquipmentInspectionTaskIdParam::getId));
    }

    @Override
    public BizEquipmentInspectionTask detail(BizEquipmentInspectionTaskIdParam equipmentEquipmentInspectionTaskIdParam) {
        return this.queryEntity(equipmentEquipmentInspectionTaskIdParam.getId());
    }

    @Override
    public BizEquipmentInspectionTask queryEntity(String id) {
        BizEquipmentInspectionTask equipmentEquipmentInspectionTask = this.getById(id);
        if(ObjectUtil.isEmpty(equipmentEquipmentInspectionTask)) {
            throw new CommonException("任务不存在，id值为：{}", id);
        }
        return equipmentEquipmentInspectionTask;
    }

    @Override
    public List<BizEquipmentInspectionTask> lastTask() {
        List<String> taskIds=this.baseMapper.lastTaskIds();
        QueryWrapper<BizEquipmentInspectionTask> equipmentEquipmentInspectionTaskQueryWrapper = new QueryWrapper<>();
        if (CollUtil.isNotEmpty(taskIds)){
            equipmentEquipmentInspectionTaskQueryWrapper.lambda().in(BizEquipmentInspectionTask::getId, taskIds);
        }
        return this.list(equipmentEquipmentInspectionTaskQueryWrapper);
    }

    @Override
    public void updateStatus(BizEquipmentInspectionTaskUpdateStatusParam bizEquipmentInspectionTaskUpdateStatusParam) {
        QueryWrapper<BizEquipmentInspectionTask> bizEquipmentInspectionTaskQueryWrapper = new QueryWrapper<>();
        bizEquipmentInspectionTaskQueryWrapper.lambda().in(BizEquipmentInspectionTask::getId, bizEquipmentInspectionTaskUpdateStatusParam.getIds());
        List<BizEquipmentInspectionTask> bizEquipmentInspectionTaskList = this.list(bizEquipmentInspectionTaskQueryWrapper);
        List<Integer> taskStatusList = bizEquipmentInspectionTaskList.stream()
                .map(BizEquipmentInspectionTask::getTaskStatus)
                .distinct().toList();
        if (taskStatusList.size()>1) {
            throw new CommonException("任务状态不一致，请重新选择");
        }
        Integer currentTaskStatus = taskStatusList.get(0);
        Integer taskStatus = bizEquipmentInspectionTaskUpdateStatusParam.getTaskStatus();
        if (ObjectUtil.equal(taskStatus,currentTaskStatus)){
            throw new CommonException("已处于当前状态");
        }
        UpdateWrapper<BizEquipmentInspectionTask> bizEquipmentInspectionTaskUpdateWrapper = new UpdateWrapper<>();
        switch (taskStatus) {
            case 0 -> throw new CommonException("任务状态不能为待开始");
            case 1 -> {
                if (ObjectUtil.equal(currentTaskStatus, 0) || ObjectUtil.equal(currentTaskStatus, 4) ) {
                    bizEquipmentInspectionTaskUpdateWrapper.lambda().in(BizEquipmentInspectionTask::getId, bizEquipmentInspectionTaskUpdateStatusParam.getIds());
                    bizEquipmentInspectionTaskUpdateWrapper.lambda().set(BizEquipmentInspectionTask::getTaskStatus, taskStatus);
                }else {
                    throw new CommonException("当前任务状态不为待开始,不能开始");
                }
            }
            case 2 -> {
                if (ObjectUtil.equal(currentTaskStatus, 3)) {
                    throw new CommonException("当前任务状态已经作废,不能完成");
                }
                bizEquipmentInspectionTaskUpdateWrapper.lambda().in(BizEquipmentInspectionTask::getId, bizEquipmentInspectionTaskUpdateStatusParam.getIds());
                bizEquipmentInspectionTaskUpdateWrapper.lambda().set(BizEquipmentInspectionTask::getTaskStatus, taskStatus);
                bizEquipmentInspectionTaskUpdateWrapper.lambda().set(BizEquipmentInspectionTask::getEndTime, DateUtil.date());
            }
            case 3 -> {
                if (!ObjectUtil.equal(currentTaskStatus, 2)) {
                    throw new CommonException("当前任务已经完成,不允许作废");
                }
                bizEquipmentInspectionTaskUpdateWrapper.lambda().in(BizEquipmentInspectionTask::getId, bizEquipmentInspectionTaskUpdateStatusParam.getIds());
                bizEquipmentInspectionTaskUpdateWrapper.lambda().set(BizEquipmentInspectionTask::getTaskStatus, taskStatus);
                bizEquipmentInspectionTaskUpdateWrapper.lambda().set(BizEquipmentInspectionTask::getEndTime, DateUtil.date());
            }
            default -> throw new CommonException("任务状态错误");
        }
        this.update(bizEquipmentInspectionTaskUpdateWrapper);

        if (bizEquipmentInspectionTaskUpdateStatusParam.getTaskStatus() == 2){
            for (BizEquipmentInspectionTask bizEquipmentInspectionTask : bizEquipmentInspectionTaskList) {
                UpdateWrapper<BizEquipmentResult> bizEquipmentResultQueryWrapper = new UpdateWrapper<>();
                bizEquipmentResultQueryWrapper.lambda().eq(BizEquipmentResult::getTaskId, bizEquipmentInspectionTask.getId());
                bizEquipmentResultQueryWrapper.lambda().isNull(BizEquipmentResult::getInspectionTime);
                bizEquipmentResultQueryWrapper.lambda().set(BizEquipmentResult::getInspectionTime, DateUtil.date());
                bizEquipmentResultService.update(bizEquipmentResultQueryWrapper);
            }
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void createResultList(List<BizEquipmentInspectionTask> bizEquipmentInspectionTasks) {
        List<String> scheduleIds = bizEquipmentInspectionTasks.stream().map(BizEquipmentInspectionTask::getScheduleId).toList();
        Map<String, List<BizEquipmentRelation>> schedulePoint = equipmentEquipmentRelationService.getRelationListByObjectIdListAndCategory(scheduleIds, BizEquipmentRelationCategoryEnum.SCHEDULE_TO_POINT.getValue()).stream().collect(Collectors.groupingBy(BizEquipmentRelation::getObjectId));

        HashMap<String, List<String>> schedulePointHashMap = new HashMap<>();
        ArrayList<String> allPointIds = new ArrayList<>();
        for (String scheduleId : schedulePoint.keySet()) {
            List<BizEquipmentRelation> bizEquipmentRelations = schedulePoint.get(scheduleId);
            List<String> pointIds = bizEquipmentRelations.stream().map(BizEquipmentRelation::getTargetId).toList();
            schedulePointHashMap.put(scheduleId, pointIds);
            allPointIds.addAll(pointIds);
        }

        Map<String, List<BizEquipmentPatrolInspectionPointDetail>> pointMap = new HashMap<>();
        List<BizEquipmentPatrolInspectionPointDetail> pointDetailList = null;
        if (CollUtil.isNotEmpty(allPointIds)){
            pointDetailList = bizEquipmentPatrolInspectionPointDetailService.list(new QueryWrapper<BizEquipmentPatrolInspectionPointDetail>().lambda().in(BizEquipmentPatrolInspectionPointDetail::getPointId, allPointIds));
            pointMap = pointDetailList.stream().collect(Collectors.groupingBy(BizEquipmentPatrolInspectionPointDetail::getPointId));
        }

        //查询设备
        Map<String, List<BizEquipmentMaintenanceContents>> maintenanceContentsMap = bizEquipmentMaintenanceContentsService.list().stream().collect(Collectors.groupingBy(BizEquipmentMaintenanceContents::getEquipmentId));
        ArrayList<BizEquipmentResult> bizEquipmentResults = new ArrayList<>();
        ArrayList<BizEquipmentResultDetail> bizEquipmentResultDetails = new ArrayList<>();
        for (BizEquipmentInspectionTask bizEquipmentInspectionTask : bizEquipmentInspectionTasks) {
            String taskId = IdUtil.getSnowflakeNextIdStr();
            //生成点检巡检任务
            if (bizEquipmentInspectionTask.getTaskType()<2){
                List<String> pointIds = schedulePointHashMap.get(bizEquipmentInspectionTask.getScheduleId());
                if (CollUtil.isEmpty(pointIds)){
                    continue;
                }
                for (String pointId : pointIds) {
                    bizEquipmentInspectionTask.setId(taskId);
                    String equipmentResultId = IdUtil.getSnowflakeNextIdStr();
                    BizEquipmentResult bizEquipmentResult = new BizEquipmentResult();
                    bizEquipmentResult.setId(equipmentResultId);
                    bizEquipmentResult.setPointId(pointId);
                    bizEquipmentResult.setTaskId(taskId);
                    bizEquipmentResult.setPointResult(0);
                    bizEquipmentResults.add(bizEquipmentResult);
                    List<BizEquipmentPatrolInspectionPointDetail> bizEquipmentPatrolInspectionPointDetails = pointMap.get(pointId);
                    if (CollUtil.isNotEmpty(bizEquipmentPatrolInspectionPointDetails)){
                        for (BizEquipmentPatrolInspectionPointDetail bizEquipmentPatrolInspectionPointDetail : bizEquipmentPatrolInspectionPointDetails) {
                            BizEquipmentResultDetail bizEquipmentResultDetail = new BizEquipmentResultDetail();
                            bizEquipmentResultDetail.setResultId(bizEquipmentResult.getId());
                            bizEquipmentResultDetail.setPointId(bizEquipmentPatrolInspectionPointDetail.getPointId());
                            bizEquipmentResultDetail.setPointDetailId(bizEquipmentPatrolInspectionPointDetail.getId());
                            bizEquipmentResultDetail.setPointDetailName(bizEquipmentPatrolInspectionPointDetail.getItemName());
                            bizEquipmentResultDetail.setPointDetailResult(1);
                            bizEquipmentResultDetails.add(bizEquipmentResultDetail);
                        }
                    }
                }
            }//生成保养任务
            else {
                List<String>  equipmentIds = equipmentEquipmentRelationService.getRelationTargetIdListByObjectId(bizEquipmentInspectionTask.getScheduleId());
                bizEquipmentInspectionTask.setId(IdUtil.getSnowflakeNextIdStr());
                for (String equipmentId : equipmentIds) {
//                    bizEquipmentInspectionTask.setId(IdUtil.getSnowflakeNextIdStr());
                    String equipmentResultId = IdUtil.getSnowflakeNextIdStr();
                    BizEquipmentResult bizEquipmentResult = new BizEquipmentResult();
                    bizEquipmentResult.setId(equipmentResultId);
                    bizEquipmentResult.setEquipmentId(equipmentId);
                    bizEquipmentResult.setPointResult(0);
                    bizEquipmentResult.setTaskId(bizEquipmentInspectionTask.getId());
                    bizEquipmentResults.add(bizEquipmentResult);
                    if (maintenanceContentsMap.containsKey(equipmentId)) {
                        List<BizEquipmentMaintenanceContents> bizEquipmentMaintenanceContents = maintenanceContentsMap.get(equipmentId);
                        for (BizEquipmentMaintenanceContents bizEquipmentMaintenanceContent : bizEquipmentMaintenanceContents) {
                            BizEquipmentResultDetail bizEquipmentResultDetail = new BizEquipmentResultDetail();
                            bizEquipmentResultDetail.setResultId(bizEquipmentResult.getId());
                            bizEquipmentResultDetail.setPointDetailName(bizEquipmentMaintenanceContent.getMaintenanceProject());
                            bizEquipmentResultDetail.setPointDetailResult(1);
                            bizEquipmentResultDetails.add(bizEquipmentResultDetail);
                        }
                    }
                }
            }
        }
        this.saveOrUpdateBatch(bizEquipmentInspectionTasks);
        bizEquipmentResultService.saveBatch(bizEquipmentResults);
        bizEquipmentResultDetailService.saveBatch(bizEquipmentResultDetails);
    }
}
