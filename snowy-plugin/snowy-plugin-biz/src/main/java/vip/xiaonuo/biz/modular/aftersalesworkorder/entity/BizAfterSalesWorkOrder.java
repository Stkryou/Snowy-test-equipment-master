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
package vip.xiaonuo.biz.modular.aftersalesworkorder.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.aftersalesorder.entity.BizAfterSalesOrder;
import vip.xiaonuo.biz.modular.oafile.entity.BizOAFile;
import vip.xiaonuo.biz.modular.user.entity.BizUser;
import vip.xiaonuo.common.pojo.CommonEntity;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 售后管理-工单实体
 *
 * @author yjy
 * @date  2025/02/20 18:46
 **/
@Getter
@Setter
@TableName("BIZ_AFTER_SALES_WORK_ORDER")
public class BizAfterSalesWorkOrder extends CommonEntity {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 合同订单id */
    @Schema(description = "合同订单id")
    @Trans(type = TransType.SIMPLE, target = BizAfterSalesOrder.class, fields = "contractTitle", alias = "contractTitle", ref = "contractTitle")
    private String orderId;

    /** 故障现象 */
    @Schema(description = "故障现象")
    private String faultPhenomenon;

    /** 影响程度 */
    @Schema(description = "影响程度")
    private String degreeOfImpact;

    /** 服务类型 */
    @Schema(description = "服务类型")
    private String serviceType;

    /** 服务地点 */
    @Schema(description = "服务地点")
    private String serviceLocation;

    /** 更换零部件 */
    @Schema(description = "更换零部件")
    private String replaceParts;

    /** 维修时间 */
    @Schema(description = "维修时间")
    private Date maintenanceTime;

    /** 维修结果 */
    @Schema(description = "维修结果")
    private String repairResults;

    /** 客户反馈 */
    @Schema(description = "客户反馈")
    private String customerFeedback;

    /** 备注 */
    @Schema(description = "备注")
    private String notes;

    /** 租户id */
    @Schema(description = "租户id")
    private String tenantId;

    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;

    /** 工单附件 */
    @Schema(description = "工单附件")
    @TableField(exist = false)
    private List<BizOAFile> salesWorkOrderFiles;

    /** 合同名称 */
    @Schema(description = "合同名称")
    @TableField(exist = false)
    private String contractTitle;
}
