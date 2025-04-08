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
package vip.xiaonuo.mes.modular.financecollection.service.impl;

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
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.mes.modular.financecollection.entity.BizFinanceCollection;
import vip.xiaonuo.mes.modular.financecollection.mapper.BizFinanceCollectionMapper;
import vip.xiaonuo.mes.modular.financecollection.param.BizFinanceCollectionAddParam;
import vip.xiaonuo.mes.modular.financecollection.param.BizFinanceCollectionEditParam;
import vip.xiaonuo.mes.modular.financecollection.param.BizFinanceCollectionIdParam;
import vip.xiaonuo.mes.modular.financecollection.param.BizFinanceCollectionPageParam;
import vip.xiaonuo.mes.modular.financecollection.service.BizFinanceCollectionService;
import vip.xiaonuo.mes.modular.projectorderproduct.entity.BizProjectOrderProduct;
import vip.xiaonuo.mes.modular.projectorderproduct.service.BizProjectOrderProductService;

import java.util.List;

/**
 * 采购应付款Service接口实现类
 *
 * @author wsx
 * @date  2025/04/07 19:55
 **/
@Service
public class BizFinanceCollectionServiceImpl extends ServiceImpl<BizFinanceCollectionMapper, BizFinanceCollection> implements BizFinanceCollectionService {

    @Resource
    private BizProjectOrderProductService bizProjectOrderProductService;

    @Override
    public Page<BizFinanceCollection> page(BizFinanceCollectionPageParam bizFinanceCollectionPageParam) {
        QueryWrapper<BizFinanceCollection> queryWrapper = new QueryWrapper<BizFinanceCollection>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizFinanceCollectionPageParam.getOrderId())) {
            queryWrapper.lambda().eq(BizFinanceCollection::getOrderId, bizFinanceCollectionPageParam.getOrderId());
        }
        if(ObjectUtil.isNotEmpty(bizFinanceCollectionPageParam.getStatus())) {
            queryWrapper.lambda().eq(BizFinanceCollection::getStatus, bizFinanceCollectionPageParam.getStatus());
        }
        if(ObjectUtil.isAllNotEmpty(bizFinanceCollectionPageParam.getSortField(), bizFinanceCollectionPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizFinanceCollectionPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizFinanceCollectionPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizFinanceCollectionPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizFinanceCollection::getId);
        }
        Page<BizFinanceCollection> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);
        page.getRecords().forEach(x->{
            List<BizProjectOrderProduct> list = bizProjectOrderProductService.list(new QueryWrapper<BizProjectOrderProduct>().lambda().eq(BizProjectOrderProduct::getProjectOrderId, x.getOrderId()));
            if (CollUtil.isNotEmpty(list)){
                x.setBizProjectOrderProductList(list);
            }
        });
        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizFinanceCollectionAddParam bizFinanceCollectionAddParam) {
        BizFinanceCollection bizFinanceCollection = BeanUtil.toBean(bizFinanceCollectionAddParam, BizFinanceCollection.class);
        this.save(bizFinanceCollection);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizFinanceCollectionEditParam bizFinanceCollectionEditParam) {
        BizFinanceCollection bizFinanceCollection = this.queryEntity(bizFinanceCollectionEditParam.getId());
        BeanUtil.copyProperties(bizFinanceCollectionEditParam, bizFinanceCollection);
        this.updateById(bizFinanceCollection);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizFinanceCollectionIdParam> bizFinanceCollectionIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizFinanceCollectionIdParamList, BizFinanceCollectionIdParam::getId));
    }

    @Override
    public BizFinanceCollection detail(BizFinanceCollectionIdParam bizFinanceCollectionIdParam) {
        return this.queryEntity(bizFinanceCollectionIdParam.getId());
    }

    @Override
    public BizFinanceCollection queryEntity(String id) {
        BizFinanceCollection bizFinanceCollection = this.getById(id);
        if(ObjectUtil.isEmpty(bizFinanceCollection)) {
            throw new CommonException("采购应付款不存在，id值为：{}", id);
        }
        return bizFinanceCollection;
    }

}
