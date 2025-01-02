package vip.xiaonuo.equipment.modular.equipmentbasicinfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EquipmentBasicInfoVO {
    @Schema(description = "id")
    private String Id;
    @Schema(description = "设备编号")
    private String equipmentNumber;
    @Schema(description = "设备名称")
    private String equipmentName;
}
