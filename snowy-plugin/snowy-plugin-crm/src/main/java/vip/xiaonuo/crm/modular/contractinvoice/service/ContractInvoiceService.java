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
package vip.xiaonuo.crm.modular.contractinvoice.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.crm.modular.contractinvoice.entity.ContractInvoice;
import vip.xiaonuo.crm.modular.contractinvoice.param.ContractInvoiceAddParam;
import vip.xiaonuo.crm.modular.contractinvoice.param.ContractInvoiceEditParam;
import vip.xiaonuo.crm.modular.contractinvoice.param.ContractInvoiceIdParam;
import vip.xiaonuo.crm.modular.contractinvoice.param.ContractInvoicePageParam;

import java.util.List;

/**
 * 合同发票Service接口
 *
 * @author wsx
 * @date  2025/02/26 15:45
 **/
public interface ContractInvoiceService extends IService<ContractInvoice> {

    /**
     * 获取合同发票分页
     *
     * @author wsx
     * @date  2025/02/26 15:45
     */
    Page<ContractInvoice> page(ContractInvoicePageParam contractInvoicePageParam);

    /**
     * 添加合同发票
     *
     * @author wsx
     * @date  2025/02/26 15:45
     */
    void add(ContractInvoiceAddParam contractInvoiceAddParam);

    /**
     * 编辑合同发票
     *
     * @author wsx
     * @date  2025/02/26 15:45
     */
    void edit(ContractInvoiceEditParam contractInvoiceEditParam);

    /**
     * 删除合同发票
     *
     * @author wsx
     * @date  2025/02/26 15:45
     */
    void delete(List<ContractInvoiceIdParam> contractInvoiceIdParamList);

    /**
     * 获取合同发票详情
     *
     * @author wsx
     * @date  2025/02/26 15:45
     */
    ContractInvoice detail(ContractInvoiceIdParam contractInvoiceIdParam);

    /**
     * 获取合同发票详情
     *
     * @author wsx
     * @date  2025/02/26 15:45
     **/
    ContractInvoice queryEntity(String id);

}
