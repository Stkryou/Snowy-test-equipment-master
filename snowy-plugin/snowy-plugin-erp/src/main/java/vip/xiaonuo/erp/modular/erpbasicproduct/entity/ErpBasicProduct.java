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
package vip.xiaonuo.erp.modular.erpbasicproduct.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.erp.modular.erpbasicproductbom.entity.ErpBasicProductBom;
import vip.xiaonuo.erp.modular.erpbasicprojectdesign.entity.ErpBasicProjectDesign;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * ERP基础数据产品表实体
 *
 * @author zhangp
 * @date  2025/04/28 17:13
 **/
@Getter
@Setter
@TableName("BIZ_ERP_BASIC_PRODUCT")
public class ErpBasicProduct {

    /** 主键ID */
    @TableId
    @Schema(description = "主键ID")
    private String id;

    /** 产品编码 */
    @Schema(description = "产品编码")
    private String number;

    /** 产品属性 */
    @Schema(description = "产品属性")
    private String attribute;

    /** 产品类型 */
    @Schema(description = "产品类型")
    private String type;

    /** 产品名称 */
    @Schema(description = "产品名称")
    private String name;

    /** 品牌 */
    @Schema(description = "品牌")
    private String brand;

    /** 规格型号 */
    @Schema(description = "规格型号")
    private String specification;

    /** 单位 */
    @Schema(description = "单位")
    private String unit;

    /** 方案设计ID */
    @Schema(description = "方案设计ID")
    private String projectDesignId;

    /** 方案设计名称 */
    @Schema(description = "方案设计名称")
    private String projectDesignName;

    /** 获取方式 */
    @Schema(description = "获取方式")
    private String gainWay;

    /** 成本（单价/元） */
    @Schema(description = "成本（单价/元）")
    private double cost;

    /** 标准售价（含税） */
    @Schema(description = "标准售价（含税）")
    private double price;

    /** 产品权限 */
    @Schema(description = "产品权限")
    private String productPermission;

    /** 当前库存数 */
    @Schema(description = "当前库存数")
    private Integer quantity;

    /** 可用库存数 */
    @Schema(description = "可用库存数")
    private Integer enableQuantity;

    /** 产品备注 */
    @Schema(description = "产品备注")
    private String remark;

    /** 产品图片 */
    @Schema(description = "产品图片")
    private String productImg;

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

    // 新增关联字段
    @TableField(exist = false)
    private List<ErpBasicProjectDesign> projects; // 所属方案

    @TableField(exist = false)
    private List<ErpBasicProductBom> bomAsParent;   // 作为父件的BOM

    @TableField(exist = false)
    private List<ErpBasicProductBom> bomAsComponent; // 作为组件的BOM
}
