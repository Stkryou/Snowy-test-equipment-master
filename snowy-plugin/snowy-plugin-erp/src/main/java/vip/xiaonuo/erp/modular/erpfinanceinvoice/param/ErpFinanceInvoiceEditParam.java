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
package vip.xiaonuo.erp.modular.erpfinanceinvoice.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * ERP财务发票表编辑参数
 *
 * @author zhangp
 * @date  2025/04/28 17:21
 **/
@Getter
@Setter
public class ErpFinanceInvoiceEditParam {

    /** 主键 */
    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "id不能为空")
    private String id;

    /** 账款账单ID */
    @Schema(description = "账款账单ID")
    private String paymentId;

    /** 客户/供应商编码 */
    @Schema(description = "客户/供应商编码")
    private String counterpartyNumber;

    /** 发票金额 */
    @Schema(description = "发票金额")
    private BigDecimal invoiceAmount;

    /** 发票类型 */
    @Schema(description = "发票类型")
    private String invoiceType;

    /** 发票抬头 */
    @Schema(description = "发票抬头")
    private String invoiceHeader;

    /** 发票税号 */
    @Schema(description = "发票税号")
    private String taxpayerIdentificationNumber;

    /** 税种 */
    @Schema(description = "税种")
    private String dutyType;

    /** 增值税税率 */
    @Schema(description = "增值税税率")
    private String vatRate;

    /** 收付款类型 */
    @Schema(description = "收付款类型")
    private Integer type;

    /** 收票邮箱 */
    @Schema(description = "收票邮箱")
    private String email;

}
