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
package vip.xiaonuo.erp.modular.erpbasicproductbom.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.erp.modular.erpbasicprocess.entity.ErpBasicProcess;
import vip.xiaonuo.erp.modular.erpbasicproduct.entity.ErpBasicProduct;

import java.math.BigDecimal;
import java.util.Date;

/**
 * ERP基础数据产品BOM表实体
 *
 * @author zhangp
 * @date  2025/04/28 17:16
 **/
@Getter
@Setter
@TableName("BIZ_ERP_BASIC_PRODUCT_BOM")
public class ErpBasicProductBom {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** BOM编码 */
    @Schema(description = "BOM编码")
    private String number;

    /** 方案设计ID */
    @Schema(description = "方案设计ID")
    private String projectDesignId;

    /** 方案设计ID */
    @Schema(description = "方案设计名称")
    private String projectDesignName;

    /** 产品ID */
    @Schema(description = "产品ID")
    private String productId;

    /** 选择生产工序 */
    @Schema(description = "选择生产工序")
    private String selectedProcess;

    /** 工序编码 */
    @Schema(description = "工序编码")
    private String processNumber;

    /** 工序名称 */
    @Schema(description = "工序名称")
    private String processName;

    /** 生产班组 */
    @Schema(description = "生产班组")
    private String team;

    /** 产品名称 */
    @Schema(description = "产品名称")
    private String productName;

    /** 产品编码 */
    @Schema(description = "产品编码")
    private String productNumber;

    /** 客户名称 */
    @Schema(description = "客户名称")
    private String customeName;

    /** 客户编码 */
    @Schema(description = "客户编码")
    private String customeNumber;

    /** 报价单ID */
    @Schema(description = "报价单ID")
    private String quotationId;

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

    // 父产品
    private String parentProductId;
    @TableField(exist = false)
    private ErpBasicProduct parentProduct;

    // 子组件
    private String componentProductId;
    @TableField(exist = false)
    private ErpBasicProduct componentProduct;

    // 工序
//    private String processId;
    @TableField(exist = false)
    private ErpBasicProcess process;

    private BigDecimal quantity; // 组件数量
    private Integer level;      // BOM层级


}
