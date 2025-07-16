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
package vip.xiaonuo.erp.modular.erpbasicprojectdesign.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.erp.modular.erpbasicproduct.entity.ErpBasicProduct;
import vip.xiaonuo.erp.modular.erpfinancequotation.entity.ErpFinanceQuotation;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * ERP基础数据方案设计表实体
 *
 * @author zhangp
 * @date  2025/04/28 17:18
 **/
@Getter
@Setter
@TableName("BIZ_ERP_BASIC_PROJECT_DESIGN")
public class ErpBasicProjectDesign {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 方案名称 */
    @Schema(description = "方案名称")
    private String name;

    /** 方案设计编码 */
    @Schema(description = "方案编码")
    private String number;

    /** 选择报价单ID */
    @Schema(description = "选择报价单ID")
    private String quotationId;

    /**报价单 */
    @TableField(exist = false)
    private ErpFinanceQuotation quotation;

    /** 设计完工需求日期 */
    @Schema(description = "设计完工需求日期")
    private Date designCompletionDate;

    /** 所属部门ID */
    @Schema(description = "所属部门ID")
    private String department;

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
    private List<ErpBasicProduct> products; // 包含的产品

    @TableField(exist = false)
    private List<ErpBasicProjectDesign> projectProducts; // 关联详情
}
