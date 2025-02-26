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
package vip.xiaonuo.crm.modular.contractinvoice.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.crm.modular.oafile.entity.BizOAFile;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 合同发票实体
 *
 * @author wsx
 * @date  2025/02/26 15:45
 **/
@Getter
@Setter
@TableName("BIZ_CONTRACT_INVOICE")
public class ContractInvoice {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 租户ID */
    @Schema(description = "租户ID")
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

    /** 合同ID */
    @Schema(description = "合同ID")
    private String contractId;

    /** 合同价（单位元） */
    @Schema(description = "合同价（单位元）")
    private BigDecimal contractPrice;

    /** 发票编号 */
    @Schema(description = "发票编号")
    private String invoiceNumber;

    /** 发票类型 */
    @Schema(description = "发票类型")
    private String invoiceType;

    /** 开票日期 */
    @Schema(description = "开票日期")
    private Date invoiceDate;

    /** 发票金额（单位元） */
    @Schema(description = "发票金额（单位元）")
    private BigDecimal invoiceAmount;

    /** 开票方名称 */
    @Schema(description = "开票方名称")
    private String issuerName;

    /** 纳税人识别号 */
    @Schema(description = "纳税人识别号")
    private String taxpayerId;

    /** 开票方地址 */
    @Schema(description = "开票方地址")
    private String issuerAddress;

    /** 开票方电话 */
    @Schema(description = "开票方电话")
    private String issuerPhone;

    /** 开户行及行号 */
    @Schema(description = "开户行及行号")
    private String bankInfo;

    /** 备注 */
    @Schema(description = "备注")
    private String remark;

    /** 附件路径 */
    @Schema(description = "附件路径")
    @TableField(exist = false)
    private List<BizOAFile> attachment;
}
