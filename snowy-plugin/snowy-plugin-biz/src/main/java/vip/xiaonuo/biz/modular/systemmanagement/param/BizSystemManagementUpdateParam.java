package vip.xiaonuo.biz.modular.systemmanagement.param;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BizSystemManagementUpdateParam {

    /** 主键 */
    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "id不能为空")
    private String id;


    /** 当前状态 */
    @Schema(description = "当前状态")
    private String currentState;
}
