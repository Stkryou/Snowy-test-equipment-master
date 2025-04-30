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
package vip.xiaonuo.erp.modular.erpsaleorder.service.impl;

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
import vip.xiaonuo.erp.modular.erpsaleorder.entity.ErpSaleOrder;
import vip.xiaonuo.erp.modular.erpsaleorder.mapper.ErpSaleOrderMapper;
import vip.xiaonuo.erp.modular.erpsaleorder.param.ErpSaleOrderAddParam;
import vip.xiaonuo.erp.modular.erpsaleorder.param.ErpSaleOrderEditParam;
import vip.xiaonuo.erp.modular.erpsaleorder.param.ErpSaleOrderIdParam;
import vip.xiaonuo.erp.modular.erpsaleorder.param.ErpSaleOrderPageParam;
import vip.xiaonuo.erp.modular.erpsaleorder.service.ErpSaleOrderService;

import java.util.List;

/**
 * ERP销售订单表Service接口实现类
 *
 * @author zhangp
 * @date  2025/04/28 17:46
 **/
@Service
public class ErpSaleOrderServiceImpl extends ServiceImpl<ErpSaleOrderMapper, ErpSaleOrder> implements ErpSaleOrderService {


    @Override
    public Page<ErpSaleOrder> page(ErpSaleOrderPageParam erpSaleOrderPageParam) {
        QueryWrapper<ErpSaleOrder> queryWrapper = new QueryWrapper<ErpSaleOrder>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(erpSaleOrderPageParam.getNumber())) {
            queryWrapper.lambda().eq(ErpSaleOrder::getNumber, erpSaleOrderPageParam.getNumber());
        }
        if(ObjectUtil.isNotEmpty(erpSaleOrderPageParam.getName())) {
            queryWrapper.lambda().like(ErpSaleOrder::getName, erpSaleOrderPageParam.getName());
        }
        if(ObjectUtil.isAllNotEmpty(erpSaleOrderPageParam.getSortField(), erpSaleOrderPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(erpSaleOrderPageParam.getSortOrder());
            queryWrapper.orderBy(true, erpSaleOrderPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(erpSaleOrderPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ErpSaleOrder::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ErpSaleOrderAddParam erpSaleOrderAddParam) {
        ErpSaleOrder erpSaleOrder = BeanUtil.toBean(erpSaleOrderAddParam, ErpSaleOrder.class);
        this.save(erpSaleOrder);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ErpSaleOrderEditParam erpSaleOrderEditParam) {
        ErpSaleOrder erpSaleOrder = this.queryEntity(erpSaleOrderEditParam.getId());
        BeanUtil.copyProperties(erpSaleOrderEditParam, erpSaleOrder);
        this.updateById(erpSaleOrder);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ErpSaleOrderIdParam> erpSaleOrderIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(erpSaleOrderIdParamList, ErpSaleOrderIdParam::getId));
    }

    @Override
    public ErpSaleOrder detail(ErpSaleOrderIdParam erpSaleOrderIdParam) {
        return this.queryEntity(erpSaleOrderIdParam.getId());
    }

    @Override
    public ErpSaleOrder queryEntity(String id) {
        ErpSaleOrder erpSaleOrder = this.getById(id);
        if(ObjectUtil.isEmpty(erpSaleOrder)) {
            throw new CommonException("ERP销售订单表不存在，id值为：{}", id);
        }
        return erpSaleOrder;
    }

}
