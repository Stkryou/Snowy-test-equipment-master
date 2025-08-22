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
package vip.xiaonuo.qms.modular.qmscommoniqcitem.param;

import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * qms-IQC质检明细添加参数
 *
 * @author zhangp
 * @date  2025/07/25 09:38
 **/
@Getter
@Setter
public class QmsCommonIqcItemAddParam {

    /** 质检单id */
    @Schema(description = "质检单id")
    private String inspectionId;

    /** 排序id */
    @Schema(description = "排序id")
    private String uid;

    /** 检验方式 */
    @Schema(description = "检验方式")
    private String inspectionMethod;

    /** 抽检产品id */
    @Schema(description = "抽检产品id")
    private String productId;

    /** 外观检验 */
    @Schema(description = "外观检验")
    private String visualInspection;

    /** 功能检验 */
    @Schema(description = "功能检验")
    private String fuctionInspection;

    /** 结论 */
    @Schema(description = "结论")
    private String conclusion;

    /** 不合格原因 */
    @Schema(description = "不合格原因")
    private String defectCause;

    /** 备注 */
    @Schema(description = "备注")
    private String remarks;

    /** 登记时间 */
    @Schema(description = "登记时间")
    private Date registration;

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

}
