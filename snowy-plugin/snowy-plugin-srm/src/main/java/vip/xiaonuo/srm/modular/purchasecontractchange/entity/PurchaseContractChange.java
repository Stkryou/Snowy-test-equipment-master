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
package vip.xiaonuo.srm.modular.purchasecontractchange.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.srm.modular.oafile.entity.BizOAFile;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 采购合同变更管理表实体
 *
 * @author wsx
 * @date  2025/02/26 16:43
 **/
@Getter
@Setter
@TableName("BIZ_PURCHASE_CONTRACT_CHANGE")
public class PurchaseContractChange {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 租户ID */
    @Schema(description = "租户ID")
    private String tenantId;

    /** 关联合同ID */
    @Schema(description = "关联合同ID")
    private String contractId;

    /** 变更标题（必填） */
    @Schema(description = "变更标题（必填）")
    private String changeTitle;

    /** 变更类别（字典项） */
    @Schema(description = "变更类别（字典项）")
    private String changeType;

    /** 变更原因（字典项） */
    @Schema(description = "变更原因（字典项）")
    private String changeReason;

    /** 变更时间 */
    @Schema(description = "变更时间")
    private Date changeDate;

    /** 批准人（选人控件） */
    @Schema(description = "批准人（选人控件）")
    private String approver;

    /** 变更依据（多行文本框） */
    @Schema(description = "变更依据（多行文本框）")
    private String basis;

    /** 变更说明（多行文本框） */
    @Schema(description = "变更说明（多行文本框）")
    private String description;

    /** 变更影响（多行文本框） */
    @Schema(description = "变更影响（多行文本框）")
    private String impact;

    /** 备注（多行文本框） */
    @Schema(description = "备注（多行文本框）")
    private String notes;

    /** 相关附件 */
    @Schema(description = "相关附件")
    @TableField(exist = false)
    private List<BizOAFile> attachment;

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
