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
package vip.xiaonuo.mes.modular.reportcategory.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.core.lang.tree.Tree;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.mes.modular.reportcategory.entity.MesReportCategory;
import vip.xiaonuo.mes.modular.reportcategory.param.MesReportCategoryAddParam;
import vip.xiaonuo.mes.modular.reportcategory.param.MesReportCategoryEditParam;
import vip.xiaonuo.mes.modular.reportcategory.param.MesReportCategoryIdParam;
import vip.xiaonuo.mes.modular.reportcategory.param.MesReportCategoryPageParam;
import vip.xiaonuo.mes.modular.reportcategory.service.MesReportCategoryService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 报表分类控制器
 *
 * @author yong
 * @date  2025/03/06 22:09
 */
@Tag(name = "报表分类控制器")
@RestController
@Validated
public class MesReportCategoryController {

    @Resource
    private MesReportCategoryService mesReportCategoryService;

    /**
     * 获取报表分类分页
     *
     * @author yong
     * @date  2025/03/06 22:09
     */
    @Operation(summary = "获取报表分类分页")
    @SaCheckPermission("/mes/reportcategory/page")
    @GetMapping("/mes/reportcategory/page")
    public CommonResult<Page<MesReportCategory>> page(MesReportCategoryPageParam mesReportCategoryPageParam) {
        return CommonResult.data(mesReportCategoryService.page(mesReportCategoryPageParam));
    }

    /**
     * 添加报表分类
     *
     * @author yong
     * @date  2025/03/06 22:09
     */
    @Operation(summary = "添加报表分类")
    @CommonLog("添加报表分类")
    @SaCheckPermission("/mes/reportcategory/add")
    @PostMapping("/mes/reportcategory/add")
    public CommonResult<String> add(@RequestBody @Valid MesReportCategoryAddParam mesReportCategoryAddParam) {
        mesReportCategoryService.add(mesReportCategoryAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑报表分类
     *
     * @author yong
     * @date  2025/03/06 22:09
     */
    @Operation(summary = "编辑报表分类")
    @CommonLog("编辑报表分类")
    @SaCheckPermission("/mes/reportcategory/edit")
    @PostMapping("/mes/reportcategory/edit")
    public CommonResult<String> edit(@RequestBody @Valid MesReportCategoryEditParam mesReportCategoryEditParam) {
        mesReportCategoryService.edit(mesReportCategoryEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除报表分类
     *
     * @author yong
     * @date  2025/03/06 22:09
     */
    @Operation(summary = "删除报表分类")
    @CommonLog("删除报表分类")
    @SaCheckPermission("/mes/reportcategory/delete")
    @PostMapping("/mes/reportcategory/delete")
    public CommonResult<String> delete(@RequestBody MesReportCategoryIdParam mesReportCategoryIdParamList) {
        mesReportCategoryService.delete(mesReportCategoryIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取报表分类详情
     *
     * @author yong
     * @date  2025/03/06 22:09
     */
    @Operation(summary = "获取报表分类详情")
    @SaCheckPermission("/mes/reportcategory/detail")
    @GetMapping("/mes/reportcategory/detail")
    public CommonResult<MesReportCategory> detail(@Valid MesReportCategoryIdParam mesReportCategoryIdParam) {
        return CommonResult.data(mesReportCategoryService.detail(mesReportCategoryIdParam));
    }

    /**
     * 获取报表分类树
     *
     * @author yong
     * @date  2025/03/06 22:09
     */
    @Operation(summary = "获取报获取报表分类树表分类详情")
    @SaCheckPermission("/mes/reportcategory/tree")
    @GetMapping("/mes/reportcategory/tree")
    public CommonResult<List<Tree<String>>> tree(){
        return CommonResult.data(mesReportCategoryService.tree());
    }

    /**
     * 获取报表分类列表
     *
     * @author yong
     * @date  2025/03/06 22:09
     */
    @Operation(summary = "获取报表分类列表")
    @SaCheckPermission("/mes/reportcategory/list")
    @GetMapping("/mes/reportcategory/list")
    public CommonResult<List<MesReportCategory>> list(MesReportCategoryPageParam mesReportCategoryPageParam) {
        return CommonResult.data(mesReportCategoryService.list(mesReportCategoryPageParam));
    }

}
