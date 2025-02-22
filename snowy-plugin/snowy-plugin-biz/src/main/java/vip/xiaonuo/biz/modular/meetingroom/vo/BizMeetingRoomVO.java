package vip.xiaonuo.biz.modular.meetingroom.vo;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Date;
import java.util.List;

/**
 * \* Created with IntelliJ IDEA.
 * \* User: Landy
 * \* Date: 2025/2/17
 * \* Time: 18:08
 * \* To change this template use File | Settings | File Templates.
 * \* Description:
 * \
 */
@Getter
@Setter
@ToString
public class BizMeetingRoomVO {

    @Schema(description = "id")
    private String id;

    /** 会议室名称 */
    @Schema(description = "会议室名称")
    private String mtName;

    /** 容纳人数 */
    @Schema(description = "容纳人数")
    private Integer mtPeoplenum;


    private List<Week> week;

    @Getter
    @Setter
    public static class Week{
      private String date;
      private List<OrderList> am;
      private List<OrderList> pm;
      private List<OrderList> all;
      private Boolean can_reser;

    }

    @Getter
    @Setter
    public static class OrderList {
    @Schema(description = "会议号id")
    private String id;

    @Schema(description = "会议号")
    private String meetingNo;

    /** 时间段(AM:上午 PM:下午 ALL:全天) */
    @Schema(description = "时间段(AM:上午 PM:下午 ALL:全天)")
    private String timePeriod;

    /** 会议主题 */
    @Schema(description = "会议主题")
    private String meetingSubject;

    /** 会议内容 */
    @Schema(description = "会议内容")
    private String meetingContent;

    /** 会议开始时间 */
    @Schema(description = "会议开始时间")
    private Date meetingStartTime;

    /** 会议结束时间 */
    @Schema(description = "会议结束时间")
    private Date meetingEndTime;

    @Schema(description = "参会人员")
    private String participants;

    }
}
