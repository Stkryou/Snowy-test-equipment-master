package vip.xiaonuo.biz.modular.humanresourceattendancerecord.param;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
public class HumanresourceAttendanceEventParam {
    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 厂区 */
    @Schema(description = "厂区")
    private String factory;

    /** 姓名 */
    @Schema(description = "姓名")
    @JsonProperty("name")
    private String name;

    /** 人员编号 */
    @Schema(description = "人员编号")
    private String personnelNo;


    /** 部门 */
    @Schema(description = "部门")
    private String department;

    /** 打卡时间 */
    @Schema(description = "打卡时间")
    private Date punchTime;

    /** 考勤区域 */
    @Schema(description = "考勤区域")
    private String attendanceArea;

    /** 部门名称 */
    @Schema(description = "部门名称")
    private String departmentName;


    /** 考勤日期 */
    @Schema(description = "考勤日期")
    private Date attendanceDate;

    /** 状态(正常|迟到|早退|缺勤|请假|休假) */
//    @Schema(description = "状态(正常|迟到|早退|缺勤|请假|休假)")
//    private String status;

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
