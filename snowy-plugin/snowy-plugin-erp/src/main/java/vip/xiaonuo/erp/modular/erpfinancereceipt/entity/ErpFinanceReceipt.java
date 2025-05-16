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
package vip.xiaonuo.erp.modular.erpfinancereceipt.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.Date;

/**
 * ERP财务应收账款表实体
 *
 * @author zhangp
 * @date  2025/04/28 17:28
 **/
@Getter
@Setter
@TableName("BIZ_ERP_FINANCE_RECEIPT")
public class ErpFinanceReceipt {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 编码 */
    @Schema(description = "编码")
    private String number;

    /** 类型（销售收款/退货收款） */
    @Schema(description = "类型（销售收款/退货收款）")
    private String type;

    /** 销售/退货单ID */
    @Schema(description = "销售/退货单ID")
    private String outReturnId;

    /** 产品ID */
    @Schema(description = "产品ID")
    private String productId;

    /** 销售数量 */
    @Schema(description = "销售数量")
    private Integer saleCount;

    /** 出库(出库-退货)数量 */
    @Schema(description = "出库(出库-退货)数量")
    private Integer outReturnCount;

    /** 实际售价(含税)/元 */
    @Schema(description = "实际售价(含税)/元")
    private BigDecimal finalSalePriceIncludinTax;

    /** 实际售价（不含税） */
    @Schema(description = "实际售价（不含税）")
    private BigDecimal finalSaleNetPrice;

    /** 应收状态 */
    @Schema(description = "应收状态")
    private Boolean receivableStatus;

    /** 应收金额 */
    @Schema(description = "应收金额")
    private BigDecimal receivableAmount;

    /** 应收对账时间 */
    @Schema(description = "应收对账时间")
    private Date receivableDate;

    /** 收款状态 */
    @Schema(description = "收款状态")
    private Boolean receiptStatus;

    /** 收款金额 */
    @Schema(description = "收款金额")
    private BigDecimal receiptAmount;

    /** 收款时间 */
    @Schema(description = "收款时间")
    private Date receiptDate;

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
