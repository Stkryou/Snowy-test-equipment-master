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
package vip.xiaonuo.srm.modular.purchasecontract.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.srm.modular.oafile.entity.BizOAFile;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 采购合同管理表实体
 *
 * @author wsx
 * @date  2025/02/26 16:24
 **/
@Getter
@Setter
@TableName("BIZ_PURCHASE_CONTRACT")
public class PurchaseContract {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 租户ID */
    @Schema(description = "租户ID")
    private String tenantId;

    /** 合同名称（必填） */
    @Schema(description = "合同名称（必填）")
    private String contractName;

    /** 合同编号（HT+YYYYMMDD+001） */
    @Schema(description = "合同编号（HT+YYYYMMDD+001）")
    private String contractNo;

    /** 合同金额（含税，单位元） */
    @Schema(description = "合同金额（含税，单位元）")
    private BigDecimal amount;

    /** 税率 */
    @Schema(description = "税率")
    private BigDecimal taxRate;

    /** 收支方向（收入类/支出类/其他） */
    @Schema(description = "收支方向（收入类/支出类/其他）")
    private String direction;

    /** 责任人（选人控件） */
    @Schema(description = "责任人（选人控件）")
    private String responsibleUser;

    /** 结算方式（字典项） */
    @Schema(description = "结算方式（字典项）")
    private String paymentMethod;

    /** 重要性（字典项） */
    @Schema(description = "重要性（字典项）")
    private String priority;

    /** 合同类型（字典项） */
    @Schema(description = "合同类型（字典项）")
    private String contractType;

    /** 合同签订日期 */
    @Schema(description = "合同签订日期")
    private Date signDate;

    /** 开始日期 */
    @Schema(description = "开始日期")
    private Date startDate;

    /** 结束日期 */
    @Schema(description = "结束日期")
    private Date endDate;

    /** 合同状态（字典项） */
    @Schema(description = "合同状态（字典项）")
    private String status;

    /** 合同附件 */
    @Schema(description = "合同附件")
    @TableField(exist = false)
    private List<BizOAFile> attachment;

    /** 合同主要内容（多行文本框） */
    @Schema(description = "合同主要内容（多行文本框）")
    private String notes;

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
