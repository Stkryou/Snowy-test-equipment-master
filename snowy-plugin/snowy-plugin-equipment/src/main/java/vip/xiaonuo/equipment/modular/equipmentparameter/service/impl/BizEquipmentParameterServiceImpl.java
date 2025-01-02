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
package vip.xiaonuo.equipment.modular.equipmentparameter.service.impl;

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
import vip.xiaonuo.equipment.modular.equipmentrelation.service.BizEquipmentRelationService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.equipment.modular.equipmentparameter.entity.BizEquipmentParameter;
import vip.xiaonuo.equipment.modular.equipmentparameter.mapper.BizEquipmentParameterMapper;
import vip.xiaonuo.equipment.modular.equipmentparameter.param.BizEquipmentParameterAddParam;
import vip.xiaonuo.equipment.modular.equipmentparameter.param.BizEquipmentParameterEditParam;
import vip.xiaonuo.equipment.modular.equipmentparameter.param.BizEquipmentParameterIdParam;
import vip.xiaonuo.equipment.modular.equipmentparameter.param.BizEquipmentParameterPageParam;
import vip.xiaonuo.equipment.modular.equipmentparameter.service.BizEquipmentParameterService;

import java.util.List;

/**
 * 设备参数Service接口实现类
 *
 * @author wsx
 * @date  2024/12/27 14:14
 **/
@Service
public class BizEquipmentParameterServiceImpl extends ServiceImpl<BizEquipmentParameterMapper, BizEquipmentParameter> implements BizEquipmentParameterService {



    @Override
    public Page<BizEquipmentParameter> page(BizEquipmentParameterPageParam equipmentEquipmentParameterPageParam) {
        QueryWrapper<BizEquipmentParameter> queryWrapper = new QueryWrapper<BizEquipmentParameter>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(equipmentEquipmentParameterPageParam.getSortField(), equipmentEquipmentParameterPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(equipmentEquipmentParameterPageParam.getSortOrder());
            queryWrapper.orderBy(true, equipmentEquipmentParameterPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
            StrUtil.toUnderlineCase(equipmentEquipmentParameterPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizEquipmentParameter::getId);
        }
        if (ObjectUtil.isNotEmpty(equipmentEquipmentParameterPageParam.getEquipmentInfoId())){
            queryWrapper.lambda().eq(BizEquipmentParameter::getEquipmentInfoId, equipmentEquipmentParameterPageParam.getEquipmentInfoId());
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizEquipmentParameterAddParam equipmentEquipmentParameterAddParam) {
        BizEquipmentParameter equipmentEquipmentParameter = BeanUtil.toBean(equipmentEquipmentParameterAddParam, BizEquipmentParameter.class);
        this.save(equipmentEquipmentParameter);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizEquipmentParameterEditParam equipmentEquipmentParameterEditParam) {
        BizEquipmentParameter equipmentEquipmentParameter = this.queryEntity(equipmentEquipmentParameterEditParam.getId());
        BeanUtil.copyProperties(equipmentEquipmentParameterEditParam, equipmentEquipmentParameter);
        this.updateById(equipmentEquipmentParameter);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizEquipmentParameterIdParam> equipmentEquipmentParameterIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(equipmentEquipmentParameterIdParamList, BizEquipmentParameterIdParam::getId));
    }

    @Override
    public BizEquipmentParameter detail(BizEquipmentParameterIdParam equipmentEquipmentParameterIdParam) {
        return this.queryEntity(equipmentEquipmentParameterIdParam.getId());
    }

    @Override
    public BizEquipmentParameter queryEntity(String id) {
        BizEquipmentParameter equipmentEquipmentParameter = this.getById(id);
        if(ObjectUtil.isEmpty(equipmentEquipmentParameter)) {
            throw new CommonException("设备参数不存在，id值为：{}", id);
        }
        return equipmentEquipmentParameter;
    }

}
