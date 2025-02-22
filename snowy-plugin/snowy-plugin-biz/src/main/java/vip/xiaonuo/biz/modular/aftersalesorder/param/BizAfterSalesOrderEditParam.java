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
package vip.xiaonuo.biz.modular.aftersalesorder.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import vip.xiaonuo.biz.modular.oafile.entity.BizOAFile;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 售后管理-合同订单编辑参数
 *
 * @author yjy
 * @date  2025/02/20 18:37
 **/
@Getter
@Setter
public class BizAfterSalesOrderEditParam {

    /** 主键 */
    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "id不能为空")
    private String id;

    /** 客户id */
    @Schema(description = "客户id")
    private String customerId;

    /** 客户名称 */
    @Schema(description = "客户名称")
    private String customerName;

    /** 合同标题 */
    @Schema(description = "合同标题")
    private String contractTitle;

    /** 合同编号 */
    @Schema(description = "合同编号")
    private String contractCode;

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

    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;

    /** 合同附件 */
    @Schema(description = "合同附件")
    private List<BizOAFile> salesOrderFiles;

}
