package vip.xiaonuo.equipment.modular.workwearout.param;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class WorkwearOutCollectionParam {

    /** 工装编码 */
    @Schema(description = "工装编码")
    private String number;

    /** 工装名称 */
    @Schema(description = "工装名称")
    private String name;

    /** 出库人姓名 */
    @Schema(description = "出库人姓名")
    private String outClerkName;

    /** 尺码规格 */
    @Schema(description = "尺码规格")
    private String specification;

    /** 创建时间 */
    @Schema(description = "创建时间")
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;
}
