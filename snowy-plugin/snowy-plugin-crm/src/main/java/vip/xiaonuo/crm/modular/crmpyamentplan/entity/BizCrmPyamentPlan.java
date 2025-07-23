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
package vip.xiaonuo.crm.modular.crmpyamentplan.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.common.pojo.CommonEntity;
import vip.xiaonuo.crm.modular.crmcontract.entity.CrmContract;
import vip.xiaonuo.crm.modular.oafile.entity.BizOAFile;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 收款计划实体
 *
 * @author yjy
 * @date  2025/02/26 11:09
 **/
@Getter
@Setter
@TableName("BIZ_CRM_PYAMENT_PLAN")
public class BizCrmPyamentPlan extends CommonEntity {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 租户ID */
    @Schema(description = "租户ID")
    private String tenantId;

    /** 合同ID */
    @Schema(description = "合同ID")
    @Trans(type = TransType.SIMPLE, target = CrmContract.class, fields = "contractName", alias = "contractId", ref = "contractName")
    private String contractId;

    @Schema(description = "合同编号")
    @TableField(exist = false)
    private String contractNumber;

    @Schema(description = "合同名称")
    @TableField(exist = false)
    private String contractName;

    /** 合同价（单位元） */
    @Schema(description = "合同价（单位元）")
    private BigDecimal contractPrice;

    /** 计划收款金额（单位元） */
    @Schema(description = "计划收款金额（单位元）")
    private BigDecimal plannedAmount;

    /** 收款方式 */
    @Schema(description = "收款方式")
    private String paymentMethod;

    /** 收款状态 */
    @Schema(description = "收款状态")
    private String paymentStatus;

    /** 备注 */
    @Schema(description = "备注")
    private String notes;

    /** 附件路径 */
    @Schema(description = "附件路径")
    @TableField(exist = false)
    private List<BizOAFile> attachment;

    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;

}
