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
package vip.xiaonuo.biz.modular.meetingroom.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.meetingorder.entity.BizMeetingOrder;

import java.math.BigDecimal;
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
@TableName("BIZ_MEETING_ROOM")
public class BizMeetingRoom {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 租户id */
    @Schema(description = "租户id")
    private String tenantId;

    /** 会议室名称 */
    @Schema(description = "会议室名称")
    private String mtName;

    /** 会议室容纳人数 */
    @Schema(description = "会议室容纳人数")
    private Integer mtPeoplenum;

    /** 会议室地址 */
    @Schema(description = "会议室地址")
    private String mtAddress;

    /** 会议室设备 */
    @Schema(description = "会议室设备")
    private String mtFacility;

    /** 会议室描述 */
    @Schema(description = "会议室描述")
    private String mtDes;

    /** 会议室状态(0;未启用 1:启用) */
    @Schema(description = "会议室状态(0;未启用 1:启用)")
    private Integer mtStatus;

    /** 排序 */
    @Schema(description = "排序")
    private Integer mtOrderby;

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

    @Schema(description = "预约记录")
    @TableField(exist = false)
    private List<BizMeetingOrder> bizMeetingOrderList;

    /** 会议室使用状态(0;空闲 1:使用中) */
    @Schema(description = "会议室使用状态(0;空闲 1:使用中)")
    private Boolean mtUsed;
}
