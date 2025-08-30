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
package vip.xiaonuo.equipment.modular.equipmentspotinspectionschedule.controller;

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
import vip.xiaonuo.equipment.modular.equipmentspotinspectionschedule.entity.EquipmentSpotInspectionSchedule;
import vip.xiaonuo.equipment.modular.equipmentspotinspectionschedule.param.EquipmentSpotInspectionScheduleAddParam;
import vip.xiaonuo.equipment.modular.equipmentspotinspectionschedule.param.EquipmentSpotInspectionScheduleEditParam;
import vip.xiaonuo.equipment.modular.equipmentspotinspectionschedule.param.EquipmentSpotInspectionScheduleIdParam;
import vip.xiaonuo.equipment.modular.equipmentspotinspectionschedule.param.EquipmentSpotInspectionSchedulePageParam;
import vip.xiaonuo.equipment.modular.equipmentspotinspectionschedule.service.EquipmentSpotInspectionScheduleService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 设备点检计划表控制器
 *
 * @author anran
 * @date  2025/08/30 13:53
 */
@Tag(name = "设备点检计划表控制器")
@RestController
@Validated
public class EquipmentSpotInspectionScheduleController {

    @Resource
    private EquipmentSpotInspectionScheduleService equipmentSpotInspectionScheduleService;

    /**
     * 获取设备点检计划表分页
     *
     * @author anran
     * @date  2025/08/30 13:53
     */
    @Operation(summary = "获取设备点检计划表分页")
    @SaCheckPermission("/equipment/equipmentspotinspectionschedule/page")
    @GetMapping("/equipment/equipmentspotinspectionschedule/page")
    public CommonResult<Page<EquipmentSpotInspectionSchedule>> page(EquipmentSpotInspectionSchedulePageParam equipmentSpotInspectionSchedulePageParam) {
        return CommonResult.data(equipmentSpotInspectionScheduleService.page(equipmentSpotInspectionSchedulePageParam));
    }

    /**
     * 添加设备点检计划表
     *
     * @author anran
     * @date  2025/08/30 13:53
     */
    @Operation(summary = "添加设备点检计划表")
    @CommonLog("添加设备点检计划表")
    @SaCheckPermission("/equipment/equipmentspotinspectionschedule/add")
    @PostMapping("/equipment/equipmentspotinspectionschedule/add")
    public CommonResult<String> add(@RequestBody @Valid EquipmentSpotInspectionScheduleAddParam equipmentSpotInspectionScheduleAddParam) {
        equipmentSpotInspectionScheduleService.add(equipmentSpotInspectionScheduleAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑设备点检计划表
     *
     * @author anran
     * @date  2025/08/30 13:53
     */
    @Operation(summary = "编辑设备点检计划表")
    @CommonLog("编辑设备点检计划表")
    @SaCheckPermission("/equipment/equipmentspotinspectionschedule/edit")
    @PostMapping("/equipment/equipmentspotinspectionschedule/edit")
    public CommonResult<String> edit(@RequestBody @Valid EquipmentSpotInspectionScheduleEditParam equipmentSpotInspectionScheduleEditParam) {
        equipmentSpotInspectionScheduleService.edit(equipmentSpotInspectionScheduleEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除设备点检计划表
     *
     * @author anran
     * @date  2025/08/30 13:53
     */
    @Operation(summary = "删除设备点检计划表")
    @CommonLog("删除设备点检计划表")
    @SaCheckPermission("/equipment/equipmentspotinspectionschedule/delete")
    @PostMapping("/equipment/equipmentspotinspectionschedule/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<EquipmentSpotInspectionScheduleIdParam> equipmentSpotInspectionScheduleIdParamList) {
        equipmentSpotInspectionScheduleService.delete(equipmentSpotInspectionScheduleIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取设备点检计划表详情
     *
     * @author anran
     * @date  2025/08/30 13:53
     */
    @Operation(summary = "获取设备点检计划表详情")
    @SaCheckPermission("/equipment/equipmentspotinspectionschedule/detail")
    @GetMapping("/equipment/equipmentspotinspectionschedule/detail")
    public CommonResult<EquipmentSpotInspectionSchedule> detail(@Valid EquipmentSpotInspectionScheduleIdParam equipmentSpotInspectionScheduleIdParam) {
        return CommonResult.data(equipmentSpotInspectionScheduleService.detail(equipmentSpotInspectionScheduleIdParam));
    }

}
