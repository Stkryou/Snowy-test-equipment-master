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
package vip.xiaonuo.erp.modular.erpfinancequotation.service;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.erp.modular.erpfinancequotation.entity.ErpFinanceQuotation;
import vip.xiaonuo.erp.modular.erpfinancequotation.param.ErpFinanceQuotationAddParam;
import vip.xiaonuo.erp.modular.erpfinancequotation.param.ErpFinanceQuotationEditParam;
import vip.xiaonuo.erp.modular.erpfinancequotation.param.ErpFinanceQuotationIdParam;
import vip.xiaonuo.erp.modular.erpfinancequotation.param.ErpFinanceQuotationPageParam;

import java.util.List;

/**
 * ERP财务报价单表Service接口
 *
 * @author zhangp
 * @date  2025/04/28 17:26
 **/
public interface ErpFinanceQuotationService extends IService<ErpFinanceQuotation> {

    /**
     * 获取ERP财务报价单表分页
     *
     * @author zhangp
     * @date  2025/04/28 17:26
     */
    Page<ErpFinanceQuotation> page(ErpFinanceQuotationPageParam erpFinanceQuotationPageParam);

    /**
     * 添加ERP财务报价单表
     *
     * @author zhangp
     * @date  2025/04/28 17:26
     */
    void add(ErpFinanceQuotationAddParam erpFinanceQuotationAddParam);

    /**
     * 编辑ERP财务报价单表
     *
     * @author zhangp
     * @date  2025/04/28 17:26
     */
    void edit(ErpFinanceQuotationEditParam erpFinanceQuotationEditParam);

    /**
     * 删除ERP财务报价单表
     *
     * @author zhangp
     * @date  2025/04/28 17:26
     */
    void delete(List<ErpFinanceQuotationIdParam> erpFinanceQuotationIdParamList);

    /**
     * 获取ERP财务报价单表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:26
     */
    ErpFinanceQuotation detail(ErpFinanceQuotationIdParam erpFinanceQuotationIdParam);

    /**
     * 获取ERP财务报价单表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:26
     **/
    ErpFinanceQuotation queryEntity(String id);

    JSONObject importQuotation(MultipartFile file);

    List<ErpFinanceQuotation> quotationList();

    /**
     * 流程下推
     */
    JSONObject pushDown(ErpFinanceQuotation quotation);

    /**
     *
     */
    Boolean existProductOrder(ErpFinanceQuotation quotation);

}
