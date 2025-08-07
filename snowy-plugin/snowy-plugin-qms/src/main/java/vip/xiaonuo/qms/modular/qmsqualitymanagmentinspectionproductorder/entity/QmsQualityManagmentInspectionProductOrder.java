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
package vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.entity;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.util.Date;

/**
 * 质检产品工单实体
 *
 * @author zhangp
 * @date  2025/03/26 14:35
 **/
@Getter
@Setter
@TableName("BIZ_QUALITY_MANAGMENT_INSPECTION_PRODUCT_ORDER")
public class QmsQualityManagmentInspectionProductOrder {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 生产任务编号 */
    @Schema(description = "生产任务编号")
    private String taskCode;

    /** 生产任务名称 */
    @Schema(description = "生产任务名称")
    private String productTaskName;

    /** 产品编码 */
    @Schema(description = "产品编码")
    private String productNumber;

    /** 产品名称 */
    @Schema(description = "产品名称")
    private String productName;

    /** 规格型号 */
    @Schema(description = "规格型号")
    private String productSpecification;

    /** 车间代码 */
    @Schema(description = "车间代码")
    private String workshop;

    /** 生产线 */
    @Schema(description = "生产线")
    private String productLine;

    /** 计划数 */
    @Schema(description = "计划数")
    private Double plannedQuantity;

//    /** 已计划数 */
//    @Schema(description = "已计划数")
//    private Double alreadyPlannedQuantity;

    /** 计划生产时间 */
    @Schema(description = "计划生产时间")
    private Date planProductionTime;

    /** 计划完成时间 */
    @Schema(description = "计划完成时间")
    private Date planCompleteTime;



//    /** 产出数 */
//    @Schema(description = "产出数")
//    private Integer outputQuantity;
//
//    /** 报废数 */
//    @Schema(description = "报废数")
//    private Integer scrapQusntity;

    /** 生产状态 */
    @Schema(description = "生产状态")
    private String taskState;

    /** 工艺ID */
    @Schema(description = "工艺ID")
    private String processId;

    /** 工艺名称 */
    @Schema(description = "工艺名称")
    private String processName;

    /** 模板ID */
    @Schema(description = "模板ID")
    private String modelId;

    /** 完成数量 */
    @Schema(description = "完成数量")
    private Integer finalNum;

    /** 检验状态 */
    @Schema(description = "检验状态")
    @TableField(exist = false)
    private JSONObject inspectionStatus;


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
    private LocalDateTime createTime;

    /** 创建用户 */
    @Schema(description = "创建用户")
    @TableField(fill = FieldFill.INSERT)
    private String createUser;

    /** 创建用户姓名 */
    @Schema(description = "创建用户姓名")
    @TableField(fill = FieldFill.INSERT)
    private String createUserName;

    /** 更新时间 */
    @Schema(description = "更新时间")
    @TableField(fill = FieldFill.UPDATE)
    private Date updateTime;

    /** 更新用户 */
    @Schema(description = "更新用户")
    @TableField(fill = FieldFill.UPDATE)
    private String updateUser;
}
