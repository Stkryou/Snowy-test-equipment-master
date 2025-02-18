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
package vip.xiaonuo.biz.modular.plantask.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.plantask.vo.BizPlanTaskSummaryVO;
import vip.xiaonuo.biz.modular.worklog.param.BizWorkLogPageParam;
import vip.xiaonuo.biz.modular.worklog.vo.BizWorkLogSummaryVO;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.plantask.entity.BizPlanTask;
import vip.xiaonuo.biz.modular.plantask.param.BizPlanTaskAddParam;
import vip.xiaonuo.biz.modular.plantask.param.BizPlanTaskEditParam;
import vip.xiaonuo.biz.modular.plantask.param.BizPlanTaskIdParam;
import vip.xiaonuo.biz.modular.plantask.param.BizPlanTaskPageParam;
import vip.xiaonuo.biz.modular.plantask.service.BizPlanTaskService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 计划任务控制器
 *
 * @author wsx
 * @date  2025/02/12 16:45
 */
@Tag(name = "计划任务控制器")
@RestController
@Validated
public class BizPlanTaskController {

    @Resource
    private BizPlanTaskService bizPlanTaskService;

    /**
     * 获取计划任务分页
     *
     * @author wsx
     * @date  2025/02/12 16:45
     */
    @Operation(summary = "获取计划任务分页")
    @SaCheckPermission("/biz/plantask/page")
    @GetMapping("/biz/plantask/page")
    public CommonResult<Page<BizPlanTask>> page(BizPlanTaskPageParam bizPlanTaskPageParam) {
        return CommonResult.data(bizPlanTaskService.page(bizPlanTaskPageParam));
    }


    /**
     * 获取计划任务分页
     *
     * @author wsx
     * @date  2025/02/12 16:45
     */
    @Operation(summary = "获取计划任务分页")
    @SaCheckPermission("/biz/plantask/currentUserPage")
    @GetMapping("/biz/plantask/currentUserPage")
    public CommonResult<Page<BizPlanTask>> currentUserPage(BizPlanTaskPageParam bizPlanTaskPageParam) {
        return CommonResult.data(bizPlanTaskService.currentUserPage(bizPlanTaskPageParam));
    }

    /**
     * 添加计划任务
     *
     * @author wsx
     * @date  2025/02/12 16:45
     */
    @Operation(summary = "添加计划任务")
    @CommonLog("添加计划任务")
    @SaCheckPermission("/biz/plantask/add")
    @PostMapping("/biz/plantask/add")
    public CommonResult<String> add(@RequestBody @Valid BizPlanTaskAddParam bizPlanTaskAddParam) {
        bizPlanTaskService.add(bizPlanTaskAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑计划任务
     *
     * @author wsx
     * @date  2025/02/12 16:45
     */
    @Operation(summary = "编辑计划任务")
    @CommonLog("编辑计划任务")
    @SaCheckPermission("/biz/plantask/edit")
    @PostMapping("/biz/plantask/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizPlanTaskEditParam bizPlanTaskEditParam) {
        bizPlanTaskService.edit(bizPlanTaskEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除计划任务
     *
     * @author wsx
     * @date  2025/02/12 16:45
     */
    @Operation(summary = "删除计划任务")
    @CommonLog("删除计划任务")
    @SaCheckPermission("/biz/plantask/delete")
    @PostMapping("/biz/plantask/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizPlanTaskIdParam> bizPlanTaskIdParamList) {
        bizPlanTaskService.delete(bizPlanTaskIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取计划任务详情
     *
     * @author wsx
     * @date  2025/02/12 16:45
     */
    @Operation(summary = "获取计划任务详情")
    @SaCheckPermission("/biz/plantask/detail")
    @GetMapping("/biz/plantask/detail")
    public CommonResult<BizPlanTask> detail(@Valid BizPlanTaskIdParam bizPlanTaskIdParam) {
        return CommonResult.data(bizPlanTaskService.detail(bizPlanTaskIdParam));
    }

    /**
     * 获取计划任务汇总
     *
     * @author yong
     * @date  2025/02/16 15:55
     */
    @Operation(summary = "获取计划任务汇总")
    @SaCheckPermission("/biz/plantask/getPlanTaskSummary")
    @GetMapping("/biz/plantask/getPlanTaskSummary")
    public CommonResult<Page<BizPlanTaskSummaryVO>> getPlanTaskSummary(BizPlanTaskPageParam bizPlanTaskPageParam) {
        return CommonResult.data(bizPlanTaskService.getPlanTaskSummary(bizPlanTaskPageParam));
    }
}
