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
package vip.xiaonuo.crm.modular.project.controller;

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
import vip.xiaonuo.crm.modular.project.entity.OaProject;
import vip.xiaonuo.crm.modular.project.param.OaProjectAddParam;
import vip.xiaonuo.crm.modular.project.param.OaProjectEditParam;
import vip.xiaonuo.crm.modular.project.param.OaProjectIdParam;
import vip.xiaonuo.crm.modular.project.param.OaProjectPageParam;
import vip.xiaonuo.crm.modular.project.service.OaProjectService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 项目信息表控制器
 *
 * @author yong
 * @date  2025/02/26 09:43
 */
@Tag(name = "项目信息表控制器")
@RestController
@Validated
public class OaProjectController {

    @Resource
    private OaProjectService oaProjectService;

    /**
     * 获取项目信息表分页
     *
     * @author yong
     * @date  2025/02/26 09:43
     */
    @Operation(summary = "获取项目信息表分页")
    @SaCheckPermission("/crm/project/page")
    @GetMapping("/crm/project/page")
    public CommonResult<Page<OaProject>> page(OaProjectPageParam oaProjectPageParam) {
        return CommonResult.data(oaProjectService.page(oaProjectPageParam));
    }

    /**
     * 添加项目信息表
     *
     * @author yong
     * @date  2025/02/26 09:43
     */
    @Operation(summary = "添加项目信息表")
    @CommonLog("添加项目信息表")
    @SaCheckPermission("/crm/project/add")
    @PostMapping("/crm/project/add")
    public CommonResult<String> add(@RequestBody @Valid OaProjectAddParam oaProjectAddParam) {
        oaProjectService.add(oaProjectAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑项目信息表
     *
     * @author yong
     * @date  2025/02/26 09:43
     */
    @Operation(summary = "编辑项目信息表")
    @CommonLog("编辑项目信息表")
    @SaCheckPermission("/crm/project/edit")
    @PostMapping("/crm/project/edit")
    public CommonResult<String> edit(@RequestBody @Valid OaProjectEditParam oaProjectEditParam) {
        oaProjectService.edit(oaProjectEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除项目信息表
     *
     * @author yong
     * @date  2025/02/26 09:43
     */
    @Operation(summary = "删除项目信息表")
    @CommonLog("删除项目信息表")
    @SaCheckPermission("/crm/project/delete")
    @PostMapping("/crm/project/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<OaProjectIdParam> oaProjectIdParamList) {
        oaProjectService.delete(oaProjectIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取项目信息表详情
     *
     * @author yong
     * @date  2025/02/26 09:43
     */
    @Operation(summary = "获取项目信息表详情")
    @SaCheckPermission("/crm/project/detail")
    @GetMapping("/crm/project/detail")
    public CommonResult<OaProject> detail(@Valid OaProjectIdParam oaProjectIdParam) {
        return CommonResult.data(oaProjectService.detail(oaProjectIdParam));
    }

}
