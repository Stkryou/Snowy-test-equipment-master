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
package vip.xiaonuo.erp.modular.erppurchaseorder.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.erp.modular.erpfinancepayment.entity.ErpFinancePayment;
import vip.xiaonuo.erp.modular.erpfinancepayment.service.ErpFinancePaymentService;
import vip.xiaonuo.erp.modular.erppurchaseorder.entity.ErpPurchaseOrder;
import vip.xiaonuo.erp.modular.erppurchaseorder.mapper.ErpPurchaseOrderMapper;
import vip.xiaonuo.erp.modular.erppurchaseorder.param.ErpPurchaseOrderAddParam;
import vip.xiaonuo.erp.modular.erppurchaseorder.param.ErpPurchaseOrderEditParam;
import vip.xiaonuo.erp.modular.erppurchaseorder.param.ErpPurchaseOrderIdParam;
import vip.xiaonuo.erp.modular.erppurchaseorder.param.ErpPurchaseOrderPageParam;
import vip.xiaonuo.erp.modular.erppurchaseorder.service.ErpPurchaseOrderService;

import java.util.List;

/**
 * ERP采购订单表Service接口实现类
 *
 * @author zhangp
 * @date  2025/04/28 17:42
 **/
@Service
public class ErpPurchaseOrderServiceImpl extends ServiceImpl<ErpPurchaseOrderMapper, ErpPurchaseOrder> implements ErpPurchaseOrderService {


    @Autowired
    //应付账款
    private ErpFinancePaymentService paymentService;

    @Override
    public Page<ErpPurchaseOrder> page(ErpPurchaseOrderPageParam erpPurchaseOrderPageParam) {
        QueryWrapper<ErpPurchaseOrder> queryWrapper = new QueryWrapper<ErpPurchaseOrder>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(erpPurchaseOrderPageParam.getNumber())) {
            queryWrapper.lambda().eq(ErpPurchaseOrder::getNumber, erpPurchaseOrderPageParam.getNumber());
        }
        if(ObjectUtil.isNotEmpty(erpPurchaseOrderPageParam.getName())) {
            queryWrapper.lambda().like(ErpPurchaseOrder::getName, erpPurchaseOrderPageParam.getName());
        }
        if(ObjectUtil.isAllNotEmpty(erpPurchaseOrderPageParam.getSortField(), erpPurchaseOrderPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(erpPurchaseOrderPageParam.getSortOrder());
            queryWrapper.orderBy(true, erpPurchaseOrderPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(erpPurchaseOrderPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ErpPurchaseOrder::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ErpPurchaseOrderAddParam erpPurchaseOrderAddParam) {
        ErpPurchaseOrder erpPurchaseOrder = BeanUtil.toBean(erpPurchaseOrderAddParam, ErpPurchaseOrder.class);
        this.save(erpPurchaseOrder);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ErpPurchaseOrderEditParam erpPurchaseOrderEditParam) {
        ErpPurchaseOrder erpPurchaseOrder = this.queryEntity(erpPurchaseOrderEditParam.getId());
        BeanUtil.copyProperties(erpPurchaseOrderEditParam, erpPurchaseOrder);
        this.updateById(erpPurchaseOrder);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ErpPurchaseOrderIdParam> erpPurchaseOrderIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(erpPurchaseOrderIdParamList, ErpPurchaseOrderIdParam::getId));
    }

    @Override
    public ErpPurchaseOrder detail(ErpPurchaseOrderIdParam erpPurchaseOrderIdParam) {
        return this.queryEntity(erpPurchaseOrderIdParam.getId());
    }

    @Override
    public ErpPurchaseOrder queryEntity(String id) {
        ErpPurchaseOrder erpPurchaseOrder = this.getById(id);
        if(ObjectUtil.isEmpty(erpPurchaseOrder)) {
            throw new CommonException("ERP采购订单表不存在，id值为：{}", id);
        }
        return erpPurchaseOrder;
    }

    @Override
    @Transactional
    public JSONObject conform(ErpPurchaseOrder purchaseOrder){
        if(exitsPayment(purchaseOrder)){
            throw new CommonException("该采购订单已确认，不要重复确认");
//            return JSONUtil.createObj().set("error", "该采购订单已确认，不要重复确认");
        }

        //生成应付账单
        paymentService.addBypurchaseOrder(purchaseOrder);

        this.updateById(purchaseOrder);

        return JSONUtil.createObj().set("success", "确认完成，应付账单已生成");
    }

    //是否已生成应付账单
    public boolean exitsPayment(ErpPurchaseOrder purchaseOrder){
        List<ErpFinancePayment> payments = paymentService.list(new QueryWrapper<ErpFinancePayment>().lambda().eq(ErpFinancePayment::getPurchaseOrderId, purchaseOrder.getId()));
        if(payments.size() > 0){
            return true;
        }
        return false;
    }

}
