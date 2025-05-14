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
package vip.xiaonuo.erp.modular.erpfinancepayment.service;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.erp.modular.erpfinancepayment.entity.ErpFinancePayment;
import vip.xiaonuo.erp.modular.erpfinancepayment.param.ErpFinancePaymentAddParam;
import vip.xiaonuo.erp.modular.erpfinancepayment.param.ErpFinancePaymentEditParam;
import vip.xiaonuo.erp.modular.erpfinancepayment.param.ErpFinancePaymentIdParam;
import vip.xiaonuo.erp.modular.erpfinancepayment.param.ErpFinancePaymentPageParam;
import vip.xiaonuo.erp.modular.erppurchaseorder.entity.ErpPurchaseOrder;

import java.util.List;

/**
 * ERP财务应付账款表Service接口
 *
 * @author zhangp
 * @date  2025/04/28 17:23
 **/
public interface ErpFinancePaymentService extends IService<ErpFinancePayment> {

    /**
     * 获取ERP财务应付账款表分页
     *
     * @author zhangp
     * @date  2025/04/28 17:23
     */
    Page<ErpFinancePayment> page(ErpFinancePaymentPageParam erpFinancePaymentPageParam);

    /**
     * 添加ERP财务应付账款表
     *
     * @author zhangp
     * @date  2025/04/28 17:23
     */
    void add(ErpFinancePaymentAddParam erpFinancePaymentAddParam);

    /**
     * 编辑ERP财务应付账款表
     *
     * @author zhangp
     * @date  2025/04/28 17:23
     */
    void edit(ErpFinancePaymentEditParam erpFinancePaymentEditParam);

    /**
     * 删除ERP财务应付账款表
     *
     * @author zhangp
     * @date  2025/04/28 17:23
     */
    void delete(List<ErpFinancePaymentIdParam> erpFinancePaymentIdParamList);

    /**
     * 获取ERP财务应付账款表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:23
     */
    ErpFinancePayment detail(ErpFinancePaymentIdParam erpFinancePaymentIdParam);

    /**
     * 获取ERP财务应付账款表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:23
     **/
    ErpFinancePayment queryEntity(String id);


    /**
     *生成付款单-根据采购订单
     */
    void addBypurchaseOrder(ErpPurchaseOrder purchaseOrder);

    /**
     * 对账-应付款
     */
    JSONObject check(ErpFinancePayment payment);

}
