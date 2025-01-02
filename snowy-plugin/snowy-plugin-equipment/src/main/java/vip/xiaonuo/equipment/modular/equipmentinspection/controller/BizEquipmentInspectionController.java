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
package vip.xiaonuo.equipment.modular.equipmentinspection.controller;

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
import vip.xiaonuo.equipment.modular.equipmentinspection.entity.BizEquipmentInspection;
import vip.xiaonuo.equipment.modular.equipmentinspection.param.BizEquipmentInspectionAddParam;
import vip.xiaonuo.equipment.modular.equipmentinspection.param.BizEquipmentInspectionEditParam;
import vip.xiaonuo.equipment.modular.equipmentinspection.param.BizEquipmentInspectionIdParam;
import vip.xiaonuo.equipment.modular.equipmentinspection.param.BizEquipmentInspectionPageParam;
import vip.xiaonuo.equipment.modular.equipmentinspection.service.BizEquipmentInspectionService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 设备巡检点检管理控制器
 *
 * @author wsx
 * @date  2024/12/28 13:50
 */
@Tag(name = "设备巡检点检管理控制器")
@RestController
@Validated
public class BizEquipmentInspectionController {

    @Resource
    private BizEquipmentInspectionService equipmentEquipmentInspectionService;

    /**
     * 获取设备巡检点检管理分页
     *
     * @author wsx
     * @date  2024/12/28 13:50
     */
    @Operation(summary = "获取设备巡检点检管理分页")
    @SaCheckPermission("/equipment/equipmentinspection/page")
    @GetMapping("/equipment/equipmentinspection/page")
    public CommonResult<Page<BizEquipmentInspection>> page(BizEquipmentInspectionPageParam equipmentEquipmentInspectionPageParam) {
        return CommonResult.data(equipmentEquipmentInspectionService.page(equipmentEquipmentInspectionPageParam));
    }

    /**
     * 添加设备巡检点检管理
     *
     * @author wsx
     * @date  2024/12/28 13:50
     */
    @Operation(summary = "添加设备巡检点检管理")
    @CommonLog("添加设备巡检点检管理")
    @SaCheckPermission("/equipment/equipmentinspection/add")
    @PostMapping("/equipment/equipmentinspection/add")
    public CommonResult<String> add(@RequestBody @Valid BizEquipmentInspectionAddParam equipmentEquipmentInspectionAddParam) {
        equipmentEquipmentInspectionService.add(equipmentEquipmentInspectionAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑设备巡检点检管理
     *
     * @author wsx
     * @date  2024/12/28 13:50
     */
    @Operation(summary = "编辑设备巡检点检管理")
    @CommonLog("编辑设备巡检点检管理")
    @SaCheckPermission("/equipment/equipmentinspection/edit")
    @PostMapping("/equipment/equipmentinspection/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizEquipmentInspectionEditParam equipmentEquipmentInspectionEditParam) {
        equipmentEquipmentInspectionService.edit(equipmentEquipmentInspectionEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除设备巡检点检管理
     *
     * @author wsx
     * @date  2024/12/28 13:50
     */
    @Operation(summary = "删除设备巡检点检管理")
    @CommonLog("删除设备巡检点检管理")
    @SaCheckPermission("/equipment/equipmentinspection/delete")
    @PostMapping("/equipment/equipmentinspection/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizEquipmentInspectionIdParam> equipmentEquipmentInspectionIdParamList) {
        equipmentEquipmentInspectionService.delete(equipmentEquipmentInspectionIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取设备巡检点检管理详情
     *
     * @author wsx
     * @date  2024/12/28 13:50
     */
    @Operation(summary = "获取设备巡检点检管理详情")
    @SaCheckPermission("/equipment/equipmentinspection/detail")
    @GetMapping("/equipment/equipmentinspection/detail")
    public CommonResult<BizEquipmentInspection> detail(@Valid BizEquipmentInspectionIdParam equipmentEquipmentInspectionIdParam) {
        return CommonResult.data(equipmentEquipmentInspectionService.detail(equipmentEquipmentInspectionIdParam));
    }

}
