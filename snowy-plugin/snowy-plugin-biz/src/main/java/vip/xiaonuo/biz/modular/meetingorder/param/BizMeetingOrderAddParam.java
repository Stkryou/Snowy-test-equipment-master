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
package vip.xiaonuo.biz.modular.meetingorder.param;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;
import vip.xiaonuo.biz.modular.oafile.entity.BizOAFile;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 会议预约管理添加参数
 *
 * @author wsx
 * @date  2025/02/14 14:41
 **/
@Getter
@Setter
public class BizMeetingOrderAddParam {

    /** 会议室ID */
    @Schema(description = "会议室ID")
    private String roomId;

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
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date meetingStartTime;

    /** 会议结束时间 */
    @Schema(description = "会议结束时间")
    private Date meetingEndTime;

    /** 是否进行通知(0:不通知 1:通知) */
    @Schema(description = "是否进行通知(0:不通知 1:通知)")
    private Integer inform;

    /** 通知内容 */
    @Schema(description = "通知内容")
    private String informContent;

    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;

    @Schema(description = "参会人员")
    @TableField(exist = false)
    private List<String> userIds;

    @Schema(description = "会议材料")
    @TableField(exist = false)
    private List<BizOAFile> meetingFiles;

    @Schema(description = "开始时间")
    @TableField(exist = false)
    private String startTime;

    @Schema(description = "结束时间")
    @TableField(exist = false)
    private String endTime;

    @Schema(description = "议预约状态(0:撤销 1:正常）")
    private Integer meetingOrderStatus;

}
