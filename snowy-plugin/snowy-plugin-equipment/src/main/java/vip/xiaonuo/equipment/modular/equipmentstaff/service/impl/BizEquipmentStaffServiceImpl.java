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
package vip.xiaonuo.equipment.modular.equipmentstaff.service.impl;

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
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.entity.BizEquipmentBasicInfo;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.service.BizEquipmentBasicInfoService;
import vip.xiaonuo.equipment.modular.equipmentrelation.entity.BizEquipmentRelation;
import vip.xiaonuo.equipment.modular.equipmentrelation.enums.BizEquipmentRelationCategoryEnum;
import vip.xiaonuo.equipment.modular.equipmentrelation.service.BizEquipmentRelationService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.equipment.modular.equipmentstaff.entity.BizEquipmentStaff;
import vip.xiaonuo.equipment.modular.equipmentstaff.mapper.BizEquipmentStaffMapper;
import vip.xiaonuo.equipment.modular.equipmentstaff.param.BizEquipmentStaffAddParam;
import vip.xiaonuo.equipment.modular.equipmentstaff.param.BizEquipmentStaffEditParam;
import vip.xiaonuo.equipment.modular.equipmentstaff.param.BizEquipmentStaffIdParam;
import vip.xiaonuo.equipment.modular.equipmentstaff.param.BizEquipmentStaffPageParam;
import vip.xiaonuo.equipment.modular.equipmentstaff.service.BizEquipmentStaffService;

import java.util.List;

/**
 * 设备人员信息Service接口实现类
 *
 * @author wsx
 * @date  2024/12/27 14:15
 **/
@Service
public class BizEquipmentStaffServiceImpl extends ServiceImpl<BizEquipmentStaffMapper, BizEquipmentStaff> implements BizEquipmentStaffService {

    @Resource
    private BizEquipmentRelationService equipmentEquipmentRelationService;

    @Resource
    private BizEquipmentBasicInfoService bizEquipmentBasicInfoService;

    @Override
    public Page<BizEquipmentStaff> page(BizEquipmentStaffPageParam equipmentEquipmentStaffPageParam) {
        QueryWrapper<BizEquipmentStaff> queryWrapper = new QueryWrapper<BizEquipmentStaff>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(equipmentEquipmentStaffPageParam.getSortField(), equipmentEquipmentStaffPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(equipmentEquipmentStaffPageParam.getSortOrder());
            queryWrapper.orderBy(true, equipmentEquipmentStaffPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(equipmentEquipmentStaffPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizEquipmentStaff::getId);
        }
        if (ObjectUtil.isNotEmpty(equipmentEquipmentStaffPageParam.getStaffName())){
            queryWrapper.lambda().like(BizEquipmentStaff::getStaffName, equipmentEquipmentStaffPageParam.getStaffName());
        }
        if (ObjectUtil.isNotEmpty(equipmentEquipmentStaffPageParam.getStaffPhone())){
            queryWrapper.lambda().like(BizEquipmentStaff::getStaffPhone, equipmentEquipmentStaffPageParam.getStaffPhone());
        }
        Page<BizEquipmentStaff> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);
        page.getRecords().stream().forEach(x->{
            List<BizEquipmentRelation> relationListByObjectIdListAndCategory = equipmentEquipmentRelationService.getRelationListByObjectIdAndCategory(x.getStaffId(), BizEquipmentRelationCategoryEnum.STAFF_TO_EQUIPMENT.getValue());
            List<String> equipmentIds = CollUtil.map(relationListByObjectIdListAndCategory, BizEquipmentRelation::getTargetId, true);
            if (CollUtil.isNotEmpty(equipmentIds)){
                List<BizEquipmentBasicInfo> bizEquipmentBasicInfos = bizEquipmentBasicInfoService.listByIds(equipmentIds);
                x.setEquipmentIds(equipmentIds);
                x.setEquipmentList(bizEquipmentBasicInfos);
            }
        });
        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizEquipmentStaffAddParam equipmentEquipmentStaffAddParam) {
        BizEquipmentStaff equipmentEquipmentStaff = BeanUtil.toBean(equipmentEquipmentStaffAddParam, BizEquipmentStaff.class);
        this.save(equipmentEquipmentStaff);
        if (CollUtil.isNotEmpty(equipmentEquipmentStaffAddParam.getEquipmentInfoIds())){
            equipmentEquipmentRelationService.saveRelationBatchWithAppend(equipmentEquipmentStaff.getStaffId(),equipmentEquipmentStaffAddParam.getEquipmentInfoIds(), BizEquipmentRelationCategoryEnum.STAFF_TO_EQUIPMENT.getValue());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizEquipmentStaffEditParam equipmentEquipmentStaffEditParam) {
        BizEquipmentStaff equipmentEquipmentStaff = this.queryEntity(equipmentEquipmentStaffEditParam.getId());
        BeanUtil.copyProperties(equipmentEquipmentStaffEditParam, equipmentEquipmentStaff);
        this.updateById(equipmentEquipmentStaff);
        if (CollUtil.isNotEmpty(equipmentEquipmentStaffEditParam.getEquipmentInfoIds())){
            List<BizEquipmentBasicInfo> bizEquipmentBasicInfos = bizEquipmentBasicInfoService.list(new QueryWrapper<BizEquipmentBasicInfo>().lambda().in(BizEquipmentBasicInfo::getId, equipmentEquipmentStaffEditParam.getEquipmentInfoIds()));

            equipmentEquipmentRelationService.saveRelationBatchWithClear(equipmentEquipmentStaff.getStaffId(),CollStreamUtil.toList(bizEquipmentBasicInfos, BizEquipmentBasicInfo::getId), BizEquipmentRelationCategoryEnum.STAFF_TO_EQUIPMENT.getValue());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizEquipmentStaffIdParam> equipmentEquipmentStaffIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(equipmentEquipmentStaffIdParamList, BizEquipmentStaffIdParam::getId));
    }

    @Override
    public BizEquipmentStaff detail(BizEquipmentStaffIdParam equipmentEquipmentStaffIdParam) {
        BizEquipmentStaff equipmentEquipmentStaff = this.queryEntity(equipmentEquipmentStaffIdParam.getId());
        List<String> equipmentIds = equipmentEquipmentRelationService.getRelationTargetIdListByObjectId(equipmentEquipmentStaff.getId());
        if (CollUtil.isNotEmpty(equipmentIds)){
            equipmentEquipmentStaff.setEquipmentIds(equipmentIds);
        }
        return equipmentEquipmentStaff;
    }

    @Override
    public BizEquipmentStaff queryEntity(String id) {
        BizEquipmentStaff equipmentEquipmentStaff = this.getById(id);
        if(ObjectUtil.isEmpty(equipmentEquipmentStaff)) {
            throw new CommonException("设备人员信息不存在，id值为：{}", id);
        }
        return equipmentEquipmentStaff;
    }

}
