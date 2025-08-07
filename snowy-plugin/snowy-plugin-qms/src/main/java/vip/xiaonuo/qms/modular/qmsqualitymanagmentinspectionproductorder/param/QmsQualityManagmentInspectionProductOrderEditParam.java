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
package vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;

import java.util.Date;

/**
 * 质检产品工单编辑参数
 *
 * @author zhangp
 * @date  2025/03/26 14:35
 **/
@Getter
@Setter
public class QmsQualityManagmentInspectionProductOrderEditParam {

    /** 主键 */
    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "id不能为空")
    private String id;

    /** 生产任务名称 */
    @Schema(description = "生产任务名称")
    private String taskCode;

    /** 产品编码 */
    @Schema(description = "产品编码")
    private String productNumber;

    /** 产品名称 */
    @Schema(description = "产品名称")
    private String productName;

    /** 规格型号 */
    @Schema(description = "规格型号")
    private String productSpecification;

    /** 生产线 */
    @Schema(description = "生产线")
    private Integer productLine;

    /** 计划数 */
    @Schema(description = "计划数")
    private Integer plannedQuantity;

    /** 生产状态 */
    @Schema(description = "生产状态")
    private String taskState;

    /** 计划生产时间 */
    @Schema(description = "计划生产时间")
    private Date planProductionTime;

    /** 计划完成时间 */
    @Schema(description = "计划完成时间")
    private Date planCompleteTime;

    /** 产出数 */
//    @Schema(description = "产出数")
//    private Integer outputQuantity;
//
//    /** 报废数 */
//    @Schema(description = "报废数")
//    private Integer scrapQusntity;
//
//    /** 返修数 */
//    @Schema(description = "返修数")
//    private Integer calledQuantity;
//
//    /** 工艺ID */
//    @Schema(description = "工艺ID")
//    private String processId;
//
//    /** 工艺名称 */
//    @Schema(description = "工艺名称")
//    private String processName;
//
    /** 模板ID */
    @Schema(description = "模板ID")
    private String modelId;
//
//    /** 扩展信息 */
//    @Schema(description = "扩展信息")
//    private String extJson;

}
