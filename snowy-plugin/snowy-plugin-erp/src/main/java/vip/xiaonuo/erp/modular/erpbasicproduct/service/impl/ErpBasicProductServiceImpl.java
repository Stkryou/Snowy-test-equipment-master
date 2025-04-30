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
package vip.xiaonuo.erp.modular.erpbasicproduct.service.impl;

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
import vip.xiaonuo.erp.modular.erpbasicproduct.entity.ErpBasicProduct;
import vip.xiaonuo.erp.modular.erpbasicproduct.mapper.ErpBasicProductMapper;
import vip.xiaonuo.erp.modular.erpbasicproduct.param.ErpBasicProductAddParam;
import vip.xiaonuo.erp.modular.erpbasicproduct.param.ErpBasicProductEditParam;
import vip.xiaonuo.erp.modular.erpbasicproduct.param.ErpBasicProductIdParam;
import vip.xiaonuo.erp.modular.erpbasicproduct.param.ErpBasicProductPageParam;
import vip.xiaonuo.erp.modular.erpbasicproduct.service.ErpBasicProductService;

import java.util.List;

/**
 * ERP基础数据产品表Service接口实现类
 *
 * @author zhangp
 * @date  2025/04/28 17:13
 **/
@Service
public class ErpBasicProductServiceImpl extends ServiceImpl<ErpBasicProductMapper, ErpBasicProduct> implements ErpBasicProductService {


    @Override
    public Page<ErpBasicProduct> page(ErpBasicProductPageParam erpBasicProductPageParam) {
        QueryWrapper<ErpBasicProduct> queryWrapper = new QueryWrapper<ErpBasicProduct>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(erpBasicProductPageParam.getNumber())) {
            queryWrapper.lambda().eq(ErpBasicProduct::getNumber, erpBasicProductPageParam.getNumber());
        }
        if(ObjectUtil.isNotEmpty(erpBasicProductPageParam.getType())) {
            queryWrapper.lambda().eq(ErpBasicProduct::getType, erpBasicProductPageParam.getType());
        }
        if(ObjectUtil.isNotEmpty(erpBasicProductPageParam.getName())) {
            queryWrapper.lambda().like(ErpBasicProduct::getName, erpBasicProductPageParam.getName());
        }
        if(ObjectUtil.isAllNotEmpty(erpBasicProductPageParam.getSortField(), erpBasicProductPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(erpBasicProductPageParam.getSortOrder());
            queryWrapper.orderBy(true, erpBasicProductPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(erpBasicProductPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ErpBasicProduct::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ErpBasicProductAddParam erpBasicProductAddParam) {
        ErpBasicProduct erpBasicProduct = BeanUtil.toBean(erpBasicProductAddParam, ErpBasicProduct.class);
        this.save(erpBasicProduct);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ErpBasicProductEditParam erpBasicProductEditParam) {
        ErpBasicProduct erpBasicProduct = this.queryEntity(erpBasicProductEditParam.getId());
        BeanUtil.copyProperties(erpBasicProductEditParam, erpBasicProduct);
        this.updateById(erpBasicProduct);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ErpBasicProductIdParam> erpBasicProductIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(erpBasicProductIdParamList, ErpBasicProductIdParam::getId));
    }

    @Override
    public ErpBasicProduct detail(ErpBasicProductIdParam erpBasicProductIdParam) {
        return this.queryEntity(erpBasicProductIdParam.getId());
    }

    @Override
    public ErpBasicProduct queryEntity(String id) {
        ErpBasicProduct erpBasicProduct = this.getById(id);
        if(ObjectUtil.isEmpty(erpBasicProduct)) {
            throw new CommonException("ERP基础数据产品表不存在，id值为：{}", id);
        }
        return erpBasicProduct;
    }

}
