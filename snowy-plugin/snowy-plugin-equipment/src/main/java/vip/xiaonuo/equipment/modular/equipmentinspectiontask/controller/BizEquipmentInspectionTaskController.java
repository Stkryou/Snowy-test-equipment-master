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
package vip.xiaonuo.equipment.modular.equipmentinspectiontask.controller;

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
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.entity.BizEquipmentInspectionTask;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.param.*;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.service.BizEquipmentInspectionTaskService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 点巡检任务控制器
 *
 * @author wsx
 * @date  2024/12/28 13:50
 */
@Tag(name = "点巡检任务控制器")
@RestController
@Validated
public class BizEquipmentInspectionTaskController {

    @Resource
    private BizEquipmentInspectionTaskService equipmentEquipmentInspectionTaskService;

    /**
     * 获取点巡检任务分页
     *
     * @author wsx
     * @date  2024/12/28 13:50
     */
    @Operation(summary = "获取点巡检任务分页")
    @SaCheckPermission("/equipment/equipmentinspectiontask/page")
    @GetMapping("/equipment/equipmentinspectiontask/page")
    public CommonResult<Page<BizEquipmentInspectionTask>> page(BizEquipmentInspectionTaskPageParam equipmentEquipmentInspectionTaskPageParam) {
        return CommonResult.data(equipmentEquipmentInspectionTaskService.page(equipmentEquipmentInspectionTaskPageParam));
    }

    /**
     * 添加点巡检任务
     *
     * @author wsx
     * @date  2024/12/28 13:50
     */
    @Operation(summary = "添加点巡检任务")
    @CommonLog("添加点巡检任务")
    @SaCheckPermission("/equipment/equipmentinspectiontask/add")
    @PostMapping("/equipment/equipmentinspectiontask/add")
    public CommonResult<String> add(@RequestBody @Valid BizEquipmentInspectionTaskAddParam equipmentEquipmentInspectionTaskAddParam) {
        equipmentEquipmentInspectionTaskService.add(equipmentEquipmentInspectionTaskAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑点巡检任务
     *
     * @author wsx
     * @date  2024/12/28 13:50
     */
    @Operation(summary = "编辑点巡检任务")
    @CommonLog("编辑点巡检任务")
    @SaCheckPermission("/equipment/equipmentinspectiontask/edit")
    @PostMapping("/equipment/equipmentinspectiontask/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizEquipmentInspectionTaskEditParam equipmentEquipmentInspectionTaskEditParam) {
        equipmentEquipmentInspectionTaskService.edit(equipmentEquipmentInspectionTaskEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除点巡检任务
     *
     * @author wsx
     * @date  2024/12/28 13:50
     */
    @Operation(summary = "删除点巡检任务")
    @CommonLog("删除点巡检任务")
    @SaCheckPermission("/equipment/equipmentinspectiontask/delete")
    @PostMapping("/equipment/equipmentinspectiontask/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizEquipmentInspectionTaskIdParam> equipmentEquipmentInspectionTaskIdParamList) {
        equipmentEquipmentInspectionTaskService.delete(equipmentEquipmentInspectionTaskIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取点巡检任务详情
     *
     * @author wsx
     * @date  2024/12/28 13:50
     */
    @Operation(summary = "获取点巡检任务详情")
    @SaCheckPermission("/equipment/equipmentinspectiontask/detail")
    @GetMapping("/equipment/equipmentinspectiontask/detail")
    public CommonResult<BizEquipmentInspectionTask> detail(@Valid BizEquipmentInspectionTaskIdParam equipmentEquipmentInspectionTaskIdParam) {
        return CommonResult.data(equipmentEquipmentInspectionTaskService.detail(equipmentEquipmentInspectionTaskIdParam));
    }


    /**
     * 编辑点巡检任务
     *
     * @author wsx
     * @date  2024/12/28 13:50
     */
    @Operation(summary = "更新任务状态")
    @CommonLog("更新任务状态")
    @SaCheckPermission("/equipment/equipmentinspectiontask/updateStatus")
    @PostMapping("/equipment/equipmentinspectiontask/updateStatus")
    public CommonResult<String> updateStatus(@RequestBody @Valid BizEquipmentInspectionTaskUpdateStatusParam bizEquipmentInspectionTaskUpdateStatusParam) {
        equipmentEquipmentInspectionTaskService.updateStatus(bizEquipmentInspectionTaskUpdateStatusParam);
        return CommonResult.ok();
    }

}
