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
package vip.xiaonuo.mes.modular.outwardreceipt.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.common.pojo.CommonEntity;
import vip.xiaonuo.mes.modular.projectorder.entity.BizProjectOrder;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 仓库管理-出库单实体
 *
 * @author qf
 * @date  2025/02/22 09:35
 **/
@Getter
@Setter
@TableName("BIZ_WMS_OUTWARD_RECEIPT")
public class WmsOutwardReceipt extends CommonEntity {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 出库单据 */
    @Schema(description = "出库单据")
    private String billId;


    @Schema(description = "销售订单id")
    @Trans(type = TransType.SIMPLE, target = BizProjectOrder.class, fields = {"orderName", "contractCode"})
    private String orderId;

    /** 客户id */
    @Schema(description = "客户id")
    @Trans(type = TransType.RPC, targetClassName = "vip.xiaonuo.crm.modular.crmcustomer.entity.BizCrmCustomer", fields = {"customerCode", "customerName"})
    private String customerId;

    /** 单据类型 */
    @Schema(description = "单据类型")
    private String billType;

    /** 单据日期 */
    @Schema(description = "单据日期")
    private Date billDate;

    /** 租户id */
    @Schema(description = "租户id")
    private String tenantId;

    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;

    /** 应收金额 */
    @Schema(description = "应收金额")
    private BigDecimal receivAmount;

    /** 折扣率 */
    @Schema(description = "折扣率")
    private BigDecimal rate;

    /** 是否审核 */
    @Schema(description = "是否审核 0：未审核  1：已审核")
    private Boolean ifAudit;
}
