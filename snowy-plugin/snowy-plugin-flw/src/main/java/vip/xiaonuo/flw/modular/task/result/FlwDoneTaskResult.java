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
package vip.xiaonuo.flw.modular.task.result;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/**
 * 已办任务结果
 *
 * @author xuyuxiang
 * @date 2022/5/22 16:19
 */
@Getter
@Setter
public class FlwDoneTaskResult {

    /** 任务id */
    @Schema(description = "任务id")
    private String id;

    /** 租户id */
    @Schema(description = "租户id")
    private String tenantId;

    /** 流程实例id */
    @Schema(description = "流程实例id")
    private String processInstanceId;

    /** 流水号 */
    @Schema(description = "流水号")
    private String sn;

    /** 标题 */
    @Schema(description = "标题")
    private String title;

    /** 摘要 */
    @Schema(description = "摘要")
    private String abstractTitle;

    /** 流程定义id */
    @Schema(description = "流程定义id")
    private String processDefinitionId;

    /** 办理节点id */
    @Schema(description = "办理节点id")
    private String doneActivityId;

    /** 办理节点名称 */
    @Schema(description = "办理节点名称")
    private String doneActivityName;

    /** 办理时间 */
    @Schema(description = "办理时间")
    private String doneTime;

    /** 发起人id */
    @Schema(description = "发起人id")
    private String initiator;

    /** 发起人姓名 */
    @Schema(description = "发起人姓名")
    private String initiatorName;

    /** 发起人组织id */
    @Schema(description = "发起人组织id")
    private String initiatorOrgId;

    /** 发起人组织名称 */
    @Schema(description = "发起人组织名称")
    private String initiatorOrgName;

    /** 发起人职位id */
    @Schema(description = "发起人职位id")
    private String initiatorPositionId;

    /** 发起人职位名称 */
    @Schema(description = "发起人职位名称")
    private String initiatorPositionName;

    /** 发起时间 */
    @Schema(description = "发起时间")
    private String initiatorTime;

    /** 状态值 */
    @Schema(description = "状态值")
    private String stateText;

    /** 状态码 */
    @Schema(description = "状态码")
    private String stateCode;
}
