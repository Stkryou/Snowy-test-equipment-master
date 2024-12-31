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
package vip.xiaonuo.biz.modular.equipmentparameter.service.impl;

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
import vip.xiaonuo.biz.modular.equipmentrelation.service.BizEquipmentRelationService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.equipmentparameter.entity.BizEquipmentParameter;
import vip.xiaonuo.biz.modular.equipmentparameter.mapper.BizEquipmentParameterMapper;
import vip.xiaonuo.biz.modular.equipmentparameter.param.BizEquipmentParameterAddParam;
import vip.xiaonuo.biz.modular.equipmentparameter.param.BizEquipmentParameterEditParam;
import vip.xiaonuo.biz.modular.equipmentparameter.param.BizEquipmentParameterIdParam;
import vip.xiaonuo.biz.modular.equipmentparameter.param.BizEquipmentParameterPageParam;
import vip.xiaonuo.biz.modular.equipmentparameter.service.BizEquipmentParameterService;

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
    public Page<BizEquipmentParameter> page(BizEquipmentParameterPageParam bizEquipmentParameterPageParam) {
        QueryWrapper<BizEquipmentParameter> queryWrapper = new QueryWrapper<BizEquipmentParameter>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizEquipmentParameterPageParam.getSortField(), bizEquipmentParameterPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizEquipmentParameterPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizEquipmentParameterPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
            StrUtil.toUnderlineCase(bizEquipmentParameterPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizEquipmentParameter::getId);
        }
        if (ObjectUtil.isNotEmpty(bizEquipmentParameterPageParam.getEquipmentInfoId())){
            queryWrapper.lambda().eq(BizEquipmentParameter::getEquipmentInfoId, bizEquipmentParameterPageParam.getEquipmentInfoId());
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizEquipmentParameterAddParam bizEquipmentParameterAddParam) {
        BizEquipmentParameter bizEquipmentParameter = BeanUtil.toBean(bizEquipmentParameterAddParam, BizEquipmentParameter.class);
        this.save(bizEquipmentParameter);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizEquipmentParameterEditParam bizEquipmentParameterEditParam) {
        BizEquipmentParameter bizEquipmentParameter = this.queryEntity(bizEquipmentParameterEditParam.getId());
        BeanUtil.copyProperties(bizEquipmentParameterEditParam, bizEquipmentParameter);
        this.updateById(bizEquipmentParameter);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizEquipmentParameterIdParam> bizEquipmentParameterIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizEquipmentParameterIdParamList, BizEquipmentParameterIdParam::getId));
    }

    @Override
    public BizEquipmentParameter detail(BizEquipmentParameterIdParam bizEquipmentParameterIdParam) {
        return this.queryEntity(bizEquipmentParameterIdParam.getId());
    }

    @Override
    public BizEquipmentParameter queryEntity(String id) {
        BizEquipmentParameter bizEquipmentParameter = this.getById(id);
        if(ObjectUtil.isEmpty(bizEquipmentParameter)) {
            throw new CommonException("设备参数不存在，id值为：{}", id);
        }
        return bizEquipmentParameter;
    }

}
