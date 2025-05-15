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
package vip.xiaonuo.erp.modular.erpbasicprojectdesign.param;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * ERP基础数据方案设计表添加参数
 *
 * @author zhangp
 * @date  2025/04/28 17:18
 **/
@Getter
@Setter
public class ErpBasicProjectDesignAddParam {

    /** 方案名称 */
    @Schema(description = "方案名称")
    @ExcelProperty("方案名称")
    private String name;

    /** 方案设计编码 */
    @Schema(description = "方案编码")
    private String number;

    /** 选择报价单ID */
    @Schema(description = "选择报价单ID")
    @ExcelProperty("选择报价单")
    private String quotationId;

    /** 设计完工需求日期 */
    @Schema(description = "设计完工需求日期")
    @ExcelProperty("设计完工需求日期")
    private Date designCompletionDate;

    /** 创建用户 */
    @Schema(description = "创建用户")
    @ExcelProperty("创建用户")
    private String createUser;

    /** 创建时间 */
    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private Date createTime;

    /** 所属部门ID */
    @Schema(description = "所属部门ID")
    @ExcelProperty("所属部门")
    private String department;

}
