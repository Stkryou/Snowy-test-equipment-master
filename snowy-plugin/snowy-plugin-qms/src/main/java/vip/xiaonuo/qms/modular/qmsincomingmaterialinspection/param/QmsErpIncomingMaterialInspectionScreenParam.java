package vip.xiaonuo.qms.modular.qmsincomingmaterialinspection.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class QmsErpIncomingMaterialInspectionScreenParam {

    /** 检验单号 */
    @Schema(description = "检验单号")
    private String inspectionNumber;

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

    /** 送检数量 */
    @Schema(description = "送检数量")
    private String inspectionQuantity;

    /** 抽检数 */
    @Schema(description = "抽检数")
    private String randomInspectionsNumber;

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

    /** 检验员 */
    @Schema(description = "检验员")
    private String inspector;

    /** 送检日期 */
    @Schema(description = "送检日期")
    private Date submissiondate;
}
