package vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.entity.BizEquipmentBasicInfo;

@Getter
@Setter
public class EquipmentStatusInfoVO extends BizEquipmentBasicInfo {
    @Schema(description = "检验状态 0:已检 1:未检")
    private Integer inspectionStatus;
}
