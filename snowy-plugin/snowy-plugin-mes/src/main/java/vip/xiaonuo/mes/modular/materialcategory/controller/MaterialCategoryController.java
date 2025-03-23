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
package vip.xiaonuo.mes.modular.materialcategory.controller;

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


import jakarta.annotation.Resource;
import vip.xiaonuo.mes.modular.materialcategory.entity.MaterialCategory;
import vip.xiaonuo.mes.modular.materialcategory.param.MaterialCategoryAddParam;
import vip.xiaonuo.mes.modular.materialcategory.param.MaterialCategoryEditParam;
import vip.xiaonuo.mes.modular.materialcategory.param.MaterialCategoryIdParam;
import vip.xiaonuo.mes.modular.materialcategory.param.MaterialCategoryPageParam;
import vip.xiaonuo.mes.modular.materialcategory.service.MaterialCategoryService;

import javax.validation.Valid;
import java.util.List;

/**
 * 物料类型控制器
 *
 * @author yong
 * @date  2025/01/02 11:09
 */
@Tag(name = "物料类型控制器")
@RestController
@Validated
public class MaterialCategoryController {

    @Resource
    private MaterialCategoryService materialCategoryService;

    /**
     * 获取物料类型分页
     *
     * @author yong
     * @date  2025/01/02 11:09
     */
    @Operation(summary = "获取物料类型分页")
    @SaCheckPermission("/biz/materialcategory/page")
    @GetMapping("/biz/materialcategory/page")
    public CommonResult<Page<MaterialCategory>> page(MaterialCategoryPageParam materialCategoryPageParam) {
        return CommonResult.data(materialCategoryService.page(materialCategoryPageParam));
    }

    /**
     * 添加物料类型
     *
     * @author yong
     * @date  2025/01/02 11:09
     */
    @Operation(summary = "添加物料类型")
    @CommonLog("添加物料类型")
    @SaCheckPermission("/biz/materialcategory/add")
    @PostMapping("/biz/materialcategory/add")
    public CommonResult<String> add(@RequestBody @Valid MaterialCategoryAddParam materialCategoryAddParam) {
        materialCategoryService.add(materialCategoryAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑物料类型
     *
     * @author yong
     * @date  2025/01/02 11:09
     */
    @Operation(summary = "编辑物料类型")
    @CommonLog("编辑物料类型")
    @SaCheckPermission("/biz/materialcategory/edit")
    @PostMapping("/biz/materialcategory/edit")
    public CommonResult<String> edit(@RequestBody @Valid MaterialCategoryEditParam materialCategoryEditParam) {
        materialCategoryService.edit(materialCategoryEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除物料类型
     *
     * @author yong
     * @date  2025/01/02 11:09
     */
    @Operation(summary = "删除物料类型")
    @CommonLog("删除物料类型")
    @SaCheckPermission("/biz/materialcategory/delete")
    @PostMapping("/biz/materialcategory/delete")
    public CommonResult<String> delete(MaterialCategoryIdParam materialCategoryIdParam) {
        materialCategoryService.delete(materialCategoryIdParam);
        return CommonResult.ok();
    }

    /**
     * 获取物料类型详情
     *
     * @author yong
     * @date  2025/01/02 11:09
     */
    @Operation(summary = "获取物料类型详情")
    @SaCheckPermission("/biz/materialcategory/detail")
    @GetMapping("/biz/materialcategory/detail")
    public CommonResult<MaterialCategory> detail(@Valid MaterialCategoryIdParam materialCategoryIdParam) {
        return CommonResult.data(materialCategoryService.detail(materialCategoryIdParam));
    }

    /**
     * 获取物料分类树
     *
     * @author yong
     * @date 2025/01/02 15:40
     */
    @ApiOperationSupport(order = 7)
    @Operation(summary = "获取物料分类树")
    @SaCheckPermission("/biz/materialcategory/tree")
    @GetMapping("/biz/materialcategory/tree")
    public CommonResult<List<Tree<String>>> tree(MaterialCategoryPageParam materialCategoryPageParam) {
        return CommonResult.data(materialCategoryService.tree(materialCategoryPageParam));
    }

}
