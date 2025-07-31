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
package vip.xiaonuo.crm.modular.aftersalesreturnvisitplan.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.pojo.CommonEntity;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 售后管理-回访计划实体
 *
 * @author wsx
 * @date  2025/07/24 16:24
 **/
@Getter
@Setter
@TableName("biz_after_sales_return_visit_plan")
public class BizAfterSalesReturnVisitPlan extends CommonEntity {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 客户Id */
    @Schema(description = "客户Id")
    @Trans(type = TransType.RPC, targetClassName = "vip.xiaonuo.crm.modular.crmcustomer.entity.BizCrmCustomer", fields = {"customerName"})
    private String customerId;

    /** 计划编号 */
    @Schema(description = "计划编号")
    private String planNo;

    /** 订单ID */
    @Schema(description = "订单ID")
    @Trans(type = TransType.RPC, targetClassName = "vip.xiaonuo.biz.modular.aftersalesorder.entity.BizAfterSalesOrder", fields = {"contractTitle","contractCode"})
    private String orderId;

    /** 产品ID */
    @Schema(description = "产品ID")
    private String productId;

    /** 回访类型 */
    @Schema(description = "回访类型")
    private String visitType;

    /** 回访目的 */
    @Schema(description = "回访目的")
    private String visitPurpose;

    /** 计划开始时间 */
    @Schema(description = "计划开始时间")
    private Date planStartTime;

    /** 计划结束时间 */
    @Schema(description = "计划结束时间")
    private Date planEndTime;

    /** 优先级 */
    @Schema(description = "优先级")
    private Integer priority;

    /** 计划状态：0 - 未开始 1 - 进行中 2 - 已完成 3 - 已取消 */
    @Schema(description = "计划状态：0 - 未开始 1 - 进行中 2 - 已完成 3 - 已取消")
    private Integer status;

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


}
