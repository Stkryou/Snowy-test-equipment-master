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
package vip.xiaonuo.wms.modular.smaterial.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 物料档案实体
 *
 * @author qf
 * @date  2025/02/21 16:23
 **/
@Getter
@Setter
@TableName("BIZ_WMS_MATERIAL")
public class WmsMaterial {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 物料编码 */
    @Schema(description = "物料编码")
    private String materialCode;

    /** 服务范围 */
    @Schema(description = "服务范围")
    private String serviceArea;

    /** 物料类别 */
    @Schema(description = "物料类别")
    private String materialType;

    /** 物料名称 */
    @Schema(description = "物料名称")
    private String materialName;

    /** 物料条码 */
    @Schema(description = "物料条码")
    private String materialBarCode;

    /** 物料单位 */
    @Schema(description = "物料单位")
    private String materialUnit;

    /** 供应商级别 */
    @Schema(description = "供应商级别")
    private String supplierLevel;

    /** 企业性质 */
    @Schema(description = "企业性质")
    private String enterpriseProperty;

    /** 规格型号 */
    @Schema(description = "规格型号")
    private String materialSpecification;

    /** 最近进价 */
    @Schema(description = "最近进价")
    private BigDecimal latestPurchasePrice;

    /** 最近出价 */
    @Schema(description = "最近出价")
    private BigDecimal latestBid;

    /** 备注 */
    @Schema(description = "备注")
    private String note;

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
