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
package vip.xiaonuo. mes.modular.wmspchorder.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.common.pojo.CommonEntity;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 采购订单实体
 *
 * @author yong
 * @date  2025/04/07 18:39
 **/
@Getter
@Setter
@TableName("BIZ_WMS_PCH_ORDER")
public class WmsPchOrder extends CommonEntity {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 租户id */
    @Schema(description = "租户id")
    private String tenantId;

    /** 订单编号 */
    @Schema(description = "订单编号")
    private String billId;

    /** 供应商ID */
    @Schema(description = "供应商ID")
    @Trans(type = TransType.RPC, targetClassName = "vip.xiaonuo.srm.modular.supplier.entity.SrmSupplier", fields = {"supplierName", "supplierNumber","supplierAbbreviation"})
    private String supplierId;

    /** 合同ID */
    @Schema(description = "合同ID")
    private String concartId;

    /** 订单名称 */
    @Schema(description = "订单名称")
    private String orderName;

    /** 合同签订日期 */
    @Schema(description = "合同签订日期")
    private Date signDate;

    /** 交付日期 */
    @Schema(description = "交付日期")
    private Date deliveryDate;

    /** 采购负责人 */
    @Schema(description = "采购负责人")
    @Trans(type = TransType.RPC, targetClassName = "vip.xiaonuo.sys.modular.user.entity.SysUser", fields = "name", alias = "procurementManager", ref = "procurementManagerName")
    private String procurementManager;

    /** 采购负责人姓名 */
    @Schema(description = "采购负责人姓名")
    @TableField(exist = false)
    private String procurementManagerName;

    /** 备注 */
    @Schema(description = "备注")
    private String notes;

    /** 是否审核 0:未审核  1:已审核 */
    @Schema(description = "是否审核 0:未审核  1:已审核")
    private Integer status;

    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;
}
