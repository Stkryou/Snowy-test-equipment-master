package vip.xiaonuo.erp.modular.erpfinishproductinspectionrecord.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class BizErpFinishProductInspectionRecordFindParam {

    /**序号 */
    @Schema(description = "序号")
    private String code;

    /** 送检日期 */
    @Schema(description = "送检日期")
    private String submissionDate;

    /** 产品编码 */
    @Schema(description = "产品编码")
    private String productCode;

    /** 处理结论 */
    @Schema(description = "处理结论")
    private String processingConclusion;

    /** 检验员 */
    @Schema(description = "检验员")
    private String inspector;
}
