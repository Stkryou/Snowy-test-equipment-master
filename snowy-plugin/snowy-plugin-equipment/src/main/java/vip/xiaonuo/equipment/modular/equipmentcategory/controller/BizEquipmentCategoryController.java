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
package vip.xiaonuo.equipment.modular.equipmentcategory.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.equipment.modular.equipmentcategory.entity.BizEquipmentCategory;
import vip.xiaonuo.equipment.modular.equipmentcategory.param.BizEquipmentCategoryAddParam;
import vip.xiaonuo.equipment.modular.equipmentcategory.param.BizEquipmentCategoryEditParam;
import vip.xiaonuo.equipment.modular.equipmentcategory.param.BizEquipmentCategoryIdParam;
import vip.xiaonuo.equipment.modular.equipmentcategory.param.BizEquipmentCategoryPageParam;
import vip.xiaonuo.equipment.modular.equipmentcategory.service.BizEquipmentCategoryService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.io.IOException;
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
    private BizEquipmentCategoryService equipmentEquipmentCategoryService;

    /**
     * 获取设备分类分页
     *
     * @author wsx
     * @date  2024/12/27 14:13
     */
    @Operation(summary = "获取设备分类分页")
    @SaCheckPermission("/equipment/equipmentcategory/page")
    @GetMapping("/equipment/equipmentcategory/page")
    public CommonResult<Page<BizEquipmentCategory>> page(BizEquipmentCategoryPageParam equipmentEquipmentCategoryPageParam) {
        return CommonResult.data(equipmentEquipmentCategoryService.page(equipmentEquipmentCategoryPageParam));
    }

    /**
     * 添加设备分类
     *
     * @author wsx
     * @date  2024/12/27 14:13
     */
    @Operation(summary = "添加设备分类")
    @CommonLog("添加设备分类")
    @SaCheckPermission("/equipment/equipmentcategory/add")
    @PostMapping("/equipment/equipmentcategory/add")
    public CommonResult<String> add(@RequestBody @Valid BizEquipmentCategoryAddParam equipmentEquipmentCategoryAddParam) {
        equipmentEquipmentCategoryService.add(equipmentEquipmentCategoryAddParam);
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
    @SaCheckPermission("/equipment/equipmentcategory/edit")
    @PostMapping("/equipment/equipmentcategory/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizEquipmentCategoryEditParam equipmentEquipmentCategoryEditParam) {
        equipmentEquipmentCategoryService.edit(equipmentEquipmentCategoryEditParam);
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
    @SaCheckPermission("/equipment/equipmentcategory/delete")
    @PostMapping("/equipment/equipmentcategory/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizEquipmentCategoryIdParam> equipmentEquipmentCategoryIdParamList) {
        equipmentEquipmentCategoryService.delete(equipmentEquipmentCategoryIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取设备分类详情
     *
     * @author wsx
     * @date  2024/12/27 14:13
     */
    @Operation(summary = "获取设备分类详情")
    @SaCheckPermission("/equipment/equipmentcategory/detail")
    @GetMapping("/equipment/equipmentcategory/detail")
    public CommonResult<BizEquipmentCategory> detail(@Valid BizEquipmentCategoryIdParam equipmentEquipmentCategoryIdParam) {
        return CommonResult.data(equipmentEquipmentCategoryService.detail(equipmentEquipmentCategoryIdParam));
    }

    /**
     * 获取设备分类列表
     *
     * @author wsx
     * @date  2024/12/27 14:13
     */
    @Operation(summary = "获取设备分类详情列表")
    @SaCheckPermission("/equipment/equipmentcategory/list")
    @GetMapping("/equipment/equipmentcategory/list")
    public CommonResult<List<BizEquipmentCategory>> list() {
        return CommonResult.data(equipmentEquipmentCategoryService.list());
    }


    /**
     * 下载用户导入模板
     *
     * @author gouyu
     * @date 2022/4/24 20:00
     */
    @ApiOperationSupport(order = 15)
    @Operation(summary = "下载设备台账导入模版")
    @CommonLog("下载设备台账导入模版")
    @GetMapping(value = "/equipment/downloadImportEquipmentTemplate", produces = MediaType.APPLICATION_OCTET_STREAM_VALUE)
    public void downloadImportEquipmentTemplate(HttpServletResponse response) throws IOException {
        equipmentEquipmentCategoryService.downloadImportEquipmentTemplate(response);
    }

    /**
     * 用户导入
     *
     * @author xuyuxiang
     * @date 2022/4/24 20:00
     */
    @ApiOperationSupport(order = 16)
    @Operation(summary = "设备台账导入")
    @CommonLog("设备台账导入")
    @PostMapping("/equipment/import")
    public CommonResult<JSONObject> importEquipment(@RequestPart("file") MultipartFile file) {
        return CommonResult.data(equipmentEquipmentCategoryService.importEquipment(file));
    }
}
