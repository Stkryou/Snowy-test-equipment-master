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
package vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.entity.BizEquipmentBasicInfo;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.service.BizEquipmentBasicInfoService;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.vo.EquipmentBasicInfoVO;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.vo.EquipmentStatusInfoVO;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpointdetail.entity.BizEquipmentPatrolInspectionPointDetail;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpointdetail.service.BizEquipmentPatrolInspectionPointDetailService;
import vip.xiaonuo.equipment.modular.equipmentrelation.entity.BizEquipmentRelation;
import vip.xiaonuo.equipment.modular.equipmentrelation.enums.BizEquipmentRelationCategoryEnum;
import vip.xiaonuo.equipment.modular.equipmentrelation.service.BizEquipmentRelationService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.entity.BizEquipmentPatrolInspectionPoint;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.mapper.BizEquipmentPatrolInspectionPointMapper;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.param.BizEquipmentPatrolInspectionPointAddParam;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.param.BizEquipmentPatrolInspectionPointEditParam;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.param.BizEquipmentPatrolInspectionPointIdParam;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.param.BizEquipmentPatrolInspectionPointPageParam;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.service.BizEquipmentPatrolInspectionPointService;
import vip.xiaonuo.equipment.modular.equipmentresult.entity.BizEquipmentResult;
import vip.xiaonuo.equipment.modular.equipmentresult.service.BizEquipmentResultService;
import vip.xiaonuo.equipment.modular.equipmentresult.vo.BizEquipmentResultVO;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 设备巡检点Service接口实现类
 *
 * @author wsx
 * @date  2024/12/28 13:51
 **/
@Service
public class BizEquipmentPatrolInspectionPointServiceImpl extends ServiceImpl<BizEquipmentPatrolInspectionPointMapper, BizEquipmentPatrolInspectionPoint> implements BizEquipmentPatrolInspectionPointService {


    @Resource
    private BizEquipmentRelationService equipmentEquipmentRelationService;
    @Resource
    private BizEquipmentPatrolInspectionPointDetailService equipmentEquipmentPatrolInspectionPointDetailService;

    @Resource
    private BizEquipmentBasicInfoService equipmentEquipmentBasicInfoService;

