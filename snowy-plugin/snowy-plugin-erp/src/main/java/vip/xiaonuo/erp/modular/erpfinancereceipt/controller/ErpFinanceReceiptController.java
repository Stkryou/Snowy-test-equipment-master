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
package vip.xiaonuo.erp.modular.erpfinancereceipt.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.erp.modular.erpfinancereceipt.entity.ErpFinanceReceipt;
import vip.xiaonuo.erp.modular.erpfinancereceipt.param.ErpFinanceReceiptAddParam;
import vip.xiaonuo.erp.modular.erpfinancereceipt.param.ErpFinanceReceiptEditParam;
import vip.xiaonuo.erp.modular.erpfinancereceipt.param.ErpFinanceReceiptIdParam;
import vip.xiaonuo.erp.modular.erpfinancereceipt.param.ErpFinanceReceiptPageParam;
import vip.xiaonuo.erp.modular.erpfinancereceipt.service.ErpFinanceReceiptService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * ERP财务应收账款表控制器
 *
 * @author zhangp
 * @date  2025/04/28 17:28
 */
@Tag(name = "ERP财务应收账款表控制器")
@RestController
@Validated
public class ErpFinanceReceiptController {

    @Resource
    private ErpFinanceReceiptService erpFinanceReceiptService;

    /**
     * 获取ERP财务应收账款表分页
     *
     * @author zhangp
     * @date  2025/04/28 17:28
     */
    @Operation(summary = "获取ERP财务应收账款表分页")
    @SaCheckPermission("/erp/erpfinancereceipt/page")
    @GetMapping("/erp/erpfinancereceipt/page")
    public CommonResult<Page<ErpFinanceReceipt>> page(ErpFinanceReceiptPageParam erpFinanceReceiptPageParam) {
        return CommonResult.data(erpFinanceReceiptService.page(erpFinanceReceiptPageParam));
    }

    /**
     * 添加ERP财务应收账款表
     *
     * @author zhangp
     * @date  2025/04/28 17:28
     */
    @Operation(summary = "添加ERP财务应收账款表")
    @CommonLog("添加ERP财务应收账款表")
    @SaCheckPermission("/erp/erpfinancereceipt/add")
    @PostMapping("/erp/erpfinancereceipt/add")
    public CommonResult<String> add(@RequestBody @Valid ErpFinanceReceiptAddParam erpFinanceReceiptAddParam) {
        erpFinanceReceiptService.add(erpFinanceReceiptAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑ERP财务应收账款表
     *
     * @author zhangp
     * @date  2025/04/28 17:28
     */
    @Operation(summary = "编辑ERP财务应收账款表")
    @CommonLog("编辑ERP财务应收账款表")
    @SaCheckPermission("/erp/erpfinancereceipt/edit")
    @PostMapping("/erp/erpfinancereceipt/edit")
    public CommonResult<String> edit(@RequestBody @Valid ErpFinanceReceiptEditParam erpFinanceReceiptEditParam) {
        erpFinanceReceiptService.edit(erpFinanceReceiptEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除ERP财务应收账款表
     *
     * @author zhangp
     * @date  2025/04/28 17:28
     */
    @Operation(summary = "删除ERP财务应收账款表")
    @CommonLog("删除ERP财务应收账款表")
    @SaCheckPermission("/erp/erpfinancereceipt/delete")
    @PostMapping("/erp/erpfinancereceipt/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<ErpFinanceReceiptIdParam> erpFinanceReceiptIdParamList) {
        erpFinanceReceiptService.delete(erpFinanceReceiptIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取ERP财务应收账款表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:28
     */
    @Operation(summary = "获取ERP财务应收账款表详情")
    @SaCheckPermission("/erp/erpfinancereceipt/detail")
    @GetMapping("/erp/erpfinancereceipt/detail")
    public CommonResult<ErpFinanceReceipt> detail(@Valid ErpFinanceReceiptIdParam erpFinanceReceiptIdParam) {
        return CommonResult.data(erpFinanceReceiptService.detail(erpFinanceReceiptIdParam));
    }

    /**
     * 应收账单对账
     */
    @Operation(summary = "ERP财务应收账单对账")
    @SaCheckPermission("/erp/erpfinancereceipt/check")
    @GetMapping("/erp/erpfinancereceipt/check")
    public CommonResult<JSONObject> checkReceipt(@RequestBody @Valid ErpFinanceReceipt receipt){
        return CommonResult.data(erpFinanceReceiptService.checkReceipt(receipt));
    }

}
