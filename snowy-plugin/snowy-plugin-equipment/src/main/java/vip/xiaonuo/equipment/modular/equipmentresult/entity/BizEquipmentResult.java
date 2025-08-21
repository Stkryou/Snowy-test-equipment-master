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
package vip.xiaonuo.equipment.modular.equipmentresult.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.common.pojo.CommonEntity;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.entity.BizEquipmentBasicInfo;
import vip.xiaonuo.equipment.modular.equipmentresultdetail.entity.BizEquipmentResultDetail;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 检查结果实体
 *
 * @author wsx
 * @date  2024/12/28 13:53
 **/
@Getter
@Setter
@TableName("BIZ_EQUIPMENT_RESULT")
public class BizEquipmentResult extends CommonEntity {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 任务ID */
    @Schema(description = "任务ID")
    private String taskId;

    @Schema(description = "点位Id")
    private String pointId;

    @Schema(description = "设备Id")
    @Trans(type = TransType.SIMPLE,target = BizEquipmentBasicInfo.class, fields = {"equipmentNumber"})
    private String equipmentId;

    @Schema(description = "点位名称")
    @TableField(exist = false)
    private String pointName;

    @Schema(description = "设备名称")
    @TableField(exist = false)
    private String equipmentName;

    /** 巡检人 */
    @Schema(description = "巡检人")
    @Trans(type = TransType.RPC, targetClassName = "vip.xiaonuo.sys.modular.user.entity.SysUser", fields = "name", alias = "userId", ref = "userName")
    private String userId;

    /** 巡检人 */
    @Schema(description = "巡检人")
    @TableField(exist = false)
    private String userName;

    /** 巡检时间 */
    @Schema(description = "巡检时间")
    private Date inspectionTime;


    /** 巡巡检点结果异常数量 */
    @Schema(description = "巡检点结果异常数量")
    private Integer pointResult;

    /** 备注 */
    @Schema(description = "备注")
    private String remark;


    @Schema(description = "结果详情")
    @TableField(exist = false)
    private List<BizEquipmentResultDetail> bizEquipmentResultDetailList;
}
