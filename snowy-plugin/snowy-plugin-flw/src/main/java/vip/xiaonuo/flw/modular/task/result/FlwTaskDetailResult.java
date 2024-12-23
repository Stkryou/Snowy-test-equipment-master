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

import java.util.List;

/**
 * 任务详情结果
 *
 * @author xuyuxiang
 * @date 2022/8/23 15:09
 **/
@Getter
@Setter
public class FlwTaskDetailResult {

    /** 模型id */
    @Schema(description = "模型id")
    private String modelId;

    /** 任务id */
    @Schema(description = "任务id")
    private String taskId;

    /** 流程实例id */
    @Schema(description = "流程实例id")
    private String processInstanceId;

    /** 流程定义key */
    @Schema(description = "流程定义key")
    private String taskDefinitionKey;

    /** 表单类型 */
    @Schema(description = "表单类型")
    private String formType;

    /** 写入数据表 */
    @Schema(description = "写入数据表")
    private String writeDataTable;

    /** 模型信息 */
    @Schema(description = "模型信息")
    private String initiatorModelJson;

    /** 表单信息 */
    @Schema(description = "表单信息")
    private String initiatorFormJson;

    /** 填写数据 */
    @Schema(description = "填写数据")
    private String initiatorDataJson;

    /** 状态值 */
    @Schema(description = "状态值")
    private String stateText;

    /** 状态码 */
    @Schema(description = "状态码")
    private String stateCode;

    /** 审批记录 */
    @Schema(description = "审批记录")
    private List<FlwProcessComment> commentList;

    /**
     * 审批记录类
     *
     * @author xuyuxiang
     * @date 2022/8/23 15:48
     **/
    @Getter
    @Setter
    public static class FlwProcessComment {

        /** 任务id */
        @Schema(description = "任务id")
        private String taskId;

        /** 任务名称 */
        @Schema(description = "任务名称")
        private String taskName;

        /** 活动节点id */
        @Schema(description = "活动节点id")
        private String activityId;

        /** 用户id */
        @Schema(description = "用户id")
        private String userId;

        /** 用户名称 */
        @Schema(description = "用户名称")
        private String userName;

        /** 审批操作类型 */
        @Schema(description = "审批操作类型")
        private String operateType;

        /** 审批操作文字 */
        @Schema(description = "审批操作文字")
        private String operateText;

        /** 审批意见 */
        @Schema(description = "审批意见")
        private String comment;

        /** 审批时间 */
        @Schema(description = "审批时间")
        private String approveTime;

        /** 审批附件 */
        @Schema(description = "审批附件")
        private List<FlwTaskAttachmentResult> attachmentList;
    }
}
