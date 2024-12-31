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
package vip.xiaonuo.biz.modular.equipmentpatrolinspectionpoint.service.impl;

import cn.hutool.core.bean.BeanUtil;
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
import vip.xiaonuo.biz.modular.equipmentbasicinfo.service.BizEquipmentBasicInfoService;
import vip.xiaonuo.biz.modular.equipmentpatrolinspectionpointdetail.entity.BizEquipmentPatrolInspectionPointDetail;
import vip.xiaonuo.biz.modular.equipmentpatrolinspectionpointdetail.service.BizEquipmentPatrolInspectionPointDetailService;
import vip.xiaonuo.biz.modular.equipmentrelation.enums.BizEquipmentRelationCategoryEnum;
import vip.xiaonuo.biz.modular.equipmentrelation.service.BizEquipmentRelationService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.equipmentpatrolinspectionpoint.entity.BizEquipmentPatrolInspectionPoint;
import vip.xiaonuo.biz.modular.equipmentpatrolinspectionpoint.mapper.BizEquipmentPatrolInspectionPointMapper;
import vip.xiaonuo.biz.modular.equipmentpatrolinspectionpoint.param.BizEquipmentPatrolInspectionPointAddParam;
import vip.xiaonuo.biz.modular.equipmentpatrolinspectionpoint.param.BizEquipmentPatrolInspectionPointEditParam;
import vip.xiaonuo.biz.modular.equipmentpatrolinspectionpoint.param.BizEquipmentPatrolInspectionPointIdParam;
import vip.xiaonuo.biz.modular.equipmentpatrolinspectionpoint.param.BizEquipmentPatrolInspectionPointPageParam;
import vip.xiaonuo.biz.modular.equipmentpatrolinspectionpoint.service.BizEquipmentPatrolInspectionPointService;

