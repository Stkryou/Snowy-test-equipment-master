package vip.xiaonuo.biz.modular.systemmanagement.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class BizSystemManagementUserParam {

    /** 姓名 */
    @Schema(description = "姓名")
    private String name;

    /** 职位 */
    @Schema(description = "职位")
    private String positionName;
}
