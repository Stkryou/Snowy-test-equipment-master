
package vip.xiaonuo.biz.modular.appversion.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * APP版本表添加参数
 *
 * @author yong
 * @date  2024/10/04 14:12
 **/
@Getter
@Setter
public class AppVersionAddParam {

    /** 版本号 */
    @Schema(description = "版本号")
    private Integer versionNo;

    /** 文件路径 */
    @Schema(description = "文件路径")
    private String fileUrl;

}
