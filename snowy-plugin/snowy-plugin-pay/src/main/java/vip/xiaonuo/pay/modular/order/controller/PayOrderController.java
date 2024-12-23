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
package vip.xiaonuo.pay.modular.order.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import com.github.xiaoymin.knife4j.annotations.ApiSupport;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.constraints.NotEmpty;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.pay.modular.order.entity.PayOrder;
import vip.xiaonuo.pay.modular.order.entity.PayOrderDetails;
import vip.xiaonuo.pay.modular.order.entity.PayOrderRefund;
import vip.xiaonuo.pay.modular.order.param.PayOrderIdParam;
import vip.xiaonuo.pay.modular.order.param.PayOrderPageParam;
import vip.xiaonuo.pay.modular.order.param.PayOrderRefundParam;
import vip.xiaonuo.pay.modular.order.service.PayOrderDetailsService;
import vip.xiaonuo.pay.modular.order.service.PayOrderService;

import javax.validation.Valid;
import java.util.List;

/**
 * 订单控制器
 *
 * @author xuyuxiang
 * @date 2022/2/23 18:26
 **/
@Tag(name = "订单控制器")
@ApiSupport(author = "SNOWY_TEAM", order = 3)
@RestController
@Validated
public class PayOrderController {

    @Resource
    private PayOrderService payOrderService;

    @Resource
    private PayOrderDetailsService payOrderDetailsService;

    /**
     * 获取订单分页
     *
     * @author xuyuxiang
     * @date 2022/4/24 20:00
     */
    @ApiOperationSupport(order = 1)
    @Operation(summary = "获取订单分页")
    @GetMapping("/pay/order/page")
    public CommonResult<Page<PayOrder>> page(PayOrderPageParam payOrderPageParam) {
        return CommonResult.data(payOrderService.page(payOrderPageParam));
    }

    /**
     * 获取订单明细列表
     *
     * @author xuyuxiang
     * @date 2022/4/24 20:00
     */
    @ApiOperationSupport(order = 2)
    @Operation(summary = "获取订单明细列表")
    @GetMapping("/pay/order/detailsList")
    public CommonResult<List<PayOrderDetails>> detailsList(@Valid PayOrderIdParam payOrderIdParam) {
        return CommonResult.data(payOrderDetailsService.orderDetailsList(payOrderIdParam.getId()));
    }

    /**
     * 获取退款列表
     *
     * @author xuyuxiang
     * @date 2022/4/24 20:00
     */
    @ApiOperationSupport(order = 3)
    @Operation(summary = "获取退款列表")
    @GetMapping("/pay/order/refundList")
    public CommonResult<List<PayOrderRefund>> refundList(@Valid PayOrderIdParam payOrderIdParam) {
        return CommonResult.data(payOrderService.refundList(payOrderIdParam));
    }

    /**
     * 执行退款
     *
     * @author xuyuxiang
     * @date 2022/4/24 20:00
     */
    @ApiOperationSupport(order = 4)
    @Operation(summary = "执行退款")
    @PostMapping("/pay/order/doRefund")
    public CommonResult<String> doRefund(@RequestBody @Valid PayOrderRefundParam payOrderRefundParam) {
        payOrderService.doRefund(payOrderRefundParam);
        return CommonResult.ok();
    }

    /**
     * 删除订单
     *
     * @author xuyuxiang
     * @date 2022/4/24 20:00
     */
    @ApiOperationSupport(order = 5)
    @Operation(summary = "删除订单")
    @CommonLog("删除订单")
    @PostMapping("/pay/order/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                               List<PayOrderIdParam> payOrderIdParamList) {
        payOrderService.delete(payOrderIdParamList);
        return CommonResult.ok();
    }

    /**
     * 同步订单
     *
     * @author xuyuxiang
     * @date 2022/4/24 20:00
     */
    @ApiOperationSupport(order = 6)
    @Operation(summary = "同步订单")
    @CommonLog("同步订单")
    @PostMapping("/pay/order/sync")
    public CommonResult<String> sync(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                               List<PayOrderIdParam> payOrderIdParamList) {
        payOrderService.sync(payOrderIdParamList);
        return CommonResult.ok();
    }

    /**
     * 关闭订单
     *
     * @author xuyuxiang
     * @date 2022/4/24 20:00
     */
    @ApiOperationSupport(order = 7)
    @Operation(summary = "关闭订单")
    @CommonLog("关闭订单")
    @PostMapping("/pay/order/close")
    public CommonResult<String> close(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                  List<PayOrderIdParam> payOrderIdParamList) {
        payOrderService.close(payOrderIdParamList);
        return CommonResult.ok();
    }
}
