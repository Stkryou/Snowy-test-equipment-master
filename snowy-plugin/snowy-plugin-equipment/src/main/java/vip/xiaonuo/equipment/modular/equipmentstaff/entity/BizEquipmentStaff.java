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
package vip.xiaonuo.equipment.modular.equipmentstaff.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.entity.BizEquipmentBasicInfo;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 设备人员信息实体
 *
 * @author wsx
 * @date  2024/12/27 14:15
 **/
@Getter
@Setter
@TableName("BIZ_EQUIPMENT_STAFF")
public class BizEquipmentStaff {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;


    /** 人员ID */
    @Schema(description = "人员ID")
    private String staffId;

    /** 职位(0:管理 1:操作人 2:维护) */
    @Schema(description = "职位(0:管理 1:操作人 2:维护)")
    private Integer position;

    /** 证书地址 */
    @Schema(description = "证书地址")
    private String certificateUrl;

    /** 人员名字 */
    @Schema(description = "人员名字")
    private String staffName;

    /** 手机号 */
    @Schema(description = "手机号")
    private String staffPhone;

    @Schema(description = "账号")
    private String account;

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

    @Schema(description = "设备id列表")
    @TableField(exist = false)
    private List<String> equipmentIds;

    @Schema(description = "设备id列表")
    @TableField(exist = false)
    private List<BizEquipmentBasicInfo> equipmentList;
}
