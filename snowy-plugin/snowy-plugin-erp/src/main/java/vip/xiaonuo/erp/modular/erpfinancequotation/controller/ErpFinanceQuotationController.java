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
package vip.xiaonuo.erp.modular.erpfinancequotation.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.erp.modular.erpfinancequotation.entity.ErpFinanceQuotation;
import vip.xiaonuo.erp.modular.erpfinancequotation.param.ErpFinanceQuotationAddParam;
import vip.xiaonuo.erp.modular.erpfinancequotation.param.ErpFinanceQuotationEditParam;
import vip.xiaonuo.erp.modular.erpfinancequotation.param.ErpFinanceQuotationIdParam;
import vip.xiaonuo.erp.modular.erpfinancequotation.param.ErpFinanceQuotationPageParam;
import vip.xiaonuo.erp.modular.erpfinancequotation.service.ErpFinanceQuotationService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * ERP财务报价单表控制器
 *
 * @author zhangp
 * @date  2025/04/28 17:26
 */
@Tag(name = "ERP财务报价单表控制器")
@RestController
@Validated
public class ErpFinanceQuotationController {

    @Resource
    private ErpFinanceQuotationService erpFinanceQuotationService;

    /**
     * 获取ERP财务报价单表分页
     *
     * @author zhangp
     * @date  2025/04/28 17:26
     */
    @Operation(summary = "获取ERP财务报价单表分页")
    @SaCheckPermission("/erp/erpfinancequotation/page")
    @GetMapping("/erp/erpfinancequotation/page")
    public CommonResult<Page<ErpFinanceQuotation>> page(ErpFinanceQuotationPageParam erpFinanceQuotationPageParam) {
        return CommonResult.data(erpFinanceQuotationService.page(erpFinanceQuotationPageParam));
    }

    /**
     * 添加ERP财务报价单表
     *
     * @author zhangp
     * @date  2025/04/28 17:26
     */
    @Operation(summary = "添加ERP财务报价单表")
    @CommonLog("添加ERP财务报价单表")
    @SaCheckPermission("/erp/erpfinancequotation/add")
    @PostMapping("/erp/erpfinancequotation/add")
    public CommonResult<String> add(@RequestBody @Valid ErpFinanceQuotationAddParam erpFinanceQuotationAddParam) {
        erpFinanceQuotationService.add(erpFinanceQuotationAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑ERP财务报价单表
     *
     * @author zhangp
     * @date  2025/04/28 17:26
     */
    @Operation(summary = "编辑ERP财务报价单表")
    @CommonLog("编辑ERP财务报价单表")
    @SaCheckPermission("/erp/erpfinancequotation/edit")
    @PostMapping("/erp/erpfinancequotation/edit")
    public CommonResult<String> edit(@RequestBody @Valid ErpFinanceQuotationEditParam erpFinanceQuotationEditParam) {
        erpFinanceQuotationService.edit(erpFinanceQuotationEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除ERP财务报价单表
     *
     * @author zhangp
     * @date  2025/04/28 17:26
     */
    @Operation(summary = "删除ERP财务报价单表")
    @CommonLog("删除ERP财务报价单表")
    @SaCheckPermission("/erp/erpfinancequotation/delete")
    @PostMapping("/erp/erpfinancequotation/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<ErpFinanceQuotationIdParam> erpFinanceQuotationIdParamList) {
        erpFinanceQuotationService.delete(erpFinanceQuotationIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取ERP财务报价单表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:26
     */
    @Operation(summary = "获取ERP财务报价单表详情")
    @SaCheckPermission("/erp/erpfinancequotation/detail")
    @GetMapping("/erp/erpfinancequotation/detail")
    public CommonResult<ErpFinanceQuotation> detail(@Valid ErpFinanceQuotationIdParam erpFinanceQuotationIdParam) {
        return CommonResult.data(erpFinanceQuotationService.detail(erpFinanceQuotationIdParam));
    }

    /**
     * 导入
     */
    @Operation(summary = "导入报价单信息")
    @SaCheckPermission("/erp/erpfinancequotation/import")
    @PostMapping("/erp/erpfinancequotation/import")
    public CommonResult<JSONObject> importQuotation(@RequestPart("file") MultipartFile file) {
        return CommonResult.data(erpFinanceQuotationService.importQuotation(file));
    }



    /**
     * 报价单列表
     */
    @Operation(summary = "报价单列表")
    @SaCheckPermission("/erp/erpfinancequotation/list")
    @GetMapping("/erp/erpfinancequotation/list")
    public CommonResult<List<ErpFinanceQuotation>> quotationList(){
        return CommonResult.data(erpFinanceQuotationService.quotationList());
    }

    /**
     * 流程下推-报价单审核后生成销售订单
     */
    @Operation(summary = "流程下推-报价单审核后生成销售订单")
    @SaCheckPermission("/erp/erpfinancequotation/pushDown")
    @PostMapping("/erp/erpfinancequotation/pushDown")
    public CommonResult<JSONObject> start(@RequestBody @Valid ErpFinanceQuotation quotation){
        return CommonResult.data(erpFinanceQuotationService.pushDown(quotation));
    }

    /**
     * 是否已经下推了
     */
    @Operation(summary = "流程下推-是否已完成下推")
    @SaCheckPermission("/erp/erpfinancequotation/existProductOrder")
    @PostMapping("/erp/erpfinancequotation/existProductOrder")
    public Boolean existProductOrder(@RequestBody @Valid ErpFinanceQuotation quotation){
        return erpFinanceQuotationService.existProductOrder(quotation);
    }


}
