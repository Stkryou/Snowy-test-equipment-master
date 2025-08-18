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
package vip.xiaonuo.qms.modular.qmsincomingmaterialinspection.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

/**
 * 来料检验良率实体
 *
 * @author anran
 * @date  2025/08/16 17:10
 **/
@Getter
@Setter
@TableName("biz_erp_incoming_material_inspection")
public class QmsErpIncomingMaterialInspection {

    /**
     * 质检记录号
     */
    @Schema(description = "质检记录号")
    private String iqcItemNumber;

    /** 来料检验单号 */
    @Schema(description = "来料检验单号")
    private String incomingNumber;

    /** 序号 */
    @Schema(description = "序号")
    private String code;

    /** 送检日期 */
    @Schema(description = "送检日期")
    private Date submissiondate;

    /** 供应商 */
    @Schema(description = "供应商")
    private String supplier;

    /** 物料编码 */
    @Schema(description = "物料编码")
    private String materialCode;

    /** 物料名称 */
    @Schema(description = "物料名称")
    private String materialName;

    /** 规格型号 */
    @Schema(description = "规格型号")
    private String specificationsMouduels;

    /** 订单数量 */
    @Schema(description = "订单数量")
    private String orderQuantity;

    /** 送检数量 */
    @Schema(description = "送检数量")
    private String inspectionQuantity;

    /** 检验方式 */
    @Schema(description = "检验方式")
    private String inspectionMethod;

    /** 检验单号 */
    @Schema(description = "检验单号")
    private String inspectionNumber;

    /** 检验项目 */
    @Schema(description = "检验项目")
    private String inspectionItem;

    /** 抽检数 */
    @Schema(description = "抽检数")
    private String randomInspectionsNumber;

    /**合格数*/
    @Schema(description = "合格数")
    private String acceptanceNumber;

    /** 不良数 */
    @Schema(description = "不良数")
    private String defectQuantity;

    /** 不良原因 */
    @Schema(description = "不良原因")
    private String defectCause;

    /** 判定 */
    @Schema(description = "判定")
    private String decide;

    /** 合格率*/
    @Schema(description = "合格率")
    private String yield;

    /** 处理结论 */
    @Schema(description = "处理结论")
    private String processingConclusion;

    /** 检验状态 */
    @Schema(description = "检验状态")
    private String inspectionStatus;

    /** 检验员 */
    @Schema(description = "检验员")
    private String inspector;

    /** 检验完成日期 */
    @Schema(description = "检验完成日期")
    private Date completionDate;

    /** 备注 */
    @Schema(description = "备注")
    private String remark;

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
}
