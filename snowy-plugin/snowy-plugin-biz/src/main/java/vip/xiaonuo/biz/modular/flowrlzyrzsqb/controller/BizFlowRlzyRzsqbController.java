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
package vip.xiaonuo.biz.modular.flowrlzyrzsqb.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.flowrlzyrzsqb.param.*;
import vip.xiaonuo.biz.modular.user.param.BizUserExportParam;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.flowrlzyrzsqb.entity.BizFlowRlzyRzsqb;
import vip.xiaonuo.biz.modular.flowrlzyrzsqb.service.BizFlowRlzyRzsqbService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.io.IOException;
import java.util.List;

/**
 * 工作流-人力资源-入职申请表控制器
 *
 * @author zhangp
 * @date  2025/06/24 11:27
 */
@Tag(name = "工作流-人力资源-入职申请表控制器")
@RestController
@Validated
public class BizFlowRlzyRzsqbController {

    @Resource
    private BizFlowRlzyRzsqbService bizFlowRlzyRzsqbService;

    /**
     * 获取工作流-人力资源-入职申请表分页
     *
     * @author zhangp
     * @date  2025/06/24 11:27
     */
    @Operation(summary = "获取工作流-人力资源-入职申请表分页")
    @SaCheckPermission("/biz/flowrlzyrzsqb/page")
    @GetMapping("/biz/flowrlzyrzsqb/page")
    public CommonResult<Page<BizFlowRlzyRzsqb>> page(BizFlowRlzyRzsqbPageParam bizFlowRlzyRzsqbPageParam) {
        return CommonResult.data(bizFlowRlzyRzsqbService.page(bizFlowRlzyRzsqbPageParam));
    }

    /**
     * 添加工作流-人力资源-入职申请表
     *
     * @author zhangp
     * @date  2025/06/24 11:27
     */
    @Operation(summary = "添加工作流-人力资源-入职申请表")
    @CommonLog("添加工作流-人力资源-入职申请表")
    @SaCheckPermission("/biz/flowrlzyrzsqb/add")
    @PostMapping("/biz/flowrlzyrzsqb/add")
    public CommonResult<String> add(@RequestBody @Valid BizFlowRlzyRzsqbAddParam bizFlowRlzyRzsqbAddParam) {
        bizFlowRlzyRzsqbService.add(bizFlowRlzyRzsqbAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑工作流-人力资源-入职申请表
     *
     * @author zhangp
     * @date  2025/06/24 11:27
     */
    @Operation(summary = "编辑工作流-人力资源-入职申请表")
    @CommonLog("编辑工作流-人力资源-入职申请表")
    @SaCheckPermission("/biz/flowrlzyrzsqb/edit")
    @PostMapping("/biz/flowrlzyrzsqb/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizFlowRlzyRzsqbEditParam bizFlowRlzyRzsqbEditParam) {
        bizFlowRlzyRzsqbService.edit(bizFlowRlzyRzsqbEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除工作流-人力资源-入职申请表
     *
     * @author zhangp
     * @date  2025/06/24 11:27
     */
    @Operation(summary = "删除工作流-人力资源-入职申请表")
    @CommonLog("删除工作流-人力资源-入职申请表")
    @SaCheckPermission("/biz/flowrlzyrzsqb/delete")
    @PostMapping("/biz/flowrlzyrzsqb/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizFlowRlzyRzsqbIdParam> bizFlowRlzyRzsqbIdParamList) {
        bizFlowRlzyRzsqbService.delete(bizFlowRlzyRzsqbIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取工作流-人力资源-入职申请表详情
     *
     * @author zhangp
     * @date  2025/06/24 11:27
     */
    @Operation(summary = "获取工作流-人力资源-入职申请表详情")
    @SaCheckPermission("/biz/flowrlzyrzsqb/detail")
    @GetMapping("/biz/flowrlzyrzsqb/detail")
    public CommonResult<BizFlowRlzyRzsqb> detail(@Valid BizFlowRlzyRzsqbIdParam bizFlowRlzyRzsqbIdParam) {
        return CommonResult.data(bizFlowRlzyRzsqbService.detail(bizFlowRlzyRzsqbIdParam));
    }

    /**
     * 入职申请表导出
     *
     * @author gouyu
     * @date 2025/08/13 20:00
     */
    @Operation(summary = "入职申请表导出")
    @SaCheckPermission("/biz/flowrlzyrzsqb/export")
    @GetMapping( "/biz/flowrlzyrzsqb/export")
    public void exportRlzyRzsqb(BizFlowRlzyRzsqbExportParam bizFlowRlzyRzsqbExportParam, HttpServletResponse response) throws IOException {
        bizFlowRlzyRzsqbService.exportRlzyRzsqb(bizFlowRlzyRzsqbExportParam, response);
    }
}
