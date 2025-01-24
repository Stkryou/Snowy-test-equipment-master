
package vip.xiaonuo.biz.modular.appversion.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.Date;

/**
 * APP版本表实体
 *
 * @author yong
 * @date  2024/10/04 14:12
 **/
@Getter
@Setter
@TableName("TJY_APP_VERSION")
public class AppVersion {

    /** ID */
    @TableId
    @Schema(description = "ID")
    private String id;

    /** 版本号 */
    @Schema(description = "版本号")
    private Integer versionNo;

    /** 文件路径 */
    @Schema(description = "文件路径")
    private String fileUrl;

    /** 删除标志 */
    @Schema(description = "删除标志")
    @TableLogic
    @TableField(fill = FieldFill.INSERT)
    private String deleteFlag;

    /** 创建时间 */
    @Schema(description = "创建时间")
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /** 创建人 */
    @Schema(description = "创建人")
    @TableField(fill = FieldFill.INSERT)
    private String createUser;

    /** 更新时间 */
    @Schema(description = "更新时间")
    @TableField(fill = FieldFill.UPDATE)
    private Date updateTime;

    /** 更新人 */
    @Schema(description = "更新人")
    @TableField(fill = FieldFill.UPDATE)
    private String updateUser;
}
