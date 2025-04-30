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
package vip.xiaonuo.erp.modular.erpbasicproductbom.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * ERP基础数据产品BOM表编辑参数
 *
 * @author zhangp
 * @date  2025/04/28 17:16
 **/
@Getter
@Setter
public class ErpBasicProductBomEditParam {

    /** 主键 */
    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "id不能为空")
    private String id;

    /** BOM编码 */
    @Schema(description = "BOM编码")
    private String number;

    /** 方案设计ID */
    @Schema(description = "方案设计ID")
    private String projectDesignId;

    /** 产品ID */
    @Schema(description = "产品ID")
    private String productId;

    /** BOM父级ID */
    @Schema(description = "BOM父级ID")
    private String bomIdParent;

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

}
