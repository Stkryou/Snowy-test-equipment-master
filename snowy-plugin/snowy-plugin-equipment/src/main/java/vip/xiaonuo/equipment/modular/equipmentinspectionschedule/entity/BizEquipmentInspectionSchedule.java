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
package vip.xiaonuo.equipment.modular.equipmentinspectionschedule.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.common.pojo.CommonEntity;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.entity.BizEquipmentBasicInfo;
import vip.xiaonuo.equipment.modular.equipmentcategory.entity.BizEquipmentCategory;
import vip.xiaonuo.equipment.modular.equipmentclass.entity.BizEquipmentClass;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.entity.BizEquipmentPatrolInspectionPoint;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 设备计划表实体
 *
 * @author wsx
 * @date  2024/12/28 13:50
 **/
@Getter
@Setter
@TableName("BIZ_EQUIPMENT_INSPECTION_SCHEDULE")
public class BizEquipmentInspectionSchedule extends CommonEntity {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 计划编号 */
    @Schema(description = "计划编号")
    private String scheduleNumber;

    /** 计划名称 */
    @Schema(description = "计划名称")
    private String scheduleName;

    /** 计划类型(0:巡检 1:点检 2;保养) */
    @Schema(description = "计划类型(0:巡检 1:点检 2;保养)")
    private Integer scheduleType;

    /** 状态(0:未启用 1:启用) */
    @Schema(description = "状态(0:未启用 1:启用)")
    private Integer status;

    /** 计划截止时间 */
    @Schema(description = "计划截止时间")
    private Date scheduleDeadline;

    /** 执行周期(天) */
    @Schema(description = "执行周期(天)")
    private Integer executionCycle;

    /** 巡检班组 */
    @Trans(type = TransType.SIMPLE, target = BizEquipmentClass.class, fields = "className", alias = "inspectionClassName", ref = "inspectionClassName")
    @Schema(description = "巡检班组")
    private String inspectionClass;

    @Schema(description = "巡检班组")
    @TableField(exist = false)
    private String inspectionClassName;

    /** 租户id */
    @Schema(description = "租户id")
    private String tenantId;

    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;

    /** 删除标志 */
    @Schema(description = "删除标志")
    @TableLogic
    @TableField(fill = FieldFill.INSERT)
    private String deleteFlag;

    /** 创建时间 */
    @Schema(description = "创建时间")
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /** 创建用户 */
    @Schema(description = "创建用户")
    @TableField(fill = FieldFill.INSERT)
    private String createUser;

    /** 更新时间 */
    @Schema(description = "更新时间")
    @TableField(fill = FieldFill.UPDATE)
    private Date updateTime;

    /** 更新用户 */
    @Schema(description = "更新用户")
    @TableField(fill = FieldFill.UPDATE)
    private String updateUser;

    @Schema(description = "巡检点列表")
    @TableField(exist = false)
    private List<BizEquipmentPatrolInspectionPoint> pointList;

    @Schema(description = "设备列表(保养用)")
    @TableField(exist = false)
    private List<BizEquipmentBasicInfo> equipmentList;
}
