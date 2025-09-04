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
package vip.xiaonuo.equipment.modular.equipmentspotinspectionschedule.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 设备点检计划表编辑参数
 *
 * @author anran
 * @date  2025/08/30 13:53
 **/
@Getter
@Setter
public class EquipmentSpotInspectionScheduleEditParam {

    /** 主键 */
    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "id不能为空")
    private String id;

    /** 计划编号 */
    @Schema(description = "计划编号")
    private String scheduleNumber;

    /** 计划名称 */
    @Schema(description = "计划名称")
    private String scheduleName;

    /** 状态(0:未启用 1:启用) */
    @Schema(description = "状态(0:未启用 1:启用)")
    private Integer status;

    /** 计划截止时间 */
    @Schema(description = "计划截止时间")
    private Date scheduleDeadline;

    /** 执行周期(天) */
    @Schema(description = "执行周期(天)")
    private Integer executionCycle;

    /** 点检班组 */
    @Schema(description = "点检班组")
    private String spotInspectionClass;

    /** 点检点列表 */
    @Schema(description = "点检点列表")
    private List<String> pointIdList;

    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;

}
