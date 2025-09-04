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
package vip.xiaonuo.equipment.modular.equipmentspotinspectiontask.controller;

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
import vip.xiaonuo.equipment.modular.equipmentspotinspectiontask.entity.EquipmentSpotInspectionTask;
import vip.xiaonuo.equipment.modular.equipmentspotinspectiontask.param.*;
import vip.xiaonuo.equipment.modular.equipmentspotinspectiontask.service.EquipmentSpotInspectionTaskService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 点检任务控制器
 *
 * @author anran
 * @date  2025/08/30 15:02
 */
@Tag(name = "点检任务控制器")
@RestController
@Validated
public class EquipmentSpotInspectionTaskController {

    @Resource
    private EquipmentSpotInspectionTaskService equipmentSpotInspectionTaskService;

    /**
     * 获取点检任务分页
     *
     * @author anran
     * @date  2025/08/30 15:02
     */
    @Operation(summary = "获取点检任务分页")
    @SaCheckPermission("/equipment/equipmentspotinspectiontask/page")
    @GetMapping("/equipment/equipmentspotinspectiontask/page")
    public CommonResult<Page<EquipmentSpotInspectionTask>> page(EquipmentSpotInspectionTaskPageParam equipmentSpotInspectionTaskPageParam) {
        return CommonResult.data(equipmentSpotInspectionTaskService.page(equipmentSpotInspectionTaskPageParam));
    }

    /**
     * 添加点检任务
     *
     * @author anran
     * @date  2025/08/30 15:02
     */
    @Operation(summary = "添加点检任务")
    @CommonLog("添加点检任务")
    @SaCheckPermission("/equipment/equipmentspotinspectiontask/add")
    @PostMapping("/equipment/equipmentspotinspectiontask/add")
    public CommonResult<String> add(@RequestBody @Valid EquipmentSpotInspectionTaskAddParam equipmentSpotInspectionTaskAddParam) {
        equipmentSpotInspectionTaskService.add(equipmentSpotInspectionTaskAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑点检任务
     *
     * @author anran
     * @date  2025/08/30 15:02
     */
    @Operation(summary = "编辑点检任务")
    @CommonLog("编辑点检任务")
    @SaCheckPermission("/equipment/equipmentspotinspectiontask/edit")
    @PostMapping("/equipment/equipmentspotinspectiontask/edit")
    public CommonResult<String> edit(@RequestBody @Valid EquipmentSpotInspectionTaskEditParam equipmentSpotInspectionTaskEditParam) {
        equipmentSpotInspectionTaskService.edit(equipmentSpotInspectionTaskEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除点检任务
     *
     * @author anran
     * @date  2025/08/30 15:02
     */
    @Operation(summary = "删除点检任务")
    @CommonLog("删除点检任务")
    @SaCheckPermission("/equipment/equipmentspotinspectiontask/delete")
    @PostMapping("/equipment/equipmentspotinspectiontask/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<EquipmentSpotInspectionTaskIdParam> equipmentSpotInspectionTaskIdParamList) {
        equipmentSpotInspectionTaskService.delete(equipmentSpotInspectionTaskIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取点检任务详情
     *
     * @author anran
     * @date  2025/08/30 15:02
     */
    @Operation(summary = "获取点检任务详情")
    @SaCheckPermission("/equipment/equipmentspotinspectiontask/detail")
    @GetMapping("/equipment/equipmentspotinspectiontask/detail")
    public CommonResult<EquipmentSpotInspectionTask> detail(@Valid EquipmentSpotInspectionTaskIdParam equipmentSpotInspectionTaskIdParam) {
        return CommonResult.data(equipmentSpotInspectionTaskService.detail(equipmentSpotInspectionTaskIdParam));
    }

    @Operation(summary = "更新点检状态")
    @SaCheckPermission("/equipment/equipmentspotinspectiontask/updateStatus")
    @GetMapping("/equipment/equipmentspotinspectiontask/updateStatus")
    public CommonResult<String> detail(@Valid EquipmentSpotInspectionTaskUpdateParam equipmentSpotInspectionTaskUpdateParam) {
        equipmentSpotInspectionTaskService.updateStatus(equipmentSpotInspectionTaskUpdateParam);
                return CommonResult.ok();
    }

}
