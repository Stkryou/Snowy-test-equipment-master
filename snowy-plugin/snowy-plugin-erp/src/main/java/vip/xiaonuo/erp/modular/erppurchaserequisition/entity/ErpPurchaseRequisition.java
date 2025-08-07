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
package vip.xiaonuo.erp.modular.erppurchaserequisition.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.Date;

/**
 * ERP采购申请表实体
 *
 * @author zhangp
 * @date  2025/04/28 17:43
 **/
@Getter
@Setter
@TableName("BIZ_ERP_PURCHASE_REQUISITION")
public class ErpPurchaseRequisition {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 采购申请编号 */
    @Schema(description = "采购申请编号")
    private String number;

    /** 申请人 */
    @Schema(description = "申请人")
    private String requisition;

    /** 申请日期 */
    @Schema(description = "申请日期")
    private Date requisitionDate;

    /** 到货需求日期 */
    @Schema(description = "到货需求日期")
    private Date requiedArrivalDate;

    /** 需求来源 */
    @Schema(description = "需求来源")
    private String requiredSource;

    /** 入库仓库 */
    @Schema(description = "入库仓库")
    private String inWarehouse;

    /** 到货地址 */
    @Schema(description = "到货地址")
    private String address;

    /** 到货具体地址 */
    @Schema(description = "到货具体地址")
    private String addressDetail;

    /** 采购价格总额（含税） */
    @Schema(description = "采购价格总额（含税）")
    private BigDecimal purchaseTotalPrice;

    /** 备注 */
    @Schema(description = "备注")
    private String remark;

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

    /** 审核  **/
    @Schema(description = "审核")
    private Integer review;
}