import java.util.List;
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
    private BizEquipmentRelationService bizEquipmentRelationService;
    @Resource
    private BizEquipmentPatrolInspectionPointDetailService bizEquipmentPatrolInspectionPointDetailService;

    @Resource
    private BizEquipmentBasicInfoService bizEquipmentBasicInfoService;
    @Override
    public Page<BizEquipmentPatrolInspectionPoint> page(BizEquipmentPatrolInspectionPointPageParam bizEquipmentPatrolInspectionPointPageParam) {
        QueryWrapper<BizEquipmentPatrolInspectionPoint> queryWrapper = new QueryWrapper<BizEquipmentPatrolInspectionPoint>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizEquipmentPatrolInspectionPointPageParam.getSortField(), bizEquipmentPatrolInspectionPointPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizEquipmentPatrolInspectionPointPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizEquipmentPatrolInspectionPointPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizEquipmentPatrolInspectionPointPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizEquipmentPatrolInspectionPoint::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizEquipmentPatrolInspectionPointAddParam bizEquipmentPatrolInspectionPointAddParam) {
        BizEquipmentPatrolInspectionPoint bizEquipmentPatrolInspectionPoint = BeanUtil.toBean(bizEquipmentPatrolInspectionPointAddParam, BizEquipmentPatrolInspectionPoint.class);
        this.save(bizEquipmentPatrolInspectionPoint);
        if (CollUtil.isNotEmpty(bizEquipmentPatrolInspectionPointAddParam.getEquipmentIdList())){
            bizEquipmentRelationService.saveRelationBatchWithAppend(bizEquipmentPatrolInspectionPoint.getId(),bizEquipmentPatrolInspectionPointAddParam.getEquipmentIdList(),BizEquipmentRelationCategoryEnum.POINT_TO_EQUIPMENT.getValue());
        }else {
            throw new CommonException("设备不能为空");
        }
        if (CollUtil.isNotEmpty(bizEquipmentPatrolInspectionPointAddParam.getPointDetailAddParamList())){
            List<BizEquipmentPatrolInspectionPointDetail> bizEquipmentPatrolInspectionPointDetailList = bizEquipmentPatrolInspectionPointAddParam.getPointDetailAddParamList().stream().map(pointDetailAddParam -> {
                BizEquipmentPatrolInspectionPointDetail bizEquipmentPatrolInspectionPointDetail = BeanUtil.toBean(pointDetailAddParam, BizEquipmentPatrolInspectionPointDetail.class);
                bizEquipmentPatrolInspectionPointDetail.setPointId(bizEquipmentPatrolInspectionPoint.getId());
                return bizEquipmentPatrolInspectionPointDetail;
            }).toList();
            bizEquipmentPatrolInspectionPointDetailService.saveBatch(bizEquipmentPatrolInspectionPointDetailList);
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizEquipmentPatrolInspectionPointEditParam bizEquipmentPatrolInspectionPointEditParam) {
        BizEquipmentPatrolInspectionPoint bizEquipmentPatrolInspectionPoint = this.queryEntity(bizEquipmentPatrolInspectionPointEditParam.getId());
        BeanUtil.copyProperties(bizEquipmentPatrolInspectionPointEditParam, bizEquipmentPatrolInspectionPoint);
        this.updateById(bizEquipmentPatrolInspectionPoint);
        if (CollUtil.isNotEmpty(bizEquipmentPatrolInspectionPointEditParam.getEquipmentIdList())){
            bizEquipmentRelationService.saveRelationBatchWithClear(bizEquipmentPatrolInspectionPoint.getId(),bizEquipmentPatrolInspectionPointEditParam.getEquipmentIdList(),BizEquipmentRelationCategoryEnum.POINT_TO_EQUIPMENT.getValue());
        }
        if (CollUtil.isNotEmpty(bizEquipmentPatrolInspectionPointEditParam.getPointDetailEditParamList())){
            bizEquipmentPatrolInspectionPointDetailService.remove(new QueryWrapper<BizEquipmentPatrolInspectionPointDetail>().lambda().eq(BizEquipmentPatrolInspectionPointDetail::getPointId,bizEquipmentPatrolInspectionPoint.getId()));
            List<BizEquipmentPatrolInspectionPointDetail> bizEquipmentPatrolInspectionPointDetailList = bizEquipmentPatrolInspectionPointEditParam.getPointDetailEditParamList().stream().map(pointDetailEditParam -> {
                BizEquipmentPatrolInspectionPointDetail bizEquipmentPatrolInspectionPointDetail = BeanUtil.toBean(pointDetailEditParam, BizEquipmentPatrolInspectionPointDetail.class);
                bizEquipmentPatrolInspectionPointDetail.setPointId(bizEquipmentPatrolInspectionPoint.getId());
                return bizEquipmentPatrolInspectionPointDetail;
            }).toList();
            bizEquipmentPatrolInspectionPointDetailService.saveBatch(bizEquipmentPatrolInspectionPointDetailList);
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizEquipmentPatrolInspectionPointIdParam> bizEquipmentPatrolInspectionPointIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizEquipmentPatrolInspectionPointIdParamList, BizEquipmentPatrolInspectionPointIdParam::getId));
    }

    @Override
    public BizEquipmentPatrolInspectionPoint detail(BizEquipmentPatrolInspectionPointIdParam bizEquipmentPatrolInspectionPointIdParam) {
        BizEquipmentPatrolInspectionPoint bizEquipmentPatrolInspectionPoint = this.queryEntity(bizEquipmentPatrolInspectionPointIdParam.getId());
        List<BizEquipmentPatrolInspectionPointDetail> bizEquipmentPatrolInspectionPointDetailList = bizEquipmentPatrolInspectionPointDetailService.list(new QueryWrapper<BizEquipmentPatrolInspectionPointDetail>().lambda().eq(BizEquipmentPatrolInspectionPointDetail::getPointId, bizEquipmentPatrolInspectionPoint.getId()));
        bizEquipmentPatrolInspectionPoint.setPointDetailList(bizEquipmentPatrolInspectionPointDetailList);
        List<String> equipmentIds = bizEquipmentRelationService.getRelationTargetIdListByObjectId(bizEquipmentPatrolInspectionPoint.getId());
        if (CollUtil.isNotEmpty(equipmentIds)){
            bizEquipmentPatrolInspectionPoint.setEquipmentList(bizEquipmentBasicInfoService.listByIds(equipmentIds));
        }
        return bizEquipmentPatrolInspectionPoint;
    }

    @Override
    public BizEquipmentPatrolInspectionPoint queryEntity(String id) {
        BizEquipmentPatrolInspectionPoint bizEquipmentPatrolInspectionPoint = this.getById(id);
        if(ObjectUtil.isEmpty(bizEquipmentPatrolInspectionPoint)) {
            throw new CommonException("设备巡检点不存在，id值为：{}", id);
        }
        return bizEquipmentPatrolInspectionPoint;
    }

}
