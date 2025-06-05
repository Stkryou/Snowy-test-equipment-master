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
package vip.xiaonuo.qms.modular.glglinspectionreport.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 质量管理-顶古山检验报告实体
 *
 * @author zhangp
 * @date  2025/05/29 15:02
 **/
@Getter
@Setter
@TableName("BIZ_GLGL_INSPECTION_REPORT_DGS_HSF")
public class QmsGlglInspectionReport {

    /**样品编号*/
    @Schema(description = "样品编号")
    private String sampleNumber;

    /** 检验结论 */
    @Schema(description = "检验结论")
    private String conclusion;

    /** 丝径备注 */
    @Schema(description = "丝径备注")
    private String sjBz;

    /** 丝径判断 */
    @Schema(description = "丝径判断")
    private String sjPd;

    /** 丝径结果 */
    @Schema(description = "丝径结果")
    private String sjJg;

    /** 断条备注 */
    @Schema(description = "断条备注")
    private String dtBz;

    /** 断条判断 */
    @Schema(description = "断条判断")
    private String dtPd;

    /** 断条结果 */
    @Schema(description = "断条结果")
    private String dtJg;

    /** 水分备注 */
    @Schema(description = "水分备注")
    private String sfBz;

    /** 水分判断 */
    @Schema(description = "水分判断")
    private String sfPd;

    /** 水分结果 */
    @Schema(description = "水分结果")
    private String sfJg;

    /** 杂质备注 */
    @Schema(description = "杂质备注")
    private String zzBz;

    /** 杂质判断 */
    @Schema(description = "杂质判断")
    private String zzPd;

    /** 杂质结果 */
    @Schema(description = "杂质结果")
    private String zzJg;

    /** 气味备注 */
    @Schema(description = "气味备注")
    private String qwBz;

    /** 气味判断 */
    @Schema(description = "气味判断")
    private String qwPd;

    /** 气味结果 */
    @Schema(description = "气味结果")
    private String qwJg;

    /** 色泽备注 */
    @Schema(description = "色泽备注")
    private String szBz;

    /** 色泽判断 */
    @Schema(description = "色泽判断")
    private String szPd;

    /** 色泽结果 */
    @Schema(description = "色泽结果")
    private String szJg;

    /** 形态备注 */
    @Schema(description = "形态备注")
    private String xtBz;

    /** 形态判断 */
    @Schema(description = "形态判断")
    private String xtPd;

    /** 形态结果 */
    @Schema(description = "形态结果")
    private String xtOutcome;

    /** 结果 */
    @Schema(description = "结果")
    private String testResults;

    /** 检测项目 */
    @Schema(description = "检测项目")
    private String testItems;

    /** 检验方式 */
    @Schema(description = "检验方式")
    private String inspectionMethod;

    /** 检验员证号 */
    @Schema(description = "检验员证号")
    private String inspectorId;

    /** 检验员级别 */
    @Schema(description = "检验员级别")
    private String inspectorLevel;

    /** 检验人 */
    @Schema(description = "检验人")
    private String username;

    /** 检验人姓名 */
    @Schema(description = "检验人姓名")
    @TableField(exist = false)
    private String clerkName;

    /** 产品类别 */
    @Schema(description = "产品类别")
    private String productCategory;

    /** 生产地址 */
    @Schema(description = "生产地址")
    private String productionAddress;

    /** 生产许可证 */
    @Schema(description = "生产许可证")
    private String productionLicenseNumber;

    /** 生产商 */
    @Schema(description = "生产商")
    private String manufacturers;

    /** 批次产量 */
    @Schema(description = "批次产量")
    private String batchYield;

    /** 样品数量 */
    @Schema(description = "样品数量")
    private String samplesNumber;

    /** 样品来源 */
    @Schema(description = "样品来源")
    private String source;

    /** 检验标准 */
    @Schema(description = "检验标准")
    private String inspectionStandards;

    /** 加工工艺 */
    @Schema(description = "加工工艺")
    private String process;

    /** 物料 */
    @Schema(description = "物料")
    private String material;

    /** 样品名称 */
    @Schema(description = "样品名称")
    private String name;

    /** 生产日期 */
    @Schema(description = "生产日期")
    private Date productionDate;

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
