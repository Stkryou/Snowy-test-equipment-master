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
package vip.xiaonuo.biz.modular.crmpyamentplan.controller;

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
import vip.xiaonuo.biz.modular.crmpyamentplan.entity.BizCrmPyamentPlan;
import vip.xiaonuo.biz.modular.crmpyamentplan.param.BizCrmPyamentPlanAddParam;
import vip.xiaonuo.biz.modular.crmpyamentplan.param.BizCrmPyamentPlanEditParam;
import vip.xiaonuo.biz.modular.crmpyamentplan.param.BizCrmPyamentPlanIdParam;
import vip.xiaonuo.biz.modular.crmpyamentplan.param.BizCrmPyamentPlanPageParam;
import vip.xiaonuo.biz.modular.crmpyamentplan.service.BizCrmPyamentPlanService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 收款计划控制器
 *
 * @author yjy
 * @date  2025/02/26 11:09
 */
@Tag(name = "收款计划控制器")
@RestController
@Validated
public class BizCrmPyamentPlanController {

    @Resource
    private BizCrmPyamentPlanService bizCrmPyamentPlanService;

    /**
     * 获取收款计划分页
     *
     * @author yjy
     * @date  2025/02/26 11:09
     */
    @Operation(summary = "获取收款计划分页")
    @SaCheckPermission("/biz/crmpyamentplan/page")
    @GetMapping("/biz/crmpyamentplan/page")
    public CommonResult<Page<BizCrmPyamentPlan>> page(BizCrmPyamentPlanPageParam bizCrmPyamentPlanPageParam) {
        return CommonResult.data(bizCrmPyamentPlanService.page(bizCrmPyamentPlanPageParam));
    }

    /**
     * 添加收款计划
     *
     * @author yjy
     * @date  2025/02/26 11:09
     */
    @Operation(summary = "添加收款计划")
    @CommonLog("添加收款计划")
    @SaCheckPermission("/biz/crmpyamentplan/add")
    @PostMapping("/biz/crmpyamentplan/add")
    public CommonResult<String> add(@RequestBody @Valid BizCrmPyamentPlanAddParam bizCrmPyamentPlanAddParam) {
        bizCrmPyamentPlanService.add(bizCrmPyamentPlanAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑收款计划
     *
     * @author yjy
     * @date  2025/02/26 11:09
     */
    @Operation(summary = "编辑收款计划")
    @CommonLog("编辑收款计划")
    @SaCheckPermission("/biz/crmpyamentplan/edit")
    @PostMapping("/biz/crmpyamentplan/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizCrmPyamentPlanEditParam bizCrmPyamentPlanEditParam) {
        bizCrmPyamentPlanService.edit(bizCrmPyamentPlanEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除收款计划
     *
     * @author yjy
     * @date  2025/02/26 11:09
     */
    @Operation(summary = "删除收款计划")
    @CommonLog("删除收款计划")
    @SaCheckPermission("/biz/crmpyamentplan/delete")
    @PostMapping("/biz/crmpyamentplan/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizCrmPyamentPlanIdParam> bizCrmPyamentPlanIdParamList) {
        bizCrmPyamentPlanService.delete(bizCrmPyamentPlanIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取收款计划详情
     *
     * @author yjy
     * @date  2025/02/26 11:09
     */
    @Operation(summary = "获取收款计划详情")
    @SaCheckPermission("/biz/crmpyamentplan/detail")
    @GetMapping("/biz/crmpyamentplan/detail")
    public CommonResult<BizCrmPyamentPlan> detail(@Valid BizCrmPyamentPlanIdParam bizCrmPyamentPlanIdParam) {
        return CommonResult.data(bizCrmPyamentPlanService.detail(bizCrmPyamentPlanIdParam));
    }

}
