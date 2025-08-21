package vip.xiaonuo.qms.modular.qmscommoniqcinspection.param;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class QmsCommonIqcInspectionAndItemParam {

    /**序号 */
    @Schema(description = "序号")
    private int code;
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

    /** 抽检产品id */
    @Schema(description = "抽检产品id")
    private String productId;

    /** 外观检验 */
    @Schema(description = "外观检验")
    private String visualInspection;

    /** 功能检验 */
    @Schema(description = "功能检验")
    private String fuctionInspection;

    /** 结论 */
    @Schema(description = "结论")
    private String conclusion;

    /** 备注 */
    @Schema(description = "备注")
    private String remarks;

    /** 检验员 */
    @Schema(description = "检验员")
    private String inspector;

    /** 登记时间 */
    @Schema(description = "登记时间")
    private Date registration;
}
