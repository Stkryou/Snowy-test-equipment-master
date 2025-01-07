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
package vip.xiaonuo.equipment.modular.equipmentmaintenance.controller;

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
import vip.xiaonuo.equipment.modular.equipmentmaintenance.entity.BizEquipmentMaintenanceContents;
import vip.xiaonuo.equipment.modular.equipmentmaintenance.param.BizEquipmentMaintenanceContentsAddParam;
import vip.xiaonuo.equipment.modular.equipmentmaintenance.param.BizEquipmentMaintenanceContentsEditParam;
import vip.xiaonuo.equipment.modular.equipmentmaintenance.param.BizEquipmentMaintenanceContentsIdParam;
import vip.xiaonuo.equipment.modular.equipmentmaintenance.param.BizEquipmentMaintenanceContentsPageParam;
import vip.xiaonuo.equipment.modular.equipmentmaintenance.service.BizEquipmentMaintenanceContentsService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 设备保养控制器
 *
 * @author wsx
 * @date  2025/01/07 18:24
 */
@Tag(name = "设备保养控制器")
@RestController
@Validated
public class BizEquipmentMaintenanceContentsController {

    @Resource
    private BizEquipmentMaintenanceContentsService equipmentEquipmentMaintenanceContentsService;

    /**
     * 获取设备保养分页
     *
     * @author wsx
     * @date  2025/01/07 18:24
     */
    @Operation(summary = "获取设备保养分页")
    @SaCheckPermission("/equipment/equipmentmaintenance/page")
    @GetMapping("/equipment/equipmentmaintenance/page")
    public CommonResult<Page<BizEquipmentMaintenanceContents>> page(BizEquipmentMaintenanceContentsPageParam equipmentEquipmentMaintenanceContentsPageParam) {
        return CommonResult.data(equipmentEquipmentMaintenanceContentsService.page(equipmentEquipmentMaintenanceContentsPageParam));
    }

    /**
     * 添加设备保养
     *
     * @author wsx
     * @date  2025/01/07 18:24
     */
    @Operation(summary = "添加设备保养")
    @CommonLog("添加设备保养")
    @SaCheckPermission("/equipment/equipmentmaintenance/add")
    @PostMapping("/equipment/equipmentmaintenance/add")
    public CommonResult<String> add(@RequestBody @Valid BizEquipmentMaintenanceContentsAddParam equipmentEquipmentMaintenanceContentsAddParam) {
        equipmentEquipmentMaintenanceContentsService.add(equipmentEquipmentMaintenanceContentsAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑设备保养
     *
     * @author wsx
     * @date  2025/01/07 18:24
     */
    @Operation(summary = "编辑设备保养")
    @CommonLog("编辑设备保养")
    @SaCheckPermission("/equipment/equipmentmaintenance/edit")
    @PostMapping("/equipment/equipmentmaintenance/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizEquipmentMaintenanceContentsEditParam equipmentEquipmentMaintenanceContentsEditParam) {
        equipmentEquipmentMaintenanceContentsService.edit(equipmentEquipmentMaintenanceContentsEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除设备保养
     *
     * @author wsx
     * @date  2025/01/07 18:24
     */
    @Operation(summary = "删除设备保养")
    @CommonLog("删除设备保养")
    @SaCheckPermission("/equipment/equipmentmaintenance/delete")
    @PostMapping("/equipment/equipmentmaintenance/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizEquipmentMaintenanceContentsIdParam> equipmentEquipmentMaintenanceContentsIdParamList) {
        equipmentEquipmentMaintenanceContentsService.delete(equipmentEquipmentMaintenanceContentsIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取设备保养详情
     *
     * @author wsx
     * @date  2025/01/07 18:24
     */
    @Operation(summary = "获取设备保养详情")
    @SaCheckPermission("/equipment/equipmentmaintenance/detail")
    @GetMapping("/equipment/equipmentmaintenance/detail")
    public CommonResult<BizEquipmentMaintenanceContents> detail(@Valid BizEquipmentMaintenanceContentsIdParam equipmentEquipmentMaintenanceContentsIdParam) {
        return CommonResult.data(equipmentEquipmentMaintenanceContentsService.detail(equipmentEquipmentMaintenanceContentsIdParam));
    }

}
