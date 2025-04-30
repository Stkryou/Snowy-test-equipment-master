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
package vip.xiaonuo.erp.modular.erppurchaseorder.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * ERP采购订单表编辑参数
 *
 * @author zhangp
 * @date  2025/04/28 17:42
 **/
@Getter
@Setter
public class ErpPurchaseOrderEditParam {

    /** 主键 */
    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "id不能为空")
    private String id;

    /** 采购订单编码 */
    @Schema(description = "采购订单编码")
    private String number;

    /** 采购订单名称 */
    @Schema(description = "采购订单名称")
    private String name;

    /** 订单签订日期 */
    @Schema(description = "订单签订日期")
    private Date poDate;

    /** 供应商 */
    @Schema(description = "供应商")
    private String supplierNumber;

    /** 订单交付日期 */
    @Schema(description = "订单交付日期")
    private Date orderDeliveryDate;

    /** 采购负责人 */
    @Schema(description = "采购负责人")
    private String purchaePerson;

    /** 入库仓库 */
    @Schema(description = "入库仓库")
    private String inWarehouse;

    /** 采购原价价格总额（含税） */
    @Schema(description = "采购原价价格总额（含税）")
    private BigDecimal totalPurchasePrice;

    /** 优惠金额 */
    @Schema(description = "优惠金额")
    private BigDecimal discountAmount;

    /** 整单折扣率 */
    @Schema(description = "整单折扣率")
    private String discountRate;

    /** 采购定单金额 */
    @Schema(description = "采购定单金额")
    private BigDecimal purchaseOrderPrice;

    /** 采购金额合计(不含税)/元 */
    @Schema(description = "采购金额合计(不含税)/元")
    private BigDecimal purchaseOrderNetPrice;

    /** 到货地址 */
    @Schema(description = "到货地址")
    private String address;

    /** 具体地址 */
    @Schema(description = "具体地址")
    private String addressDetail;

    /** 结算期限 */
    @Schema(description = "结算期限")
    private String settlementLimit;

}
