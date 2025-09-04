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
package vip.xiaonuo.equipment.modular.equipmentspotinspectiontask.service.impl;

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
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.entity.BizEquipmentInspectionTask;
import vip.xiaonuo.equipment.modular.equipmentmaintenance.entity.BizEquipmentMaintenanceContents;
import vip.xiaonuo.equipment.modular.equipmentmaintenance.service.BizEquipmentMaintenanceContentsService;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.entity.BizEquipmentPatrolInspectionPoint;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.service.BizEquipmentPatrolInspectionPointService;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpointdetail.entity.BizEquipmentPatrolInspectionPointDetail;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpointdetail.service.BizEquipmentPatrolInspectionPointDetailService;
import vip.xiaonuo.equipment.modular.equipmentrelation.entity.BizEquipmentRelation;
import vip.xiaonuo.equipment.modular.equipmentrelation.enums.BizEquipmentRelationCategoryEnum;
import vip.xiaonuo.equipment.modular.equipmentrelation.service.BizEquipmentRelationService;
import vip.xiaonuo.equipment.modular.equipmentresult.entity.BizEquipmentResult;
import vip.xiaonuo.equipment.modular.equipmentresult.service.BizEquipmentResultService;
import vip.xiaonuo.equipment.modular.equipmentresultdetail.entity.BizEquipmentResultDetail;
import vip.xiaonuo.equipment.modular.equipmentresultdetail.service.BizEquipmentResultDetailService;
import vip.xiaonuo.equipment.modular.equipmentspotinspectionschedule.entity.EquipmentSpotInspectionSchedule;
import vip.xiaonuo.equipment.modular.equipmentspotinspectiontask.entity.EquipmentSpotInspectionTask;
import vip.xiaonuo.equipment.modular.equipmentspotinspectiontask.mapper.EquipmentSpotInspectionTaskMapper;
import vip.xiaonuo.equipment.modular.equipmentspotinspectiontask.param.*;
import vip.xiaonuo.equipment.modular.equipmentspotinspectiontask.service.EquipmentSpotInspectionTaskService;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 点检任务Service接口实现类
 *
 * @author anran
 * @date  2025/08/30 15:02
 **/
@Service
public class EquipmentSpotInspectionTaskServiceImpl extends ServiceImpl<EquipmentSpotInspectionTaskMapper, EquipmentSpotInspectionTask> implements EquipmentSpotInspectionTaskService {



    @Resource
    private BizEquipmentResultService bizEquipmentResultService;

    @Resource
    private BizEquipmentRelationService equipmentEquipmentRelationService;

    @Resource
    private BizEquipmentPatrolInspectionPointDetailService bizEquipmentPatrolInspectionPointDetailService;

    @Resource
    private BizEquipmentMaintenanceContentsService bizEquipmentMaintenanceContentsService;

    @Resource
    private BizEquipmentResultDetailService bizEquipmentResultDetailService;
    @Resource
    private BizEquipmentPatrolInspectionPointService bizEquipmentPatrolInspectionPointService;

