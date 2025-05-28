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
package vip.xiaonuo.equipment.modular.equipmentbackparts.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.equipment.modular.equipmentbackparts.entity.EquipmentBackParts;
import vip.xiaonuo.equipment.modular.equipmentbackparts.param.EquipmentBackPartsAddParam;
import vip.xiaonuo.equipment.modular.equipmentbackparts.param.EquipmentBackPartsEditParam;
import vip.xiaonuo.equipment.modular.equipmentbackparts.param.EquipmentBackPartsIdParam;
import vip.xiaonuo.equipment.modular.equipmentbackparts.param.EquipmentBackPartsPageParam;
import vip.xiaonuo.equipment.modular.equipmentbackparts.service.EquipmentBackPartsService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import vip.xiaonuo.equipment.modular.equipmentbackpartsin.param.EquipmentBackPartsInAddParam;
import vip.xiaonuo.equipment.modular.equipmentbackpartsout.param.EquipmentBackPartsOutAddParam;

import java.io.IOException;
import java.util.List;

/**
 * 设备-备品备件表控制器
 *
 * @author zhangp
 * @date  2025/05/27 16:56
 */
@Tag(name = "设备-备品备件表控制器")
@RestController
@Validated
public class EquipmentBackPartsController {

    @Resource
    private EquipmentBackPartsService equipmentBackPartsService;

    /**
     * 获取设备-备品备件表分页
     *
     * @author zhangp
     * @date  2025/05/27 16:56
     */
    @Operation(summary = "获取设备-备品备件表分页")
    @SaCheckPermission("/equipment/equipmentbackparts/page")
    @GetMapping("/equipment/equipmentbackparts/page")
    public CommonResult<Page<EquipmentBackParts>> page(EquipmentBackPartsPageParam equipmentBackPartsPageParam) {
        return CommonResult.data(equipmentBackPartsService.page(equipmentBackPartsPageParam));
    }

    /**
     * 添加设备-备品备件表
     *
     * @author zhangp
     * @date  2025/05/27 16:56
     */
    @Operation(summary = "添加设备-备品备件表")
    @CommonLog("添加设备-备品备件表")
    @SaCheckPermission("/equipment/equipmentbackparts/add")
    @PostMapping("/equipment/equipmentbackparts/add")
    public CommonResult<String> add(@RequestBody @Valid EquipmentBackPartsAddParam equipmentBackPartsAddParam) {
        equipmentBackPartsService.add(equipmentBackPartsAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑设备-备品备件表
     *
     * @author zhangp
     * @date  2025/05/27 16:56
     */
    @Operation(summary = "编辑设备-备品备件表")
    @CommonLog("编辑设备-备品备件表")
    @SaCheckPermission("/equipment/equipmentbackparts/edit")
    @PostMapping("/equipment/equipmentbackparts/edit")
    public CommonResult<String> edit(@RequestBody @Valid EquipmentBackPartsEditParam equipmentBackPartsEditParam) {
        equipmentBackPartsService.edit(equipmentBackPartsEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除设备-备品备件表
     *
     * @author zhangp
     * @date  2025/05/27 16:56
     */
    @Operation(summary = "删除设备-备品备件表")
    @CommonLog("删除设备-备品备件表")
    @SaCheckPermission("/equipment/equipmentbackparts/delete")
    @PostMapping("/equipment/equipmentbackparts/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<EquipmentBackPartsIdParam> equipmentBackPartsIdParamList) {
        equipmentBackPartsService.delete(equipmentBackPartsIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取设备-备品备件表详情
     *
     * @author zhangp
     * @date  2025/05/27 16:56
     */
    @Operation(summary = "获取设备-备品备件表详情")
    @SaCheckPermission("/equipment/equipmentbackparts/detail")
    @GetMapping("/equipment/equipmentbackparts/detail")
    public CommonResult<EquipmentBackParts> detail(@Valid EquipmentBackPartsIdParam equipmentBackPartsIdParam) {
        return CommonResult.data(equipmentBackPartsService.detail(equipmentBackPartsIdParam));
    }

    /**
     * 导出备品备件台账
     * @param equipmentBackPartsPageParam
     */
    @Operation(summary = "备品备件-导出台账")
    @SaCheckPermission("/equipment/equipmentbackparts/export")
    @GetMapping("/equipment/equipmentbackparts/export")
    public void exportBackParts( EquipmentBackPartsPageParam equipmentBackPartsPageParam, String exportType, HttpServletResponse response) throws IOException {
        equipmentBackPartsService.exportBackParts(equipmentBackPartsPageParam, exportType, response);
    }

    /**
     * 获取备品备件导入模版
     */
    @Operation(summary = "备品备件-导出台账")
    @SaCheckPermission("/equipment/equipmentbackparts/downBackPartTemplate")
    @GetMapping("/equipment/equipmentbackparts/downBackPartTemplate")
    public void downBackPartTemplate(HttpServletResponse response) throws IOException {
        equipmentBackPartsService.downBackPartTemplate(response);
    }


    /**
     * 导入备品备件信息表
     * @param file
     */
    @Operation(summary = "备品备件-导入备品备件信息表")
    @SaCheckPermission("/equipment/equipmentbackparts/import")
    @PostMapping("/equipment/equipmentbackparts/import")
    public CommonResult<JSONObject> importBackParts(MultipartFile file){
        return CommonResult.data(equipmentBackPartsService.importBackParts(file));
    }

    /**
     *入库
     * @param pushAddParam
     * @return
     */
     @Operation(summary = "备品备件-入库操作")
     @SaCheckPermission("/equipment/equipmentbackparts/push")
     @PostMapping("/equipment/equipmentbackparts/push")
     public CommonResult<String> backPartsPush(@RequestBody EquipmentBackPartsInAddParam pushAddParam){
        equipmentBackPartsService.backPartsPush(pushAddParam);
        return CommonResult.ok();
     }

    /**
     * 出库
     * @param popAddParam
     * @return
     */
    @Operation(summary = "备品备件-出库操作")
    @SaCheckPermission("/equipment/equipmentbackparts/pop")
    @PostMapping("/equipment/equipmentbackparts/pop")
    public CommonResult<String> backPartsPop(@RequestBody EquipmentBackPartsOutAddParam popAddParam){
        equipmentBackPartsService.backPartsPop(popAddParam);
        return CommonResult.ok();
    }

}
