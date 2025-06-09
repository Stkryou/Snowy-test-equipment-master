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
package vip.xiaonuo.mes.modular.materialinfo.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 物料信息编辑参数
 *
 * @author yong
 * @date  2025/01/02 11:15
 **/
@Getter
@Setter
public class MaterialInfoEditParam {

    /** 主键 */
    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "id不能为空")
    private String id;

    /**工序代码 */
    @Schema(description = "工序代码")
    private String processCode;

    /**工艺流程代码 */
    @Schema(description = "工艺流程代码")
    private String flowCode;

    /** 分类ID */
    @Schema(description = "分类ID")
    private String categoryId;

    /** 物料编码 */
    @Schema(description = "物料编码")
    private String materialCode;

    /** 物料名称 */
    @Schema(description = "物料名称")
    private String materialName;

    /** 规格型号 */
    @Schema(description = "规格型号")
    private String materialSpec;

    /** 单位 */
    @Schema(description = "单位")
    private String materialUnit;

    /** 产品图片 */
    @Schema(description = "产品图片")
    private String materialImg;

    /** 1：启用   0：停用 */
    @Schema(description = "1：启用   0：停用")
    private Integer enabled;

    /** 备注 */
    @Schema(description = "备注")
    private String notes;

    /** 排序码 */
    @Schema(description = "排序码")
    private Integer sortCode;

    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;

}