    @Override
    public Page<EquipmentSpotInspectionTask> page(EquipmentSpotInspectionTaskPageParam equipmentSpotInspectionTaskPageParam) {
        QueryWrapper<EquipmentSpotInspectionTask> queryWrapper = new QueryWrapper<EquipmentSpotInspectionTask>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(equipmentSpotInspectionTaskPageParam.getScheduleName())){
            queryWrapper.lambda().like(EquipmentSpotInspectionTask::getScheduleName, equipmentSpotInspectionTaskPageParam.getScheduleName());
        }
        if(ObjectUtil.isAllNotEmpty(equipmentSpotInspectionTaskPageParam.getSortField(), equipmentSpotInspectionTaskPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(equipmentSpotInspectionTaskPageParam.getSortOrder());
            queryWrapper.orderBy(true, equipmentSpotInspectionTaskPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(equipmentSpotInspectionTaskPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(EquipmentSpotInspectionTask::getId);
        }
        Page<EquipmentSpotInspectionTask> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);
        page.getRecords().forEach(equipmentSpotInspectionTask -> {
            List<String> pointIds = equipmentEquipmentRelationService.getRelationTargetIdListByObjectIdAndCategory(equipmentSpotInspectionTask.getId(), BizEquipmentRelationCategoryEnum.SCHEDULE_TO_POINT.getValue());
            if (CollUtil.isNotEmpty(pointIds)){
                List<BizEquipmentPatrolInspectionPoint> bizEquipmentPatrolInspectionPoints = bizEquipmentPatrolInspectionPointService.listByIds(pointIds);
                if (CollUtil.isNotEmpty(bizEquipmentPatrolInspectionPoints)){
                    equipmentSpotInspectionTask.setPointList(bizEquipmentPatrolInspectionPoints);
                }
            }
        });
        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(EquipmentSpotInspectionTaskAddParam equipmentSpotInspectionTaskAddParam) {
        EquipmentSpotInspectionTask equipmentSpotInspectionTask = BeanUtil.toBean(equipmentSpotInspectionTaskAddParam, EquipmentSpotInspectionTask.class);

        this.save(equipmentSpotInspectionTask);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(EquipmentSpotInspectionTaskEditParam equipmentSpotInspectionTaskEditParam) {
        EquipmentSpotInspectionTask equipmentSpotInspectionTask = this.queryEntity(equipmentSpotInspectionTaskEditParam.getId());
        BeanUtil.copyProperties(equipmentSpotInspectionTaskEditParam, equipmentSpotInspectionTask);
        this.updateById(equipmentSpotInspectionTask);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<EquipmentSpotInspectionTaskIdParam> equipmentSpotInspectionTaskIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(equipmentSpotInspectionTaskIdParamList, EquipmentSpotInspectionTaskIdParam::getId));
    }

    @Override
    public EquipmentSpotInspectionTask detail(EquipmentSpotInspectionTaskIdParam equipmentSpotInspectionTaskIdParam) {
        return this.queryEntity(equipmentSpotInspectionTaskIdParam.getId());
    }

    @Override
    public EquipmentSpotInspectionTask queryEntity(String id) {
        EquipmentSpotInspectionTask equipmentSpotInspectionTask = this.getById(id);
        if(ObjectUtil.isEmpty(equipmentSpotInspectionTask)) {
            throw new CommonException("点检任务不存在，id值为：{}", id);
        }
        return equipmentSpotInspectionTask;
    }

    @Override
    public void updateStatus(EquipmentSpotInspectionTaskUpdateParam equipmentSpotInspectionTaskUpdateParam) {
        QueryWrapper<EquipmentSpotInspectionTask> equipmentSpotInspectionTaskQueryWrapper = new QueryWrapper<>();
        equipmentSpotInspectionTaskQueryWrapper.lambda().in(EquipmentSpotInspectionTask::getId, equipmentSpotInspectionTaskUpdateParam.getIds());
        List<EquipmentSpotInspectionTask> equipmentSpotInspectionTaskList = this.list(equipmentSpotInspectionTaskQueryWrapper);
        List<Integer> taskStatusList = equipmentSpotInspectionTaskList.stream()
                .map(EquipmentSpotInspectionTask::getTaskStatus)
                .distinct().toList();
        if (taskStatusList.size()>1) {
            throw new CommonException("任务状态不一致，请重新选择");
        }
        Integer currentTaskStatus = taskStatusList.get(0);
        Integer taskStatus = equipmentSpotInspectionTaskUpdateParam.getTaskStatus();
        if (ObjectUtil.equal(taskStatus,currentTaskStatus)){
            throw new CommonException("已处于当前状态");
        }
        UpdateWrapper<EquipmentSpotInspectionTask> EquipmentSpotInspectionTaskUpdateWrapper = new UpdateWrapper<>();
        switch (taskStatus) {
            case 0 -> throw new CommonException("任务状态不能为待开始");
            case 1 -> {
                if (ObjectUtil.equal(currentTaskStatus, 0) || ObjectUtil.equal(currentTaskStatus, 4) ) {
                    EquipmentSpotInspectionTaskUpdateWrapper.lambda().in(EquipmentSpotInspectionTask::getId, equipmentSpotInspectionTaskUpdateParam.getIds());
                    EquipmentSpotInspectionTaskUpdateWrapper.lambda().set(EquipmentSpotInspectionTask::getTaskStatus, taskStatus);
                }else {
                    throw new CommonException("当前任务状态不为待开始,不能开始");
                }
            }
            case 2 -> {
                if (ObjectUtil.equal(currentTaskStatus, 3)) {
                    throw new CommonException("当前任务状态已经作废,不能完成");
                }
                EquipmentSpotInspectionTaskUpdateWrapper.lambda().in(EquipmentSpotInspectionTask::getId, equipmentSpotInspectionTaskUpdateParam.getIds());
                EquipmentSpotInspectionTaskUpdateWrapper.lambda().set(EquipmentSpotInspectionTask::getTaskStatus, taskStatus);
                EquipmentSpotInspectionTaskUpdateWrapper.lambda().set(EquipmentSpotInspectionTask::getEndTime, DateUtil.date());
            }
            case 3 -> {
                if (!ObjectUtil.equal(currentTaskStatus, 2)) {
                    throw new CommonException("当前任务已经完成,不允许作废");
                }
                EquipmentSpotInspectionTaskUpdateWrapper.lambda().in(EquipmentSpotInspectionTask::getId, equipmentSpotInspectionTaskUpdateParam.getIds());
                EquipmentSpotInspectionTaskUpdateWrapper.lambda().set(EquipmentSpotInspectionTask::getTaskStatus, taskStatus);
                EquipmentSpotInspectionTaskUpdateWrapper.lambda().set(EquipmentSpotInspectionTask::getEndTime, DateUtil.date());
            }
            default -> throw new CommonException("任务状态错误");
        }
        this.update(EquipmentSpotInspectionTaskUpdateWrapper);

        if (equipmentSpotInspectionTaskUpdateParam.getTaskStatus() == 2){
            for (EquipmentSpotInspectionTask equipmentSpotInspectionTask : equipmentSpotInspectionTaskList) {
                UpdateWrapper<BizEquipmentResult> bizEquipmentResultQueryWrapper = new UpdateWrapper<>();
                bizEquipmentResultQueryWrapper.lambda().eq(BizEquipmentResult::getTaskId, equipmentSpotInspectionTask.getId());
                bizEquipmentResultQueryWrapper.lambda().isNull(BizEquipmentResult::getInspectionTime);
                bizEquipmentResultQueryWrapper.lambda().set(BizEquipmentResult::getInspectionTime, DateUtil.date());
                bizEquipmentResultService.update(bizEquipmentResultQueryWrapper);
            }
        }
    }

    @Override
    public List<EquipmentSpotInspectionTask> lastTask() {
        List<String> taskIds=this.baseMapper.lastTaskIds();
        QueryWrapper<EquipmentSpotInspectionTask> equipmentSpotInspectionTaskQueryWrapper = new QueryWrapper<>();
        if (CollUtil.isNotEmpty(taskIds)){
            equipmentSpotInspectionTaskQueryWrapper.lambda().in(EquipmentSpotInspectionTask::getId, taskIds);
        }
        return this.list(equipmentSpotInspectionTaskQueryWrapper);
    }

    @Override
    public void createResultList(List<EquipmentSpotInspectionTask> equipmentSpotInspectionTasks) {
        List<String> scheduleIds = equipmentSpotInspectionTasks.stream().map(EquipmentSpotInspectionTask::getScheduleId).toList();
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
        for (EquipmentSpotInspectionTask equipmentSpotInspectionTask : equipmentSpotInspectionTasks) {
            String taskId = IdUtil.getSnowflakeNextIdStr();
            //生成点检任务
                List<String> pointIds = schedulePointHashMap.get(equipmentSpotInspectionTask.getScheduleId());
                if (CollUtil.isEmpty(pointIds)){
                    continue;
                }
                for (String pointId : pointIds) {
                    equipmentSpotInspectionTask.setId(taskId);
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
        }
        this.saveOrUpdateBatch(equipmentSpotInspectionTasks);
        bizEquipmentResultService.saveBatch(bizEquipmentResults);
        bizEquipmentResultDetailService.saveBatch(bizEquipmentResultDetails);
    }

}
