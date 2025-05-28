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
package vip.xiaonuo.equipment.modular.equipmentbackpartsout.controller;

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
import vip.xiaonuo.equipment.modular.equipmentbackpartsout.entity.EquipmentBackPartsOut;
import vip.xiaonuo.equipment.modular.equipmentbackpartsout.param.EquipmentBackPartsOutAddParam;
import vip.xiaonuo.equipment.modular.equipmentbackpartsout.param.EquipmentBackPartsOutEditParam;
import vip.xiaonuo.equipment.modular.equipmentbackpartsout.param.EquipmentBackPartsOutIdParam;
import vip.xiaonuo.equipment.modular.equipmentbackpartsout.param.EquipmentBackPartsOutPageParam;
import vip.xiaonuo.equipment.modular.equipmentbackpartsout.service.EquipmentBackPartsOutService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 设备-备品备件出库表控制器
 *
 * @author zhangp
 * @date  2025/05/27 18:05
 */
@Tag(name = "设备-备品备件出库表控制器")
@RestController
@Validated
public class EquipmentBackPartsOutController {

    @Resource
    private EquipmentBackPartsOutService equipmentBackPartsOutService;

    /**
     * 获取设备-备品备件出库表分页
     *
     * @author zhangp
     * @date  2025/05/27 18:05
     */
    @Operation(summary = "获取设备-备品备件出库表分页")
    @SaCheckPermission("/equipment/equipmentbackpartsout/page")
    @GetMapping("/equipment/equipmentbackpartsout/page")
    public CommonResult<Page<EquipmentBackPartsOut>> page(EquipmentBackPartsOutPageParam equipmentBackPartsOutPageParam) {
        return CommonResult.data(equipmentBackPartsOutService.page(equipmentBackPartsOutPageParam));
    }

    /**
     * 添加设备-备品备件出库表
     *
     * @author zhangp
     * @date  2025/05/27 18:05
     */
    @Operation(summary = "添加设备-备品备件出库表")
    @CommonLog("添加设备-备品备件出库表")
    @SaCheckPermission("/equipment/equipmentbackpartsout/add")
    @PostMapping("/equipment/equipmentbackpartsout/add")
    public CommonResult<String> add(@RequestBody @Valid EquipmentBackPartsOutAddParam equipmentBackPartsOutAddParam) {
        equipmentBackPartsOutService.add(equipmentBackPartsOutAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑设备-备品备件出库表
     *
     * @author zhangp
     * @date  2025/05/27 18:05
     */
    @Operation(summary = "编辑设备-备品备件出库表")
    @CommonLog("编辑设备-备品备件出库表")
    @SaCheckPermission("/equipment/equipmentbackpartsout/edit")
    @PostMapping("/equipment/equipmentbackpartsout/edit")
    public CommonResult<String> edit(@RequestBody @Valid EquipmentBackPartsOutEditParam equipmentBackPartsOutEditParam) {
        equipmentBackPartsOutService.edit(equipmentBackPartsOutEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除设备-备品备件出库表
     *
     * @author zhangp
     * @date  2025/05/27 18:05
     */
    @Operation(summary = "删除设备-备品备件出库表")
    @CommonLog("删除设备-备品备件出库表")
    @SaCheckPermission("/equipment/equipmentbackpartsout/delete")
    @PostMapping("/equipment/equipmentbackpartsout/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<EquipmentBackPartsOutIdParam> equipmentBackPartsOutIdParamList) {
        equipmentBackPartsOutService.delete(equipmentBackPartsOutIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取设备-备品备件出库表详情
     *
     * @author zhangp
     * @date  2025/05/27 18:05
     */
    @Operation(summary = "获取设备-备品备件出库表详情")
    @SaCheckPermission("/equipment/equipmentbackpartsout/detail")
    @GetMapping("/equipment/equipmentbackpartsout/detail")
    public CommonResult<EquipmentBackPartsOut> detail(@Valid EquipmentBackPartsOutIdParam equipmentBackPartsOutIdParam) {
        return CommonResult.data(equipmentBackPartsOutService.detail(equipmentBackPartsOutIdParam));
    }

}
