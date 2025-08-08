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
package vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.util.ParseExcelConverter;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;

/**
 * 质检产品工单添加参数
 *
 * @author zhangp
 * @date  2025/03/26 14:35
 **/
@Getter
@Setter
@ExcelIgnoreUnannotated
public class QmsQualityManagmentInspectionProductOrderAddParam {

    /** 生产任务名称 */
    @Schema(description = "生产任务名称")
    @ExcelProperty(value = "生产任务", index = 0)
    private String taskCode;

    /** 产品编码 */
    @Schema(description = "产品编码")
    @ExcelProperty(value = "产品编码", index = 1)
    private String productNumber;

    /** 产品名称 */
    @Schema(description = "产品名称")
    @ExcelProperty(value = "产品名称", index = 2)
    private String productName;

    /** 规格型号 */
    @Schema(description = "规格型号")
    @ExcelProperty(value = "规格型号", index = 3)
    private String productSpecification;

    /** 车间代码 */
    @Schema(description = "车间代码")
    @ExcelProperty(value = "生产车间", index = 4)
    private String workshop;

    /** 完成数量 */
    @Schema(description = "完成数量")
    // 模板中暂未提供该列，未标注则不参与映射
    private Integer finalNum;


    /** 生产线 */
    @Schema(description = "生产线")
    @ExcelProperty(value = "生产线", index = 5)
    private String productLine;

    /** 计划数 */
    @Schema(description = "计划数")
    @ExcelProperty(value = "计划数量", index = 6, converter = ParseExcelConverter.class)
    private Double plannedQuantity;

    /** 生产状态 */
    @Schema(description = "生产状态")
    @ExcelProperty(value = "任务状态", index = 7)
    private String taskState;

    /** 计划生产时间 */
    @Schema(description = "计划生产时间")
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    // 模板中若无此列，不标注保持忽略
    private Date planProductionTime;

    /** 计划完成时间 */
    @Schema(description = "计划完成时间")
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    // 模板中若无此列，不标注保持忽略
    private Date planCompleteTime;

    /** 产出数 */
//    @Schema(description = "产出数")
//    private Integer outputQuantity;
//
//    /** 报废数 */
//    @Schema(description = "报废数")
//    private Integer scrapQusntity;
//
//    /** 返修数 */
//    @Schema(description = "返修数")
//    private Integer calledQuantity;

    /** 工艺ID */
//    @Schema(description = "工艺ID")
//    private String processId;
//
//    /** 工艺名称 */
//    @Schema(description = "工艺名称")
//    private String processName;
//
    /** 模板ID */
    @Schema(description = "模板ID")
    // 不参与导入
    private String modelId;

    /** 创建时间 */
    @Schema(description = "创建时间")
    @ExcelProperty(value = "创建时间", index = 8)
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /** 创建人 */
    @Schema(description = "创建人")
    @ExcelProperty(value = "创建人", index = 9)
    private String createUserName;

//    /** 扩展信息 */
//    @Schema(description = "扩展信息")
//    private String extJson;

}
