package vip.xiaonuo.erp.modular.erpincomingmaterialinspection.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class BizErpIncomingMaterialInspectionFindParam {

    /** 送检日期 */
    @Schema(description = "送检日期")
    private String submissiondate;

    /** 供应商 */
    @Schema(description = "供应商")
    private String supplier;

    /** 处理结论 */
    @Schema(description = "处理结论")
    private String processingConclusion;

    /** 检验员 */
    @Schema(description = "检验员")
    private String inspector;
}
