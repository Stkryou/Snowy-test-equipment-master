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
package vip.xiaonuo.qms.modular.qmscommoniqcinspection.param;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import vip.xiaonuo.qms.modular.qmscommoniqcitem.param.QmsCommonIqcItemAddParam;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * qms-IQC检验编辑参数
 *
 * @author zhangp
 * @date  2025/07/25 09:35
 **/
@Getter
@Setter
public class QmsCommonIqcInspectionEditParam {

    /** 主键 */
    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "id不能为空")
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

    /** 检验员 */
    @Schema(description = "检验员")
    private String inspector;

    @Schema(description = "子表列表")
    @TableField(exist = false)
    private List<QmsCommonIqcItemAddParam> detailsList;

}
