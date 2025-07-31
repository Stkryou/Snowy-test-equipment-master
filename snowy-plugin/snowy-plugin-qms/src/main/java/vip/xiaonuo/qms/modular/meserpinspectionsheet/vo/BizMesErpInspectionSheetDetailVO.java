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
package vip.xiaonuo.qms.modular.meserpinspectionsheet.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.qms.modular.meserpinspectionsheet.entity.BizMesErpInspectionSheet;

import java.math.BigDecimal;

/**
 * 待检单_金元纸业详情VO
 *
 * @author wsx
 * @date 2025/07/30 14:25
 **/
@Getter
@Setter
@Schema(description = "待检单_金元纸业详情VO")
public class BizMesErpInspectionSheetDetailVO extends BizMesErpInspectionSheet {

    /**
     * 白度技术指标
     */
    @Schema(description = "白度技术指标")
    private BigDecimal whitenessTechnicalIndicator;

    /**
     * 厚度技术指标
     */
    @Schema(description = "厚度技术指标")
    private BigDecimal thicknessTechnicalIndicator;

    /**
     * 柔软度技术指标
     */
    @Schema(description = "柔软度技术指标")
    private BigDecimal softnessTechnicalIndicator;

    /**
     * 伸长率技术指标
     */
    @Schema(description = "伸长率技术指标")
    private BigDecimal elongationTechnicalIndicator;

    /**
     * 纵向湿抗技术指标
     */
    @Schema(description = "纵向湿抗技术指标")
    private BigDecimal longitudinalWetResistanceTechnicalIndicator;

    /**
     * 横向湿抗技术指标
     */
    @Schema(description = "横向湿抗技术指标")
    private BigDecimal transverseWetResistanceTechnicalIndicator;

    /**
     * 纵向抗张指数技术指标
     */
    @Schema(description = "纵向抗张指数技术指标")
    private BigDecimal longitudinalTensileIndexTechnicalIndicator;

    /**
     * 横向抗张指数技术指标
     */
    @Schema(description = "横向抗张指数技术指标")
    private BigDecimal transverseTensileIndexTechnicalIndicator;
} 