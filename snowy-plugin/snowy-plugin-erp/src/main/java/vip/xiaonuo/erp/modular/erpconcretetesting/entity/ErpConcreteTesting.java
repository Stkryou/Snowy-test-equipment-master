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
package vip.xiaonuo.erp.modular.erpconcretetesting.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.Date;

/**
 * ERP混凝土检验记录实体
 *
 * @author zhangp
 * @date  2025/07/11 18:22
 **/
@Getter
@Setter
@TableName("BIZ_ERP_CONCRETE_TESTING")
public class ErpConcreteTesting {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 取样日期 */
    @Schema(description = "取样日期")
    private Date samplingDate;

    /** 工程名称 */
    @Schema(description = "工程名称")
    private String projectName;

    /** 结构部位 */
    @Schema(description = "结构部位")
    private String component;

    /** 施工方式 */
    @Schema(description = "施工方式")
    private String constructionMethod;

    /** 强度等级 */
    @Schema(description = "强度等级")
    private String strengthGrade;

    /** 配比编号 */
    @Schema(description = "配比编号")
    private String mixDesignNumber;

    /** 取样时间  */
    @Schema(description = "取样时间 ")
    private Date samplingTime;

    /** 生产线 */
    @Schema(description = "生产线")
    private Integer productionLine;

    /** 组数 */
    @Schema(description = "组数")
    private Integer numberOfSamples;

    /** 样品编号 */
    @Schema(description = "样品编号")
    private String sampleId;

    /** 设计坍落度(mm) */
    @Schema(description = "设计坍落度(mm)")
    private String designedSlumpMm;

    /** 实测坍落度(mm) */
    @Schema(description = "实测坍落度(mm)")
    private String measuredSlumpMm;

    /** 和易性 */
    @Schema(description = "和易性")
    private String workability;

    /** 实验日期 */
    @Schema(description = "实验日期")
    private Date testingDate;

    /** 龄期(d) */
    @Schema(description = "龄期(d)")
    private String curingAgeDays;

    /** 单个强度(MPa) */
    @Schema(description = "单个强度(MPa)")
    private String individualStrengthMpa;

    /** 代表值(MPa) */
    @Schema(description = "代表值(MPa)")
    private String representativeStrengthMpa;

    /** 实验人 */
    @Schema(description = "实验人")
    private String testedBy;

    /** 备注 */
    @Schema(description = "备注")
    private String remarks;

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
