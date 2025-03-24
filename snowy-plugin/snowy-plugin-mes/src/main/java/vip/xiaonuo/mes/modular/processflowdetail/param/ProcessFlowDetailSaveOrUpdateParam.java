package vip.xiaonuo.mes.modular.processflowdetail.param;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * \* Created with IntelliJ IDEA.
 * \* User: Landy
 * \* Date: 2025/3/24
 * \* Time: 15:49
 * \* To change this template use File | Settings | File Templates.
 * \* Description:
 * \
 */
@Getter
@Setter
public class ProcessFlowDetailSaveOrUpdateParam {

    /** 主键 */
    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "id不能为空")
    private String id;

    /** 坐标信息 */
    @Schema(description = "坐标信息")
    private String cells;

    /** 流程明细 */
    @Schema(description = "流程明细")
    private List<ProcessFlowDetailAddParam> details;

}
