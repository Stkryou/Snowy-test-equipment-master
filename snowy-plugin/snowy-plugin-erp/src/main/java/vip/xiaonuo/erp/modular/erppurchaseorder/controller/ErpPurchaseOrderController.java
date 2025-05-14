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
package vip.xiaonuo.erp.modular.erppurchaseorder.controller;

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
import vip.xiaonuo.erp.modular.erppurchaseorder.entity.ErpPurchaseOrder;
import vip.xiaonuo.erp.modular.erppurchaseorder.param.ErpPurchaseOrderAddParam;
import vip.xiaonuo.erp.modular.erppurchaseorder.param.ErpPurchaseOrderEditParam;
import vip.xiaonuo.erp.modular.erppurchaseorder.param.ErpPurchaseOrderIdParam;
import vip.xiaonuo.erp.modular.erppurchaseorder.param.ErpPurchaseOrderPageParam;
import vip.xiaonuo.erp.modular.erppurchaseorder.service.ErpPurchaseOrderService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * ERP采购订单表控制器
 *
 * @author zhangp
 * @date  2025/04/28 17:42
 */
@Tag(name = "ERP采购订单表控制器")
@RestController
@Validated
public class ErpPurchaseOrderController {

    @Resource
    private ErpPurchaseOrderService erpPurchaseOrderService;

    /**
     * 获取ERP采购订单表分页
     *
     * @author zhangp
     * @date  2025/04/28 17:42
     */
    @Operation(summary = "获取ERP采购订单表分页")
    @SaCheckPermission("/erp/erppurchaseorder/page")
    @GetMapping("/erp/erppurchaseorder/page")
    public CommonResult<Page<ErpPurchaseOrder>> page(ErpPurchaseOrderPageParam erpPurchaseOrderPageParam) {
        return CommonResult.data(erpPurchaseOrderService.page(erpPurchaseOrderPageParam));
    }

    /**
     * 添加ERP采购订单表
     *
     * @author zhangp
     * @date  2025/04/28 17:42
     */
    @Operation(summary = "添加ERP采购订单表")
    @CommonLog("添加ERP采购订单表")
    @SaCheckPermission("/erp/erppurchaseorder/add")
    @PostMapping("/erp/erppurchaseorder/add")
    public CommonResult<String> add(@RequestBody @Valid ErpPurchaseOrderAddParam erpPurchaseOrderAddParam) {
        erpPurchaseOrderService.add(erpPurchaseOrderAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑ERP采购订单表
     *
     * @author zhangp
     * @date  2025/04/28 17:42
     */
    @Operation(summary = "编辑ERP采购订单表")
    @CommonLog("编辑ERP采购订单表")
    @SaCheckPermission("/erp/erppurchaseorder/edit")
    @PostMapping("/erp/erppurchaseorder/edit")
    public CommonResult<String> edit(@RequestBody @Valid ErpPurchaseOrderEditParam erpPurchaseOrderEditParam) {
        erpPurchaseOrderService.edit(erpPurchaseOrderEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除ERP采购订单表
     *
     * @author zhangp
     * @date  2025/04/28 17:42
     */
    @Operation(summary = "删除ERP采购订单表")
    @CommonLog("删除ERP采购订单表")
    @SaCheckPermission("/erp/erppurchaseorder/delete")
    @PostMapping("/erp/erppurchaseorder/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<ErpPurchaseOrderIdParam> erpPurchaseOrderIdParamList) {
        erpPurchaseOrderService.delete(erpPurchaseOrderIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取ERP采购订单表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:42
     */
    @Operation(summary = "获取ERP采购订单表详情")
    @SaCheckPermission("/erp/erppurchaseorder/detail")
    @GetMapping("/erp/erppurchaseorder/detail")
    public CommonResult<ErpPurchaseOrder> detail(@Valid ErpPurchaseOrderIdParam erpPurchaseOrderIdParam) {
        return CommonResult.data(erpPurchaseOrderService.detail(erpPurchaseOrderIdParam));
    }

    /**
     * 采购订单确认
     */
    @Operation(summary = "ERP采购订单确认")
    @SaCheckPermission("/erp/erppurchaseorder/conform")
    @PostMapping("/erp/erppurchaseorder/conform")
    public CommonResult<JSONObject> conform(@RequestBody @Valid ErpPurchaseOrder purchaseOrder){
        return CommonResult.data(erpPurchaseOrderService.conform(purchaseOrder));
    }

}
