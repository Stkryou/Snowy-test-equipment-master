package vip.xiaonuo.equipment.modular.equipmentmaintenance.param;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class BizEquipmentMaintenanceContentsExportParam {


    /** 保养项目 */
    @Schema(description = "保养项目")
    @ExcelProperty(value = "保养项目")
    private String maintenanceProject;

    /** 扩展信息 */
    @Schema(description = "扩展信息")
    @ExcelProperty(value = "备注")
    private String extJson;

}
