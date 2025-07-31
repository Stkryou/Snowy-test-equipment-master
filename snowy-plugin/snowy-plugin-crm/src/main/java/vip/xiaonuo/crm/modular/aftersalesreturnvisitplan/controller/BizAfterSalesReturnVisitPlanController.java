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
package vip.xiaonuo.crm.modular.aftersalesreturnvisitplan.controller;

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
import vip.xiaonuo.crm.modular.aftersalesreturnvisitplan.entity.BizAfterSalesReturnVisitPlan;
import vip.xiaonuo.crm.modular.aftersalesreturnvisitplan.param.BizAfterSalesReturnVisitPlanAddParam;
import vip.xiaonuo.crm.modular.aftersalesreturnvisitplan.param.BizAfterSalesReturnVisitPlanEditParam;
import vip.xiaonuo.crm.modular.aftersalesreturnvisitplan.param.BizAfterSalesReturnVisitPlanIdParam;
import vip.xiaonuo.crm.modular.aftersalesreturnvisitplan.param.BizAfterSalesReturnVisitPlanPageParam;
import vip.xiaonuo.crm.modular.aftersalesreturnvisitplan.service.BizAfterSalesReturnVisitPlanService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 售后管理-回访计划控制器
 *
 * @author wsx
 * @date  2025/07/24 16:24
 */
@Tag(name = "售后管理-回访计划控制器")
@RestController
@Validated
public class BizAfterSalesReturnVisitPlanController {

    @Resource
    private BizAfterSalesReturnVisitPlanService bizAfterSalesReturnVisitPlanService;

    /**
     * 获取售后管理-回访计划分页
     *
     * @author wsx
     * @date  2025/07/24 16:24
     */
    @Operation(summary = "获取售后管理-回访计划分页")
    @SaCheckPermission("/biz/aftersalesreturnvisitplan/page")
    @GetMapping("/biz/aftersalesreturnvisitplan/page")
    public CommonResult<Page<BizAfterSalesReturnVisitPlan>> page(BizAfterSalesReturnVisitPlanPageParam bizAfterSalesReturnVisitPlanPageParam) {
        return CommonResult.data(bizAfterSalesReturnVisitPlanService.page(bizAfterSalesReturnVisitPlanPageParam));
    }

    /**
     * 添加售后管理-回访计划
     *
     * @author wsx
     * @date  2025/07/24 16:24
     */
    @Operation(summary = "添加售后管理-回访计划")
    @CommonLog("添加售后管理-回访计划")
    @SaCheckPermission("/biz/aftersalesreturnvisitplan/add")
    @PostMapping("/biz/aftersalesreturnvisitplan/add")
    public CommonResult<String> add(@RequestBody @Valid BizAfterSalesReturnVisitPlanAddParam bizAfterSalesReturnVisitPlanAddParam) {
        bizAfterSalesReturnVisitPlanService.add(bizAfterSalesReturnVisitPlanAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑售后管理-回访计划
     *
     * @author wsx
     * @date  2025/07/24 16:24
     */
    @Operation(summary = "编辑售后管理-回访计划")
    @CommonLog("编辑售后管理-回访计划")
    @SaCheckPermission("/biz/aftersalesreturnvisitplan/edit")
    @PostMapping("/biz/aftersalesreturnvisitplan/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizAfterSalesReturnVisitPlanEditParam bizAfterSalesReturnVisitPlanEditParam) {
        bizAfterSalesReturnVisitPlanService.edit(bizAfterSalesReturnVisitPlanEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除售后管理-回访计划
     *
     * @author wsx
     * @date  2025/07/24 16:24
     */
    @Operation(summary = "删除售后管理-回访计划")
    @CommonLog("删除售后管理-回访计划")
    @SaCheckPermission("/biz/aftersalesreturnvisitplan/delete")
    @PostMapping("/biz/aftersalesreturnvisitplan/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizAfterSalesReturnVisitPlanIdParam> bizAfterSalesReturnVisitPlanIdParamList) {
        bizAfterSalesReturnVisitPlanService.delete(bizAfterSalesReturnVisitPlanIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取售后管理-回访计划详情
     *
     * @author wsx
     * @date  2025/07/24 16:24
     */
    @Operation(summary = "获取售后管理-回访计划详情")
    @SaCheckPermission("/biz/aftersalesreturnvisitplan/detail")
    @GetMapping("/biz/aftersalesreturnvisitplan/detail")
    public CommonResult<BizAfterSalesReturnVisitPlan> detail(@Valid BizAfterSalesReturnVisitPlanIdParam bizAfterSalesReturnVisitPlanIdParam) {
        return CommonResult.data(bizAfterSalesReturnVisitPlanService.detail(bizAfterSalesReturnVisitPlanIdParam));
    }
    /**
     * 获取售后管理-回访计划列表
     *
     * @author wsx
     * @date  2025/07/24 16:24
     */
    @Operation(summary = "获取售后管理-回访计划列表")
    @SaCheckPermission("/biz/aftersalesreturnvisitplan/list")
    @GetMapping("/biz/aftersalesreturnvisitplan/list")
    public CommonResult<List<BizAfterSalesReturnVisitPlan>> list() {
        return CommonResult.data(bizAfterSalesReturnVisitPlanService.list());
    }

}
