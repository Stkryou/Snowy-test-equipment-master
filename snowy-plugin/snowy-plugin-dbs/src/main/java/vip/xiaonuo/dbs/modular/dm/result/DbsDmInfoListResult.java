package vip.xiaonuo.dbs.modular.dm.result;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author 每天一点
 */
@Data
@Accessors(chain = true)
public class DbsDmInfoListResult {

    /** id */
    @Schema(description = "id")
    private String id;

    /** 名称 */
    @Schema(description = "名称")
    private String poolName;

    /** 驱动名称 */
    @Schema(description = "驱动名称")
    private String driverName;
}
