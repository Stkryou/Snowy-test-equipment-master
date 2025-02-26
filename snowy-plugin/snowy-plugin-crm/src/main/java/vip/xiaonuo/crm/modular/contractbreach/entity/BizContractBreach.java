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
package vip.xiaonuo.crm.modular.contractbreach.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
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
 * 合同违约实体
 *
 * @author yjy
 * @date  2025/02/26 11:11
 **/
@Getter
@Setter
@TableName("BIZ_CONTRACT_BREACH")
public class BizContractBreach extends CommonEntity {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 租户ID */
    @Schema(description = "租户ID")
    private String tenantId;

    /** 合同ID */
    @Schema(description = "合同ID")
    @Trans(type = TransType.SIMPLE, target = CrmContract.class, fields = {"contractNumber", "contractName"})
    private String contractId;

    /** 合同价（单位元） */
    @Schema(description = "合同价（单位元）")
    private BigDecimal contractPrice;

    /** 违约方 */
    @Schema(description = "违约方")
    private String breachingParty;

    /** 违约金额（单位元） */
    @Schema(description = "违约金额（单位元）")
    private BigDecimal breachAmount;

    /** 违约开始时间 */
    @Schema(description = "违约开始时间")
    private Date breachStartDate;

    /** 违约结束时间 */
    @Schema(description = "违约结束时间")
    private Date breachEndDate;

    /** 违约原因 */
    @Schema(description = "违约原因")
    private String breachReason;

    /** 处理程序 */
    @Schema(description = "处理程序")
    private String handlingProcedure;

    /** 处理结果 */
    @Schema(description = "处理结果")
    private String handlingResult;

    /** 备注 */
    @Schema(description = "备注")
    private String notes;


    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;

    /** 附件 */
    @Schema(description = "附件")
    @TableField(exist = false)
    private List<BizOAFile> attchment;
}
