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
package vip.xiaonuo.biz.modular.customers.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.modular.customers.param.*;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.customers.entity.BizAfterSalesCustomers;
import vip.xiaonuo.biz.modular.customers.mapper.BizAfterSalesCustomersMapper;
import vip.xiaonuo.biz.modular.customers.service.BizAfterSalesCustomersService;

import java.util.List;

/**
 * 售后管理-客户信息Service接口实现类
 *
 * @author yjy
 * @date  2025/02/20 18:36
 **/
@Service
public class BizAfterSalesCustomersServiceImpl extends ServiceImpl<BizAfterSalesCustomersMapper, BizAfterSalesCustomers> implements BizAfterSalesCustomersService {


    @Override
    public Page<BizAfterSalesCustomers> page(BizAfterSalesCustomersPageParam bizAfterSalesCustomersPageParam) {
        QueryWrapper<BizAfterSalesCustomers> queryWrapper = new QueryWrapper<BizAfterSalesCustomers>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizAfterSalesCustomersPageParam.getCustomerName())) {
            queryWrapper.lambda().like(BizAfterSalesCustomers::getCustomerName, bizAfterSalesCustomersPageParam.getCustomerName());
        }
        if(ObjectUtil.isAllNotEmpty(bizAfterSalesCustomersPageParam.getSortField(), bizAfterSalesCustomersPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizAfterSalesCustomersPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizAfterSalesCustomersPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizAfterSalesCustomersPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizAfterSalesCustomers::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizAfterSalesCustomersAddParam bizAfterSalesCustomersAddParam) {
        BizAfterSalesCustomers bizAfterSalesCustomers = BeanUtil.toBean(bizAfterSalesCustomersAddParam, BizAfterSalesCustomers.class);
        this.save(bizAfterSalesCustomers);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizAfterSalesCustomersEditParam bizAfterSalesCustomersEditParam) {
        BizAfterSalesCustomers bizAfterSalesCustomers = this.queryEntity(bizAfterSalesCustomersEditParam.getId());
        BeanUtil.copyProperties(bizAfterSalesCustomersEditParam, bizAfterSalesCustomers);
        this.updateById(bizAfterSalesCustomers);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizAfterSalesCustomersIdParam> bizAfterSalesCustomersIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizAfterSalesCustomersIdParamList, BizAfterSalesCustomersIdParam::getId));
    }

    @Override
    public BizAfterSalesCustomers detail(BizAfterSalesCustomersIdParam bizAfterSalesCustomersIdParam) {
        return this.queryEntity(bizAfterSalesCustomersIdParam.getId());
    }

    @Override
    public BizAfterSalesCustomers queryEntity(String id) {
        BizAfterSalesCustomers bizAfterSalesCustomers = this.getById(id);
        if(ObjectUtil.isEmpty(bizAfterSalesCustomers)) {
            throw new CommonException("售后管理-客户信息不存在，id值为：{}", id);
        }
        return bizAfterSalesCustomers;
    }

    @Override
    public List<BizAfterSalesCustomers> list(BizAfterSalesCustomersListParam bizAfterSalesCustomersListParam) {
        QueryWrapper<BizAfterSalesCustomers> queryWrapper = new QueryWrapper<BizAfterSalesCustomers>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizAfterSalesCustomersListParam.getCustomerName())) {
            queryWrapper.lambda().like(BizAfterSalesCustomers::getCustomerName, bizAfterSalesCustomersListParam.getCustomerName());
        }
        return this.list(queryWrapper);
    }
}
