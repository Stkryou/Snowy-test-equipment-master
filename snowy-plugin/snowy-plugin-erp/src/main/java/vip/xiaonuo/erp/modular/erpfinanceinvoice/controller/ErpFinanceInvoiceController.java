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
package vip.xiaonuo.erp.modular.erpfinanceinvoice.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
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
import vip.xiaonuo.erp.modular.erpfinanceinvoice.entity.ErpFinanceInvoice;
import vip.xiaonuo.erp.modular.erpfinanceinvoice.param.ErpFinanceInvoiceAddParam;
import vip.xiaonuo.erp.modular.erpfinanceinvoice.param.ErpFinanceInvoiceEditParam;
import vip.xiaonuo.erp.modular.erpfinanceinvoice.param.ErpFinanceInvoiceIdParam;
import vip.xiaonuo.erp.modular.erpfinanceinvoice.param.ErpFinanceInvoicePageParam;
import vip.xiaonuo.erp.modular.erpfinanceinvoice.service.ErpFinanceInvoiceService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * ERP财务发票表控制器
 *
 * @author zhangp
 * @date  2025/04/28 17:21
 */
@Tag(name = "ERP财务发票表控制器")
@RestController
@Validated
public class ErpFinanceInvoiceController {

    @Resource
    private ErpFinanceInvoiceService erpFinanceInvoiceService;

    /**
     * 获取ERP财务发票表分页
     *
     * @author zhangp
     * @date  2025/04/28 17:21
     */
    @Operation(summary = "获取ERP财务发票表分页")
    @SaCheckPermission("/erp/erpfinanceinvoice/page")
    @GetMapping("/erp/erpfinanceinvoice/page")
    public CommonResult<Page<ErpFinanceInvoice>> page(ErpFinanceInvoicePageParam erpFinanceInvoicePageParam) {
        return CommonResult.data(erpFinanceInvoiceService.page(erpFinanceInvoicePageParam));
    }

    /**
     * 添加ERP财务发票表
     *
     * @author zhangp
     * @date  2025/04/28 17:21
     */
    @Operation(summary = "添加ERP财务发票表")
    @CommonLog("添加ERP财务发票表")
    @SaCheckPermission("/erp/erpfinanceinvoice/add")
    @PostMapping("/erp/erpfinanceinvoice/add")
    public CommonResult<String> add(@RequestBody @Valid ErpFinanceInvoiceAddParam erpFinanceInvoiceAddParam) {
        erpFinanceInvoiceService.add(erpFinanceInvoiceAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑ERP财务发票表
     *
     * @author zhangp
     * @date  2025/04/28 17:21
     */
    @Operation(summary = "编辑ERP财务发票表")
    @CommonLog("编辑ERP财务发票表")
    @SaCheckPermission("/erp/erpfinanceinvoice/edit")
    @PostMapping("/erp/erpfinanceinvoice/edit")
    public CommonResult<String> edit(@RequestBody @Valid ErpFinanceInvoiceEditParam erpFinanceInvoiceEditParam) {
        erpFinanceInvoiceService.edit(erpFinanceInvoiceEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除ERP财务发票表
     *
     * @author zhangp
     * @date  2025/04/28 17:21
     */
    @Operation(summary = "删除ERP财务发票表")
    @CommonLog("删除ERP财务发票表")
    @SaCheckPermission("/erp/erpfinanceinvoice/delete")
    @PostMapping("/erp/erpfinanceinvoice/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<ErpFinanceInvoiceIdParam> erpFinanceInvoiceIdParamList) {
        erpFinanceInvoiceService.delete(erpFinanceInvoiceIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取ERP财务发票表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:21
     */
    @Operation(summary = "获取ERP财务发票表详情")
    @SaCheckPermission("/erp/erpfinanceinvoice/detail")
    @GetMapping("/erp/erpfinanceinvoice/detail")
    public CommonResult<ErpFinanceInvoice> detail(@Valid ErpFinanceInvoiceIdParam erpFinanceInvoiceIdParam) {
        return CommonResult.data(erpFinanceInvoiceService.detail(erpFinanceInvoiceIdParam));
    }

}
