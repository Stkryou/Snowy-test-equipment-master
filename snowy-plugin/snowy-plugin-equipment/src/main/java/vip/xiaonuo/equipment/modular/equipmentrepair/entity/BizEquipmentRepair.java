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
package vip.xiaonuo.equipment.modular.equipmentrepair.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.common.pojo.CommonEntity;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.entity.BizEquipmentBasicInfo;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.vo.EquipmentBasicInfoVO;
import vip.xiaonuo.equipment.modular.equipmentclass.entity.BizEquipmentClass;
import vip.xiaonuo.equipment.modular.equipmentfile.entity.BizEquipmentFile;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 设备维修实体
 *
 * @author wsx
 * @date  2025/01/03 13:45
 **/
@Getter
@Setter
@TableName("BIZ_EQUIPMENT_REPAIR")
public class BizEquipmentRepair extends CommonEntity {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 维修单号 */
    @Schema(description = "维修单号")
    private String repairNo;

    /** 状态 */
    @Schema(description = "状态(0:待维修 1:维修中 2:已验收 3:暂停)")
    private Integer repairStatus;

    /** 维修优先级 */
    @Schema(description = "维修优先级")
    private Integer repairPriority;

    /** 报修人 */
    @Schema(description = "报修人")
    @Trans(type = TransType.RPC, targetClassName = "vip.xiaonuo.sys.modular.user.entity.SysUser", fields = "name", alias = "repairPersonId", ref = "repairPersonName")
    private String repairPersonId;

    /** 报修人 */
    @Schema(description = "报修人名称")
    @TableField(exist = false)
    private String repairPersonName;

    /** 手机号 */
    @Schema(description = "手机号")
    private String phoneNumber;

    /** 约定时间 */
    @Schema(description = "约定时间")
    private Date appointeTime;

    /** 维修类型 */
    @Schema(description = "维修类型")
    private String repairType;

    /** 问题描述 */
    @Schema(description = "问题描述")
    private String breakDownDescription;

    /** 维修班组 **/
    @Schema(description = "维修班组Id")
    @Trans(type = TransType.SIMPLE, target = BizEquipmentClass.class, fields = "className", alias = "repairClassId", ref = "repairClassName")
    private String repairClassId;

    /** 维修班组 **/
    @Schema(description = "维修班组Id")
    @TableField(exist = false)
    private String repairClassName;

    /** 开始时间 */
    @Schema(description = "开始时间")
    private Date startTime;

    /** 结束时间 */
    @Schema(description = "结束时间")
    private Date endTime;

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

    @Schema(description = "维修照片")
    @TableField(exist = false)
    private List<BizEquipmentFile> equipmentFileList;

    @Schema(description = "设备集合")
    @TableField(exist = false)
    private List<BizEquipmentBasicInfo> equipmentInfos;

    @Schema(description = "维修人Id")
    @Trans(type = TransType.RPC, targetClassName = "vip.xiaonuo.sys.modular.user.entity.SysUser", fields = "name", alias = "repairUserId", ref = "repairUserName")
    private String repairUserId;

    @Schema(description = "维修人")
    @TableField(exist = false)
    private String repairUserName;

    @Schema(description = "维修结果")
    private String repairResult;
}
