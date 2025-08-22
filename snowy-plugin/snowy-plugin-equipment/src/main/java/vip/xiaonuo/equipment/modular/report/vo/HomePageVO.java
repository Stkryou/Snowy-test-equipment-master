package vip.xiaonuo.equipment.modular.report.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jdk.dynalink.linker.LinkerServices;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.entity.BizEquipmentInspectionTask;
import vip.xiaonuo.equipment.modular.equipmentrepair.entity.BizEquipmentRepair;

import java.util.HashMap;
import java.util.List;

@Getter
@Setter
public class HomePageVO {

    @Schema(description = "设备总数")
    private Long equipmentNum;
    @Schema(description = "待点检数量")
    private Long pointCheckNum;
    @Schema(description = "待维修数量")
    private Long repairNum;
    @Schema(description = "待处理工单数量")
    private Long workOrderNum;
    @Schema(description = "待处理报修数量")
    private Long repairReportNum;
    @Schema(description = "维修中设备数量")
    private Long repairingNum;
    @Schema(description = "已维修设备数量")
    private Long repairFinishedNum;

    @Schema(description = "维修工时")
    private HashMap<String,Object> repairHour;

    @Schema(description = "故障排行")
    private List<HashMap<String,Object>> faultRank;

    @Schema(description = "维修记录")
    private List<BizEquipmentRepair> repairRecordList;

    @Schema(description = "超期任务列表")
    private List<BizEquipmentInspectionTask> overTimeTaskList;

    @Schema(description = "点巡检结果列表")
    List<HashMap<String,Object>> SpotRank;

}
