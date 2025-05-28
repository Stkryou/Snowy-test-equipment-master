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
package vip.xiaonuo.equipment.modular.equipmentbackpartsin.controller;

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
import vip.xiaonuo.equipment.modular.equipmentbackpartsin.entity.EquipmentBackPartsIn;
import vip.xiaonuo.equipment.modular.equipmentbackpartsin.param.EquipmentBackPartsInAddParam;
import vip.xiaonuo.equipment.modular.equipmentbackpartsin.param.EquipmentBackPartsInEditParam;
import vip.xiaonuo.equipment.modular.equipmentbackpartsin.param.EquipmentBackPartsInIdParam;
import vip.xiaonuo.equipment.modular.equipmentbackpartsin.param.EquipmentBackPartsInPageParam;
import vip.xiaonuo.equipment.modular.equipmentbackpartsin.service.EquipmentBackPartsInService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 设备-备品备件入库表控制器
 *
 * @author zhangp
 * @date  2025/05/27 18:01
 */
@Tag(name = "设备-备品备件入库表控制器")
@RestController
@Validated
public class EquipmentBackPartsInController {

    @Resource
    private EquipmentBackPartsInService equipmentBackPartsInService;

    /**
     * 获取设备-备品备件入库表分页
     *
     * @author zhangp
     * @date  2025/05/27 18:01
     */
    @Operation(summary = "获取设备-备品备件入库表分页")
    @SaCheckPermission("/equipment/equipmentbackpartsin/page")
    @GetMapping("/equipment/equipmentbackpartsin/page")
    public CommonResult<Page<EquipmentBackPartsIn>> page(EquipmentBackPartsInPageParam equipmentBackPartsInPageParam) {
        return CommonResult.data(equipmentBackPartsInService.page(equipmentBackPartsInPageParam));
    }

    /**
     * 添加设备-备品备件入库表
     *
     * @author zhangp
     * @date  2025/05/27 18:01
     */
    @Operation(summary = "添加设备-备品备件入库表")
    @CommonLog("添加设备-备品备件入库表")
    @SaCheckPermission("/equipment/equipmentbackpartsin/add")
    @PostMapping("/equipment/equipmentbackpartsin/add")
    public CommonResult<String> add(@RequestBody @Valid EquipmentBackPartsInAddParam equipmentBackPartsInAddParam) {
        equipmentBackPartsInService.add(equipmentBackPartsInAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑设备-备品备件入库表
     *
     * @author zhangp
     * @date  2025/05/27 18:01
     */
    @Operation(summary = "编辑设备-备品备件入库表")
    @CommonLog("编辑设备-备品备件入库表")
    @SaCheckPermission("/equipment/equipmentbackpartsin/edit")
    @PostMapping("/equipment/equipmentbackpartsin/edit")
    public CommonResult<String> edit(@RequestBody @Valid EquipmentBackPartsInEditParam equipmentBackPartsInEditParam) {
        equipmentBackPartsInService.edit(equipmentBackPartsInEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除设备-备品备件入库表
     *
     * @author zhangp
     * @date  2025/05/27 18:01
     */
    @Operation(summary = "删除设备-备品备件入库表")
    @CommonLog("删除设备-备品备件入库表")
    @SaCheckPermission("/equipment/equipmentbackpartsin/delete")
    @PostMapping("/equipment/equipmentbackpartsin/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<EquipmentBackPartsInIdParam> equipmentBackPartsInIdParamList) {
        equipmentBackPartsInService.delete(equipmentBackPartsInIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取设备-备品备件入库表详情
     *
     * @author zhangp
     * @date  2025/05/27 18:01
     */
    @Operation(summary = "获取设备-备品备件入库表详情")
    @SaCheckPermission("/equipment/equipmentbackpartsin/detail")
    @GetMapping("/equipment/equipmentbackpartsin/detail")
    public CommonResult<EquipmentBackPartsIn> detail(@Valid EquipmentBackPartsInIdParam equipmentBackPartsInIdParam) {
        return CommonResult.data(equipmentBackPartsInService.detail(equipmentBackPartsInIdParam));
    }

}
