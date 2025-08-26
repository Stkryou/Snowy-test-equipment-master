package vip.xiaonuo.equipment.modular.workwearledger.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WorkwearReturnParam {
    /**
     * 工装ID
     */
    @Schema(description = "工装ID")
    private String workwearId;

    /**
     * 出库人名字
     */
    @Schema(description = "出库人名字")
    private String outClerkName;

    /**
     * 出库编号
     */
    @Schema(description = "出库编号")
    private String number;

    /**
     * 归还数量
     */
    @Schema(description = "归还数量")
    private Integer returnCount;
}
