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
package vip.xiaonuo.mes.modular.projectorder.controller;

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
import vip.xiaonuo.mes.modular.projectorder.entity.BizProjectOrder;
import vip.xiaonuo.mes.modular.projectorder.param.*;
import vip.xiaonuo.mes.modular.projectorder.service.BizProjectOrderService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 销售订单控制器
 *
 * @author wsx
 * @date  2025/04/07 18:36
 */
@Tag(name = "销售订单控制器")
@RestController
@Validated
public class BizProjectOrderController {

    @Resource
    private BizProjectOrderService bizProjectOrderService;

    /**
     * 获取销售订单分页
     *
     * @author wsx
     * @date  2025/04/07 18:36
     */
    @Operation(summary = "获取销售订单分页")
    @SaCheckPermission("/mes/projectorder/page")
    @GetMapping("/mes/projectorder/page")
    public CommonResult<Page<BizProjectOrder>> page(BizProjectOrderPageParam bizProjectOrderPageParam) {
        return CommonResult.data(bizProjectOrderService.page(bizProjectOrderPageParam));
    }

    /**
     * 添加销售订单
     *
     * @author wsx
     * @date  2025/04/07 18:36
     */
    @Operation(summary = "添加销售订单")
    @CommonLog("添加销售订单")
    @SaCheckPermission("/mes/projectorder/add")
    @PostMapping("/mes/projectorder/add")
    public CommonResult<String> add(@RequestBody @Valid BizProjectOrderAddParam bizProjectOrderAddParam) {
        bizProjectOrderService.add(bizProjectOrderAddParam);
        return CommonResult.ok();
    }

    @Operation(summary = "销售订单审核")
    @CommonLog("销售订单审核")
    @SaCheckPermission("/mes/projectorder/audit")
    @PostMapping("/mes/projectorder/audit")
    public CommonResult<String> audit(@RequestBody
                                      BizProjectOrderAuditParam bizProjectOrderAuditParam) {
        bizProjectOrderService.audit(bizProjectOrderAuditParam);
        return CommonResult.ok();
    }

    /**
     * 编辑销售订单
     *
     * @author wsx
     * @date  2025/04/07 18:36
     */
    @Operation(summary = "编辑销售订单")
    @CommonLog("编辑销售订单")
    @SaCheckPermission("/mes/projectorder/edit")
    @PostMapping("/mes/projectorder/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizProjectOrderEditParam bizProjectOrderEditParam) {
        bizProjectOrderService.edit(bizProjectOrderEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除销售订单
     *
     * @author wsx
     * @date  2025/04/07 18:36
     */
    @Operation(summary = "删除销售订单")
    @CommonLog("删除销售订单")
    @SaCheckPermission("/mes/projectorder/delete")
    @PostMapping("/mes/projectorder/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizProjectOrderIdParam> bizProjectOrderIdParamList) {
        bizProjectOrderService.delete(bizProjectOrderIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取销售订单详情
     *
     * @author wsx
     * @date  2025/04/07 18:36
     */
    @Operation(summary = "获取销售订单详情")
    @SaCheckPermission("/mes/projectorder/detail")
    @GetMapping("/mes/projectorder/detail")
    public CommonResult<BizProjectOrder> detail(@Valid BizProjectOrderIdParam bizProjectOrderIdParam) {
        return CommonResult.data(bizProjectOrderService.detail(bizProjectOrderIdParam));
    }

}
