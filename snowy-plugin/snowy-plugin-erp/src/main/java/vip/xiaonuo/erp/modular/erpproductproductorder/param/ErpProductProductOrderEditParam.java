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
package vip.xiaonuo.erp.modular.erpproductproductorder.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * EPR生产管理生产工单表编辑参数
 *
 * @author zhangp
 * @date  2025/04/28 17:37
 **/
@Getter
@Setter
public class ErpProductProductOrderEditParam {

    /** 主键 */
    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "id不能为空")
    private String id;

    /** 生产工单编号 */
    @Schema(description = "生产工单编号")
    private String workOrderNumber;

    /** 生产工单名称 */
    @Schema(description = "生产工单名称")
    private String workOrderName;

    /** 生产班组 */
    @Schema(description = "生产班组")
    private String team;

    /** 工单开始日期 */
    @Schema(description = "工单开始日期")
    private Date startDate;

    /** 工单完工日期 */
    @Schema(description = "工单完工日期")
    private Date endDate;

    /** 工单状态 */
    @Schema(description = "工单状态")
    private String state;

    /** 产成品批次号 */
    @Schema(description = "产成品批次号")
    private String productBillCode;

    /** 生产计划ID */
    @Schema(description = "生产计划ID")
    private String productionPlanId;

}
