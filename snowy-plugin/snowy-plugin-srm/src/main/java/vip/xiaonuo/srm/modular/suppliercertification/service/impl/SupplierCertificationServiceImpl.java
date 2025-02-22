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
package vip.xiaonuo.srm.modular.suppliercertification.service.impl;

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
import vip.xiaonuo.srm.modular.suppliercertification.entity.SupplierCertification;
import vip.xiaonuo.srm.modular.suppliercertification.mapper.SupplierCertificationMapper;
import vip.xiaonuo.srm.modular.suppliercertification.param.SupplierCertificationAddParam;
import vip.xiaonuo.srm.modular.suppliercertification.param.SupplierCertificationEditParam;
import vip.xiaonuo.srm.modular.suppliercertification.param.SupplierCertificationIdParam;
import vip.xiaonuo.srm.modular.suppliercertification.param.SupplierCertificationPageParam;
import vip.xiaonuo.srm.modular.suppliercertification.service.SupplierCertificationService;

import java.util.List;

/**
 * 供应商资质Service接口实现类
 *
 * @author yong
 * @date  2025/02/22 22:08
 **/
@Service
public class SupplierCertificationServiceImpl extends ServiceImpl<SupplierCertificationMapper, SupplierCertification> implements SupplierCertificationService {


    @Override
    public Page<SupplierCertification> page(SupplierCertificationPageParam supplierCertificationPageParam) {
        QueryWrapper<SupplierCertification> queryWrapper = new QueryWrapper<SupplierCertification>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(supplierCertificationPageParam.getSupplierId())) {
            queryWrapper.lambda().like(SupplierCertification::getSupplierId, supplierCertificationPageParam.getSupplierId());
        }
        if(ObjectUtil.isAllNotEmpty(supplierCertificationPageParam.getSortField(), supplierCertificationPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(supplierCertificationPageParam.getSortOrder());
            queryWrapper.orderBy(true, supplierCertificationPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(supplierCertificationPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(SupplierCertification::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(SupplierCertificationAddParam supplierCertificationAddParam) {
        SupplierCertification supplierCertification = BeanUtil.toBean(supplierCertificationAddParam, SupplierCertification.class);
        this.save(supplierCertification);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(SupplierCertificationEditParam supplierCertificationEditParam) {
        SupplierCertification supplierCertification = this.queryEntity(supplierCertificationEditParam.getId());
        BeanUtil.copyProperties(supplierCertificationEditParam, supplierCertification);
        this.updateById(supplierCertification);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<SupplierCertificationIdParam> supplierCertificationIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(supplierCertificationIdParamList, SupplierCertificationIdParam::getId));
    }

    @Override
    public SupplierCertification detail(SupplierCertificationIdParam supplierCertificationIdParam) {
        return this.queryEntity(supplierCertificationIdParam.getId());
    }

    @Override
    public SupplierCertification queryEntity(String id) {
        SupplierCertification supplierCertification = this.getById(id);
        if(ObjectUtil.isEmpty(supplierCertification)) {
            throw new CommonException("供应商资质不存在，id值为：{}", id);
        }
        return supplierCertification;
    }

}
