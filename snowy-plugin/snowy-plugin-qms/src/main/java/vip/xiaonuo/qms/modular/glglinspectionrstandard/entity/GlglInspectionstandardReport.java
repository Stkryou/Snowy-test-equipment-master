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
package vip.xiaonuo.qms.modular.glglinspectionrstandard.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 质量管理-检测报告实体
 *
 * @author zhangp
 * @date  2025/05/29 15:35
 **/
@Getter
@Setter
@TableName("BIZ_GLGL_INSPECTION_REPORT")
public class GlglInspectionstandardReport {

    /** 上传附件 */
    @Schema(description = "上传附件")
    private String file;

    /** 抽检结果 */
    @Schema(description = "抽检结果")
    private String outcome;

    /** 检验人 */
    @Schema(description = "检验人")
    private String inspectors;

    /** 分析方法 */
    @Schema(description = "分析方法")
    private String analyticalMethods;

    /** 不合格原因 */
    @Schema(description = "不合格原因")
    private String cause;

    /** 不合格数量 */
    @Schema(description = "不合格数量")
    private String unqualifiedQuantity;

    /** 合格数量 */
    @Schema(description = "合格数量")
    private String qualifiedQuantity;

    /** 抽检数量 */
    @Schema(description = "抽检数量")
    private String quantity;

    /** 产品批次 */
    @Schema(description = "产品批次")
    private String batch;

    /** 产品名称 */
    @Schema(description = "产品名称")
    private String name;

    /** 检测时间 */
    @Schema(description = "检测时间")
    private Date date;

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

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
}
