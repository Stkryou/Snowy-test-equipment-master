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
package vip.xiaonuo.equipment.modular.equipmenttransfer.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 设备管理-调拨与迁移实体
 *
 * @author zhangp
 * @date  2025/07/10 14:06
 **/
@Getter
@Setter
@TableName("BIZ_EQUIPMENT_TRANSFER")
public class EquipmentTransfer {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 设备ID */
    @Schema(description = "设备ID")
    private String equipmentId;

    /** 设备编码 */
    @Schema(description = "设备编码")
    private String equipmentNumber;

    /** 设备名称 */
    @Schema(description = "设备名称")
    private String equipmentName;

    /** 设备原责任部门 */
    @Schema(description = "设备原责任部门")
    private String laibelDeptFrom;

    /** 设备现责任部门 */
    @Schema(description = "设备现责任部门")
    private String laibelDeptTo;

    /** 设备调拨时间 */
    @Schema(description = "设备调拨时间")
    private Date transferTime;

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
}
