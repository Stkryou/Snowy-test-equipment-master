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
package vip.xiaonuo.erp.modular.erpfinancepayment.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONNull;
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
import vip.xiaonuo.erp.modular.erpcustom.entity.ErpCustom;
import vip.xiaonuo.erp.modular.erpfinancepayment.entity.ErpFinancePayment;
import vip.xiaonuo.erp.modular.erpfinancepayment.mapper.ErpFinancePaymentMapper;
import vip.xiaonuo.erp.modular.erpfinancepayment.param.ErpFinancePaymentAddParam;
import vip.xiaonuo.erp.modular.erpfinancepayment.param.ErpFinancePaymentEditParam;
import vip.xiaonuo.erp.modular.erpfinancepayment.param.ErpFinancePaymentIdParam;
import vip.xiaonuo.erp.modular.erpfinancepayment.param.ErpFinancePaymentPageParam;
import vip.xiaonuo.erp.modular.erpfinancepayment.service.ErpFinancePaymentService;
import vip.xiaonuo.erp.modular.erppurchaseorder.entity.ErpPurchaseOrder;
import vip.xiaonuo.erp.modular.erppurchaseorder.service.ErpPurchaseOrderService;
import vip.xiaonuo.erp.modular.erpsupplier.entity.ErpSupplier;
import vip.xiaonuo.erp.modular.erpsupplier.service.ErpSupplierService;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/**
 * ERP财务应付账款表Service接口实现类
 *
 * @author zhangp
 * @date  2025/04/28 17:23
 **/
@Service
public class ErpFinancePaymentServiceImpl extends ServiceImpl<ErpFinancePaymentMapper, ErpFinancePayment> implements ErpFinancePaymentService {

    @Autowired
    private ErpPurchaseOrderService purchaseOrderService;

    @Autowired
    private ErpSupplierService supplierService;

    @Override
    public Page<ErpFinancePayment> page(ErpFinancePaymentPageParam erpFinancePaymentPageParam) {
        QueryWrapper<ErpFinancePayment> queryWrapper = new QueryWrapper<ErpFinancePayment>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(erpFinancePaymentPageParam.getProductId())) {
            queryWrapper.lambda().eq(ErpFinancePayment::getProductId, erpFinancePaymentPageParam.getProductId());
        }
        if(ObjectUtil.isAllNotEmpty(erpFinancePaymentPageParam.getSortField(), erpFinancePaymentPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(erpFinancePaymentPageParam.getSortOrder());
            queryWrapper.orderBy(true, erpFinancePaymentPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(erpFinancePaymentPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ErpFinancePayment::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ErpFinancePaymentAddParam erpFinancePaymentAddParam) {
        ErpFinancePayment erpFinancePayment = BeanUtil.toBean(erpFinancePaymentAddParam, ErpFinancePayment.class);
        this.save(erpFinancePayment);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ErpFinancePaymentEditParam erpFinancePaymentEditParam) {
        ErpFinancePayment erpFinancePayment = this.queryEntity(erpFinancePaymentEditParam.getId());
        BeanUtil.copyProperties(erpFinancePaymentEditParam, erpFinancePayment);
        this.updateById(erpFinancePayment);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ErpFinancePaymentIdParam> erpFinancePaymentIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(erpFinancePaymentIdParamList, ErpFinancePaymentIdParam::getId));
    }

    @Override
    public ErpFinancePayment detail(ErpFinancePaymentIdParam erpFinancePaymentIdParam) {
        return this.queryEntity(erpFinancePaymentIdParam.getId());
    }

    @Override
    public ErpFinancePayment queryEntity(String id) {
        ErpFinancePayment erpFinancePayment = this.getById(id);
        if(ObjectUtil.isEmpty(erpFinancePayment)) {
            throw new CommonException("ERP财务应付账款表不存在，id值为：{}", id);
        }
        return erpFinancePayment;
    }

    @Override
    public void addBypurchaseOrder(ErpPurchaseOrder purchaseOrder){
        if(existPaynent(purchaseOrder)){
            throw new CommonException("该订单已存在应付账单");
        }
        ErpFinancePayment payment = new ErpFinancePayment();
        //采购订单ID
        payment.setPurchaseOrderId(purchaseOrder.getId());
        //产品ID
        /**
         * 先放一下
         */
        //应付状态
        payment.setPaymentStatus(true);
        //应付金额
        payment.setPaymentAmount(purchaseOrder.getPurchaseOrderPrice());
        //付款状态
        payment.setPaymentStatus(false);

        this.save(payment);
    }

    public Boolean existPaynent(ErpPurchaseOrder purchaseOrder){

        List<ErpFinancePayment> paymentList = this.list(new QueryWrapper<ErpFinancePayment>().checkSqlInjection()
                .lambda()
                .eq(ErpFinancePayment::getPurchaseOrderId, purchaseOrder.getId()));

        if(paymentList.isEmpty()){
            return false;
        }

        return true;
    }

    @Override
    public JSONObject check(ErpFinancePayment payment){


        return JSONUtil.createObj().set("sucess", "生成对账单完成");
    }

}
