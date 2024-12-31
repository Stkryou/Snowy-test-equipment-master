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
package vip.xiaonuo.flw.modular.agent.param;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

/**
 * 流程委托编辑参数
 *
 * @author yubaoshan
 * @date  2024/07/26 22:26
 **/
@Getter
@Setter
public class FlwAgentEditParam {

    /** 主键 */
    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "id不能为空")
    private String id;

    /** 受托人 */
    @Schema(description = "受托人", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "agentUser不能为空")
    private String agentUser;

    /** 委托流程 */
    @Schema(description = "委托流程", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "process不能为空")
    private String process;

    /** 开始时间 */
    @Schema(description = "开始时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "startTime不能为空")
    private String startTime;

    /** 结束时间 */
    @Schema(description = "结束时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "endTime不能为空")
    private String endTime;

    /** 原因 */
    @Schema(description = "原因")
    private String cause;

}
