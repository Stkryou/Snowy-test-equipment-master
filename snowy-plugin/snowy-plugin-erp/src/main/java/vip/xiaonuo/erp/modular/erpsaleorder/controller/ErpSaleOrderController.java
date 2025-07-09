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
package vip.xiaonuo.erp.modular.erpsaleorder.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.erp.modular.erpsaleorder.entity.ErpSaleOrder;
import vip.xiaonuo.erp.modular.erpsaleorder.param.*;
import vip.xiaonuo.erp.modular.erpsaleorder.service.ErpSaleOrderService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * ERP销售订单表控制器
 *
 * @author zhangp
 * @date  2025/04/28 17:46
 */
@Tag(name = "ERP销售订单表控制器")
@RestController
@Validated
public class ErpSaleOrderController {

    @Resource
    private ErpSaleOrderService erpSaleOrderService;

    /**
     * 获取ERP销售订单表分页
     *
     * @author zhangp
     * @date  2025/04/28 17:46
     */
    @Operation(summary = "获取ERP销售订单表分页")
    @SaCheckPermission("/erp/erpsaleorder/page")
    @GetMapping("/erp/erpsaleorder/page")
    public CommonResult<Page<ErpSaleOrder>> page(ErpSaleOrderPageParam erpSaleOrderPageParam) {
        return CommonResult.data(erpSaleOrderService.page(erpSaleOrderPageParam));
    }

    /**
     * 添加ERP销售订单表
     *
     * @author zhangp
     * @date  2025/04/28 17:46
     */
    @Operation(summary = "添加ERP销售订单表")
    @CommonLog("添加ERP销售订单表")
    @SaCheckPermission("/erp/erpsaleorder/add")
    @PostMapping("/erp/erpsaleorder/add")
    public CommonResult<String> add(@RequestBody @Valid ErpSaleOrderAddParam erpSaleOrderAddParam) {
        erpSaleOrderService.add(erpSaleOrderAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑ERP销售订单表
     *
     * @author zhangp
     * @date  2025/04/28 17:46
     */
    @Operation(summary = "编辑ERP销售订单表")
    @CommonLog("编辑ERP销售订单表")
    @SaCheckPermission("/erp/erpsaleorder/edit")
    @PostMapping("/erp/erpsaleorder/edit")
    public CommonResult<String> edit(@RequestBody @Valid ErpSaleOrderEditParam erpSaleOrderEditParam) {
        erpSaleOrderService.edit(erpSaleOrderEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除ERP销售订单表
     *
     * @author zhangp
     * @date  2025/04/28 17:46
     */
    @Operation(summary = "删除ERP销售订单表")
    @CommonLog("删除ERP销售订单表")
    @SaCheckPermission("/erp/erpsaleorder/delete")
    @PostMapping("/erp/erpsaleorder/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<ErpSaleOrderIdParam> erpSaleOrderIdParamList) {
        erpSaleOrderService.delete(erpSaleOrderIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取ERP销售订单表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:46
     */
    @Operation(summary = "获取ERP销售订单表详情")
    @SaCheckPermission("/erp/erpsaleorder/detail")
    @GetMapping("/erp/erpsaleorder/detail")
    public CommonResult<ErpSaleOrder> detail(@Valid ErpSaleOrderIdParam erpSaleOrderIdParam) {
        return CommonResult.data(erpSaleOrderService.detail(erpSaleOrderIdParam));
    }

    /**
     * 销售订单生成生产计划
     */
//    @Operation(summary = "销售订单生成生产计划")
//    @SaCheckPermission("/erp/erpsaleorder/toproductplan")
//    @PostMapping("/erp/erpsaleorder/toproductplan")
//    public CommonResult<JSONObject> generateProductPlan(@RequestBody @Valid ErpSaleOrder saleOrder){
//        return CommonResult.data(erpSaleOrderService.generateProductPlan(saleOrder));
//    }

    /**
     * 销售订单确认
     */
    @Operation(summary = "销售订单确认（）")
    @SaCheckPermission("/erp/erpsaleorder/conform")
    @PostMapping("/erp/erpsaleorder/conform")
    public CommonResult<JSONObject> saleOrderConform(@RequestBody @Valid ErpSaleOrder saleOrder){
        return CommonResult.data(erpSaleOrderService.saleOrderConform(saleOrder));
    }

    @Operation(summary = "销售订单下推-生产计划")
    @SaCheckPermission("/erp/erpsaleorder/pushDownSCJH")
    @PostMapping("/erp/erpsaleorder/pushDownSCJH")
    public CommonResult<JSONObject> pushDownSCJH(@RequestBody @Valid ErpSaleOrderSCJHParam scjhParam){
        return CommonResult.data(erpSaleOrderService.pushDownSCJH(scjhParam));
    }

}
