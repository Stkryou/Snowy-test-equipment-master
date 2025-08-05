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
package vip.xiaonuo.crm.modular.aftersalescustomerrecord.param;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import vip.xiaonuo.crm.modular.aftersalescustomerrecorddetail.entity.BizAfterSalesCustomerRecordDetail;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 售后客户满意度调查表添加参数
 *
 * @author wsx
 * @date  2025/07/25 14:48
 **/
@Getter
@Setter
public class BizAfterSalesCustomerRecordAddParam {

    /** 客户Id */
    @Schema(description = "客户Id")
    private String customerId;

    /** 名称 */
    @Schema(description = "名称")
    private String name;

    /** 城市 */
    @Schema(description = "城市")
    private String city;

    /** 联系人 */
    @Schema(description = "联系人")
    private String contact;

    /** 联系方式 */
    @Schema(description = "联系方式")
    private String contactType;

    /** 产品情况说明 */
    @Schema(description = "产品情况说明")
    private String productAsk;

    /** 回访记录ID */
    @Schema(description = "回访记录ID")
    private String visitRecordId;

    /** 总分 */
    @Schema(description = "总分")
    private BigDecimal total;

    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;

    @TableField(exist = false)
    private List<BizAfterSalesCustomerRecordDetail> bizAfterSalesCustomerRecordDetailList;

}
