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
package vip.xiaonuo. mes.modular.wmspchorder.controller;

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
import vip.xiaonuo. mes.modular.wmspchorder.entity.WmsPchOrder;
import vip.xiaonuo. mes.modular.wmspchorder.param.WmsPchOrderAddParam;
import vip.xiaonuo. mes.modular.wmspchorder.param.WmsPchOrderEditParam;
import vip.xiaonuo. mes.modular.wmspchorder.param.WmsPchOrderIdParam;
import vip.xiaonuo. mes.modular.wmspchorder.param.WmsPchOrderPageParam;
import vip.xiaonuo. mes.modular.wmspchorder.service.WmsPchOrderService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 采购订单控制器
 *
 * @author yong
 * @date  2025/04/07 18:39
 */
@Tag(name = "采购订单控制器")
@RestController
@Validated
public class WmsPchOrderController {

    @Resource
    private WmsPchOrderService wmsPchOrderService;

    /**
     * 获取采购订单分页
     *
     * @author yong
     * @date  2025/04/07 18:39
     */
    @Operation(summary = "获取采购订单分页")
    @SaCheckPermission("/wms/wmspchorder/page")
    @GetMapping("/wms/wmspchorder/page")
    public CommonResult<Page<WmsPchOrder>> page(WmsPchOrderPageParam wmsPchOrderPageParam) {
        return CommonResult.data(wmsPchOrderService.page(wmsPchOrderPageParam));
    }

    /**
     * 添加采购订单
     *
     * @author yong
     * @date  2025/04/07 18:39
     */
    @Operation(summary = "添加采购订单")
    @CommonLog("添加采购订单")
    @SaCheckPermission("/wms/wmspchorder/add")
    @PostMapping("/wms/wmspchorder/add")
    public CommonResult<String> add(@RequestBody @Valid WmsPchOrderAddParam wmsPchOrderAddParam) {
        wmsPchOrderService.add(wmsPchOrderAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑采购订单
     *
     * @author yong
     * @date  2025/04/07 18:39
     */
    @Operation(summary = "编辑采购订单")
    @CommonLog("编辑采购订单")
    @SaCheckPermission("/wms/wmspchorder/edit")
    @PostMapping("/wms/wmspchorder/edit")
    public CommonResult<String> edit(@RequestBody @Valid WmsPchOrderEditParam wmsPchOrderEditParam) {
        wmsPchOrderService.edit(wmsPchOrderEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除采购订单
     *
     * @author yong
     * @date  2025/04/07 18:39
     */
    @Operation(summary = "删除采购订单")
    @CommonLog("删除采购订单")
    @SaCheckPermission("/wms/wmspchorder/delete")
    @PostMapping("/wms/wmspchorder/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<WmsPchOrderIdParam> wmsPchOrderIdParamList) {
        wmsPchOrderService.delete(wmsPchOrderIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取采购订单详情
     *
     * @author yong
     * @date  2025/04/07 18:39
     */
    @Operation(summary = "获取采购订单详情")
    @SaCheckPermission("/wms/wmspchorder/detail")
    @GetMapping("/wms/wmspchorder/detail")
    public CommonResult<WmsPchOrder> detail(@Valid WmsPchOrderIdParam wmsPchOrderIdParam) {
        return CommonResult.data(wmsPchOrderService.detail(wmsPchOrderIdParam));
    }

    /**
     * 获取采购订单列表
     *
     * @author yong
     * @date  2025/04/07 18:39
     */
    @Operation(summary = "获取采购订单列表")
    @SaCheckPermission("/wms/wmspchorder/list")
    @GetMapping("/wms/wmspchorder/list")
    public CommonResult<List<WmsPchOrder>> list(WmsPchOrderPageParam wmsPchOrderPageParam) {
        return CommonResult.data(wmsPchOrderService.list(wmsPchOrderPageParam));
    }

}
