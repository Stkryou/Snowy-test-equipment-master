/*
 * Copyright [2022] [https://www.xiaonuo.vip]
 *
 * Snowy采用APACHE LICENSE 2.0开源协议，您在使用过程中，需要注意以下几点：
 *
 * 1.请不要删除和修改根目录下的LICENSE文件。
 * 2.请不要删除和修改Snowy源码头部的版权声明。
 * 3.本项目代码可免费商业使用，商业使用请保留源码和相关描述文件的项目出处，作者声明等。
 * 4.分发源码时候，请注明软件出处 https://www.xiaonuo.vip
 * 5.不可二次分发开源参与同类竞品，如有想法可联系团队xiaonuobase@qq.com商议合作。
 * 6.若您的项目无法满足以上几点，需要更多功能代码，获取Snowy商业授权许可，请在官网购买授权，地址为 https://www.xiaonuo.vip
 */
package vip.xiaonuo.biz.modular.humanresourceattendancerecord.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 人事管理-考勤记录表实体
 *
 * @author zhangp
 * @date  2025/06/05 08:51
 **/
@Getter
@Setter
@TableName("BIZ_HUMANRESOURCE_ATTENDANCE_RECORD")
public class HumanresourceAttendanceRecord {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 厂区 */
    @Schema(description = "厂区")
    private String factory;

    /** 姓名 */
    @Schema(description = "姓名")
    private String name;

    /** 人员编号 */
    @Schema(description = "人员编号")
    private String personnelNo;

    /** 岗位 */
    @Schema(description = "岗位")
    private String position;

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

    /** 考勤计算时间 */
    @Schema(description = "考勤计算时间")
    private Date attendanceCalcTime;

    /** 年假时长规则 */
    @Schema(description = "年假时长规则")
    private String annualLeaveRule;

    /** 考勤时段 */
    @Schema(description = "考勤时段")
    private String attendancePeriod;

    /** 打卡次数 */
    @Schema(description = "打卡次数")
    private Integer punchCount;

    /** 假种名称 */
    @Schema(description = "假种名称")
    private String leaveTypeName;

    /** 应出勤天数 */
    @Schema(description = "应出勤天数")
    private Integer shouldAttendanceDays;

    /** 实际出勤天数 */
    @Schema(description = "实际出勤天数")
    private Integer actualAttendanceDays;

    /** 应签次数 */
    @Schema(description = "应签次数")
    private Integer shouldSignCount;

    /** 实签次数 */
    @Schema(description = "实签次数")
    private Integer actualSignCount;

    /** 欠签次数 */
    @Schema(description = "欠签次数")
    private Integer missingSignCount;

    /** 未签到时间 */
    @Schema(description = "未签到时间")
    private String missSignTime;

    /** 迟到次数 */
    @Schema(description = "迟到次数")
    private Integer lateCount;

    /** 早退次数 */
    @Schema(description = "早退次数")
    private Integer leaveEarlyCount;

    /** 旷工时间（天） */
    @Schema(description = "旷工时间（天）")
    private BigDecimal absentDays;

    /** 请假时间（天） */
    @Schema(description = "请假时间（天）")
    private BigDecimal leaveDays;

    /** 加班时间（天） */
    @Schema(description = "加班时间（天）")
    private BigDecimal overtimeDays;

    /** 备注 */
    @Schema(description = "备注")
    private String remark;

    /** 考勤日期 */
    @Schema(description = "考勤日期")
    private Date attendanceDate;

    /** 状态(正常|迟到|早退|缺勤|请假|休假) */
    @Schema(description = "状态(正常|迟到|早退|缺勤|请假|休假)")
    private String status;

    /** 租户ID */
    @Schema(description = "租户ID")
    private String tenantId;

    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;

    /** 删除标志 */
    @Schema(description = "删除标志")
    @TableLogic
    @TableField(fill = FieldFill.INSERT)
    private String deleteFlag;

    /** 创建时间 */
    @Schema(description = "创建时间")
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /** 创建用户 */
    @Schema(description = "创建用户")
    @TableField(fill = FieldFill.INSERT)
    private String createUser;

    /** 更新时间 */
    @Schema(description = "更新时间")
    @TableField(fill = FieldFill.UPDATE)
    private Date updateTime;

    /** 更新用户 */
    @Schema(description = "更新用户")
    @TableField(fill = FieldFill.UPDATE)
    private String updateUser;
}
