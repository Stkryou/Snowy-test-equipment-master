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
package vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

/**
 * 质量管理_任务执行_模块管理实体
 *
 * @author zhangp
 * @date  2025/03/26 14:51
 **/
@Getter
@Setter
@TableName("BIZ_QUALITY_MANAGMENT_INSPECTION_TASK")
public class QmsQualityManagmentInspectionTask {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 生产工单ID */
    @Schema(description = "生产工单ID")
    private String processOrderId;

    /** 任务清单ID */
    @Schema(description = "质检清单ID")
    private String actionId;

    /** 产品编码 */
    @Schema(description = "产品编码")
    private String productNumber;

    /** 产品名称 */
    @Schema(description = "产品名称")
    private String productName;

    /** 产品规格 */
    @Schema(description = "产品规格")
    private String productSpecification;

    /** 质检定义模板ID */
    @Schema(description = "质检定义模板ID")
    private String modelId;

    /** 工序名称 */
    @Schema(description = "工序名称")
    private String processName;

    /** 质检计划名称 */
    @Schema(description = "质检计划名称")
    private String inspectionName;

    /** 质检项目名称 */
    @Schema(description = "质检项目名称")
    private String projectName;

    /** 上控制限 */
    @Schema(description = "上控制限")
    private Double limitUp;

    /** 下控制限 */
    @Schema(description = "下控制限")
    private Double limitDown;

    /** 单位 */
    @Schema(description = "单位")
    private String abbreviation;

    /** 判定结果 */
    @Schema(description = "判定结果")
    private String judgmentResult;

    /** 图片是否上传 */
    @Schema(description = "图片是否上传")
    private String isImageUpload;

    /** 图片上传 */
    @Schema(description = "图片上传")
    @TableField(exist = false)
    private String imageUpload;

    /** 缩略图 */
    @Schema(description = "缩略图")
    private String thumbnailImage;

    /** 检测工具 */
    @Schema(description = "检测工具")
    private String checkTool;

    /** 显示SPC */
    @Schema(description = "显示SPC")
    private String showSpc;

    /** 质检类型1(首检) */
    @Schema(description = "质检类型1(首检)")
    private String qualityCheckTypeFirst;

    /** 是否必须1 */
    @Schema(description = "是否必须1")
    private String isRequiredFirst;

    /** 样本数量1 */
    @Schema(description = "样本数量1")
    private String sampleQuanityFirst;

    /** 触发类型1 */
    @Schema(description = "触发类型1")
    private String triggerTypeFirst;

    /** 间隔时间1 */
    @Schema(description = "间隔时间1")
    private String intervalTimeFirst;

    /** 质检类型2(巡检) */
    @Schema(description = "质检类型2(巡检)")
    private String qualityCheckTypePatrol;

    /** 是否必须2 */
    @Schema(description = "是否必须2")
    private String isRequiredPatrol;

    /** 样本数量2 */
    @Schema(description = "样本数量2")
    private String sampleQuanityPatrol;

    /** 触发类型2 */
    @Schema(description = "触发类型2")
    private String triggerTypePatrol;

    /** 间隔时间2 */
    @Schema(description = "间隔时间2")
    private String intervalTimePatrol;

    /** 质检类型3(自检) */
    @Schema(description = "质检类型3(自检)")
    private String qualityCheckTypeSelf;

    /** 是否必须3 */
    @Schema(description = "是否必须3")
    private String isRequiredSelf;

    /** 样本数量3 */
    @Schema(description = "样本数量3")
    private String sampleQuanitySelf;

    /** 触发类型3 */
    @Schema(description = "触发类型3")
    private String triggerTypeSelf;

    /** 间隔时间3 */
    @Schema(description = "间隔时间3")
    private String intervalTimeSelf;

    /** 质检类型4(末检) */
    @Schema(description = "质检类型4(末检)")
    private String qualityCheckTypeFinal;

    /** 是否必须4 */
    @Schema(description = "是否必须4")
    private String isRequiredFinal;

    /** 样本数量4 */
    @Schema(description = "样本数量4")
    private String sampleQuanityFinal;

    /** 触发类型4 */
    @Schema(description = "触发类型4")
    private String triggerTypeFinal;

    /** 间隔时间4 */
    @Schema(description = "间隔时间4")
    private String intervalTimeFinal;

    /** 质检结果 */
    @Schema(description ="质检结果")
    private String qualityCheckResult;

    /** 质检结果 */
    @Schema(description ="质检结果数值")
    private String qualityCheckResultValue;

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
