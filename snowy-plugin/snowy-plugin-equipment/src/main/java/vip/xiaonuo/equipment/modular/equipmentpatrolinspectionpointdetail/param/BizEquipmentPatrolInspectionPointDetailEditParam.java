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
package vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpointdetail.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 设备巡检点巡检详情编辑参数
 *
 * @author wsx
 * @date  2024/12/28 13:52
 **/
@Getter
@Setter
public class BizEquipmentPatrolInspectionPointDetailEditParam {

    /** 主键 */
    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "id不能为空")
    private String id;

    /** 巡检点ID */
    @Schema(description = "巡检点ID")
    private String pointId;

    /** 巡检项目 */
    @Schema(description = "巡检项目")
    private String itemName;

    /** 检查方式 */
    @Schema(description = "检查方式")
    private String inspectionWay;

    /** 检查工具 */
    @Schema(description = "检查工具")
    private String inspectionTool;

    /** 是否必检(0:不必 1:必须) */
    @Schema(description = "是否必检(0:不必 1:必须)")
    private Integer isMustInspection;

    /** 备注 */
    @Schema(description = "备注")
    private String remark;

    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;

}
