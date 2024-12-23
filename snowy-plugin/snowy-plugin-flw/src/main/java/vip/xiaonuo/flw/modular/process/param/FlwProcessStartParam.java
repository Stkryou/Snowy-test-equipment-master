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
package vip.xiaonuo.flw.modular.process.param;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

/**
 * 流程启动参数
 *
 * @author xuyuxiang
 * @date 2022/8/1 10:36
 */
@Getter
@Setter
public class FlwProcessStartParam {

    /** 模型id */
    @Schema(description = "模型id", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "modelId不能为空")
    private String modelId;

    /** 填写的数据 */
    @Schema(description = "填写的数据")
    private String dataJson;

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

    /** 启动时自选节点选择数据 */
    @Schema(description = "启动时自选节点选择数据")
    private String initiatorSelectData;
}
