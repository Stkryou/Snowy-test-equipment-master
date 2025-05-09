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
package vip.xiaonuo.erp.modular.erpcustom.param;

import cn.hutool.json.JSONObject;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * ERP客户表添加参数
 *
 * @author zhangp
 * @date  2025/04/28 17:19
 **/
@Getter
@Setter
public class ErpCustomAddParam {

    /** 客户编码 */
    @Schema(description = "客户编码")
    private String customNumber;

    /** 客户名称 */
    @Schema(description = "客户名称")
    @ExcelProperty("客户名称")
    private String customName;

    /** 客户分类 */
    @Schema(description = "客户分类")
    @ExcelProperty("客户分类")
    private String type;

    /** 客户来源 */
    @Schema(description = "客户来源")
    @ExcelProperty("客户来源")
    private String customResource;

    /** 价格等级 */
    @Schema(description = "价格等级")
    @ExcelProperty("价格等级")
    private String priveLevel;

    /** 结算周期 */
    @Schema(description = "结算周期")
    @ExcelProperty("结算周期")
    private String settlementCycle;

    /** 客户标签 */
    @Schema(description = "客户标签")
    @ExcelProperty("客户标签")
    private String customLable;

    /** 客户所在地区 */
    @Schema(description = "客户所在地区")
    @ExcelProperty("客户所在地区")
    private String location;

    /** 具体地址 */
    @Schema(description = "具体地址")
    @ExcelProperty("具体地址")
    private String locarionDetail;

    /** 发票抬头 **/
    @Schema(description ="发票抬头")
    @ExcelProperty("发票抬头")
    private String invoiceHeader;

    /** 发票税号 **/
    @Schema(description ="发票税号")
    @ExcelProperty("发票税号")
    private String taxpayerIdentificationNumber;

    /** 税种 **/
    @Schema(description ="税种")
    @ExcelProperty("税种")
    private String dutyType;

    /** 增值税税率 **/
    @Schema(description = "增值税税率")
    @ExcelProperty("增值税税率")
    private String vatRate;

    /** 开户电话 */
    @Schema(description = "开户电话")
    @ExcelProperty("开户电话")
    private String bankPhone;

    /** 开户行名称 */
    @Schema(description = "开户行名称")
    @ExcelProperty("开户银行")
    private String bankName;

    /** 开户账号 */
    @Schema(description = "开户账号")
    @ExcelProperty("银行账户")
    private String bankCount;

    /** 开户地址 */
    @Schema(description = "收票邮箱")
    @ExcelProperty("收票邮箱")
    private String email;

}
