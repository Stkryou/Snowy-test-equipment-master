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
package vip.xiaonuo.erp.modular.erpproductproductorder.controller;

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
import vip.xiaonuo.erp.modular.erpproductproductorder.entity.ErpProductProductOrder;
import vip.xiaonuo.erp.modular.erpproductproductorder.param.ErpProductProductOrderAddParam;
import vip.xiaonuo.erp.modular.erpproductproductorder.param.ErpProductProductOrderEditParam;
import vip.xiaonuo.erp.modular.erpproductproductorder.param.ErpProductProductOrderIdParam;
import vip.xiaonuo.erp.modular.erpproductproductorder.param.ErpProductProductOrderPageParam;
import vip.xiaonuo.erp.modular.erpproductproductorder.service.ErpProductProductOrderService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * EPR生产管理生产工单表控制器
 *
 * @author zhangp
 * @date  2025/04/28 17:37
 */
@Tag(name = "EPR生产管理生产工单表控制器")
@RestController
@Validated
public class ErpProductProductOrderController {

    @Resource
    private ErpProductProductOrderService erpProductProductOrderService;

    /**
     * 获取EPR生产管理生产工单表分页
     *
     * @author zhangp
     * @date  2025/04/28 17:37
     */
    @Operation(summary = "获取EPR生产管理生产工单表分页")
    @SaCheckPermission("/erp/erpproductproductorder/page")
    @GetMapping("/erp/erpproductproductorder/page")
    public CommonResult<Page<ErpProductProductOrder>> page(ErpProductProductOrderPageParam erpProductProductOrderPageParam) {
        return CommonResult.data(erpProductProductOrderService.page(erpProductProductOrderPageParam));
    }

    /**
     * 添加EPR生产管理生产工单表
     *
     * @author zhangp
     * @date  2025/04/28 17:37
     */
    @Operation(summary = "添加EPR生产管理生产工单表")
    @CommonLog("添加EPR生产管理生产工单表")
    @SaCheckPermission("/erp/erpproductproductorder/add")
    @PostMapping("/erp/erpproductproductorder/add")
    public CommonResult<String> add(@RequestBody @Valid ErpProductProductOrderAddParam erpProductProductOrderAddParam) {
        erpProductProductOrderService.add(erpProductProductOrderAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑EPR生产管理生产工单表
     *
     * @author zhangp
     * @date  2025/04/28 17:37
     */
    @Operation(summary = "编辑EPR生产管理生产工单表")
    @CommonLog("编辑EPR生产管理生产工单表")
    @SaCheckPermission("/erp/erpproductproductorder/edit")
    @PostMapping("/erp/erpproductproductorder/edit")
    public CommonResult<String> edit(@RequestBody @Valid ErpProductProductOrderEditParam erpProductProductOrderEditParam) {
        erpProductProductOrderService.edit(erpProductProductOrderEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除EPR生产管理生产工单表
     *
     * @author zhangp
     * @date  2025/04/28 17:37
     */
    @Operation(summary = "删除EPR生产管理生产工单表")
    @CommonLog("删除EPR生产管理生产工单表")
    @SaCheckPermission("/erp/erpproductproductorder/delete")
    @PostMapping("/erp/erpproductproductorder/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<ErpProductProductOrderIdParam> erpProductProductOrderIdParamList) {
        erpProductProductOrderService.delete(erpProductProductOrderIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取EPR生产管理生产工单表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:37
     */
    @Operation(summary = "获取EPR生产管理生产工单表详情")
    @SaCheckPermission("/erp/erpproductproductorder/detail")
    @GetMapping("/erp/erpproductproductorder/detail")
    public CommonResult<ErpProductProductOrder> detail(@Valid ErpProductProductOrderIdParam erpProductProductOrderIdParam) {
        return CommonResult.data(erpProductProductOrderService.detail(erpProductProductOrderIdParam));
    }

}
