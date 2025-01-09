package vip.xiaonuo.equipment.modular.equipmentresult.vo;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.common.pojo.CommonEntity;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.vo.EquipmentBasicInfoVO;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.entity.BizEquipmentPatrolInspectionPoint;
import vip.xiaonuo.equipment.modular.equipmentresultdetail.entity.BizEquipmentResultDetail;

import java.util.Date;
import java.util.List;

@Getter
@Setter
public class BizEquipmentResultVO extends CommonEntity {
    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 任务ID */
    @Schema(description = "任务ID")
    private String taskId;

    @Schema(description = "点位Id")
    private String pointId;

    @Schema(description = "点位名称")
    private String pointName;

    @Schema(description = "设备Id")
    private String equipmentId;

    @Schema(description = "设备名称")
    private String equipmentIdName;

    /** 巡检人 */
    @Schema(description = "巡检Id")
    @Trans(type = TransType.RPC, targetClassName = "vip.xiaonuo.sys.modular.user.entity.SysUser", fields = "name", alias = "userId", ref = "userName")
    private String userId;

    /** 巡检人 */
    @Schema(description = "巡检人")
    private String userName;

    /** 巡检时间 */
    @Schema(description = "巡检时间")
    private Date inspectionTime;


    /** 巡检点结果(0:异常 1:正常) */
    @Schema(description = "巡检点结果(0:异常 1:正常)")
    private Integer pointResult;

    /** 备注 */
    @Schema(description = "备注")
    private String remark;

    @Schema(description = "结果详情")
    private List<BizEquipmentResultDetail> bizEquipmentResultDetailList;



}
