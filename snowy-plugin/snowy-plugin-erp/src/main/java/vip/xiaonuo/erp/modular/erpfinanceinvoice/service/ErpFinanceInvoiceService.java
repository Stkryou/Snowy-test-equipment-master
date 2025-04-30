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
package vip.xiaonuo.erp.modular.erpfinanceinvoice.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.erp.modular.erpfinanceinvoice.entity.ErpFinanceInvoice;
import vip.xiaonuo.erp.modular.erpfinanceinvoice.param.ErpFinanceInvoiceAddParam;
import vip.xiaonuo.erp.modular.erpfinanceinvoice.param.ErpFinanceInvoiceEditParam;
import vip.xiaonuo.erp.modular.erpfinanceinvoice.param.ErpFinanceInvoiceIdParam;
import vip.xiaonuo.erp.modular.erpfinanceinvoice.param.ErpFinanceInvoicePageParam;

import java.util.List;

/**
 * ERP财务发票表Service接口
 *
 * @author zhangp
 * @date  2025/04/28 17:21
 **/
public interface ErpFinanceInvoiceService extends IService<ErpFinanceInvoice> {

    /**
     * 获取ERP财务发票表分页
     *
     * @author zhangp
     * @date  2025/04/28 17:21
     */
    Page<ErpFinanceInvoice> page(ErpFinanceInvoicePageParam erpFinanceInvoicePageParam);

    /**
     * 添加ERP财务发票表
     *
     * @author zhangp
     * @date  2025/04/28 17:21
     */
    void add(ErpFinanceInvoiceAddParam erpFinanceInvoiceAddParam);

    /**
     * 编辑ERP财务发票表
     *
     * @author zhangp
     * @date  2025/04/28 17:21
     */
    void edit(ErpFinanceInvoiceEditParam erpFinanceInvoiceEditParam);

    /**
     * 删除ERP财务发票表
     *
     * @author zhangp
     * @date  2025/04/28 17:21
     */
    void delete(List<ErpFinanceInvoiceIdParam> erpFinanceInvoiceIdParamList);

    /**
     * 获取ERP财务发票表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:21
     */
    ErpFinanceInvoice detail(ErpFinanceInvoiceIdParam erpFinanceInvoiceIdParam);

    /**
     * 获取ERP财务发票表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:21
     **/
    ErpFinanceInvoice queryEntity(String id);

}
