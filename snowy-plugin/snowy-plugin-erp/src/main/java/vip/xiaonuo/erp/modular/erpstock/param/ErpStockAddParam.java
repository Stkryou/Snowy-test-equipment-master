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
package vip.xiaonuo.erp.modular.erpstock.param;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * ERP产品库存表添加参数
 *
 * @author zhangp
 * @date  2025/04/28 17:49
 **/
@Getter
@Setter
public class ErpStockAddParam {

    /** 仓库编码 */
    @Schema(description = "仓库编码")
    @ExcelProperty("仓库编码")
    private String number;

    /** 仓库名称 */
    @Schema(description = "仓库名称")
    @ExcelProperty("仓库名称")
    private String warehousrName;

    /** 仓库地址 */
    @Schema(description = "仓库地址")
    @ExcelProperty("仓库地区")
    private String address;

    /** 具体地址 */
    @Schema(description = "具体地址")
    @ExcelProperty("具体地址")
    private String addressDetail;

    /** 仓库状态 */
    @Schema(description = "仓库状态")
    @ExcelProperty("仓库状态")
    private Boolean state;

    /** 仓库性质 */
    @Schema(description = "仓库性质")
    @ExcelProperty("仓库性质")
    private String warehousrType;

    /** 仓库主管 */
    @Schema(description = "仓库主管")
    @ExcelProperty("仓库主管")
    private String warehouseAgent;

    /** 仓库容量/立方 */
    @Schema(description = "仓库容量/立方")
    @ExcelProperty("仓库容量/立方")
    private String warehousrSize;

    /** 联系电话 */
    @Schema(description = "联系电话")
    @ExcelProperty("联系电话")
    private String phone;

    /** 总入库数 */
    @Schema(description = "总入库数")
    @ExcelProperty("总入库数量")
    private BigDecimal totalInCount;

    /** 总出库数 */
    @Schema(description = "总出库数")
    @ExcelProperty("总出库数量")
    private BigDecimal totalOutCount;

    /** 当前库存数 */
    @Schema(description = "当前库存数")
    @ExcelProperty("当前库存数")
    private BigDecimal quantity;

    /** 冻结库存数 */
    @Schema(description = "冻结库存数")
    @ExcelProperty("冻结库存数量")
    private BigDecimal disableQuantity;

    /** 当前可用库存数量 */
    @Schema(description = "当前可用库存数量")
    @ExcelProperty("当前可用库存数量")
    private BigDecimal enableQuantity;

    /** 备注信息 */
    @Schema(description = "备注信息")
    @ExcelProperty("备注信息")
    private BigDecimal remark;

}
