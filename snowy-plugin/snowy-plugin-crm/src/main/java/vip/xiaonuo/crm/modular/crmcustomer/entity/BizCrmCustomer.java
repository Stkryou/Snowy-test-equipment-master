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
package vip.xiaonuo.crm.modular.crmcustomer.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 客户档案实体
 *
 * @author yjy
 * @date  2025/02/21 17:14
 **/
@Getter
@Setter
@TableName("BIZ_CRM_CUSTOMER")
public class BizCrmCustomer {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 租户id */
    @Schema(description = "租户id")
    private String tenantId;

    /** 客户类型 */
    @Schema(description = "客户类型")
    private Integer customerType;

    /** 客户名称 */
    @Schema(description = "客户名称")
    private String customerName;

    /** 客户编号 */
    @Schema(description = "客户编号")
    private String customerCode;

    /** 联系电话 */
    @Schema(description = "联系电话")
    private String phone;

    /** 电子邮箱 */
    @Schema(description = "电子邮箱")
    private String email;

    /** 地址 */
    @Schema(description = "地址")
    private String address;

    /** LOGO */
    @Schema(description = "LOGO")
    private String logo;

    /** 简介 */
    @Schema(description = "简介")
    private String synopsis;

    /** 官网 */
    @Schema(description = "官网")
    private String officealWebsite;

    /** 客户简称 */
    @Schema(description = "客户简称")
    private String abbreviation;

    /** 英文名 */
    @Schema(description = "英文名")
    private String englishName;

    /** 联系人1 */
    @Schema(description = "联系人1")
    private String contacts1;

    /** 联系人1电话 */
    @Schema(description = "联系人1电话")
    private String phone1;

    /** 联系人1邮箱 */
    @Schema(description = "联系人1邮箱")
    private String email1;

    /** 联系人2 */
    @Schema(description = "联系人2")
    private String contacts2;

    /** 联系人2电话 */
    @Schema(description = "联系人2电话")
    private String phone2;

    /** 联系人2邮箱 */
    @Schema(description = "联系人2邮箱")
    private String email2;

    /** 社会统一代码 */
    @Schema(description = "社会统一代码")
    private String organizationCode;

    /** 状态（1正常，0停用） */
    @Schema(description = "状态（1正常，0停用）")
    private Integer status;

    /** 备注 */
    @Schema(description = "备注")
    private String notes;

    /** 负责人 */
    @Schema(description = "负责人")
    private String personInCharge;

    /** 是否成交（0否，1是） */
    @Schema(description = "是否成交（0否，1是）")
    private String isItTransaction;

    /** 客户所属 值为0 则为 公海 */
    @Schema(description = " 客户所属 值为0 则为 公海 ")
    private String customerOwnership;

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