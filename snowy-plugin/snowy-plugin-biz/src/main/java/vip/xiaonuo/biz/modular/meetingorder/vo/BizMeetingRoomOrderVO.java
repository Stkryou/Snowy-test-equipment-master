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
package vip.xiaonuo.biz.modular.meetingorder.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import com.fhs.core.trans.vo.TransPojo;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.meetingroom.entity.BizMeetingRoom;
import vip.xiaonuo.biz.modular.oafile.entity.BizOAFile;

import java.util.Date;
import java.util.List;

/**
 * 会议室管理实体
 *
 * @author wsx
 * @date  2025/02/14 14:32
 **/
@Getter
@Setter
public class BizMeetingRoomOrderVO implements TransPojo {

    /** 主键 */
    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "id不能为空")
    private String id;

    /** 会议室ID */
    @Schema(description = "会议室ID")
    @Trans(type = TransType.SIMPLE, target = BizMeetingRoom.class, fields = "mtName", alias = "roomId", ref = "rootName")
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
    private List<String> userIds;

    @Schema(description = "会议材料")
    private List<BizOAFile> meetingFiles;


    @Schema(description = "议预约状态(0:撤销 1:正常）")
    private Integer meetingOrderStatus;

    @Schema(description = "会议号")
    private String meetingNo;


    /** 会议室名称 */
    @Schema(description = "会议室名称")
    private String rootName;

    /** 创建人id */
    @Schema(description = "创建人id")
    @Trans(type = TransType.RPC, targetClassName = "vip.xiaonuo.sys.modular.user.entity.SysUser", fields = "name", alias = "createUser", ref = "createUserName")
    private String createUser;

    /** 创建人 */
    @Schema(description = "创建人")
    private String createUserName;

    @Schema(description = "参会人员")
    private String participants;
}
