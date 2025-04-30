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
package vip.xiaonuo.erp.modular.erppurchasereturn.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * ERP采购退货表编辑参数
 *
 * @author zhangp
 * @date  2025/04/28 17:45
 **/
@Getter
@Setter
public class ErpPurchaseReturnEditParam {

    /** 主键 */
    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "id不能为空")
    private String id;

    /** 供应商ID */
    @Schema(description = "供应商ID")
    private String supplieroId;

    /** 采购退货编号 */
    @Schema(description = "采购退货编号")
    private String nubmer;

    /** 退货状态 */
    @Schema(description = "退货状态")
    private Boolean state;

    /** 退货时间 */
    @Schema(description = "退货时间")
    private Date returnDate;

    /** 采购订单ID */
    @Schema(description = "采购订单ID")
    private String purchaseOrderId;

    /** 采购订单名称 */
    @Schema(description = "采购订单名称")
    private String purchaerOrderName;

    /** 退货原因 */
    @Schema(description = "退货原因")
    private String returnReason;

    /** 退货仓库 */
    @Schema(description = "退货仓库")
    private String returnWarehouse;

    /** 经办人 */
    @Schema(description = "经办人")
    private String returnPurchasePerson;

    /** 已入库-退货数量 */
    @Schema(description = "已入库-退货数量")
    private Integer inReturnCount;

    /** 未入库-退货数量 */
    @Schema(description = "未入库-退货数量")
    private Integer uninReturnCount;

    /** 退货产品总数 */
    @Schema(description = "退货产品总数")
    private BigDecimal totalCount;

    /** 退货产品采购价总额(含税)/元 */
    @Schema(description = "退货产品采购价总额(含税)/元")
    private BigDecimal returnPurchaseTotalPrice;

    /** 产品退回确认 */
    @Schema(description = "产品退回确认")
    private Boolean isReturn;

    /** 已退款金额 */
    @Schema(description = "已退款金额")
    private BigDecimal refundPrice;

    /** 退货处理时间 */
    @Schema(description = "退货处理时间")
    private Date dealReturnDate;

}
