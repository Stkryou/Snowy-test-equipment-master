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
package vip.xiaonuo.biz.modular.customers.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.common.pojo.CommonEntity;

import java.util.Date;

/**
 * 售后管理-客户信息实体
 *
 * @author yjy
 * @date  2025/02/20 18:36
 **/
@Getter
@Setter
@TableName("BIZ_AFTER_SALES_CUSTOMERS")
public class BizAfterSalesCustomers extends CommonEntity {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 客户id */
    @Schema(description = "客户id")
    private String customerId;

    /** 客户信息 */
    @Schema(description = "客户信息")
    private String customerName;

    /** 联系人 */
    @Schema(description = "联系人")
    private String contacts;

    /** 电话 */
    @Schema(description = "电话")
    private String phone;

    /** 备注 */
    @Schema(description = "备注")
    private String notes;

    /** 租户id */
    @Schema(description = "租户id")
    private String tenantId;

    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;
}
