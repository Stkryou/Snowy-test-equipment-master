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
package vip.xiaonuo.biz.modular.flowrlzylzsqb.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.flowrlzylzsqb.param.*;
import vip.xiaonuo.biz.modular.flowrlzyrzsqb.param.BizFlowRlzyRzsqbExportParam;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.flowrlzylzsqb.entity.BizFlowRlzyLzsqb;
import vip.xiaonuo.biz.modular.flowrlzylzsqb.service.BizFlowRlzyLzsqbService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.io.IOException;
import java.util.List;

/**
 * 工作流-人力资源-离职申请表控制器
 *
 * @author zhangp
 * @date  2025/06/24 11:30
 */
@Tag(name = "工作流-人力资源-离职申请表控制器")
@RestController
@Validated
public class BizFlowRlzyLzsqbController {

    @Resource
    private BizFlowRlzyLzsqbService bizFlowRlzyLzsqbService;

    /**
     * 获取工作流-人力资源-离职申请表分页
     *
     * @author zhangp
     * @date  2025/06/24 11:30
     */
    @Operation(summary = "获取工作流-人力资源-离职申请表分页")
    @SaCheckPermission("/biz/flowrlzylzsqb/page")
    @GetMapping("/biz/flowrlzylzsqb/page")
    public CommonResult<Page<BizFlowRlzyLzsqb>> page(BizFlowRlzyLzsqbPageParam bizFlowRlzyLzsqbPageParam) {
        return CommonResult.data(bizFlowRlzyLzsqbService.page(bizFlowRlzyLzsqbPageParam));
    }

    /**
     * 添加工作流-人力资源-离职申请表
     *
     * @author zhangp
     * @date  2025/06/24 11:30
     */
    @Operation(summary = "添加工作流-人力资源-离职申请表")
    @CommonLog("添加工作流-人力资源-离职申请表")
    @SaCheckPermission("/biz/flowrlzylzsqb/add")
    @PostMapping("/biz/flowrlzylzsqb/add")
    public CommonResult<String> add(@RequestBody @Valid BizFlowRlzyLzsqbAddParam bizFlowRlzyLzsqbAddParam) {
        bizFlowRlzyLzsqbService.add(bizFlowRlzyLzsqbAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑工作流-人力资源-离职申请表
     *
     * @author zhangp
     * @date  2025/06/24 11:30
     */
    @Operation(summary = "编辑工作流-人力资源-离职申请表")
    @CommonLog("编辑工作流-人力资源-离职申请表")
    @SaCheckPermission("/biz/flowrlzylzsqb/edit")
    @PostMapping("/biz/flowrlzylzsqb/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizFlowRlzyLzsqbEditParam bizFlowRlzyLzsqbEditParam) {
        bizFlowRlzyLzsqbService.edit(bizFlowRlzyLzsqbEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除工作流-人力资源-离职申请表
     *
     * @author zhangp
     * @date  2025/06/24 11:30
     */
    @Operation(summary = "删除工作流-人力资源-离职申请表")
    @CommonLog("删除工作流-人力资源-离职申请表")
    @SaCheckPermission("/biz/flowrlzylzsqb/delete")
    @PostMapping("/biz/flowrlzylzsqb/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizFlowRlzyLzsqbIdParam> bizFlowRlzyLzsqbIdParamList) {
        bizFlowRlzyLzsqbService.delete(bizFlowRlzyLzsqbIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取工作流-人力资源-离职申请表详情
     *
     * @author zhangp
     * @date  2025/06/24 11:30
     */
    @Operation(summary = "获取工作流-人力资源-离职申请表详情")
    @SaCheckPermission("/biz/flowrlzylzsqb/detail")
    @GetMapping("/biz/flowrlzylzsqb/detail")
    public CommonResult<BizFlowRlzyLzsqb> detail(@Valid BizFlowRlzyLzsqbIdParam bizFlowRlzyLzsqbIdParam) {
        return CommonResult.data(bizFlowRlzyLzsqbService.detail(bizFlowRlzyLzsqbIdParam));
    }

    /**
     * 离职申请表导出
     *
     * @author gouyu
     * @date 2025/08/13 20:00
     */
    @Operation(summary = "离职申请表导出")
    @SaCheckPermission("/biz/flowrlzylzsqb/export")
    @GetMapping( "/biz/flowrlzylzsqb/export")
    public void exportRlzyLzsqb(BizFlowRlzyLzsqbExportParam bizFlowRlzyLzsqbExportParam, HttpServletResponse response) throws IOException {
        bizFlowRlzyLzsqbService.exportRlzyRzsqb(bizFlowRlzyLzsqbExportParam, response);
    }
}
