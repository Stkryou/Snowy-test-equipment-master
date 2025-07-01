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
package vip.xiaonuo.equipment.modular.equipmentsensorinfo.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 设备管理-传感器编辑参数
 *
 * @author zhangp
 * @date  2025/06/24 09:22
 **/
@Getter
@Setter
public class BizEquipmentSensorInfoEditParam {

    /** 主键 */
    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "id不能为空")
    private String id;

    /** 传感器编号 */
    @Schema(description = "传感器编号")
    private String number;

    /** 传感器名称 */
    @Schema(description = "传感器名称")
    private String name;

    /** 运行状态 */
    @Schema(description = "运行状态")
    private String status;

    /** 数值 */
    @Schema(description = "数值")
    private String value;

    /** 数值范围 */
    @Schema(description = "数值范围")
    private String valueRange;

    /** 采集时间 */
    @Schema(description = "采集时间")
    private Date collectionTime;

    /** 传感器类型 */
    @Schema(description = "传感器类型")
    private String type;

    /** 数据是否异常 */
    @Schema(description = "数据是否异常")
    private Boolean isExcpetion;

}
