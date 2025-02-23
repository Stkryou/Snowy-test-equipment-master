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
package vip.xiaonuo.srm.modular.supplier.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 供应商信息编辑参数
 *
 * @author qf
 * @date  2025/02/23 11:40
 **/
@Getter
@Setter
public class SrmSupplierEditParam {

    /** 主键 */
    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "id不能为空")
    private String id;

    /** 供应商名称 */
    @Schema(description = "供应商名称", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "supplierName不能为空")
    private String supplierName;

    /** 组织机构代码 */
    @Schema(description = "组织机构代码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "orgCode不能为空")
    private String orgCode;

    /** 供应商编号 */
    @Schema(description = "供应商编号")
    private String supplierNumber;

    /** 供应商简称 */
    @Schema(description = "供应商简称")
    private String supplierAbbreviation;

    /** 企业性质 */
    @Schema(description = "企业性质", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "firmNature不能为空")
    private String firmNature;

    /** 服务范围 */
    @Schema(description = "服务范围", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "serviceScope不能为空")
    private String serviceScope;

    /** 联系人名称 */
    @Schema(description = "联系人名称", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "contactName不能为空")
    private String contactName;

    /** 联系人性别(0:男 1:女) */
    @Schema(description = "联系人性别(0:男 1:女)")
    private Integer contactSex;

    /** 联系人职位 */
    @Schema(description = "联系人职位")
    private String contactPosition;

    /** 联系人邮箱 */
    @Schema(description = "联系人邮箱")
    private String contactEmail;

    /** 联系人手机号 */
    @Schema(description = "联系人手机号")
    private String contactPhone;

    /** 法人 */
    @Schema(description = "法人", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "legalPersion不能为空")
    private String legalPersion;

    /** 法人身份证号 */
    @Schema(description = "法人身份证号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "legalPersionIdCard不能为空")
    private String legalPersionIdCard;

    /** 公司创建时间 */
    @Schema(description = "公司创建时间")
    private Date firmCreateTime;

    /** 开户行 */
    @Schema(description = "开户行")
    private String bank;

    /** 开户行账号 */
    @Schema(description = "开户行账号")
    private String bankAccount;

    /** 注册资金(万) */
    @Schema(description = "注册资金(万)")
    private Integer registerCapital;

    /** 营业执照 */
    @Schema(description = "营业执照")
    private String businessLicense;

    /** 证件失效时间 */
    @Schema(description = "证件失效时间")
    private Date businessLicenseExpire;

    /** 工商注册地址 */
    @Schema(description = "工商注册地址")
    private String businessRegisterrAddress;

    /** 座机 */
    @Schema(description = "座机")
    private String landlinePhone;

    /** 传真 */
    @Schema(description = "传真")
    private String fax;

    /** 所属国家 */
    @Schema(description = "所属国家")
    private String country;

    /** 区域 */
    @Schema(description = "区域")
    private String region;

    /** 信用等级 */
    @Schema(description = "信用等级")
    private Integer creditRating;

    /** 行业类别 */
    @Schema(description = "行业类别")
    private String industryCategory;

    /** 公司简介 */
    @Schema(description = "公司简介")
    private String firmProfile;

    /** 主营业务 */
    @Schema(description = "主营业务")
    private String mainBusiness;

    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;

}
