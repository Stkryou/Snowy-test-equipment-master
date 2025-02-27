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
package vip.xiaonuo.srm.modular.supplier.service.impl;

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
import vip.xiaonuo.biz.api.BizAutoinsApi;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.srm.modular.supplier.entity.SrmSupplier;
import vip.xiaonuo.srm.modular.supplier.mapper.SrmSupplierMapper;
import vip.xiaonuo.srm.modular.supplier.param.SrmSupplierAddParam;
import vip.xiaonuo.srm.modular.supplier.param.SrmSupplierEditParam;
import vip.xiaonuo.srm.modular.supplier.param.SrmSupplierIdParam;
import vip.xiaonuo.srm.modular.supplier.param.SrmSupplierPageParam;
import vip.xiaonuo.srm.modular.supplier.service.SrmSupplierService;

import java.util.List;

/**
 * 供应商信息Service接口实现类
 *
 * @author qf
 * @date  2025/02/23 11:40
 **/
@Service
public class SrmSupplierServiceImpl extends ServiceImpl<SrmSupplierMapper, SrmSupplier> implements SrmSupplierService {

    @Resource
    BizAutoinsApi bizAutoinsApi;
    @Override
    public Page<SrmSupplier> page(SrmSupplierPageParam srmSupplierPageParam) {
        QueryWrapper<SrmSupplier> queryWrapper = new QueryWrapper<SrmSupplier>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(srmSupplierPageParam.getSupplierName())) {
            queryWrapper.lambda().like(SrmSupplier::getSupplierName, srmSupplierPageParam.getSupplierName());
        }
        if(ObjectUtil.isNotEmpty(srmSupplierPageParam.getOrgCode())) {
            queryWrapper.lambda().like(SrmSupplier::getOrgCode, srmSupplierPageParam.getOrgCode());
        }
        if(ObjectUtil.isNotEmpty(srmSupplierPageParam.getSupplierNumber())) {
            queryWrapper.lambda().like(SrmSupplier::getSupplierNumber, srmSupplierPageParam.getSupplierNumber());
        }
        if(ObjectUtil.isNotEmpty(srmSupplierPageParam.getSupplierAbbreviation())) {
            queryWrapper.lambda().like(SrmSupplier::getSupplierAbbreviation, srmSupplierPageParam.getSupplierAbbreviation());
        }
        if(ObjectUtil.isNotEmpty(srmSupplierPageParam.getLegalPersion())) {
            queryWrapper.lambda().like(SrmSupplier::getLegalPersion, srmSupplierPageParam.getLegalPersion());
        }
        if(ObjectUtil.isNotEmpty(srmSupplierPageParam.getLegalPersionIdCard())) {
            queryWrapper.lambda().like(SrmSupplier::getLegalPersionIdCard, srmSupplierPageParam.getLegalPersionIdCard());
        }
        if(ObjectUtil.isAllNotEmpty(srmSupplierPageParam.getSortField(), srmSupplierPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(srmSupplierPageParam.getSortOrder());
            queryWrapper.orderBy(true, srmSupplierPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(srmSupplierPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(SrmSupplier::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(SrmSupplierAddParam srmSupplierAddParam) {
        SrmSupplier srmSupplier = BeanUtil.toBean(srmSupplierAddParam, SrmSupplier.class);
        srmSupplier.setSupplierNumber(bizAutoinsApi.getAutoIns("SU",false));
        this.save(srmSupplier);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(SrmSupplierEditParam srmSupplierEditParam) {
        SrmSupplier srmSupplier = this.queryEntity(srmSupplierEditParam.getId());
        BeanUtil.copyProperties(srmSupplierEditParam, srmSupplier);
        this.updateById(srmSupplier);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<SrmSupplierIdParam> srmSupplierIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(srmSupplierIdParamList, SrmSupplierIdParam::getId));
    }

    @Override
    public SrmSupplier detail(SrmSupplierIdParam srmSupplierIdParam) {
        return this.queryEntity(srmSupplierIdParam.getId());
    }

    @Override
    public SrmSupplier queryEntity(String id) {
        SrmSupplier srmSupplier = this.getById(id);
        if(ObjectUtil.isEmpty(srmSupplier)) {
            throw new CommonException("供应商信息不存在，id值为：{}", id);
        }
        return srmSupplier;
    }

    @Override
    public List<SrmSupplier> list(SrmSupplierPageParam srmSupplierPageParam){
        QueryWrapper<SrmSupplier> queryWrapper = new QueryWrapper<SrmSupplier>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(srmSupplierPageParam.getSupplierName())) {
            queryWrapper.lambda().like(SrmSupplier::getSupplierName, srmSupplierPageParam.getSupplierName());
        }
        if(ObjectUtil.isNotEmpty(srmSupplierPageParam.getOrgCode())) {
            queryWrapper.lambda().like(SrmSupplier::getOrgCode, srmSupplierPageParam.getOrgCode());
        }
        if(ObjectUtil.isNotEmpty(srmSupplierPageParam.getSupplierNumber())) {
            queryWrapper.lambda().like(SrmSupplier::getSupplierNumber, srmSupplierPageParam.getSupplierNumber());
        }
        if(ObjectUtil.isNotEmpty(srmSupplierPageParam.getSupplierAbbreviation())) {
            queryWrapper.lambda().like(SrmSupplier::getSupplierAbbreviation, srmSupplierPageParam.getSupplierAbbreviation());
        }
        if(ObjectUtil.isNotEmpty(srmSupplierPageParam.getLegalPersion())) {
            queryWrapper.lambda().like(SrmSupplier::getLegalPersion, srmSupplierPageParam.getLegalPersion());
        }
        if(ObjectUtil.isNotEmpty(srmSupplierPageParam.getLegalPersionIdCard())) {
            queryWrapper.lambda().like(SrmSupplier::getLegalPersionIdCard, srmSupplierPageParam.getLegalPersionIdCard());
        }
        if(ObjectUtil.isAllNotEmpty(srmSupplierPageParam.getSortField(), srmSupplierPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(srmSupplierPageParam.getSortOrder());
            queryWrapper.orderBy(true, srmSupplierPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(srmSupplierPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(SrmSupplier::getId);
        }
        return this.list(queryWrapper);
    }
}
