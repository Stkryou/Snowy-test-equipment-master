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
package vip.xiaonuo.crm.modular.crmbusiness.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.common.pojo.CommonEntity;
import vip.xiaonuo.crm.modular.crmcustomer.entity.BizCrmCustomer;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 商机管理实体
 *
 * @author wsx
 * @date  2025/02/22 19:21
 **/
@Getter
@Setter
@TableName("BIZ_CRM_BUSINESS")
public class CrmBusiness extends CommonEntity {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 商机名称 */
    @Schema(description = "商机名称")
    private String businessName;

    /** 商机状态(0：需求确认 1:方案确认 2:价格确认  3:赢单 4:输单) */
    @Schema(description = "商机状态(0：需求确认 1:方案确认 2:价格确认  3:赢单 4:输单)")
    private Integer businessStatus;

    /** 备注 */
    @Schema(description = "备注")
    private String remark;

    /** 下次跟进时间 */
    @Schema(description = "下次跟进时间")
    private Date nextFollowUpTime;

    /** 客户Id */
    @Schema(description = "客户Id")
    @Trans(type = TransType.SIMPLE, target = BizCrmCustomer.class, fields = "customerName", alias = "customerId", ref = "customerName")
    private String customerId;

    /** 客户名称 */
    @Schema(description = "客户名称")
    @TableField(exist = false)
    private String customerName;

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
