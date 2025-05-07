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
package vip.xiaonuo.erp.modular.erpbasicprocess.param;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * ERP基础数据生产工序表添加参数
 *
 * @author zhangp
 * @date  2025/04/28 17:10
 **/
@Getter
@Setter
public class ErpBasicProcessAddParam {

    /** 工序编码 */
    @Schema(description = "工序编码")
    @ExcelProperty("工序编码")
    private String number;

    /** 工序名称 */
    @Schema(description = "工序名称")
    @ExcelProperty("工序名称")
    private String name;

    /** 生成班组 */
    @Schema(description = "生成班组")
    @ExcelProperty("生产班组")
    private String team;

    /** 班组长ID */
    @Schema(description = "班组长ID")
    @ExcelProperty("班组长")
    private String teamLeaderId;

    /** 班组人数 */
    @Schema(description = "班组人数")
    @ExcelProperty("班组人数")
    private Integer teamCount;

    /** 质检员ID */
    @Schema(description = "质检员ID")
    @ExcelProperty("质检员")
    private String qualityInspectorId;

}
