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
package vip.xiaonuo.equipment.modular.equipmentsensorinfo.controller;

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
import vip.xiaonuo.equipment.modular.equipmentsensorinfo.entity.BizEquipmentSensorInfo;
import vip.xiaonuo.equipment.modular.equipmentsensorinfo.param.BizEquipmentSensorInfoAddParam;
import vip.xiaonuo.equipment.modular.equipmentsensorinfo.param.BizEquipmentSensorInfoEditParam;
import vip.xiaonuo.equipment.modular.equipmentsensorinfo.param.BizEquipmentSensorInfoIdParam;
import vip.xiaonuo.equipment.modular.equipmentsensorinfo.param.BizEquipmentSensorInfoPageParam;
import vip.xiaonuo.equipment.modular.equipmentsensorinfo.service.BizEquipmentSensorInfoService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 设备管理-传感器控制器
 *
 * @author zhangp
 * @date  2025/06/24 09:22
 */
@Tag(name = "设备管理-传感器控制器")
@RestController
@Validated
public class BizEquipmentSensorInfoController {

    @Resource
    private BizEquipmentSensorInfoService bizEquipmentSensorInfoService;

    /**
     * 获取设备管理-传感器分页
     *
     * @author zhangp
     * @date  2025/06/24 09:22
     */
    @Operation(summary = "获取设备管理-传感器分页")
    @SaCheckPermission("/equipment/equipmentsensorinfo/page")
    @GetMapping("/equipment/equipmentsensorinfo/page")
    public CommonResult<Page<BizEquipmentSensorInfo>> page(BizEquipmentSensorInfoPageParam bizEquipmentSensorInfoPageParam) {
        return CommonResult.data(bizEquipmentSensorInfoService.page(bizEquipmentSensorInfoPageParam));
    }

    /**
     * 添加设备管理-传感器
     *
     * @author zhangp
     * @date  2025/06/24 09:22
     */
    @Operation(summary = "添加设备管理-传感器")
    @CommonLog("添加设备管理-传感器")
    @SaCheckPermission("/equipment/equipmentsensorinfo/add")
    @PostMapping("/equipment/equipmentsensorinfo/add")
    public CommonResult<String> add(@RequestBody @Valid BizEquipmentSensorInfoAddParam bizEquipmentSensorInfoAddParam) {
        bizEquipmentSensorInfoService.add(bizEquipmentSensorInfoAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑设备管理-传感器
     *
     * @author zhangp
     * @date  2025/06/24 09:22
     */
    @Operation(summary = "编辑设备管理-传感器")
    @CommonLog("编辑设备管理-传感器")
    @SaCheckPermission("/equipment/equipmentsensorinfo/edit")
    @PostMapping("/equipment/equipmentsensorinfo/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizEquipmentSensorInfoEditParam bizEquipmentSensorInfoEditParam) {
        bizEquipmentSensorInfoService.edit(bizEquipmentSensorInfoEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除设备管理-传感器
     *
     * @author zhangp
     * @date  2025/06/24 09:22
     */
    @Operation(summary = "删除设备管理-传感器")
    @CommonLog("删除设备管理-传感器")
    @SaCheckPermission("/equipment/equipmentsensorinfo/delete")
    @PostMapping("/equipment/equipmentsensorinfo/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizEquipmentSensorInfoIdParam> bizEquipmentSensorInfoIdParamList) {
        bizEquipmentSensorInfoService.delete(bizEquipmentSensorInfoIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取设备管理-传感器详情
     *
     * @author zhangp
     * @date  2025/06/24 09:22
     */
    @Operation(summary = "获取设备管理-传感器详情")
    @SaCheckPermission("/equipment/equipmentsensorinfo/detail")
    @GetMapping("/equipment/equipmentsensorinfo/detail")
    public CommonResult<BizEquipmentSensorInfo> detail(@Valid BizEquipmentSensorInfoIdParam bizEquipmentSensorInfoIdParam) {
        return CommonResult.data(bizEquipmentSensorInfoService.detail(bizEquipmentSensorInfoIdParam));
    }

}
