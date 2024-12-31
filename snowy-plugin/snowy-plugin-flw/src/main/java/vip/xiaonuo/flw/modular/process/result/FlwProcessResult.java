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
package vip.xiaonuo.flw.modular.process.result;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/**
 * 流程结果
 *
 * @author xuyuxiang
 * @date 2022/5/11 15:51
 **/
@Getter
@Setter
public class FlwProcessResult {

    /** id */
    @Schema(description = "id")
    private String id;

    /** 流水号 */
    @Schema(description = "流水号")
    private String sn;

    /** 标题 */
    @Schema(description = "标题")
    private String title;

    /** 摘要 */
    @Schema(description = "摘要")
    private String abstractTitle;

    /** 业务主键 */
    @Schema(description = "业务主键")
    private String businessKey;

    /** 流程定义id */
    @Schema(description = "流程定义id")
    private String processDefinitionId;

    /** 流程定义名称 */
    @Schema(description = "流程定义名称")
    private String processDefinitionName;

    /** 流程定义版本 */
    @Schema(description = "流程定义版本")
    private String processDefinitionVersion;

    /** 发起时间 */
    @Schema(description = "发起时间")
    private String startTime;

    /** 结束时间 */
    @Schema(description = "结束时间")
    private String endTime;

    /** 耗时 */
    @Schema(description = "耗时")
    private String durationInfo;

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

    /** 当前节点名称集合 */
    @Schema(description = "当前节点名称集合")
    private String currentActivityNames;

    /** 当前节点id集合 */
    @Schema(description = "当前节点id集合")
    private String currentActivityIds;

    /** 当前办理人 */
    @Schema(description = "当前办理人")
    private String assignees;

    /** 状态值 */
    @Schema(description = "状态值")
    private String stateText;

    /** 状态码 */
    @Schema(description = "状态码")
    private String stateCode;
}
