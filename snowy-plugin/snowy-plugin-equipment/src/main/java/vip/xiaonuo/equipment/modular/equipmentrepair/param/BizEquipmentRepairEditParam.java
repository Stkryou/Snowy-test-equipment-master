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
package vip.xiaonuo.equipment.modular.equipmentrepair.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import vip.xiaonuo.equipment.modular.equipmentfile.param.BizEquipmentFileAddParam;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 设备维修编辑参数
 *
 * @author wsx
 * @date  2025/01/03 13:45
 **/
@Getter
@Setter
public class BizEquipmentRepairEditParam {

    /** 主键 */
    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "id不能为空")
    private String id;

    /** 状态 */
    @Schema(description = "状态(0:待维修 1:维修中 2:已验收 3:暂停)")
    private Integer repairStatus;

    /** 维修优先级 */
    @Schema(description = "维修优先级")
    private Integer repairPriority;

    /** 报修人 */
    @Schema(description = "报修人")
    private String repairPersonId;

    /** 手机号 */
    @Schema(description = "手机号")
    private String phoneNumber;

    /** 约定时间 */
    @Schema(description = "约定时间")
    private Date appointeTime;

    /** 维修类型 */
    @Schema(description = "维修类型")
    private String repairType;

    /** 问题描述 */
    @Schema(description = "问题描述")
    private String breakDownDescription;

    @Schema(description = "维修班组Id")
    private String repairClassId;
    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;

    /** 设备名称 */
    @Schema(description = "维修照片")
    private List<BizEquipmentFileAddParam> equipmentFileAddParamList;
    /** 设备列表 */
    @Schema(description = "设备集合")
    private List<String> equipmentIds;

}
