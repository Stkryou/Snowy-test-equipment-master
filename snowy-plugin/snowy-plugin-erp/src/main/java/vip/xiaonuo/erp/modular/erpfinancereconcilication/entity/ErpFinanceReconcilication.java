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
package vip.xiaonuo.erp.modular.erpfinancereconcilication.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.Date;

/**
 * ERP财务对账表实体
 *
 * @author zhangp
 * @date  2025/04/28 17:30
 **/
@Getter
@Setter
@TableName("BIZ_ERP_FINANCE_RECONCILICATION")
public class ErpFinanceReconcilication {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 对账单编码 */
    @Schema(description = "对账单编码")
    private String number;

    /** 客户/供应商编码 */
    @Schema(description = "客户/供应商编码")
    private String counterpartyNumber;

    /** 收付对账类型 */
    @Schema(description = "收付对账类型")
    private Integer type;

    /** 对账开始日期 */
    @Schema(description = "对账开始日期")
    private Date startDate;

    /** 对账结束日期 */
    @Schema(description = "对账结束日期")
    private Date endDate;

    /** （应收/付）账单编码 */
    @Schema(description = "（应收/付）账单编码")
    private String paymentId;

    /** 应收/付款金额(含税) */
    @Schema(description = "应收/付款金额(含税)")
    private BigDecimal priceIncludinTax;

    /** 应收/付金额(含税) */
    @Schema(description = "应收/付金额(含税)")
    private BigDecimal netPrice;

    /** 预计(收/付)款方式 */
    @Schema(description = "预计(收/付)款方式")
    private String expectedPaymentMethod;

    /** 预计(收/付)款日期 */
    @Schema(description = "预计(收/付)款日期")
    private Date exceptedDate;

    /** 对账确认 */
    @Schema(description = "对账确认")
    private Boolean reconcilicationConfirmation;

    /** 对账时间 */
    @Schema(description = "对账时间")
    private Date confirmationDate;

    /** 对账人员 */
    @Schema(description = "对账人员")
    private String reconcilicationPersonal;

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
