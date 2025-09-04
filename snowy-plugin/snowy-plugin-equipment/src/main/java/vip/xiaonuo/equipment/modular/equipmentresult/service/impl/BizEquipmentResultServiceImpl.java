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
package vip.xiaonuo.equipment.modular.equipmentresult.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.bean.copier.CopyOptions;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.service.BizEquipmentBasicInfoService;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.entity.BizEquipmentInspectionTask;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.service.BizEquipmentInspectionTaskService;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.entity.BizEquipmentPatrolInspectionPoint;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.service.BizEquipmentPatrolInspectionPointService;
import vip.xiaonuo.equipment.modular.equipmentrelation.enums.BizEquipmentRelationCategoryEnum;
import vip.xiaonuo.equipment.modular.equipmentrelation.service.BizEquipmentRelationService;
import vip.xiaonuo.equipment.modular.equipmentresult.param.*;
import vip.xiaonuo.equipment.modular.equipmentresult.vo.BizEquipmentResultVO;
import vip.xiaonuo.equipment.modular.equipmentresultdetail.entity.BizEquipmentResultDetail;
import vip.xiaonuo.equipment.modular.equipmentresultdetail.service.BizEquipmentResultDetailService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.equipment.modular.equipmentresult.entity.BizEquipmentResult;
import vip.xiaonuo.equipment.modular.equipmentresult.mapper.BizEquipmentResultMapper;
import vip.xiaonuo.equipment.modular.equipmentresult.service.BizEquipmentResultService;
import vip.xiaonuo.equipment.modular.equipmentspotinspectiontask.entity.EquipmentSpotInspectionTask;
import vip.xiaonuo.equipment.modular.equipmentspotinspectiontask.service.EquipmentSpotInspectionTaskService;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 检查结果Service接口实现类
 *
 * @author wsx
 * @date  2024/12/28 13:53
 **/
@Service
public class BizEquipmentResultServiceImpl extends ServiceImpl<BizEquipmentResultMapper, BizEquipmentResult> implements BizEquipmentResultService {

    @Resource
    private BizEquipmentResultDetailService equipmentEquipmentResultDetailService;

    @Resource
    private BizEquipmentInspectionTaskService bizEquipmentInspectionTaskService;

    @Resource
    private BizEquipmentPatrolInspectionPointService bizEquipmentPatrolInspectionPointService;

    @Resource
    private BizEquipmentBasicInfoService bizEquipmentBasicInfoService;

    @Resource
    private BizEquipmentRelationService bizEquipmentRelationService;

    @Resource
    private EquipmentSpotInspectionTaskService equipmentSpotInspectionTaskService;

