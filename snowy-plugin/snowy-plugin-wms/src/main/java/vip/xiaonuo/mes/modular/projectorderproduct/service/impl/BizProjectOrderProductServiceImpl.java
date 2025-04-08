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
package vip.xiaonuo.mes.modular.projectorderproduct.service.impl;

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
import vip.xiaonuo.mes.modular.projectorderproduct.entity.BizProjectOrderProduct;
import vip.xiaonuo.mes.modular.projectorderproduct.mapper.BizProjectOrderProductMapper;
import vip.xiaonuo.mes.modular.projectorderproduct.param.BizProjectOrderProductAddParam;
import vip.xiaonuo.mes.modular.projectorderproduct.param.BizProjectOrderProductEditParam;
import vip.xiaonuo.mes.modular.projectorderproduct.param.BizProjectOrderProductIdParam;
import vip.xiaonuo.mes.modular.projectorderproduct.param.BizProjectOrderProductPageParam;
import vip.xiaonuo.mes.modular.projectorderproduct.service.BizProjectOrderProductService;

import java.util.List;

/**
 * 销售订单产品Service接口实现类
 *
 * @author wsx
 * @date  2025/04/07 18:44
 **/
@Service
public class BizProjectOrderProductServiceImpl extends ServiceImpl<BizProjectOrderProductMapper, BizProjectOrderProduct> implements BizProjectOrderProductService {


    @Override
    public Page<BizProjectOrderProduct> page(BizProjectOrderProductPageParam bizProjectOrderProductPageParam) {
        QueryWrapper<BizProjectOrderProduct> queryWrapper = new QueryWrapper<BizProjectOrderProduct>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizProjectOrderProductPageParam.getProjectOrderId())) {
            queryWrapper.lambda().eq(BizProjectOrderProduct::getProjectOrderId, bizProjectOrderProductPageParam.getProjectOrderId());
        }
        if(ObjectUtil.isAllNotEmpty(bizProjectOrderProductPageParam.getSortField(), bizProjectOrderProductPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizProjectOrderProductPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizProjectOrderProductPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizProjectOrderProductPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizProjectOrderProduct::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizProjectOrderProductAddParam bizProjectOrderProductAddParam) {
        BizProjectOrderProduct bizProjectOrderProduct = BeanUtil.toBean(bizProjectOrderProductAddParam, BizProjectOrderProduct.class);
        this.save(bizProjectOrderProduct);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizProjectOrderProductEditParam bizProjectOrderProductEditParam) {
        BizProjectOrderProduct bizProjectOrderProduct = this.queryEntity(bizProjectOrderProductEditParam.getId());
        BeanUtil.copyProperties(bizProjectOrderProductEditParam, bizProjectOrderProduct);
        this.updateById(bizProjectOrderProduct);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizProjectOrderProductIdParam> bizProjectOrderProductIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizProjectOrderProductIdParamList, BizProjectOrderProductIdParam::getId));
    }

    @Override
    public BizProjectOrderProduct detail(BizProjectOrderProductIdParam bizProjectOrderProductIdParam) {
        return this.queryEntity(bizProjectOrderProductIdParam.getId());
    }

    @Override
    public BizProjectOrderProduct queryEntity(String id) {
        BizProjectOrderProduct bizProjectOrderProduct = this.getById(id);
        if(ObjectUtil.isEmpty(bizProjectOrderProduct)) {
            throw new CommonException("销售订单产品不存在，id值为：{}", id);
        }
        return bizProjectOrderProduct;
    }

}
