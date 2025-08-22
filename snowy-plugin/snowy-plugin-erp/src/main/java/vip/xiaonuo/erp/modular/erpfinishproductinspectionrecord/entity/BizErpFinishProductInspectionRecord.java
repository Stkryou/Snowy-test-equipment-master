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
package vip.xiaonuo.erp.modular.erpfinishproductinspectionrecord.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 成品检验记录实体
 *
 * @author anran
 * @date  2025/08/15 15:40
 **/
@Getter
@Setter
@TableName("biz_erp_finish_product_inspection_record")
public class BizErpFinishProductInspectionRecord {


    /**序号 */
    @Schema(description = "序号")
    private String code;

    /** 生产工单ID */
    @Schema(description = "生产工单编码")
    private String productOrderCode;

    /** 生产工单编号 */
    @Schema(description = "生产工单ID")
    private String productOrderNumber;

    /** 备注 */
    @Schema(description = "备注")
    private String remark;

    /** 检验完成日期 */
    @Schema(description = "检验完成日期")
    private Date completionDate;

    /** 检验员 */
    @Schema(description = "检验员")
    private String inspector;

    /** 检验值 */
    @Schema(description = "检验值")
    private String testValue;

    /** 检验设备 */
    @Schema(description = "检验设备")
    private String inspectionEquipment;

    /** 处理结论 */
    @Schema(description = "处理结论")
    private String processingConclusion;

    /** 判定 */
    @Schema(description = "判定")
    private String decide;

    /**合格率*/
    @Schema(description = "合格率")
    private String yield;

    /** 不良原因 */
    @Schema(description = "不良原因")
    private String defectCause;

    /** 不良数 */
    @Schema(description = "不良数")
    private String defectQuantity;

    /** 抽检数 */
    @Schema(description = "抽检数")
    private String inspectionNumber;

    /** 检验项目 */
    @Schema(description = "检验项目")
    private String inspectionItem;

    /** 检验单号 */
    @Schema(description = "检验单号")
    private String inspectionOrderNumber;

    /** 检验方式 */
    @Schema(description = "检验方式")
    private String inspectionMethod;

    /** 送检数量 */
    @Schema(description = "送检数量")
    private String quantityInspection;

    /** 订单数量 */
    @Schema(description = "订单数量")
    private String orderQuantity;

    /** 规格型号 */
    @Schema(description = "规格型号")
    private String specificationsMouduels;

    /** 产品名称 */
    @Schema(description = "产品名称")
    private String productName;

    /** 产品编码 */
    @Schema(description = "产品编码")
    private String productCode;

    /** 送检日期 */
    @Schema(description = "送检日期")
    private Date submissionDate;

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
