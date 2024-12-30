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
package vip.xiaonuo.biz.modular.equipmentinspectionschedule.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.modular.equipmentrelation.enums.BizEquipmentRelationCategoryEnum;
import vip.xiaonuo.biz.modular.equipmentrelation.service.BizEquipmentRelationService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.equipmentinspectionschedule.entity.BizEquipmentInspectionSchedule;
import vip.xiaonuo.biz.modular.equipmentinspectionschedule.mapper.BizEquipmentInspectionScheduleMapper;
import vip.xiaonuo.biz.modular.equipmentinspectionschedule.param.BizEquipmentInspectionScheduleAddParam;
import vip.xiaonuo.biz.modular.equipmentinspectionschedule.param.BizEquipmentInspectionScheduleEditParam;
import vip.xiaonuo.biz.modular.equipmentinspectionschedule.param.BizEquipmentInspectionScheduleIdParam;
import vip.xiaonuo.biz.modular.equipmentinspectionschedule.param.BizEquipmentInspectionSchedulePageParam;
import vip.xiaonuo.biz.modular.equipmentinspectionschedule.service.BizEquipmentInspectionScheduleService;

import java.util.List;

/**
 * 设备计划表Service接口实现类
 *
 * @author wsx
 * @date  2024/12/28 13:50
 **/
@Service
public class BizEquipmentInspectionScheduleServiceImpl extends ServiceImpl<BizEquipmentInspectionScheduleMapper, BizEquipmentInspectionSchedule> implements BizEquipmentInspectionScheduleService {

    @Resource
    private BizEquipmentRelationService bizEquipmentRelationService;

    @Override
    public Page<BizEquipmentInspectionSchedule> page(BizEquipmentInspectionSchedulePageParam bizEquipmentInspectionSchedulePageParam) {
        QueryWrapper<BizEquipmentInspectionSchedule> queryWrapper = new QueryWrapper<BizEquipmentInspectionSchedule>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizEquipmentInspectionSchedulePageParam.getSortField(), bizEquipmentInspectionSchedulePageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizEquipmentInspectionSchedulePageParam.getSortOrder());
            queryWrapper.orderBy(true, bizEquipmentInspectionSchedulePageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizEquipmentInspectionSchedulePageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizEquipmentInspectionSchedule::getId);
        }
        if (ObjectUtil.isNotEmpty(bizEquipmentInspectionSchedulePageParam.getScheduleType())){
            queryWrapper.lambda().eq(BizEquipmentInspectionSchedule::getScheduleType, bizEquipmentInspectionSchedulePageParam.getScheduleType());
        }else {
            throw new CommonException("计划类型不能为空");
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizEquipmentInspectionScheduleAddParam bizEquipmentInspectionScheduleAddParam) {
        BizEquipmentInspectionSchedule bizEquipmentInspectionSchedule = BeanUtil.toBean(bizEquipmentInspectionScheduleAddParam, BizEquipmentInspectionSchedule.class);
        this.save(bizEquipmentInspectionSchedule);
        if (ObjectUtil.isNotEmpty(bizEquipmentInspectionScheduleAddParam.getPointIdList())){
            bizEquipmentRelationService.saveRelationBatchWithAppend(bizEquipmentInspectionSchedule.getId(),bizEquipmentInspectionScheduleAddParam.getPointIdList(), BizEquipmentRelationCategoryEnum.SCHEDULE_TO_POINT.getValue());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizEquipmentInspectionScheduleEditParam bizEquipmentInspectionScheduleEditParam) {
        BizEquipmentInspectionSchedule bizEquipmentInspectionSchedule = this.queryEntity(bizEquipmentInspectionScheduleEditParam.getId());
        BeanUtil.copyProperties(bizEquipmentInspectionScheduleEditParam, bizEquipmentInspectionSchedule);
        this.updateById(bizEquipmentInspectionSchedule);
        if (ObjectUtil.isNotEmpty(bizEquipmentInspectionScheduleEditParam.getPointIdList())){
            bizEquipmentRelationService.saveRelationBatchWithClear(bizEquipmentInspectionSchedule.getId(),bizEquipmentInspectionScheduleEditParam.getPointIdList(), BizEquipmentRelationCategoryEnum.SCHEDULE_TO_POINT.getValue());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizEquipmentInspectionScheduleIdParam> bizEquipmentInspectionScheduleIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizEquipmentInspectionScheduleIdParamList, BizEquipmentInspectionScheduleIdParam::getId));
    }

    @Override
    public BizEquipmentInspectionSchedule detail(BizEquipmentInspectionScheduleIdParam bizEquipmentInspectionScheduleIdParam) {
        return this.queryEntity(bizEquipmentInspectionScheduleIdParam.getId());
    }

    @Override
    public BizEquipmentInspectionSchedule queryEntity(String id) {
        BizEquipmentInspectionSchedule bizEquipmentInspectionSchedule = this.getById(id);
        if(ObjectUtil.isEmpty(bizEquipmentInspectionSchedule)) {
            throw new CommonException("设备计划表不存在，id值为：{}", id);
        }
        return bizEquipmentInspectionSchedule;
    }

}
