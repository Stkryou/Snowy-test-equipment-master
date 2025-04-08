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
package vip.xiaonuo.mes.modular.projectorder.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.common.pojo.CommonEntity;
import vip.xiaonuo.mes.modular.projectorderproduct.entity.BizProjectOrderProduct;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 销售订单实体
 *
 * @author wsx
 * @date  2025/04/07 19:04
 **/
@Getter
@Setter
@TableName("BIZ_PROJECT_ORDER")
public class BizProjectOrder extends CommonEntity {

    /** 销售订单审核(0:未审核 1:审核中 2:通过 3：未通过) */
    @Schema(description = "销售订单审核(0:未审核 1:审核中 2:通过 3：未通过)")
    private Integer orderAudit;

    /** 审核用户 */
    @Schema(description = "审核用户")
    @Trans(type = TransType.RPC, targetClassName = "vip.xiaonuo.sys.modular.user.entity.SysUser", fields = "name", alias = "auditUser", ref = "auditUserName")
    private String auditUser;

    @Schema(description = "审核用户名称")
    @TableField(exist = false)
    private String auditUserName;

    /** 审核结果 */
    @Schema(description = "审核结果")
    private String result;

    /** 审核时间 */
    @Schema(description = "审核时间")
    private Date auditTime;

    /** id */
    @TableId
    @Schema(description = "id")
    private String id;

    /** 租户id */
    @Schema(description = "租户id")
    private String tenantId;

    /** 客户id */
    @Schema(description = "客户id")
    @Trans(type = TransType.RPC, targetClassName = "vip.xiaonuo.crm.modular.crmcustomer.entity.BizCrmCustomer", fields = "customerName", alias = "customerId", ref = "customerName")
    private String customerId;

    @Schema(description = "客户名称")
    @TableField(exist = false)
    private String customerName;

    /** 合同编号 */
    @Schema(description = "合同编号")
    private String contractCode;

    /** 项目名称 */
    @Schema(description = "项目名称")
    private String orderName;

    /** 总金额 */
    @Schema(description = "总金额")
    private BigDecimal amount;

    /** 折扣金额 */
    @Schema(description = "折扣金额")
    private BigDecimal discountAmount;

    /** 实际金额 */
    @Schema(description = "实际金额")
    @TableField(exist = false)
    private BigDecimal actualAmount;

    /** 要求交货日期 */
    @Schema(description = "要求交货日期")
    private Date requestDate;

    /** 签订日期 */
    @Schema(description = "签订日期")
    private Date conclusionDate;

    /** 业务员 */
    @Schema(description = "业务员")
    @Trans(type = TransType.RPC, targetClassName = "vip.xiaonuo.sys.modular.user.entity.SysUser", fields = "name", alias = "salesId", ref = "salesName")
    private String salesId;

    @Schema(description = "业务员名称")
    @TableField(exist = false)
    private String salesName;

    /** 项目经理 */
    @Schema(description = "项目经理")
    @Trans(type = TransType.RPC, targetClassName = "vip.xiaonuo.sys.modular.user.entity.SysUser", fields = "name", alias = "projectManager", ref = "projectManagerName")
    private String projectManager;

    @Schema(description = "项目经理名称")
    @TableField(exist = false)
    private String projectManagerName;

    /** 合同附件 */
    @Schema(description = "合同附件")
    private String contractAnnex;

    /** 备注 */
    @Schema(description = "备注")
    private String notes;

    /** 排序码 */
    @Schema(description = "排序码")
    private Integer sortCode;

    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;

    @Schema(description = "销售订单产品")
    @TableField(exist = false)
    private List<BizProjectOrderProduct> bizProjectOrderProductList;

}
