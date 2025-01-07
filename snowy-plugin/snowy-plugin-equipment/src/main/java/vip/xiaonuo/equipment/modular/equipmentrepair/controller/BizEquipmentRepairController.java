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
package vip.xiaonuo.equipment.modular.equipmentrepair.controller;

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
import vip.xiaonuo.equipment.modular.equipmentrepair.entity.BizEquipmentRepair;
import vip.xiaonuo.equipment.modular.equipmentrepair.param.*;
import vip.xiaonuo.equipment.modular.equipmentrepair.service.BizEquipmentRepairService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 设备维修控制器
 *
 * @author wsx
 * @date  2025/01/03 13:45
 */
@Tag(name = "设备维修控制器")
@RestController
@Validated
public class BizEquipmentRepairController {

    @Resource
    private BizEquipmentRepairService bizEquipmentRepairService;

    /**
     * 获取设备维修分页
     *
     * @author wsx
     * @date  2025/01/03 13:45
     */
    @Operation(summary = "获取设备维修分页")
    @SaCheckPermission("/equipment/equipmentrepair/page")
    @GetMapping("/equipment/equipmentrepair/page")
    public CommonResult<Page<BizEquipmentRepair>> page(BizEquipmentRepairPageParam bizEquipmentRepairPageParam) {
        return CommonResult.data(bizEquipmentRepairService.page(bizEquipmentRepairPageParam));
    }

    /**
     * 添加设备维修
     *
     * @author wsx
     * @date  2025/01/03 13:45
     */
    @Operation(summary = "添加设备维修")
    @CommonLog("添加设备维修")
    @SaCheckPermission("/equipment/equipmentrepair/add")
    @PostMapping("/equipment/equipmentrepair/add")
    public CommonResult<String> add(@RequestBody @Valid BizEquipmentRepairAddParam bizEquipmentRepairAddParam) {
        bizEquipmentRepairService.add(bizEquipmentRepairAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑设备维修
     *
     * @author wsx
     * @date  2025/01/03 13:45
     */
    @Operation(summary = "编辑设备维修")
    @CommonLog("编辑设备维修")
    @SaCheckPermission("/equipment/equipmentrepair/edit")
    @PostMapping("/equipment/equipmentrepair/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizEquipmentRepairEditParam bizEquipmentRepairEditParam) {
        bizEquipmentRepairService.edit(bizEquipmentRepairEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除设备维修
     *
     * @author wsx
     * @date  2025/01/03 13:45
     */
    @Operation(summary = "删除设备维修")
    @CommonLog("删除设备维修")
    @SaCheckPermission("/equipment/equipmentrepair/delete")
    @PostMapping("/equipment/equipmentrepair/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizEquipmentRepairIdParam> bizEquipmentRepairIdParamList) {
        bizEquipmentRepairService.delete(bizEquipmentRepairIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取设备维修详情
     *
     * @author wsx
     * @date  2025/01/03 13:45
     */
    @Operation(summary = "获取设备维修详情")
    @SaCheckPermission("/equipment/equipmentrepair/detail")
    @GetMapping("/equipment/equipmentrepair/detail")
    public CommonResult<BizEquipmentRepair> detail(@Valid BizEquipmentRepairIdParam bizEquipmentRepairIdParam) {
        return CommonResult.data(bizEquipmentRepairService.detail(bizEquipmentRepairIdParam));
    }

    /**
     * 设备维修状态改变
     *
     * @author wsx
     * @date  2025/01/03 13:45
     */

    @Operation(summary = "更新设备维修状态")
    @SaCheckPermission("/equipment/equipmentrepair/updateStatus")
    @PostMapping ("/equipment/equipmentrepair/updateStatus")
    public CommonResult<String> updateStatus(@RequestBody BizEquipmentRepairUpdateStatusParam equipmentRepairUpdateStatusParam) {
        bizEquipmentRepairService.updateStatus(equipmentRepairUpdateStatusParam);
        return CommonResult.ok();
    }

}
