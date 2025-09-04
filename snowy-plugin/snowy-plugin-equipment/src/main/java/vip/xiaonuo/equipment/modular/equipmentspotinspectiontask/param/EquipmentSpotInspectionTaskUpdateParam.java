package vip.xiaonuo.equipment.modular.equipmentspotinspectiontask.param;

import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class EquipmentSpotInspectionTaskUpdateParam {


    /** 主键 */
    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<String> ids;

    /** 任务状态(0:待开始 1:进行中 2:完成 3:作废) */
    @Schema(description = "任务状态(0:待开始 1:进行中 2:完成 3:作废)")
    @NotNull(message = "任务状态不能为空")
    private Integer taskStatus;
}
