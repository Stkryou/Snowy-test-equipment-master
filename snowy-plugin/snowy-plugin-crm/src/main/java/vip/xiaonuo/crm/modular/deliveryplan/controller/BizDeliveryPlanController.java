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
package vip.xiaonuo.biz.modular.deliveryplan.controller;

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
import vip.xiaonuo.crm.modular.deliveryplan.entity.BizDeliveryPlan;
import vip.xiaonuo.crm.modular.deliveryplan.param.BizDeliveryPlanAddParam;
import vip.xiaonuo.crm.modular.deliveryplan.param.BizDeliveryPlanEditParam;
import vip.xiaonuo.crm.modular.deliveryplan.param.BizDeliveryPlanIdParam;
import vip.xiaonuo.crm.modular.deliveryplan.param.BizDeliveryPlanPageParam;
import vip.xiaonuo.crm.modular.deliveryplan.service.BizDeliveryPlanService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 交货计划控制器
 *
 * @author yjy
 * @date  2025/02/26 11:10
 */
@Tag(name = "交货计划控制器")
@RestController
@Validated
public class BizDeliveryPlanController {

    @Resource
    private BizDeliveryPlanService bizDeliveryPlanService;

    /**
     * 获取交货计划分页
     *
     * @author yjy
     * @date  2025/02/26 11:10
     */
    @Operation(summary = "获取交货计划分页")
    @SaCheckPermission("/biz/deliveryplan/page")
    @GetMapping("/biz/deliveryplan/page")
    public CommonResult<Page<BizDeliveryPlan>> page(BizDeliveryPlanPageParam bizDeliveryPlanPageParam) {
        return CommonResult.data(bizDeliveryPlanService.page(bizDeliveryPlanPageParam));
    }

    /**
     * 添加交货计划
     *
     * @author yjy
     * @date  2025/02/26 11:10
     */
    @Operation(summary = "添加交货计划")
    @CommonLog("添加交货计划")
    @SaCheckPermission("/biz/deliveryplan/add")
    @PostMapping("/biz/deliveryplan/add")
    public CommonResult<String> add(@RequestBody @Valid BizDeliveryPlanAddParam bizDeliveryPlanAddParam) {
        bizDeliveryPlanService.add(bizDeliveryPlanAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑交货计划
     *
     * @author yjy
     * @date  2025/02/26 11:10
     */
    @Operation(summary = "编辑交货计划")
    @CommonLog("编辑交货计划")
    @SaCheckPermission("/biz/deliveryplan/edit")
    @PostMapping("/biz/deliveryplan/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizDeliveryPlanEditParam bizDeliveryPlanEditParam) {
        bizDeliveryPlanService.edit(bizDeliveryPlanEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除交货计划
     *
     * @author yjy
     * @date  2025/02/26 11:10
     */
    @Operation(summary = "删除交货计划")
    @CommonLog("删除交货计划")
    @SaCheckPermission("/biz/deliveryplan/delete")
    @PostMapping("/biz/deliveryplan/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizDeliveryPlanIdParam> bizDeliveryPlanIdParamList) {
        bizDeliveryPlanService.delete(bizDeliveryPlanIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取交货计划详情
     *
     * @author yjy
     * @date  2025/02/26 11:10
     */
    @Operation(summary = "获取交货计划详情")
    @SaCheckPermission("/biz/deliveryplan/detail")
    @GetMapping("/biz/deliveryplan/detail")
    public CommonResult<BizDeliveryPlan> detail(@Valid BizDeliveryPlanIdParam bizDeliveryPlanIdParam) {
        return CommonResult.data(bizDeliveryPlanService.detail(bizDeliveryPlanIdParam));
    }

}
