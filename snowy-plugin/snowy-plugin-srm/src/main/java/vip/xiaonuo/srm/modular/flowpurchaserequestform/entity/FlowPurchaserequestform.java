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
package vip.xiaonuo.srm.modular.flowpurchaserequestform.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 采购需求申请表实体
 *
 * @author yjy
 * @date  2025/02/27 10:21
 **/
@Getter
@Setter
@TableName("BIZ_FLOW_PURCHASEREQUESTFORM")
public class FlowPurchaserequestform {

    /** 预算单价 */
    @Schema(description = "预算单价")
    private BigDecimal budgetPrice;

    /** 预算总额 */
    @Schema(description = "预算总额")
    private BigDecimal totalBudget;

    /** 采购原因 */
    @Schema(description = "采购原因")
    private String reason;

    /** 数量 */
    @Schema(description = "数量")
    private String quantity;

    /** 规格型号 */
    @Schema(description = "规格型号")
    private String specifications;

    /** 物资名称 */
    @Schema(description = "物资名称")
    private String materialName;

    /** 紧急程度 */
    @Schema(description = "紧急程度")
    private String urgency;

    /** 采购类型 */
    @Schema(description = "采购类型")
    private String purchaseType;

    /** 申请日期 */
    @Schema(description = "申请日期")
    private Date applyDate;

    /** 联系电话 */
    @Schema(description = "联系电话")
    private String contactPhone;

    /** 申请部门 */
    @Schema(description = "申请部门")
    private String department;

    /** 申请人 */
    @Schema(description = "申请人")
    private String applicant;

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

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

    /** 单位 */
    @Schema(description = "单位")
    private String unit;
}
