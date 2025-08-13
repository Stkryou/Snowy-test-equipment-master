package vip.xiaonuo.biz.modular.flowrlzyrzsqb.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/**
 * 工作流-人力资源-入职申请表导出参数
 *
 * @author gouyu
 * @date  2025/08/13 16:68
 **/
@Getter
@Setter
public class BizFlowRlzyRzsqbExportParam {

    /** 姓名 */
    @Schema(description = "姓名")
    private String xm;

    /** 工种 */
    @Schema(description = "工种")
    private String gz;

}
