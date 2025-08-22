package vip.xiaonuo.erp.modular.erpfinishproductinspectionrecord.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class BizErpFinishProductInspectionRecordScreenParam {

    /**序号 */
    @Schema(description = "序号")
    private String code;

    /** 检验单号 */
    @Schema(description = "检验单号")
    private String inspectionOrderNumber;

    /** 生产班组 */
    @Schema(description = "生产班组")
    private String team;

    /** 生产工单编码 */
    @Schema(description = "生产工单编码")
    private String productOrderCode;

    /** 产品编码 */
    @Schema(description = "产品编码")
    private String productCode;

    /** 产品名称 */
    @Schema(description = "产品名称")
    private String productName;

    /** 规格型号 */
    @Schema(description = "规格型号")
    private String specificationsMouduels;

    /** 送检数量 */
    @Schema(description = "送检数量")
    private String quantityInspection;

    /** 抽检数 */
    @Schema(description = "抽检数")
    private String inspectionNumber;

    /** 不良数 */
    @Schema(description = "不良数")
    private String defectQuantity;

    /** 不良原因 */
    @Schema(description = "不良原因")
    private String defectCause;

    /** 判定 */
    @Schema(description = "判定")
    private String decide;

    /** 检验员 */
    @Schema(description = "检验员")
    private String inspector;

    /** 送检日期 */
    @Schema(description = "送检日期")
    private Date submissionDate;

    /**合格率*/
    @Schema(description = "合格率")
    private String yield;
}
