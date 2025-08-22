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
package vip.xiaonuo.crm.modular.aftersalesticket.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 售后管理-合同订单实体
 *
 * @author anran
 * @date  2025/08/12 09:58
 **/
@Getter
@Setter
@TableName("biz_after_sales_ticket")
public class BizAfterSalesTicket {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 客户id */
    @Schema(description = "客户id")
    private String customerId;

    /** 合同标题 */
    @Schema(description = "合同标题")
    private String contractTitle;

    /** 客户名称 */
    @Schema(description = "客户名称")
    private String customerName;

    /** 合同开始时间 */
    @Schema(description = "合同开始时间")
    private Date startDate;

    /** 合同结束时间 */
    @Schema(description = "合同结束时间")
    private Date endDate;

    /** 合同编号 */
    @Schema(description = "合同编号")
    private String contractCode;

    /** 售后问题记录 */
    @Schema(description = "售后问题记录")
    private String salesProblem;

    /** 问题时间 */
    @Schema(description = "问题时间")
    private String problemTime;

    /** 影响程度 */
    @Schema(description = "影响程度")
    private String incidence;

    /** 负责部门 */
    @Schema(description = "负责部门")
    private String responsibleDepartment;

    /** 服务类型 */
    @Schema(description = "服务类型")
    private String serviceType;

    /** 解决时间 */
    @Schema(description = "解决时间")
    private String maintenanceTime;

    /** 解决方式 */
    @Schema(description = "解决方式")
    private String resolutionWays;

    /** 客户反馈 */
    @Schema(description = "客户反馈")
    private String customerFeedback;

    /** 工单结果 */
    @Schema(description = "工单结果")
    private String workResult;

    /** 售后问题分析 */
    @Schema(description = "售后问题分析")
    private String afterSalesIssues;

    /** 合同金额 */
    @Schema(description = "合同金额")
    private BigDecimal contractMoney;

    /** 产品型号 */
    @Schema(description = "产品型号")
    private String productModel;

    /** 序列号 */
    @Schema(description = "序列号")
    private String sn;

    /** 合同签订日期 */
    @Schema(description = "合同签订日期")
    private Date signingDate;

    /** 内部负责人 */
    @Schema(description = "内部负责人")
    private String internalManager;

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