    @Override
    public Page<BizEquipmentResult> page(BizEquipmentResultPageParam equipmentEquipmentResultPageParam) {
        QueryWrapper<BizEquipmentResult> queryWrapper = new QueryWrapper<BizEquipmentResult>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(equipmentEquipmentResultPageParam.getSortField(), equipmentEquipmentResultPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(equipmentEquipmentResultPageParam.getSortOrder());
            queryWrapper.orderBy(true, equipmentEquipmentResultPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(equipmentEquipmentResultPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizEquipmentResult::getId);
        }
        if (ObjectUtil.isNotEmpty(equipmentEquipmentResultPageParam.getEquipmentId())){
            queryWrapper.lambda().eq(BizEquipmentResult::getEquipmentId, equipmentEquipmentResultPageParam.getEquipmentId());
        }
        if (ObjectUtil.isNotEmpty(equipmentEquipmentResultPageParam.getTaskId())){
            queryWrapper.lambda().eq(BizEquipmentResult::getTaskId, equipmentEquipmentResultPageParam.getTaskId());
        }
        Page<BizEquipmentResult> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);
        Map<String, String> pointIdNameMap = bizEquipmentPatrolInspectionPointService.getPointIdNameMap();
        HashMap<String, String> equipmentIdNameMap = bizEquipmentBasicInfoService.getEquipmentIdNameMap();
        for (BizEquipmentResult record : page.getRecords()) {
            if(ObjectUtil.isNotEmpty(record.getPointId())){
                if (pointIdNameMap.containsKey(record.getPointId())){
                    record.setPointName(pointIdNameMap.get(record.getPointId()));
                }
            }
            if(ObjectUtil.isNotEmpty(record.getEquipmentId())){
                if (equipmentIdNameMap.containsKey(record.getEquipmentId())){
                    record.setEquipmentName(equipmentIdNameMap.get(record.getEquipmentId()));
                }
            }
        }
        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizEquipmentResultAddParam equipmentEquipmentResultAddParam) {
        BizEquipmentResult equipmentEquipmentResult = BeanUtil.toBean(equipmentEquipmentResultAddParam, BizEquipmentResult.class);
        this.save(equipmentEquipmentResult);
        if (CollUtil.isNotEmpty(equipmentEquipmentResultAddParam.getBizEquipmentResultDetailList())){
            equipmentEquipmentResultAddParam.getBizEquipmentResultDetailList().forEach(equipmentEquipmentResultDetail -> {
                equipmentEquipmentResultDetail.setResultId(equipmentEquipmentResult.getId());
            });
            equipmentEquipmentResultDetailService.saveBatch(equipmentEquipmentResultAddParam.getBizEquipmentResultDetailList());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizEquipmentResultEditParam equipmentEquipmentResultEditParam) {
        BizEquipmentResult equipmentEquipmentResult = this.queryEntity(equipmentEquipmentResultEditParam.getId());
        //忽略 taskId字段
        BeanUtil.copyProperties(equipmentEquipmentResultEditParam, equipmentEquipmentResult, CopyOptions.create().ignoreNullValue().ignoreError().setIgnoreProperties("taskId"));
        this.updateById(equipmentEquipmentResult);
        QueryWrapper<BizEquipmentResult> bizEquipmentResultQueryWrapper = new QueryWrapper<>();
        bizEquipmentResultQueryWrapper.lambda().eq(BizEquipmentResult::getTaskId, equipmentEquipmentResult.getTaskId());
        List<BizEquipmentResult> bizEquipmentResultList = this.list(bizEquipmentResultQueryWrapper);
        //判断bizEquipmentResultList 中的BizEquipmentResult 的字段inspectionTime 是否都为null
        boolean b = bizEquipmentResultList.stream().allMatch(bizEquipmentResult -> ObjectUtil.isNotEmpty(bizEquipmentResult.getInspectionTime()));
        if (b){
            BizEquipmentInspectionTask bizEquipmentInspectionTask = bizEquipmentInspectionTaskService.queryEntity(equipmentEquipmentResult.getTaskId());
            bizEquipmentInspectionTask.setTaskStatus(2);
            bizEquipmentInspectionTaskService.updateById(bizEquipmentInspectionTask);
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizEquipmentResultIdParam> equipmentEquipmentResultIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(equipmentEquipmentResultIdParamList, BizEquipmentResultIdParam::getId));
    }

    @Override
    public BizEquipmentResult detail(BizEquipmentResultIdParam equipmentEquipmentResultIdParam) {
        BizEquipmentResult equipmentEquipmentResult = this.queryEntity(equipmentEquipmentResultIdParam.getId());
        List<BizEquipmentResultDetail> list = equipmentEquipmentResultDetailService.list(new QueryWrapper<BizEquipmentResultDetail>().lambda().eq(BizEquipmentResultDetail::getResultId, equipmentEquipmentResult.getId()));
        if (CollUtil.isNotEmpty(list)){
            equipmentEquipmentResult.setBizEquipmentResultDetailList(list);
        }
        return equipmentEquipmentResult;
    }

    @Override
    public BizEquipmentResult queryEntity(String id) {
        BizEquipmentResult equipmentEquipmentResult = this.getById(id);
        if(ObjectUtil.isEmpty(equipmentEquipmentResult)) {
            throw new CommonException("检查结果不存在，id值为：{}", id);
        }
        return equipmentEquipmentResult;
    }

    @Override
    public List<BizEquipmentResultVO> list(BizEquipmentResultListParam bizEquipmentResultListParam) {
        BizEquipmentInspectionTask bizEquipmentInspectionTask = bizEquipmentInspectionTaskService.queryEntity(bizEquipmentResultListParam.getTaskId());
        if (ObjectUtil.isNull(bizEquipmentInspectionTask)){
            throw new CommonException("任务不存在");
        }
        Map<String, String> pointIdNameMap = bizEquipmentPatrolInspectionPointService.getPointIdNameMap();
        HashMap<String, String> equipmentIdNameMap = bizEquipmentBasicInfoService.getEquipmentIdNameMap();
        QueryWrapper<BizEquipmentResult> bizEquipmentResultQueryWrapper = new QueryWrapper<>();
        bizEquipmentResultQueryWrapper.lambda().eq(BizEquipmentResult::getTaskId, bizEquipmentInspectionTask.getId());
        List<BizEquipmentResult> bizEquipmentResultList = this.list(bizEquipmentResultQueryWrapper);
        ArrayList<BizEquipmentResultVO> bizEquipmentResultVOS = new ArrayList<>();
        for (BizEquipmentResult bizEquipmentResult : bizEquipmentResultList) {
            BizEquipmentResultVO bizEquipmentResultVO = BeanUtil.toBean(bizEquipmentResult, BizEquipmentResultVO.class);
            if (ObjectUtil.isNotEmpty(bizEquipmentResult.getPointId())){
                if (pointIdNameMap.containsKey(bizEquipmentResult.getPointId())){
                    bizEquipmentResultVO.setPointName(pointIdNameMap.get(bizEquipmentResult.getPointId()));
                }
            }
            if (ObjectUtil.isNotEmpty(bizEquipmentResult.getEquipmentId())){
                if (equipmentIdNameMap.containsKey(bizEquipmentResult.getEquipmentId())){
                    bizEquipmentResultVO.setEquipmentIdName(equipmentIdNameMap.get(bizEquipmentResult.getEquipmentId()));
                }
            }
            List<BizEquipmentResultDetail> bizEquipmentResultDetailList = equipmentEquipmentResultDetailService.list(new QueryWrapper<BizEquipmentResultDetail>().lambda().eq(BizEquipmentResultDetail::getResultId, bizEquipmentResult.getId()));
            if (CollUtil.isNotEmpty(bizEquipmentResultDetailList)){
                bizEquipmentResultVO.setBizEquipmentResultDetailList(bizEquipmentResultDetailList);
            }
            bizEquipmentResultVOS.add(bizEquipmentResultVO);
        }
        return bizEquipmentResultVOS;
    }

    @Override
    public List<BizEquipmentResultVO> listSpot(BizEquipmentResultListParam bizEquipmentResultListParam) {
        EquipmentSpotInspectionTask equipmentSpotInspectionTask = equipmentSpotInspectionTaskService.queryEntity(bizEquipmentResultListParam.getTaskId());
        if (ObjectUtil.isNull(equipmentSpotInspectionTask)){
            throw new CommonException("任务不存在");
        }
        Map<String, String> pointIdNameMap = bizEquipmentPatrolInspectionPointService.getPointIdNameMap();
        HashMap<String, String> equipmentIdNameMap = bizEquipmentBasicInfoService.getEquipmentIdNameMap();
        QueryWrapper<BizEquipmentResult> bizEquipmentResultQueryWrapper = new QueryWrapper<>();
        bizEquipmentResultQueryWrapper.lambda().eq(BizEquipmentResult::getTaskId, equipmentSpotInspectionTask.getId());
        List<BizEquipmentResult> bizEquipmentResultList = this.list(bizEquipmentResultQueryWrapper);
        ArrayList<BizEquipmentResultVO> bizEquipmentResultVOS = new ArrayList<>();
        for (BizEquipmentResult bizEquipmentResult : bizEquipmentResultList) {
            BizEquipmentResultVO bizEquipmentResultVO = BeanUtil.toBean(bizEquipmentResult, BizEquipmentResultVO.class);
            if (ObjectUtil.isNotEmpty(bizEquipmentResult.getPointId())){
                if (pointIdNameMap.containsKey(bizEquipmentResult.getPointId())){
                    bizEquipmentResultVO.setPointName(pointIdNameMap.get(bizEquipmentResult.getPointId()));
                }
            }
            if (ObjectUtil.isNotEmpty(bizEquipmentResult.getEquipmentId())){
                if (equipmentIdNameMap.containsKey(bizEquipmentResult.getEquipmentId())){
                    bizEquipmentResultVO.setEquipmentIdName(equipmentIdNameMap.get(bizEquipmentResult.getEquipmentId()));
                }
            }
            List<BizEquipmentResultDetail> bizEquipmentResultDetailList = equipmentEquipmentResultDetailService.list(new QueryWrapper<BizEquipmentResultDetail>().lambda().eq(BizEquipmentResultDetail::getResultId, bizEquipmentResult.getId()));
            if (CollUtil.isNotEmpty(bizEquipmentResultDetailList)){
                bizEquipmentResultVO.setBizEquipmentResultDetailList(bizEquipmentResultDetailList);
            }
            bizEquipmentResultVOS.add(bizEquipmentResultVO);
        }
        return bizEquipmentResultVOS;
    }


}
