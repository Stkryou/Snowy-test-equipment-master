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
package vip.xiaonuo.biz.modular.aftersalesworkorder.controller;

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
import vip.xiaonuo.biz.modular.aftersalesworkorder.entity.BizAfterSalesWorkOrder;
import vip.xiaonuo.biz.modular.aftersalesworkorder.param.BizAfterSalesWorkOrderAddParam;
import vip.xiaonuo.biz.modular.aftersalesworkorder.param.BizAfterSalesWorkOrderEditParam;
import vip.xiaonuo.biz.modular.aftersalesworkorder.param.BizAfterSalesWorkOrderIdParam;
import vip.xiaonuo.biz.modular.aftersalesworkorder.param.BizAfterSalesWorkOrderPageParam;
import vip.xiaonuo.biz.modular.aftersalesworkorder.service.BizAfterSalesWorkOrderService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 售后管理-工单控制器
 *
 * @author yjy
 * @date  2025/02/20 18:46
 */
@Tag(name = "售后管理-工单控制器")
@RestController
@Validated
public class BizAfterSalesWorkOrderController {

    @Resource
    private BizAfterSalesWorkOrderService bizAfterSalesWorkOrderService;

    /**
     * 获取售后管理-工单分页
     *
     * @author yjy
     * @date  2025/02/20 18:46
     */
    @Operation(summary = "获取售后管理-工单分页")
    @SaCheckPermission("/biz/aftersalesworkorder/page")
    @GetMapping("/biz/aftersalesworkorder/page")
    public CommonResult<Page<BizAfterSalesWorkOrder>> page(BizAfterSalesWorkOrderPageParam bizAfterSalesWorkOrderPageParam) {
        return CommonResult.data(bizAfterSalesWorkOrderService.page(bizAfterSalesWorkOrderPageParam));
    }

    /**
     * 添加售后管理-工单
     *
     * @author yjy
     * @date  2025/02/20 18:46
     */
    @Operation(summary = "添加售后管理-工单")
    @CommonLog("添加售后管理-工单")
    @SaCheckPermission("/biz/aftersalesworkorder/add")
    @PostMapping("/biz/aftersalesworkorder/add")
    public CommonResult<String> add(@RequestBody @Valid BizAfterSalesWorkOrderAddParam bizAfterSalesWorkOrderAddParam) {
        bizAfterSalesWorkOrderService.add(bizAfterSalesWorkOrderAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑售后管理-工单
     *
     * @author yjy
     * @date  2025/02/20 18:46
     */
    @Operation(summary = "编辑售后管理-工单")
    @CommonLog("编辑售后管理-工单")
    @SaCheckPermission("/biz/aftersalesworkorder/edit")
    @PostMapping("/biz/aftersalesworkorder/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizAfterSalesWorkOrderEditParam bizAfterSalesWorkOrderEditParam) {
        bizAfterSalesWorkOrderService.edit(bizAfterSalesWorkOrderEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除售后管理-工单
     *
     * @author yjy
     * @date  2025/02/20 18:46
     */
    @Operation(summary = "删除售后管理-工单")
    @CommonLog("删除售后管理-工单")
    @SaCheckPermission("/biz/aftersalesworkorder/delete")
    @PostMapping("/biz/aftersalesworkorder/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizAfterSalesWorkOrderIdParam> bizAfterSalesWorkOrderIdParamList) {
        bizAfterSalesWorkOrderService.delete(bizAfterSalesWorkOrderIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取售后管理-工单详情
     *
     * @author yjy
     * @date  2025/02/20 18:46
     */
    @Operation(summary = "获取售后管理-工单详情")
    @SaCheckPermission("/biz/aftersalesworkorder/detail")
    @GetMapping("/biz/aftersalesworkorder/detail")
    public CommonResult<BizAfterSalesWorkOrder> detail(@Valid BizAfterSalesWorkOrderIdParam bizAfterSalesWorkOrderIdParam) {
        return CommonResult.data(bizAfterSalesWorkOrderService.detail(bizAfterSalesWorkOrderIdParam));
    }

}
