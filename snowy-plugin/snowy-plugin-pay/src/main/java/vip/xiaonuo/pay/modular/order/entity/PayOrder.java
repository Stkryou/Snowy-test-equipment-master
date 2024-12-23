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
package vip.xiaonuo.pay.modular.order.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.common.pojo.CommonEntity;

import java.util.Date;

/**
 * 订单实体
 *
 * @author xuyuxiang
 * @date 2022/2/23 18:27
 **/
@Getter
@Setter
@TableName("PAY_ORDER")
public class PayOrder extends CommonEntity {

    /** id */
    @Schema(description = "主键")
    private String id;

    /** 租户id */
    @Schema(description = "租户id")
    private String tenantId;

    /** 商户订单号 */
    @Schema(description = "商户订单号")
    private String outTradeNo;

    /** 支付平台订单号 */
    @Schema(description = "支付平台订单号")
    private String tradeNo;

    /** 订单标题 */
    @Schema(description = "订单标题")
    private String subject;

    /** 订单描述 */
    @Schema(description = "订单描述")
    private String body;

    /** 订单金额 */
    @Schema(description = "订单金额")
    private String orderAmount;

    /** 买家id */
    @Schema(description = "买家id")
    private String payUserId;

    /** 买家账号 */
    @Schema(description = "买家账号")
    private String payAccount;

    /** 支付金额 */
    @Schema(description = "支付金额")
    private String payAmount;

    /** 支付平台 */
    @Schema(description = "支付平台")
    private String payPlatform;

    /** 支付状态 */
    @Schema(description = "支付状态")
    private String payStatus;

    /** 支付时间 */
    @Schema(description = "支付时间")
    private Date payTime;

    /** 是否有退款 */
    @Schema(description = "是否有退款")
    private String hasRefund;
}
