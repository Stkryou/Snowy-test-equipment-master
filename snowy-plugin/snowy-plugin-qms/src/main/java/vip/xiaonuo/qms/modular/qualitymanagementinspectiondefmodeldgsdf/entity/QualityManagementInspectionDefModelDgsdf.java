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
package vip.xiaonuo.qms.modular.qualitymanagementinspectiondefmodeldgsdf.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 质量管理-顶古山淀粉检验报告实体
 *
 * @author zhangp
 * @date  2025/06/03 15:29
 **/
@Getter
@Setter
@TableName("BIZ_QUALITY_MANAGEMENT_INSPECTION_DEF_MODEL_DGSDF")
public class QualityManagementInspectionDefModelDgsdf {

    /** 样品编码 */
    @Schema(description = "样品编码")
    private String sampleNumber;

    /** 检测结论 */
    @Schema(description = "检测结论")
    private String jcJl;

    /** PH值检验方法 */
    @Schema(description = "PH值检验方法")
    private String phJyff;

    /** 白度蓝光反射率检验方法 */
    @Schema(description = "白度蓝光反射率检验方法")
    private String bdlgfslJyff;

    /** 细度检验方法 */
    @Schema(description = "细度检验方法")
    private String xdJyff;

    /** 斑点检验方法 */
    @Schema(description = "斑点检验方法")
    private String bdJyff;

    /** 灰分检验方法 */
    @Schema(description = "灰分检验方法")
    private String hfJyff;

    /** 水分检验方法 */
    @Schema(description = "水分检验方法")
    private String sfJyff;

    /** 杂质检验方法 */
    @Schema(description = "杂质检验方法")
    private String zzJyff;

    /** 气味检验方法 */
    @Schema(description = "气味检验方法")
    private String qwJyff;

    /** 滋味检验方法 */
    @Schema(description = "滋味检验方法")
    private String zwJyff;

    /** 色泽和形态检验方法 */
    @Schema(description = "色泽和形态检验方法")
    private String szxtJyff;

    /** PH值判定 */
    @Schema(description = "PH值判定")
    private String phPd;

    /** 白度蓝光反射率判定 */
    @Schema(description = "白度蓝光反射率判定")
    private String bdlgfslPd;

    /** 细度判定 */
    @Schema(description = "细度判定")
    private String xdPd;

    /** 斑点判定 */
    @Schema(description = "斑点判定")
    private String bdPd;

    /** 灰分判定 */
    @Schema(description = "灰分判定")
    private String hfPd;

    /** 水分判定 */
    @Schema(description = "水分判定")
    private String sfPd;

    /** 杂质判定 */
    @Schema(description = "杂质判定")
    private String zzPd;

    /** 气味判定 */
    @Schema(description = "气味判定")
    private String qwPd;

    /** 滋味判定 */
    @Schema(description = "滋味判定")
    private String zwPd;

    /** 色泽和形态判定 */
    @Schema(description = "色泽和形态判定")
    private String szxtPd;

    /** PH值检测结果 */
    @Schema(description = "PH值检测结果")
    private String phJg;

    /** 白度蓝光反射率检测结果 */
    @Schema(description = "白度蓝光反射率检测结果")
    private String bdlgfslJg;

    /** 细度检测结果 */
    @Schema(description = "细度检测结果")
    private String xdJg;

    /** 斑点检测结果 */
    @Schema(description = "斑点检测结果")
    private String bdJg;

    /** 灰分检测结果 */
    @Schema(description = "灰分检测结果")
    private String hfJg;

    /** 水分检测结果 */
    @Schema(description = "水分检测结果")
    private String sfJg;

    /** 杂质检测结果 */
    @Schema(description = "杂质检测结果")
    private String zzJg;

    /** 气味检测结果 */
    @Schema(description = "气味检测结果")
    private String qwJg;

    /** 滋味检测结果 */
    @Schema(description = "滋味检测结果")
    private String zwJg;

    /** 色泽和形态检测结果 */
    @Schema(description = "色泽和形态检测结果")
    private String szxtJcjg;

    /** 检测结论 */
    @Schema(description = "检测结论")
    private String testSummary;

    /** 检测结果 */
    @Schema(description = "检测结果")
    private String testingResult;

    /** 检验方式 */
    @Schema(description = "检验方式")
    private String inspectionMethod;

    /** 检验员级别 */
    @Schema(description = "检验员级别")
    private String inspectorLevel;

    /** 产品类别 */
    @Schema(description = "产品类别")
    private String productType;

    /** 生产许可证号 */
    @Schema(description = "生产许可证号")
    private String productionLicenseNumber;

    /** 本批总产量 */
    @Schema(description = "本批总产量")
    private String ultimateProduction;

    /** 样品来源 */
    @Schema(description = "样品来源")
    private String sampleSource;

    /** 加工工艺 */
    @Schema(description = "加工工艺")
    private String processingTechnic;

    /** 抽样检验日期 */
    @Schema(description = "抽样检验日期")
    private Date dateOfSurvey;

    /** 批次/生产日期 */
    @Schema(description = "批次/生产日期")
    private Date productionDate;

    /** 检验项目 */
    @Schema(description = "检验项目")
    private String inspectionItem;

    /** 检验员证号 */
    @Schema(description = "检验员证号")
    private String inspectorId;

    /** 检验员 */
    @Schema(description = "检验员")
    private String inspector;

    /** 检验人姓名 */
    @Schema(description = "检验人姓名")
    @TableField(exist = false)
    private String clerkName;

    /** 生产地址 */
    @Schema(description = "生产地址")
    private String productionAddress;

    /** 生产商 */
    @Schema(description = "生产商")
    private String producer;

    /** 样品数量 */
    @Schema(description = "样品数量")
    private String sampleQuantity;

    /** 检验标准 */
    @Schema(description = "检验标准")
    private String inspectionStandard;

    /** 质量等级 */
    @Schema(description = "质量等级")
    private String qualityGrade;

    /** 配料 */
    @Schema(description = "配料")
    private String dosing;

    /** 样品名称 */
    @Schema(description = "样品名称")
    private String name;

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
