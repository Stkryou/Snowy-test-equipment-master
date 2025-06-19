package vip.xiaonuo.biz.modular.user.param;

import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class BizUserLeaveParam {
    /** id */
    @Schema(description = "id")
    @NotBlank(message = "id不能为空")
    private String id;

    /** 离职日期 */
    @Schema(description = "离职日期")
    private Date leaveDate;

    /** 离职原因 */
    @Schema(description = "离职原因")
    private String leaveReason;

    /** 用户状态 */
    @Schema(description = "用户状态")
    private String userStatus;

    /** 工作状态 */
    @Schema(description = "工作状态(在职/离职)")
    private String workStatus;


}
