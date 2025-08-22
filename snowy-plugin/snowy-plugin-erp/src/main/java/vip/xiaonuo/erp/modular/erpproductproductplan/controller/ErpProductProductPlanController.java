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
package vip.xiaonuo.erp.modular.erpproductproductplan.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.erp.modular.erpproductproductplan.entity.ErpProductProductPlan;
import vip.xiaonuo.erp.modular.erpproductproductplan.param.ErpProductProductPlanAddParam;
import vip.xiaonuo.erp.modular.erpproductproductplan.param.ErpProductProductPlanEditParam;
import vip.xiaonuo.erp.modular.erpproductproductplan.param.ErpProductProductPlanIdParam;
import vip.xiaonuo.erp.modular.erpproductproductplan.param.ErpProductProductPlanPageParam;
import vip.xiaonuo.erp.modular.erpproductproductplan.service.ErpProductProductPlanService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.io.IOException;
import java.util.List;

/**
 * ERP生产管理成产计划表控制器
 *
 * @author zhangp
 * @date  2025/04/28 17:38
 */
@Tag(name = "ERP生产管理成产计划表控制器")
@RestController
@Validated
public class ErpProductProductPlanController {

    @Resource
    private ErpProductProductPlanService erpProductProductPlanService;

    /**
     * 获取ERP生产管理成产计划表分页
     *
     * @author zhangp
     * @date  2025/04/28 17:38
     */
    @Operation(summary = "获取ERP生产管理成产计划表分页")
    @SaCheckPermission("/erp/erpproductproductplan/page")
    @GetMapping("/erp/erpproductproductplan/page")
    public CommonResult<Page<ErpProductProductPlan>> page(ErpProductProductPlanPageParam erpProductProductPlanPageParam) {
        return CommonResult.data(erpProductProductPlanService.page(erpProductProductPlanPageParam));
    }

    /**
     * 添加ERP生产管理成产计划表
     *
     * @author zhangp
     * @date  2025/04/28 17:38
     */
    @Operation(summary = "添加ERP生产管理成产计划表")
    @CommonLog("添加ERP生产管理成产计划表")
    @SaCheckPermission("/erp/erpproductproductplan/add")
    @PostMapping("/erp/erpproductproductplan/add")
    public CommonResult<String> add(@RequestBody @Valid ErpProductProductPlanAddParam erpProductProductPlanAddParam) {
        erpProductProductPlanService.add(erpProductProductPlanAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑ERP生产管理成产计划表
     *
     * @author zhangp
     * @date  2025/04/28 17:38
     */
    @Operation(summary = "编辑ERP生产管理成产计划表")
    @CommonLog("编辑ERP生产管理成产计划表")
    @SaCheckPermission("/erp/erpproductproductplan/edit")
    @PostMapping("/erp/erpproductproductplan/edit")
    public CommonResult<String> edit(@RequestBody @Valid ErpProductProductPlanEditParam erpProductProductPlanEditParam) {
        erpProductProductPlanService.edit(erpProductProductPlanEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除ERP生产管理成产计划表
     *
     * @author zhangp
     * @date  2025/04/28 17:38
     */
    @Operation(summary = "删除ERP生产管理成产计划表")
    @CommonLog("删除ERP生产管理成产计划表")
    @SaCheckPermission("/erp/erpproductproductplan/delete")
    @PostMapping("/erp/erpproductproductplan/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<ErpProductProductPlanIdParam> erpProductProductPlanIdParamList) {
        erpProductProductPlanService.delete(erpProductProductPlanIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取ERP生产管理成产计划表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:38
     */
    @Operation(summary = "获取ERP生产管理成产计划表详情")
    @SaCheckPermission("/erp/erpproductproductplan/detail")
    @GetMapping("/erp/erpproductproductplan/detail")
    public CommonResult<ErpProductProductPlan> detail(@Valid ErpProductProductPlanIdParam erpProductProductPlanIdParam) {
        return CommonResult.data(erpProductProductPlanService.detail(erpProductProductPlanIdParam));
    }

    /**
     * 生产计划执行
     */
    @Operation(summary = "生产计划执行")
    @SaCheckPermission("/erp/erpproductproductplan/action")
    @PostMapping("/erp/erpproductproductplan/action")
    public CommonResult<JSONObject> action(@RequestBody @Valid ErpProductProductPlan productProductPlan){
        return CommonResult.data(erpProductProductPlanService.action(productProductPlan));
    }

    /**
     * 生产计划是否已经生成
     */
    @Operation(summary = "生产计划执行")
    @SaCheckPermission("/erp/erpproductproductplan/exist")
    @GetMapping("/erp/erpproductproductplan/exist")
    public Boolean existProductOrder(String id){
        return erpProductProductPlanService.existProductOrder(id);
    }

    @Operation(summary = "导入成品检验")
    @PostMapping("/erp/erpproductproductplan/parse")
    public CommonResult<JSONObject> parseDefModel(@RequestPart("file") MultipartFile file) {
        return CommonResult.data(erpProductProductPlanService.parseDefModel(file));
    }

    @ApiOperationSupport(order = 15)
    @Operation(summary = "下载成品检验导入模版")
    @GetMapping(value = "/erp/erpproductproductplan/getErpProductProductPlanTemplate", produces = MediaType.APPLICATION_OCTET_STREAM_VALUE)
    public void getErpInspectionTemplate(HttpServletResponse response) throws IOException {
        erpProductProductPlanService.getErpProductProductPlanTemplate(response);
    }

}
