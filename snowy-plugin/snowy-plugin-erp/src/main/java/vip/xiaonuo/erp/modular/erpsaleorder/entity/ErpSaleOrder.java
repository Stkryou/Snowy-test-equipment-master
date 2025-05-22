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
package vip.xiaonuo.erp.modular.erpsaleorder.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.Date;

/**
 * ERP销售订单表实体
 *
 * @author zhangp
 * @date  2025/04/28 17:46
 **/
@Getter
@Setter
@TableName("BIZ_ERP_SALE_ORDER")
public class ErpSaleOrder {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 销售订单编码 */
    @Schema(description = "销售订单编码")
    private String number;

    /** 销售订单名称 */
    @Schema(description = "销售订单名称")
    private String name;

    /** 报价单Id */
    @Schema(description = "报价单Id")
    private String quotationId;

    /** 客户编号 */
    @Schema(description = "客户编号")
    private String customNumber;

    /** 方案设计ID **/
    @Schema(description = "方案设计ID")
    private String designId;

    /** 方案设计名称 **/
    @TableField(exist = false)
    private String designName;

    /** 出口仓库 */
    @Schema(description = "出口仓库")
    private String outboundWarehouse;

    /** 出口仓库 */
    @TableField(exist = false)
    private String outboundWarehouseName;

    /** 订单签订日期 */
    @Schema(description = "订单签订日期")
    private Date orderSigningDate;

    /** 定案交付日期 */
    @Schema(description = "定单交付日期")
    private Date delivertyDate;

    /** 产品成本总价 */
    @Schema(description = "产品成本总价")
    private BigDecimal productTotalCost;

    /** 销售原价总额（含税） */
    @Schema(description = "销售原价总额（含税）")
    private BigDecimal totalOriginalPrice;

    /** 优化金额 */
    @Schema(description = "优化金额")
    private BigDecimal discountAmount;

    /** 整单折扣率 */
    @Schema(description = "整单折扣率")
    private String discountRate;

    /** 订单毛利率 */
    @Schema(description = "订单毛利率")
    private String orderGrossProfitMargin;

    /** 销售订单金额 */
    @Schema(description = "销售订单金额")
    private BigDecimal agreedTotalPrice;

    /** 销售归属部门 */
    @Schema(description = "销售归属部门")
    private String department;

    /** 送货地区 */
    @Schema(description = "送货地区")
    private String location;

    /** 具体地址 */
    @Schema(description = "具体地址")
    private String locationDetail;

    /** 结算期限 */
    @Schema(description = "结算期限")
    private String settlementLimit;

    /** 租户id */
    @Schema(description = "租户id")
    private String tenantId;

    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;

    /** 删除标志 */
    @Schema(description = "删除标志")
    @TableLogic
    @TableField(fill = FieldFill.INSERT)
    private String deleteFlag;

    /** 创建时间 */
    @Schema(description = "创建时间")
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /** 创建用户 */
    @Schema(description = "创建用户")
    @TableField(fill = FieldFill.INSERT)
    private String createUser;

    /** 更新时间 */
    @Schema(description = "更新时间")
    @TableField(fill = FieldFill.UPDATE)
    private Date updateTime;

    /** 更新用户 */
    @Schema(description = "更新用户")
    @TableField(fill = FieldFill.UPDATE)
    private String updateUser;
}
