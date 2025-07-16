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
package vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.param;

import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

/**
 * 质量管理_质检定义_模版添加参数
 *
 * @author liyp
 * @date  2025/03/25 09:46
 **/
@Getter
@Setter
public class QmsQualityManagementInspectionDefModelExportParam {

//    /** 模版名称 */
//    @Schema(description = "模版名称", requiredMode = Schema.RequiredMode.REQUIRED)
//    @NotBlank(message = "moudleName不能为空")
//    private String moudleName;

    /** 产品编码 */
    @Schema(description = "产品编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "moudleName不能为空")
    @ExcelProperty("产品编码")
    private String productNumber;

    /** 产品名称 */
    @Schema(description = "产品名称", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "moudleName不能为空")
    @ExcelProperty("产品名称")
    private String productName;

    /** 规格型号 */
    @Schema(description = "规格型号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "moudleName不能为空")
    @ExcelProperty("规格型号")
    private String productSpecification;

    /** 工序名称 */
    @Schema(description = "工序名称")
    @ExcelProperty("工序名称")
    private String processName;

    /** 质检计划名称 */
    @Schema(description = "质检计划名称")
    @ExcelProperty("产质检计划")
    private String inspectionName;

    /** 质检项目名称 */
    @Schema(description = "质检项目名称")
    @ExcelProperty("质检项目")
    private String projectName;

    /** 标准值 */
    @Schema(description = "标准值")
    @ExcelProperty("标准值")
    private String targetValue;

    /** 上控制限 */
    @Schema(description = "上控制限")
    @ExcelProperty("上控制限")
    private Double limitUp;

    /** 下控制限 */
    @Schema(description = "下控制限")
    @ExcelProperty("下控制限")
    private Double limitDown;

    /** 单位 */
    @Schema(description = "单位")
    @ExcelProperty("单位")
    private String abbreviation;

    /** 判定结果 */
    @Schema(description = "判定结果")
    @ExcelProperty("判断结果")
    private String judgmentResult;

    /** 图片是否上传 */
    @Schema(description = "图片是否上传")
    @ExcelProperty("是否图片上传")
    private String isImageUpload;

    /** 检测工具 */
    @Schema(description = "检测工具")
    @ExcelProperty("检测工具")
    private String checkTool;

    /** 首检数量 */
    @Schema(description = "首检数量")
    @ExcelProperty("首检数量")
    private String firstCheckNum;

    /** 巡检数量 */
    @Schema(description = "巡检数量")
    @ExcelProperty("巡检数量")
    private String partRolCheckNum;

    /** 自检数量 */
    @Schema(description = "自检数量")
    @ExcelProperty("自检数量")
    private String selfCheckNum;

    /** 末检数量 */
    @Schema(description = "末检数量")
    @ExcelProperty("末检数量")
    private String finalCheckNum;

//    /** 是否显示SPC */
//    @Schema(description = "是否显示SPC")
//    private String showSpc;
//
//    /** 模板ID */
//    @Schema(description = "模板ID")
//    private String modelId;
//
//    /** 租户id */
//    @Schema(description = "租户id")
//    private String tenantId;
//
//    /** 扩展信息 */
//    @Schema(description = "扩展信息")
//    private String extJson;
//
//    /** 删除标志 */
//    @Schema(description = "删除标志")
//    @TableLogic
//    @TableField(fill = FieldFill.INSERT)
//    private String deleteFlag;
//
//    /** 创建时间 */
//    @Schema(description = "创建时间")
//    @TableField(fill = FieldFill.INSERT)
//    private Date createTime;
//
//    /** 创建用户 */
//    @Schema(description = "创建用户")
//    @TableField(fill = FieldFill.INSERT)
//    private String createUser;
//
//    /** 更新时间 */
//    @Schema(description = "更新时间")
//    @TableField(fill = FieldFill.UPDATE)
//    private Date updateTime;
//
//    /** 更新用户 */
//    @Schema(description = "更新用户")
//    @TableField(fill = FieldFill.UPDATE)
//    private String updateUser;

}
