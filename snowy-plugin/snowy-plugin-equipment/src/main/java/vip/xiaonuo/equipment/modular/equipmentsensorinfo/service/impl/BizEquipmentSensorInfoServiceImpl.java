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
package vip.xiaonuo.equipment.modular.equipmentsensorinfo.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.equipment.modular.equipmentsensorinfo.entity.BizEquipmentSensorInfo;
import vip.xiaonuo.equipment.modular.equipmentsensorinfo.mapper.BizEquipmentSensorInfoMapper;
import vip.xiaonuo.equipment.modular.equipmentsensorinfo.param.BizEquipmentSensorInfoAddParam;
import vip.xiaonuo.equipment.modular.equipmentsensorinfo.param.BizEquipmentSensorInfoEditParam;
import vip.xiaonuo.equipment.modular.equipmentsensorinfo.param.BizEquipmentSensorInfoIdParam;
import vip.xiaonuo.equipment.modular.equipmentsensorinfo.param.BizEquipmentSensorInfoPageParam;
import vip.xiaonuo.equipment.modular.equipmentsensorinfo.service.BizEquipmentSensorInfoService;

import java.util.List;

/**
 * 设备管理-传感器Service接口实现类
 *
 * @author zhangp
 * @date  2025/06/24 09:22
 **/
@Service
public class BizEquipmentSensorInfoServiceImpl extends ServiceImpl<BizEquipmentSensorInfoMapper, BizEquipmentSensorInfo> implements BizEquipmentSensorInfoService {


    @Override
    public Page<BizEquipmentSensorInfo> page(BizEquipmentSensorInfoPageParam bizEquipmentSensorInfoPageParam) {
        QueryWrapper<BizEquipmentSensorInfo> queryWrapper = new QueryWrapper<BizEquipmentSensorInfo>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizEquipmentSensorInfoPageParam.getNumber())) {
            queryWrapper.lambda().like(BizEquipmentSensorInfo::getNumber, bizEquipmentSensorInfoPageParam.getNumber());
        }
        if(ObjectUtil.isNotEmpty(bizEquipmentSensorInfoPageParam.getName())) {
            queryWrapper.lambda().like(BizEquipmentSensorInfo::getName, bizEquipmentSensorInfoPageParam.getName());
        }
        if(ObjectUtil.isNotEmpty(bizEquipmentSensorInfoPageParam.getStartCollectionTime()) && ObjectUtil.isNotEmpty(bizEquipmentSensorInfoPageParam.getEndCollectionTime())) {
            queryWrapper.lambda().between(BizEquipmentSensorInfo::getCollectionTime, bizEquipmentSensorInfoPageParam.getStartCollectionTime(), bizEquipmentSensorInfoPageParam.getEndCollectionTime());
        }
        if(ObjectUtil.isAllNotEmpty(bizEquipmentSensorInfoPageParam.getSortField(), bizEquipmentSensorInfoPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizEquipmentSensorInfoPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizEquipmentSensorInfoPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizEquipmentSensorInfoPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizEquipmentSensorInfo::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizEquipmentSensorInfoAddParam bizEquipmentSensorInfoAddParam) {
        BizEquipmentSensorInfo bizEquipmentSensorInfo = BeanUtil.toBean(bizEquipmentSensorInfoAddParam, BizEquipmentSensorInfo.class);
        this.save(bizEquipmentSensorInfo);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizEquipmentSensorInfoEditParam bizEquipmentSensorInfoEditParam) {
        BizEquipmentSensorInfo bizEquipmentSensorInfo = this.queryEntity(bizEquipmentSensorInfoEditParam.getId());
        BeanUtil.copyProperties(bizEquipmentSensorInfoEditParam, bizEquipmentSensorInfo);
        this.updateById(bizEquipmentSensorInfo);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizEquipmentSensorInfoIdParam> bizEquipmentSensorInfoIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizEquipmentSensorInfoIdParamList, BizEquipmentSensorInfoIdParam::getId));
    }

    @Override
    public BizEquipmentSensorInfo detail(BizEquipmentSensorInfoIdParam bizEquipmentSensorInfoIdParam) {
        return this.queryEntity(bizEquipmentSensorInfoIdParam.getId());
    }

    @Override
    public BizEquipmentSensorInfo queryEntity(String id) {
        BizEquipmentSensorInfo bizEquipmentSensorInfo = this.getById(id);
        if(ObjectUtil.isEmpty(bizEquipmentSensorInfo)) {
            throw new CommonException("设备管理-传感器不存在，id值为：{}", id);
        }
        return bizEquipmentSensorInfo;
    }

}
