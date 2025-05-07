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
package vip.xiaonuo.biz.modular.humanresourcerecord.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 人事管理_人事档案实体
 *
 * @author zhangp
 * @date  2025/05/06 14:25
 **/
@Getter
@Setter
@TableName("BIZ_HUMANRESOURCE_RECORD")
public class HumanresourceRecord {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 姓名 */
    @Schema(description = "姓名")
    private String name;

    /** 性别 */
    @Schema(description = "性别")
    private String sex;

    /** 手机号 */
    @Schema(description = "手机号")
    private String phone;

    /** 身份证号 */
    @Schema(description = "身份证号")
    private String idNumber;

    /** 身份证附件 */
    @Schema(description = "身份证附件")
    private String idCard;

    /** 家庭住址 */
    @Schema(description = "家庭住址")
    private String address;

    /** 紧急联系人 */
    @Schema(description = "紧急联系人")
    private String emergencyContactPerson;

    /** 紧急联系人关系 */
    @Schema(description = "紧急联系人关系")
    private String emergencyContactRelation;

    /** 紧急联系人电话 */
    @Schema(description = "紧急联系人电话")
    private String emergencyContactPhoen;

    /** 学历 */
    @Schema(description = "学历")
    private String education;

    /** 毕业院校 */
    @Schema(description = "毕业院校")
    private String college;

    /** 专业 */
    @Schema(description = "专业")
    private String major;

    /** 学历证明附件 */
    @Schema(description = "学历证明附件")
    private String degreeFile;

    /** 简历附件 */
    @Schema(description = "简历附件")
    private String certificate;

    /** 入职时间 */
    @Schema(description = "入职时间")
    private Date startDate;

    /** 邮箱地址 */
    @Schema(description = "邮箱地址")
    private String email;

    /** 职位ID */
    @Schema(description = "职位ID")
    private String positionId;

    /** 直属主管 */
    @Schema(description = "直属主管")
    private String directorId;

    /** 员工编号 */
    @Schema(description = "员工编号")
    private String empNo;

    /** 员工类型（全职、兼职） */
    @Schema(description = "员工类型（全职、兼职）")
    private String type;

    /** 员工状态（正式、实习） */
    @Schema(description = "员工状态（正式、实习）")
    private String status;

    /** 民族 */
    @Schema(description = "民族")
    private String nationality;

    /** 政治面貌 */
    @Schema(description = "政治面貌")
    private String membership;

    /** 婚姻状况 */
    @Schema(description = "婚姻状况")
    private String marryState;

    /** 银行卡号（工商） */
    @Schema(description = "银行卡号（工商）")
    private String bankCard;

    /** 开户行 */
    @Schema(description = "开户行")
    private String bankAddress;

    /** 合同类型 */
    @Schema(description = "合同类型")
    private String contractType;

    /** 合同生效时间 */
    @Schema(description = "合同生效时间")
    private Date contractStartTime;

    /** 合同结束时间 */
    @Schema(description = "合同结束时间")
    private Date contractEndTime;

    /** 离职附件证明 */
    @Schema(description = "离职附件证明")
    private String employmentSeparationCertificate;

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
