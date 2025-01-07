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
package vip.xiaonuo.equipment.modular.equipmentinspectionschedule.controller;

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
import vip.xiaonuo.equipment.modular.equipmentinspectionschedule.entity.BizEquipmentInspectionSchedule;
import vip.xiaonuo.equipment.modular.equipmentinspectionschedule.param.*;
import vip.xiaonuo.equipment.modular.equipmentinspectionschedule.service.BizEquipmentInspectionScheduleService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 设备计划表控制器
 *
 * @author wsx
 * @date  2024/12/28 13:50
 */
@Tag(name = "设备计划表控制器")
@RestController
@Validated
public class BizEquipmentInspectionScheduleController {

    @Resource
    private BizEquipmentInspectionScheduleService equipmentEquipmentInspectionScheduleService;

    /**
     * 获取设备计划表分页
     *
     * @author wsx
     * @date  2024/12/28 13:50
     */
    @Operation(summary = "获取设备计划表分页")
    @SaCheckPermission("/equipment/equipmentinspectionschedule/page")
    @GetMapping("/equipment/equipmentinspectionschedule/page")
    public CommonResult<Page<BizEquipmentInspectionSchedule>> page(BizEquipmentInspectionSchedulePageParam equipmentEquipmentInspectionSchedulePageParam) {
        return CommonResult.data(equipmentEquipmentInspectionScheduleService.page(equipmentEquipmentInspectionSchedulePageParam));
    }

    /**
     * 添加设备计划表
     *
     * @author wsx
     * @date  2024/12/28 13:50
     */
    @Operation(summary = "添加设备计划表")
    @CommonLog("添加设备计划表")
    @SaCheckPermission("/equipment/equipmentinspectionschedule/add")
    @PostMapping("/equipment/equipmentinspectionschedule/add")
    public CommonResult<String> add(@RequestBody @Valid BizEquipmentInspectionScheduleAddParam equipmentEquipmentInspectionScheduleAddParam) {
        equipmentEquipmentInspectionScheduleService.add(equipmentEquipmentInspectionScheduleAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑设备计划表
     *
     * @author wsx
     * @date  2024/12/28 13:50
     */
    @Operation(summary = "编辑设备计划表")
    @CommonLog("编辑设备计划表")
    @SaCheckPermission("/equipment/equipmentinspectionschedule/edit")
    @PostMapping("/equipment/equipmentinspectionschedule/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizEquipmentInspectionScheduleEditParam equipmentEquipmentInspectionScheduleEditParam) {
        equipmentEquipmentInspectionScheduleService.edit(equipmentEquipmentInspectionScheduleEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除设备计划表
     *
     * @author wsx
     * @date  2024/12/28 13:50
     */
    @Operation(summary = "删除设备计划表")
    @CommonLog("删除设备计划表")
    @SaCheckPermission("/equipment/equipmentinspectionschedule/delete")
    @PostMapping("/equipment/equipmentinspectionschedule/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizEquipmentInspectionScheduleIdParam> equipmentEquipmentInspectionScheduleIdParamList) {
        equipmentEquipmentInspectionScheduleService.delete(equipmentEquipmentInspectionScheduleIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取设备计划表详情
     *
     * @author wsx
     * @date  2024/12/28 13:50
     */
    @Operation(summary = "获取设备计划表详情")
    @SaCheckPermission("/equipment/equipmentinspectionschedule/detail")
    @GetMapping("/equipment/equipmentinspectionschedule/detail")
    public CommonResult<BizEquipmentInspectionSchedule> detail(@Valid BizEquipmentInspectionScheduleIdParam equipmentEquipmentInspectionScheduleIdParam) {
        return CommonResult.data(equipmentEquipmentInspectionScheduleService.detail(equipmentEquipmentInspectionScheduleIdParam));
    }

    /**
     * 设备计划启动关闭
     */
    @Operation(summary = "删除设备计划表")
    @CommonLog("删除设备计划表")
    @SaCheckPermission("/equipment/equipmentinspectionschedule/start")
    @PostMapping("/equipment/equipmentinspectionschedule/start")
    public CommonResult<String> start(@RequestBody @Valid BizEquipmentInspectionStartParam bizEquipmentInspectionStartParam) {
        equipmentEquipmentInspectionScheduleService.start(bizEquipmentInspectionStartParam);
        return CommonResult.ok();
    }


}
