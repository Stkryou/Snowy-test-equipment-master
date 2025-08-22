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
package vip.xiaonuo.qms.modular.qmscommoniqcinspection.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.qms.modular.qmscommoniqcitem.entity.QmsCommonIqcItem;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * qms-IQC检验实体
 *
 * @author zhangp
 * @date  2025/07/25 09:35
 **/
@Getter
@Setter
@TableName("biz_qms_common_iqc_inspection")
public class QmsCommonIqcInspection {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 采购单号 */
    @Schema(description = "采购单号")
    private String purchaseOrderNubmer;

    /** 物料编码 */
    @Schema(description = "物料编码")
    private String materialCode;

    /** 物料名称 */
    @Schema(description = "物料名称")
    private String materialName;

    /** 规格型号 */
    @Schema(description = "规格型号")
    private String specifications;

    /** 批号 */
    @Schema(description = "批号")
    private String pch;

    /** 供应商 */
    @Schema(description = "供应商")
    private String supplier;

    /** 检验结果 */
    @Schema(description = "检验结果")
    private String checkResult;

    /** 检验员 */
    @Schema(description = "检验员")
    private String inspector;

    /** 单位 */
    @Schema(description = "单位")
    private String unit;

    /** 来料数量 */
    @Schema(description = "来料数量")
    private Integer materialCount;

    /** 检验数量 */
    @Schema(description = "检验数量")
    private Integer checkQuantity;

    /** 合格数量 */
    @Schema(description = "合格数量")
    private Integer passQuantity;

    /** 不合格数量 */
    @Schema(description = "不合格数量")
    private Integer denyQauntity;

    /** 租户id */
    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "子表列表")
    @TableField(exist = false)
    private List<QmsCommonIqcItem> detailsList;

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
