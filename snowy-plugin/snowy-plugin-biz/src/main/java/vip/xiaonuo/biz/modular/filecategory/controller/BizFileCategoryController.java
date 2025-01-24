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
package vip.xiaonuo.biz.modular.filecategory.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.core.lang.tree.Tree;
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
import vip.xiaonuo.biz.modular.filecategory.entity.BizFileCategory;
import vip.xiaonuo.biz.modular.filecategory.param.BizFileCategoryAddParam;
import vip.xiaonuo.biz.modular.filecategory.param.BizFileCategoryEditParam;
import vip.xiaonuo.biz.modular.filecategory.param.BizFileCategoryIdParam;
import vip.xiaonuo.biz.modular.filecategory.param.BizFileCategoryPageParam;
import vip.xiaonuo.biz.modular.filecategory.service.BizFileCategoryService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 文件分类 控制器
 *
 * @author wsx
 * @date  2025/01/20 15:33
 */
@Tag(name = "文件分类 控制器")
@RestController
@Validated
public class BizFileCategoryController {

    @Resource
    private BizFileCategoryService bizFileCategoryService;

    /**
     * 获取文件分类 分页
     *
     * @author wsx
     * @date  2025/01/20 15:33
     */
    @Operation(summary = "获取文件分类 分页")
    @SaCheckPermission("/biz/filecategory/page")
    @GetMapping("/biz/filecategory/page")
    public CommonResult<Page<BizFileCategory>> page(BizFileCategoryPageParam bizFileCategoryPageParam) {
        return CommonResult.data(bizFileCategoryService.page(bizFileCategoryPageParam));
    }

    /**
     * 添加文件分类 
     *
     * @author wsx
     * @date  2025/01/20 15:33
     */
    @Operation(summary = "添加文件分类 ")
    @CommonLog("添加文件分类 ")
    @SaCheckPermission("/biz/filecategory/add")
    @PostMapping("/biz/filecategory/add")
    public CommonResult<String> add(@RequestBody @Valid BizFileCategoryAddParam bizFileCategoryAddParam) {
        bizFileCategoryService.add(bizFileCategoryAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑文件分类 
     *
     * @author wsx
     * @date  2025/01/20 15:33
     */
    @Operation(summary = "编辑文件分类 ")
    @CommonLog("编辑文件分类 ")
    @SaCheckPermission("/biz/filecategory/edit")
    @PostMapping("/biz/filecategory/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizFileCategoryEditParam bizFileCategoryEditParam) {
        bizFileCategoryService.edit(bizFileCategoryEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除文件分类 
     *
     * @author wsx
     * @date  2025/01/20 15:33
     */
    @Operation(summary = "删除文件分类 ")
    @CommonLog("删除文件分类 ")
    @SaCheckPermission("/biz/filecategory/delete")
    @PostMapping("/biz/filecategory/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizFileCategoryIdParam> bizFileCategoryIdParamList) {
        bizFileCategoryService.delete(bizFileCategoryIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取文件分类 详情
     *
     * @author wsx
     * @date  2025/01/20 15:33
     */
    @Operation(summary = "获取文件分类 详情")
    @SaCheckPermission("/biz/filecategory/detail")
    @GetMapping("/biz/filecategory/detail")
    public CommonResult<BizFileCategory> detail(@Valid BizFileCategoryIdParam bizFileCategoryIdParam) {
        return CommonResult.data(bizFileCategoryService.detail(bizFileCategoryIdParam));
    }

    /**
     * 获取文件分类 详情
     *
     * @author wsx
     * @date  2025/01/20 14:45
     */
    @Operation(summary = "获取文件分类树")
    @SaCheckPermission("/biz/filecategory/tree")
    @GetMapping("/biz/filecategory/tree")
    public CommonResult<List<Tree<String>>> tree() {
        return CommonResult.data(bizFileCategoryService.tree());
    }
}
