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
package vip.xiaonuo.mes.modular.pchplan.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.mes.modular.pchplan.entity.PchPlan;
import vip.xiaonuo.mes.modular.pchplan.param.PchPlanAddParam;
import vip.xiaonuo.mes.modular.pchplan.param.PchPlanEditParam;
import vip.xiaonuo.mes.modular.pchplan.param.PchPlanIdParam;
import vip.xiaonuo.mes.modular.pchplan.param.PchPlanPageParam;
import vip.xiaonuo.mes.modular.pchplan.service.PchPlanService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 采购申请控制器
 *
 * @author yong
 * @date  2025/02/25 14:34
 */
@Tag(name = "采购申请控制器")
@RestController
@Validated
public class PchPlanController {

    @Resource
    private PchPlanService pchPlanService;

    /**
     * 获取采购申请分页
     *
     * @author yong
     * @date  2025/02/25 14:34
     */
    @Operation(summary = "获取采购申请分页")
    @SaCheckPermission("/wms/pchplan/page")
    @GetMapping("/wms/pchplan/page")
    public CommonResult<Page<PchPlan>> page(PchPlanPageParam pchPlanPageParam) {
        return CommonResult.data(pchPlanService.page(pchPlanPageParam));
    }

    /**
     * 添加采购申请
     *
     * @author yong
     * @date  2025/02/25 14:34
     */
    @Operation(summary = "添加采购申请")
    @CommonLog("添加采购申请")
    @SaCheckPermission("/wms/pchplan/add")
    @PostMapping("/wms/pchplan/add")
    public CommonResult<String> add(@RequestBody @Valid PchPlanAddParam pchPlanAddParam) {
        pchPlanService.add(pchPlanAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑采购申请
     *
     * @author yong
     * @date  2025/02/25 14:34
     */
    @Operation(summary = "编辑采购申请")
    @CommonLog("编辑采购申请")
    @SaCheckPermission("/wms/pchplan/edit")
    @PostMapping("/wms/pchplan/edit")
    public CommonResult<String> edit(@RequestBody @Valid PchPlanEditParam pchPlanEditParam) {
        pchPlanService.edit(pchPlanEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除采购申请
     *
     * @author yong
     * @date  2025/02/25 14:34
     */
    @Operation(summary = "删除采购申请")
    @CommonLog("删除采购申请")
    @SaCheckPermission("/wms/pchplan/delete")
    @PostMapping("/wms/pchplan/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<PchPlanIdParam> pchPlanIdParamList) {
        pchPlanService.delete(pchPlanIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取采购申请详情
     *
     * @author yong
     * @date  2025/02/25 14:34
     */
    @Operation(summary = "获取采购申请详情")
    @SaCheckPermission("/wms/pchplan/detail")
    @GetMapping("/wms/pchplan/detail")
    public CommonResult<PchPlan> detail(@Valid PchPlanIdParam pchPlanIdParam) {
        return CommonResult.data(pchPlanService.detail(pchPlanIdParam));
    }

    /**
     * 采购申请审核
     *
     * @author yong
     * @date  2025/02/25 14:34
     */
    @Operation(summary = "采购申请审核")
    @SaCheckPermission("/wms/pchplan/audit")
    @GetMapping("/wms/pchplan/audit")
    public CommonResult<String> audit(@RequestParam String id) {
        pchPlanService.billAduit(id);
        return CommonResult.ok("审核成功");
    }
}
