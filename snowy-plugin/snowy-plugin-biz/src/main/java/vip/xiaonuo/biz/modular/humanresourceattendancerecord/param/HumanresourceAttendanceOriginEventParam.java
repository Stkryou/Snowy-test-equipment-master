package vip.xiaonuo.biz.modular.humanresourceattendancerecord.param;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;

import java.util.Date;

@Getter
public class HumanresourceAttendanceOriginEventParam {
    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 厂区 */
    @Schema(description = "厂区")
    private String areaName;

    /** 姓名 */
    @Schema(description = "姓名")
    @JsonProperty("name")
    private String name;

    /** 人员编号 */
    @Schema(description = "人员编号")
    private String pin;


    /** 部门 */
    @Schema(description = "部门")
    private String deptName;

    /** 打卡时间 */
    @Schema(description = "打卡时间")
    private Date eventTime;

    /** 租户ID */
    @Schema(description = "租户ID")
    private String tenantId;

    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;

    /** 创建时间 */
    @Schema(description = "创建时间")
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /** 更新时间 */
    @Schema(description = "更新时间")
    @TableField(fill = FieldFill.UPDATE)
    private Date updateTime;
}
