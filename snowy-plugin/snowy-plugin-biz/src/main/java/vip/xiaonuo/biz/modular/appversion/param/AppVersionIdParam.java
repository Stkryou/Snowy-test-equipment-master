
package vip.xiaonuo.biz.modular.appversion.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;

/**
 * APP版本表Id参数
 *
 * @author yong
 * @date  2024/10/04 14:12
 **/
@Getter
@Setter
public class AppVersionIdParam {

    /** ID */
    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "id不能为空")
    private String id;
}
