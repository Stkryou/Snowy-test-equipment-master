package vip.xiaonuo.biz.modular.oaattendance.vo;

import com.baomidou.mybatisplus.annotation.TableId;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import com.fhs.core.trans.vo.TransPojo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Date;

@Getter
@Setter
public class BizOaAttendanceVO implements TransPojo {
    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 用户Id */
    @Schema(description = "用户Id")
    @Trans(type = TransType.RPC, targetClassName = "vip.xiaonuo.sys.modular.user.entity.SysUser", fields = "name")
    private String userId;

    /** 考勤类型(0:正常打卡 1;调休 2:请假 3:外勤) */
    @Schema(description = "考勤类型(0:正常打卡 1;调休 2:请假 3:外勤)")
    private Integer attendanceType;

    /** 考勤日期 */
    @Schema(description = "考勤日期")
    private LocalDate attendanceDate;

    /** 打卡类型(0:晨间 1:晚间) */
    @Schema(description = "打卡类型(0:晨间 1:晚间)")
    private Integer recordType;

    /** 打卡时间 */
    @Schema(description = "打卡时间")
    private Date clockTime;

    /** 补卡标记 */
    @Schema(description = "补卡标记")
    private Integer supplementCardFlag;

    /** 迟到标记 */
    @Schema(description = "迟到标记")
    private Integer lateFlag;

    /** 打卡地址 */
    @Schema(description = "打卡地址")
    private String clockAddress;
}