    @Resource
    private BizEquipmentResultService equipmentEquipmentResultService;
    @Override
    public Page<BizEquipmentPatrolInspectionPoint> page(BizEquipmentPatrolInspectionPointPageParam equipmentEquipmentPatrolInspectionPointPageParam) {
        QueryWrapper<BizEquipmentPatrolInspectionPoint> queryWrapper = new QueryWrapper<BizEquipmentPatrolInspectionPoint>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(equipmentEquipmentPatrolInspectionPointPageParam.getSortField(), equipmentEquipmentPatrolInspectionPointPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(equipmentEquipmentPatrolInspectionPointPageParam.getSortOrder());
            queryWrapper.orderBy(true, equipmentEquipmentPatrolInspectionPointPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(equipmentEquipmentPatrolInspectionPointPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizEquipmentPatrolInspectionPoint::getId);
        }
        if (ObjectUtil.isNotEmpty(equipmentEquipmentPatrolInspectionPointPageParam.getScheduleId())){
            List<String> pointIds = equipmentEquipmentRelationService.getRelationTargetIdListByObjectIdAndCategory(equipmentEquipmentPatrolInspectionPointPageParam.getScheduleId(), BizEquipmentRelationCategoryEnum.SCHEDULE_TO_POINT.getValue());
            if (CollUtil.isNotEmpty(pointIds)){
                 if (ObjectUtil.isNotEmpty(equipmentEquipmentPatrolInspectionPointPageParam.getEquipmentId())){
                    List<BizEquipmentRelation> bizEquipmentRelations = equipmentEquipmentRelationService.getRelationListByObjectIdListAndCategory(pointIds, BizEquipmentRelationCategoryEnum.POINT_TO_EQUIPMENT.getValue());
                    if (CollUtil.isEmpty(bizEquipmentRelations)){
                        throw new CommonException("点位未关联设备，请先关联设备");
                    }
                    List<BizEquipmentRelation> collect = bizEquipmentRelations.stream().filter(bizEquipmentRelation -> bizEquipmentRelation.getTargetId().equals(equipmentEquipmentPatrolInspectionPointPageParam.getEquipmentId())).toList();
                    if (CollUtil.isEmpty(collect)){
                        throw new CommonException("点位未关联此设备");
                    }
                    queryWrapper.lambda().in(BizEquipmentPatrolInspectionPoint::getId, CollStreamUtil.toList(collect, BizEquipmentRelation::getObjectId));
                }else {
                    queryWrapper.lambda().in(BizEquipmentPatrolInspectionPoint::getId, pointIds);
                }
            }

        }
        if (ObjectUtil.isNotEmpty(equipmentEquipmentPatrolInspectionPointPageParam.getStatus())){
            queryWrapper.lambda().eq(BizEquipmentPatrolInspectionPoint::getPointStatus, equipmentEquipmentPatrolInspectionPointPageParam.getStatus());
        }
        Page<BizEquipmentPatrolInspectionPoint> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);
        Map<String, List<BizEquipmentPatrolInspectionPointDetail>> pointDetailMap = equipmentEquipmentPatrolInspectionPointDetailService.list().stream().collect(Collectors.groupingBy(BizEquipmentPatrolInspectionPointDetail::getPointId));
        page.getRecords().forEach(item->{
            if (pointDetailMap.containsKey(item.getId())){
                item.setPointDetailAddParamList(pointDetailMap.get(item.getId()));
            }
            List<String> equipmentInfoIdList = equipmentEquipmentRelationService.getRelationTargetIdListByObjectIdAndCategory(item.getId(), BizEquipmentRelationCategoryEnum.POINT_TO_EQUIPMENT.getValue());
            if (CollUtil.isNotEmpty(equipmentInfoIdList)){
                item.setEquipmentList(equipmentEquipmentBasicInfoService.listByIds(equipmentInfoIdList));
            }
            QueryWrapper<BizEquipmentResult> bizEquipmentResultQueryWrapper = new QueryWrapper<>();
            bizEquipmentResultQueryWrapper.lambda().eq(BizEquipmentResult::getPointId, item.getId());
            bizEquipmentResultQueryWrapper.lambda().eq(BizEquipmentResult::getTaskId, equipmentEquipmentPatrolInspectionPointPageParam.getTaskId());
            bizEquipmentResultQueryWrapper.lambda().last("limit 1");
            BizEquipmentResult one = equipmentEquipmentResultService.getOne(bizEquipmentResultQueryWrapper);
            if (ObjectUtil.isNotEmpty( one)) {
                item.setResultId(one.getId());
            }
        });
        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizEquipmentPatrolInspectionPointAddParam equipmentEquipmentPatrolInspectionPointAddParam) {
        BizEquipmentPatrolInspectionPoint equipmentEquipmentPatrolInspectionPoint = BeanUtil.toBean(equipmentEquipmentPatrolInspectionPointAddParam, BizEquipmentPatrolInspectionPoint.class);
        this.save(equipmentEquipmentPatrolInspectionPoint);
        if (CollUtil.isNotEmpty(equipmentEquipmentPatrolInspectionPointAddParam.getEquipmentIdList())){
            equipmentEquipmentRelationService.saveRelationBatchWithClear(equipmentEquipmentPatrolInspectionPoint.getId(),equipmentEquipmentPatrolInspectionPointAddParam.getEquipmentIdList(),BizEquipmentRelationCategoryEnum.POINT_TO_EQUIPMENT.getValue());
        }else {
            throw new CommonException("设备不能为空");
        }
        if (CollUtil.isNotEmpty(equipmentEquipmentPatrolInspectionPointAddParam.getPointDetailAddParamList())){
            List<BizEquipmentPatrolInspectionPointDetail> equipmentEquipmentPatrolInspectionPointDetailList = equipmentEquipmentPatrolInspectionPointAddParam.getPointDetailAddParamList().stream().map(pointDetailAddParam -> {
                BizEquipmentPatrolInspectionPointDetail equipmentEquipmentPatrolInspectionPointDetail = BeanUtil.toBean(pointDetailAddParam, BizEquipmentPatrolInspectionPointDetail.class);
                equipmentEquipmentPatrolInspectionPointDetail.setPointId(equipmentEquipmentPatrolInspectionPoint.getId());
                return equipmentEquipmentPatrolInspectionPointDetail;
            }).toList();
            equipmentEquipmentPatrolInspectionPointDetailService.saveBatch(equipmentEquipmentPatrolInspectionPointDetailList);
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizEquipmentPatrolInspectionPointEditParam equipmentEquipmentPatrolInspectionPointEditParam) {
        BizEquipmentPatrolInspectionPoint equipmentEquipmentPatrolInspectionPoint = this.queryEntity(equipmentEquipmentPatrolInspectionPointEditParam.getId());
        BeanUtil.copyProperties(equipmentEquipmentPatrolInspectionPointEditParam, equipmentEquipmentPatrolInspectionPoint);
        this.updateById(equipmentEquipmentPatrolInspectionPoint);
        if (CollUtil.isNotEmpty(equipmentEquipmentPatrolInspectionPointEditParam.getEquipmentIdList())){
            equipmentEquipmentRelationService.saveRelationBatchWithClear(equipmentEquipmentPatrolInspectionPoint.getId(),equipmentEquipmentPatrolInspectionPointEditParam.getEquipmentIdList(),BizEquipmentRelationCategoryEnum.POINT_TO_EQUIPMENT.getValue());
        }
        if (CollUtil.isNotEmpty(equipmentEquipmentPatrolInspectionPointEditParam.getPointDetailAddParamList())){
            equipmentEquipmentPatrolInspectionPointDetailService.remove(new QueryWrapper<BizEquipmentPatrolInspectionPointDetail>().lambda().eq(BizEquipmentPatrolInspectionPointDetail::getPointId,equipmentEquipmentPatrolInspectionPoint.getId()));
            List<BizEquipmentPatrolInspectionPointDetail> equipmentEquipmentPatrolInspectionPointDetailList = equipmentEquipmentPatrolInspectionPointEditParam.getPointDetailAddParamList().stream().map(pointDetailEditParam -> {
                BizEquipmentPatrolInspectionPointDetail equipmentEquipmentPatrolInspectionPointDetail = BeanUtil.toBean(pointDetailEditParam, BizEquipmentPatrolInspectionPointDetail.class);
                equipmentEquipmentPatrolInspectionPointDetail.setId(IdUtil.getSnowflake().nextIdStr());
                equipmentEquipmentPatrolInspectionPointDetail.setPointId(equipmentEquipmentPatrolInspectionPoint.getId());
                return equipmentEquipmentPatrolInspectionPointDetail;
            }).toList();
            equipmentEquipmentPatrolInspectionPointDetailService.saveBatch(equipmentEquipmentPatrolInspectionPointDetailList);
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizEquipmentPatrolInspectionPointIdParam> equipmentEquipmentPatrolInspectionPointIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(equipmentEquipmentPatrolInspectionPointIdParamList, BizEquipmentPatrolInspectionPointIdParam::getId));
    }

    @Override
    public BizEquipmentPatrolInspectionPoint detail(BizEquipmentPatrolInspectionPointIdParam equipmentEquipmentPatrolInspectionPointIdParam) {
        BizEquipmentPatrolInspectionPoint equipmentEquipmentPatrolInspectionPoint = this.queryEntity(equipmentEquipmentPatrolInspectionPointIdParam.getId());
        List<BizEquipmentPatrolInspectionPointDetail> equipmentEquipmentPatrolInspectionPointDetailList = equipmentEquipmentPatrolInspectionPointDetailService.list(new QueryWrapper<BizEquipmentPatrolInspectionPointDetail>().lambda().eq(BizEquipmentPatrolInspectionPointDetail::getPointId, equipmentEquipmentPatrolInspectionPoint.getId()));
        equipmentEquipmentPatrolInspectionPoint.setPointDetailAddParamList(equipmentEquipmentPatrolInspectionPointDetailList);
        List<String> equipmentIds = equipmentEquipmentRelationService.getRelationTargetIdListByObjectId(equipmentEquipmentPatrolInspectionPoint.getId());
        if (CollUtil.isNotEmpty(equipmentIds)){
            equipmentEquipmentPatrolInspectionPoint.setEquipmentList(equipmentEquipmentBasicInfoService.listByIds(equipmentIds));
        }
        return equipmentEquipmentPatrolInspectionPoint;
    }

    @Override
    public BizEquipmentPatrolInspectionPoint queryEntity(String id) {
        BizEquipmentPatrolInspectionPoint equipmentEquipmentPatrolInspectionPoint = this.getById(id);
        if(ObjectUtil.isEmpty(equipmentEquipmentPatrolInspectionPoint)) {
            throw new CommonException("设备巡检点不存在，id值为：{}", id);
        }
        return equipmentEquipmentPatrolInspectionPoint;
    }

    @Override
    public Map<String, String> getPointIdNameMap() {
        List<BizEquipmentPatrolInspectionPoint> bizEquipmentPatrolInspectionPointList = this.list();
        HashMap<String, String> pointIdNameMap = new HashMap<>();
        for (BizEquipmentPatrolInspectionPoint bizEquipmentPatrolInspectionPoint : bizEquipmentPatrolInspectionPointList) {
            pointIdNameMap.put(bizEquipmentPatrolInspectionPoint.getId(),bizEquipmentPatrolInspectionPoint.getPatrolInspectionPointName());
        }
        return pointIdNameMap;
    }

    @Override
    public List<EquipmentStatusInfoVO> equipmentPage(BizEquipmentPatrolInspectionPointPageParam equipmentEquipmentPatrolInspectionPointPageParam) {
        List<String> equipmentIds = equipmentEquipmentRelationService.getRelationTargetIdListByObjectIdAndCategory(equipmentEquipmentPatrolInspectionPointPageParam.getScheduleId(), BizEquipmentRelationCategoryEnum.SCHEDULE_TO_EQUIPMENT.getValue());
        ArrayList<EquipmentStatusInfoVO> equipmentStatusInfoVOS = new ArrayList<>();
        if (CollUtil.isNotEmpty(equipmentIds)){
            if (ObjectUtil.isNotEmpty(equipmentEquipmentPatrolInspectionPointPageParam.getEquipmentId())){
                equipmentIds = equipmentIds.stream().filter(equipmentId -> equipmentId.equals(equipmentEquipmentPatrolInspectionPointPageParam.getEquipmentId())).collect(Collectors.toList());
                if (CollUtil.isEmpty(equipmentIds)){
                    return new ArrayList<>();
                }
            }
            List<BizEquipmentBasicInfo> bizEquipmentBasicInfos = equipmentEquipmentBasicInfoService.listByIds(equipmentIds);
            QueryWrapper<BizEquipmentResult> bizEquipmentResultQueryWrapper = new QueryWrapper<>();
            bizEquipmentResultQueryWrapper.lambda().eq(BizEquipmentResult::getTaskId, equipmentEquipmentPatrolInspectionPointPageParam.getTaskId());
            List<BizEquipmentResult> bizEquipmentResultList = equipmentEquipmentResultService.list(bizEquipmentResultQueryWrapper);
            HashSet<String> result = new HashSet<>();
            if (ObjectUtil.isNotEmpty(bizEquipmentResultList)){
                result.addAll(bizEquipmentResultList.stream().map(BizEquipmentResult::getPointId).toList());
            }
            for (BizEquipmentBasicInfo bizEquipmentBasicInfo : bizEquipmentBasicInfos) {
                EquipmentStatusInfoVO equipmentStatusInfoVO = new EquipmentStatusInfoVO();
                BeanUtil.copyProperties(bizEquipmentBasicInfo, equipmentStatusInfoVO);

                if (result.contains(bizEquipmentBasicInfo.getId())){
                    equipmentStatusInfoVO.setInspectionStatus(1);
                }else {
                    equipmentStatusInfoVO.setInspectionStatus(0);
                }
                equipmentStatusInfoVOS.add(equipmentStatusInfoVO);
            }

        }
        return equipmentStatusInfoVOS;
    }
}
