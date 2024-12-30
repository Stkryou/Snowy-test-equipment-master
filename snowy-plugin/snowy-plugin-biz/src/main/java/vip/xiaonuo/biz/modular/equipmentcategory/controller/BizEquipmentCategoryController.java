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
package vip.xiaonuo.biz.modular.equipmentcategory.controller;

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
import vip.xiaonuo.biz.modular.equipmentcategory.entity.BizEquipmentCategory;
import vip.xiaonuo.biz.modular.equipmentcategory.param.BizEquipmentCategoryAddParam;
import vip.xiaonuo.biz.modular.equipmentcategory.param.BizEquipmentCategoryEditParam;
import vip.xiaonuo.biz.modular.equipmentcategory.param.BizEquipmentCategoryIdParam;
import vip.xiaonuo.biz.modular.equipmentcategory.param.BizEquipmentCategoryPageParam;
import vip.xiaonuo.biz.modular.equipmentcategory.service.BizEquipmentCategoryService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 设备分类控制器
 *
 * @author wsx
 * @date  2024/12/27 14:13
 */
@Tag(name = "设备分类控制器")
@RestController
@Validated
public class BizEquipmentCategoryController {

    @Resource
    private BizEquipmentCategoryService bizEquipmentCategoryService;

    /**
     * 获取设备分类分页
     *
     * @author wsx
     * @date  2024/12/27 14:13
     */
    @Operation(summary = "获取设备分类分页")
    @SaCheckPermission("/biz/equipmentcategory/page")
    @GetMapping("/biz/equipmentcategory/page")
    public CommonResult<Page<BizEquipmentCategory>> page(BizEquipmentCategoryPageParam bizEquipmentCategoryPageParam) {
        return CommonResult.data(bizEquipmentCategoryService.page(bizEquipmentCategoryPageParam));
    }

    /**
     * 添加设备分类
     *
     * @author wsx
     * @date  2024/12/27 14:13
     */
    @Operation(summary = "添加设备分类")
    @CommonLog("添加设备分类")
    @SaCheckPermission("/biz/equipmentcategory/add")
    @PostMapping("/biz/equipmentcategory/add")
    public CommonResult<String> add(@RequestBody @Valid BizEquipmentCategoryAddParam bizEquipmentCategoryAddParam) {
        bizEquipmentCategoryService.add(bizEquipmentCategoryAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑设备分类
     *
     * @author wsx
     * @date  2024/12/27 14:13
     */
    @Operation(summary = "编辑设备分类")
    @CommonLog("编辑设备分类")
    @SaCheckPermission("/biz/equipmentcategory/edit")
    @PostMapping("/biz/equipmentcategory/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizEquipmentCategoryEditParam bizEquipmentCategoryEditParam) {
        bizEquipmentCategoryService.edit(bizEquipmentCategoryEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除设备分类
     *
     * @author wsx
     * @date  2024/12/27 14:13
     */
    @Operation(summary = "删除设备分类")
    @CommonLog("删除设备分类")
    @SaCheckPermission("/biz/equipmentcategory/delete")
    @PostMapping("/biz/equipmentcategory/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizEquipmentCategoryIdParam> bizEquipmentCategoryIdParamList) {
        bizEquipmentCategoryService.delete(bizEquipmentCategoryIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取设备分类详情
     *
     * @author wsx
     * @date  2024/12/27 14:13
     */
    @Operation(summary = "获取设备分类详情")
    @SaCheckPermission("/biz/equipmentcategory/detail")
    @GetMapping("/biz/equipmentcategory/detail")
    public CommonResult<BizEquipmentCategory> detail(@Valid BizEquipmentCategoryIdParam bizEquipmentCategoryIdParam) {
        return CommonResult.data(bizEquipmentCategoryService.detail(bizEquipmentCategoryIdParam));
    }

    /**
     * 获取设备分类列表
     *
     * @author wsx
     * @date  2024/12/27 14:13
     */
    @Operation(summary = "获取设备分类详情列表")
    @SaCheckPermission("/biz/equipmentcategory/list")
    @GetMapping("/biz/equipmentcategory/list")
    public CommonResult<List<BizEquipmentCategory>> list() {
        return CommonResult.data(bizEquipmentCategoryService.list());
    }
}
