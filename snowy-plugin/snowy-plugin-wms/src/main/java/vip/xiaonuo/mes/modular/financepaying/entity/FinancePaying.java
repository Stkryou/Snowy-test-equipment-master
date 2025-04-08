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
package vip.xiaonuo.mes.modular.financepaying.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.common.pojo.CommonEntity;
import vip.xiaonuo.mes.modular.smaterial.entity.WmsMaterial;
import vip.xiaonuo.mes.modular.wmspchorder.entity.WmsPchOrder;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 采购应付款实体
 *
 * @author yong
 * @date  2025/04/07 19:46
 **/
@Getter
@Setter
@TableName("BIZ_FINANCE_PAYING")
public class FinancePaying extends CommonEntity {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 租户id */
    @Schema(description = "租户id")
    private String tenantId;

    /** 订单ID */
    @Schema(description = "订单ID")
    @Trans(type = TransType.SIMPLE, target = WmsPchOrder.class, fields = {"billId", "orderName","signDate"})
    private String orderId;

    /** 订单明细ID */
    @Schema(description = "订单明细ID")
    private String orderDetailId;

    /** 物料ID */
    @Schema(description = "物料ID")
    @Trans(type = TransType.SIMPLE, target = WmsMaterial.class, fields = {"materialCode", "materialName","materialSpecification"})
    private String materialId;

    /** 数量 */
    @Schema(description = "数量")
    private Integer qty;

    /** 单价 */
    @Schema(description = "单价")
    private BigDecimal price;

    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;

    /** 供应商ID */
    @Schema(description = "供应商ID")
    @Trans(type = TransType.RPC, targetClassName = "vip.xiaonuo.srm.modular.supplier.entity.SrmSupplier", fields = {"supplierName", "supplierNumber","supplierAbbreviation"})
    private String supplierId;
}
