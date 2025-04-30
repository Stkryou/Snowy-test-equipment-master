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
package vip.xiaonuo.erp.modular.erppurchasein.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * ERP采购入库表编辑参数
 *
 * @author zhangp
 * @date  2025/04/28 17:41
 **/
@Getter
@Setter
public class ErpPurchaseInEditParam {

    /** 主键 */
    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "id不能为空")
    private String id;

    /** 采购入库单编号 */
    @Schema(description = "采购入库单编号")
    private String number;

    /** 入库仓库 */
    @Schema(description = "入库仓库")
    private String inWarehouse;

    /** 是否存在不合格产品 */
    @Schema(description = "是否存在不合格产品")
    private Integer existFailProduct;

    /** 合格品入库确实 */
    @Schema(description = "合格品入库确实")
    private Boolean isCheckPassProduct;

    /** 入库产品采购价总额(含税)/元 */
    @Schema(description = "入库产品采购价总额(含税)/元")
    private BigDecimal inPurchaerTotalPrice;

    /** 质检时间 */
    @Schema(description = "质检时间")
    private Date qmsDate;

    /** 质检员 */
    @Schema(description = "质检员")
    private String qmsPerson;

    /** 入库时间 */
    @Schema(description = "入库时间")
    private Date inDate;

    /** 入库员 */
    @Schema(description = "入库员")
    private String inPerson;

}
