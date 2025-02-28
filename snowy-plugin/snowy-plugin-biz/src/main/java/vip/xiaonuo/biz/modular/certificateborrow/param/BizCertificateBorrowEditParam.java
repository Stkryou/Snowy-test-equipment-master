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
package vip.xiaonuo.biz.modular.certificateborrow.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 证书借用编辑参数
 *
 * @author yong
 * @date  2025/02/28 11:36
 **/
@Getter
@Setter
public class BizCertificateBorrowEditParam {

    /** 主键 */
    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "id不能为空")
    private String id;

    /** 证书id */
    @Schema(description = "证书id")
    private String certificateId;

    /** 借用人id */
    @Schema(description = "借用人id")
    private String borrowId;

    /** 借用日期 */
    @Schema(description = "借用日期")
    private Date borrowDate;

    /** 事由 */
    @Schema(description = "事由")
    private String subjectMatter;

    /** 备注 */
    @Schema(description = "备注")
    private String notes;

    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;

    /** 归还日期 */
    @Schema(description = "归还日期")
    private Date returnDate;
}
