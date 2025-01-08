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
package vip.xiaonuo.equipment.modular.equipmentbasicinfo.service.impl;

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
import vip.xiaonuo.equipment.modular.equipmentparameter.entity.BizEquipmentParameter;
import vip.xiaonuo.equipment.modular.equipmentparameter.service.BizEquipmentParameterService;
import vip.xiaonuo.equipment.modular.equipmentrelation.enums.BizEquipmentRelationCategoryEnum;
import vip.xiaonuo.equipment.modular.equipmentrelation.service.BizEquipmentRelationService;
import vip.xiaonuo.equipment.modular.equipmentstaff.service.BizEquipmentStaffService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.entity.BizEquipmentBasicInfo;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.mapper.BizEquipmentBasicInfoMapper;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.param.BizEquipmentBasicInfoAddParam;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.param.BizEquipmentBasicInfoEditParam;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.param.BizEquipmentBasicInfoIdParam;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.param.BizEquipmentBasicInfoPageParam;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.service.BizEquipmentBasicInfoService;

import java.util.HashMap;
import java.util.List;

/**
 * 设备信息Service接口实现类
 *
 * @author wsx
 * @date  2024/12/27 14:12
 **/
@Service
public class BizEquipmentBasicInfoServiceImpl extends ServiceImpl<BizEquipmentBasicInfoMapper, BizEquipmentBasicInfo> implements BizEquipmentBasicInfoService {

    @Resource
    private BizEquipmentParameterService equipmentEquipmentParameterService;

    @Resource
    private BizEquipmentStaffService equipmentEquipmentStaffService;

    @Resource
    private BizEquipmentRelationService equipmentEquipmentRelationService;

    @Override
    public Page<BizEquipmentBasicInfo> page(BizEquipmentBasicInfoPageParam equipmentEquipmentBasicInfoPageParam) {
        QueryWrapper<BizEquipmentBasicInfo> queryWrapper = new QueryWrapper<BizEquipmentBasicInfo>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(equipmentEquipmentBasicInfoPageParam.getSortField(), equipmentEquipmentBasicInfoPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(equipmentEquipmentBasicInfoPageParam.getSortOrder());
            queryWrapper.orderBy(true, equipmentEquipmentBasicInfoPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(equipmentEquipmentBasicInfoPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizEquipmentBasicInfo::getId);
        }
        if (ObjectUtil.isNotEmpty(equipmentEquipmentBasicInfoPageParam.getPointId())){
            List<String> equipmentInfoIdList = equipmentEquipmentRelationService.getRelationTargetIdListByObjectIdAndCategory(equipmentEquipmentBasicInfoPageParam.getPointId(), BizEquipmentRelationCategoryEnum.POINT_TO_EQUIPMENT.getValue());
            queryWrapper.lambda().in(BizEquipmentBasicInfo::getId,equipmentInfoIdList);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizEquipmentBasicInfoAddParam equipmentEquipmentBasicInfoAddParam) {
        BizEquipmentBasicInfo equipmentEquipmentBasicInfo = BeanUtil.toBean(equipmentEquipmentBasicInfoAddParam, BizEquipmentBasicInfo.class);
        equipmentEquipmentBasicInfo.setEquipmentNumber(this.getBaseMapper().getNewEquipmentNumber());
        this.save(equipmentEquipmentBasicInfo);
        if (CollUtil.isNotEmpty(equipmentEquipmentBasicInfoAddParam.getBizEquipmentParameterList())){
            List<BizEquipmentParameter> equipmentEquipmentParameterList = equipmentEquipmentBasicInfoAddParam.getBizEquipmentParameterList();
            for (BizEquipmentParameter equipmentEquipmentParameter : equipmentEquipmentParameterList) {
                equipmentEquipmentParameter.setEquipmentInfoId(equipmentEquipmentBasicInfo.getId());
            }
            equipmentEquipmentParameterService.saveBatch(equipmentEquipmentParameterList);
        }
//        if (CollUtil.isNotEmpty(equipmentEquipmentBasicInfoAddParam.getBizEquipmentStaffList())){
//            List<BizEquipmentStaff> equipmentEquipmentStaffList = equipmentEquipmentBasicInfoAddParam.getBizEquipmentStaffList();
//            equipmentEquipmentStaffList.forEach(equipmentEquipmentStaff -> {
//                equipmentEquipmentStaff.setEquipmentInfoId(equipmentEquipmentBasicInfo.getId());
//            });
//            equipmentEquipmentStaffService.saveBatch(equipmentEquipmentStaffList);
//        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizEquipmentBasicInfoEditParam equipmentEquipmentBasicInfoEditParam) {
        BizEquipmentBasicInfo equipmentEquipmentBasicInfo = this.queryEntity(equipmentEquipmentBasicInfoEditParam.getId());
        BeanUtil.copyProperties(equipmentEquipmentBasicInfoEditParam, equipmentEquipmentBasicInfo);
        this.updateById(equipmentEquipmentBasicInfo);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizEquipmentBasicInfoIdParam> equipmentEquipmentBasicInfoIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(equipmentEquipmentBasicInfoIdParamList, BizEquipmentBasicInfoIdParam::getId));
    }

    @Override
    public BizEquipmentBasicInfo detail(BizEquipmentBasicInfoIdParam equipmentEquipmentBasicInfoIdParam) {
        return this.queryEntity(equipmentEquipmentBasicInfoIdParam.getId());
    }

    @Override
    public BizEquipmentBasicInfo queryEntity(String id) {
        BizEquipmentBasicInfo equipmentEquipmentBasicInfo = this.getById(id);
        if(ObjectUtil.isEmpty(equipmentEquipmentBasicInfo)) {
            throw new CommonException("设备信息不存在，id值为：{}", id);
        }
        return equipmentEquipmentBasicInfo;
    }

    @Override
    public List<BizEquipmentBasicInfo> getEquipmentBasicInfoVOList(List<String> ids) {
        QueryWrapper<BizEquipmentBasicInfo> equipmentBasicInfoVOQueryWrapper = new QueryWrapper<>();
        equipmentBasicInfoVOQueryWrapper.lambda().in(BizEquipmentBasicInfo::getId, ids);
        equipmentBasicInfoVOQueryWrapper.lambda().select(BizEquipmentBasicInfo::getId, BizEquipmentBasicInfo::getEquipmentName);
        equipmentBasicInfoVOQueryWrapper.lambda().select(BizEquipmentBasicInfo::getEquipmentNumber, BizEquipmentBasicInfo::getEquipmentNumber);
        equipmentBasicInfoVOQueryWrapper.lambda().select(BizEquipmentBasicInfo::getEquipmentName, BizEquipmentBasicInfo::getEquipmentName);
        return this.list(equipmentBasicInfoVOQueryWrapper);
    }

    @Override
    public HashMap<String, String> getEquipmentIdNameMap() {
        List<BizEquipmentBasicInfo> bizEquipmentBasicInfos = this.list();
        HashMap<String, String> equipmentIdNameMap = new HashMap<>();
        if (CollUtil.isNotEmpty(bizEquipmentBasicInfos)){
            for (BizEquipmentBasicInfo bizEquipmentBasicInfo : bizEquipmentBasicInfos) {
                equipmentIdNameMap.put(bizEquipmentBasicInfo.getId(),bizEquipmentBasicInfo.getEquipmentName());
            }
            return equipmentIdNameMap;
        }
        return equipmentIdNameMap;
    }

}
