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
package vip.xiaonuo.biz.modular.equipmentbasicinfo.service.impl;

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
import vip.xiaonuo.biz.modular.equipmentbasicinfo.vo.EquipmentBasicInfoVO;
import vip.xiaonuo.biz.modular.equipmentparameter.entity.BizEquipmentParameter;
import vip.xiaonuo.biz.modular.equipmentparameter.service.BizEquipmentParameterService;
import vip.xiaonuo.biz.modular.equipmentrelation.enums.BizEquipmentRelationCategoryEnum;
import vip.xiaonuo.biz.modular.equipmentrelation.service.BizEquipmentRelationService;
import vip.xiaonuo.biz.modular.equipmentstaff.entity.BizEquipmentStaff;
import vip.xiaonuo.biz.modular.equipmentstaff.param.BizEquipmentStaffPageParam;
import vip.xiaonuo.biz.modular.equipmentstaff.service.BizEquipmentStaffService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.equipmentbasicinfo.entity.BizEquipmentBasicInfo;
import vip.xiaonuo.biz.modular.equipmentbasicinfo.mapper.BizEquipmentBasicInfoMapper;
import vip.xiaonuo.biz.modular.equipmentbasicinfo.param.BizEquipmentBasicInfoAddParam;
import vip.xiaonuo.biz.modular.equipmentbasicinfo.param.BizEquipmentBasicInfoEditParam;
import vip.xiaonuo.biz.modular.equipmentbasicinfo.param.BizEquipmentBasicInfoIdParam;
import vip.xiaonuo.biz.modular.equipmentbasicinfo.param.BizEquipmentBasicInfoPageParam;
import vip.xiaonuo.biz.modular.equipmentbasicinfo.service.BizEquipmentBasicInfoService;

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
    private BizEquipmentParameterService bizEquipmentParameterService;

    @Resource
    private BizEquipmentStaffService bizEquipmentStaffService;

    @Resource
    private BizEquipmentRelationService bizEquipmentRelationService;

    @Override
    public Page<BizEquipmentBasicInfo> page(BizEquipmentBasicInfoPageParam bizEquipmentBasicInfoPageParam) {
        QueryWrapper<BizEquipmentBasicInfo> queryWrapper = new QueryWrapper<BizEquipmentBasicInfo>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizEquipmentBasicInfoPageParam.getSortField(), bizEquipmentBasicInfoPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizEquipmentBasicInfoPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizEquipmentBasicInfoPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizEquipmentBasicInfoPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizEquipmentBasicInfo::getId);
        }
        if (ObjectUtil.isNotEmpty(bizEquipmentBasicInfoPageParam.getPointId())){
            List<String> equipmentInfoIdList = bizEquipmentRelationService.getRelationTargetIdListByObjectIdAndCategory(bizEquipmentBasicInfoPageParam.getPointId(), BizEquipmentRelationCategoryEnum.POINT_TO_EQUIPMENT.getValue());
            queryWrapper.lambda().in(BizEquipmentBasicInfo::getId,equipmentInfoIdList);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizEquipmentBasicInfoAddParam bizEquipmentBasicInfoAddParam) {
        BizEquipmentBasicInfo bizEquipmentBasicInfo = BeanUtil.toBean(bizEquipmentBasicInfoAddParam, BizEquipmentBasicInfo.class);
        this.save(bizEquipmentBasicInfo);
        if (CollUtil.isNotEmpty(bizEquipmentBasicInfoAddParam.getBizEquipmentParameterList())){
            List<BizEquipmentParameter> bizEquipmentParameterList = bizEquipmentBasicInfoAddParam.getBizEquipmentParameterList();
            for (BizEquipmentParameter bizEquipmentParameter : bizEquipmentParameterList) {
                bizEquipmentParameter.setEquipmentInfoId(bizEquipmentBasicInfo.getId());
            }
            bizEquipmentParameterService.saveBatch(bizEquipmentParameterList);
        }
        if (CollUtil.isNotEmpty(bizEquipmentBasicInfoAddParam.getBizEquipmentStaffList())){
            List<BizEquipmentStaff> bizEquipmentStaffList = bizEquipmentBasicInfoAddParam.getBizEquipmentStaffList();
            bizEquipmentStaffList.forEach(bizEquipmentStaff -> {
                bizEquipmentStaff.setEquipmentInfoId(bizEquipmentBasicInfo.getId());
            });
            bizEquipmentStaffService.saveBatch(bizEquipmentStaffList);
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizEquipmentBasicInfoEditParam bizEquipmentBasicInfoEditParam) {
        BizEquipmentBasicInfo bizEquipmentBasicInfo = this.queryEntity(bizEquipmentBasicInfoEditParam.getId());
        BeanUtil.copyProperties(bizEquipmentBasicInfoEditParam, bizEquipmentBasicInfo);
        this.updateById(bizEquipmentBasicInfo);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizEquipmentBasicInfoIdParam> bizEquipmentBasicInfoIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizEquipmentBasicInfoIdParamList, BizEquipmentBasicInfoIdParam::getId));
    }

    @Override
    public BizEquipmentBasicInfo detail(BizEquipmentBasicInfoIdParam bizEquipmentBasicInfoIdParam) {
        return this.queryEntity(bizEquipmentBasicInfoIdParam.getId());
    }

    @Override
    public BizEquipmentBasicInfo queryEntity(String id) {
        BizEquipmentBasicInfo bizEquipmentBasicInfo = this.getById(id);
        if(ObjectUtil.isEmpty(bizEquipmentBasicInfo)) {
            throw new CommonException("设备信息不存在，id值为：{}", id);
        }
        return bizEquipmentBasicInfo;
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

}
