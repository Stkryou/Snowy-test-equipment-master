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
package vip.xiaonuo.equipment.modular.equipmentparameter.controller;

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
import vip.xiaonuo.equipment.modular.equipmentparameter.entity.BizEquipmentParameter;
import vip.xiaonuo.equipment.modular.equipmentparameter.param.BizEquipmentParameterAddParam;
import vip.xiaonuo.equipment.modular.equipmentparameter.param.BizEquipmentParameterEditParam;
import vip.xiaonuo.equipment.modular.equipmentparameter.param.BizEquipmentParameterIdParam;
import vip.xiaonuo.equipment.modular.equipmentparameter.param.BizEquipmentParameterPageParam;
import vip.xiaonuo.equipment.modular.equipmentparameter.service.BizEquipmentParameterService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 设备参数控制器
 *
 * @author wsx
 * @date  2024/12/27 14:14
 */
@Tag(name = "设备参数控制器")
@RestController
@Validated
public class BizEquipmentParameterController {

    @Resource
    private BizEquipmentParameterService equipmentEquipmentParameterService;

    /**
     * 获取设备参数分页
     *
     * @author wsx
     * @date  2024/12/27 14:14
     */
    @Operation(summary = "获取设备参数分页")
    @SaCheckPermission("/equipment/equipmentparameter/page")
    @GetMapping("/equipment/equipmentparameter/page")
    public CommonResult<Page<BizEquipmentParameter>> page(BizEquipmentParameterPageParam equipmentEquipmentParameterPageParam) {
        return CommonResult.data(equipmentEquipmentParameterService.page(equipmentEquipmentParameterPageParam));
    }

    /**
     * 添加设备参数
     *
     * @author wsx
     * @date  2024/12/27 14:14
     */
    @Operation(summary = "添加设备参数")
    @CommonLog("添加设备参数")
    @SaCheckPermission("/equipment/equipmentparameter/add")
    @PostMapping("/equipment/equipmentparameter/add")
    public CommonResult<String> add(@RequestBody @Valid BizEquipmentParameterAddParam equipmentEquipmentParameterAddParam) {
        equipmentEquipmentParameterService.add(equipmentEquipmentParameterAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑设备参数
     *
     * @author wsx
     * @date  2024/12/27 14:14
     */
    @Operation(summary = "编辑设备参数")
    @CommonLog("编辑设备参数")
    @SaCheckPermission("/equipment/equipmentparameter/edit")
    @PostMapping("/equipment/equipmentparameter/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizEquipmentParameterEditParam equipmentEquipmentParameterEditParam) {
        equipmentEquipmentParameterService.edit(equipmentEquipmentParameterEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除设备参数
     *
     * @author wsx
     * @date  2024/12/27 14:14
     */
    @Operation(summary = "删除设备参数")
    @CommonLog("删除设备参数")
    @SaCheckPermission("/equipment/equipmentparameter/delete")
    @PostMapping("/equipment/equipmentparameter/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizEquipmentParameterIdParam> equipmentEquipmentParameterIdParamList) {
        equipmentEquipmentParameterService.delete(equipmentEquipmentParameterIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取设备参数详情
     *
     * @author wsx
     * @date  2024/12/27 14:14
     */
    @Operation(summary = "获取设备参数详情")
    @SaCheckPermission("/equipment/equipmentparameter/detail")
    @GetMapping("/equipment/equipmentparameter/detail")
    public CommonResult<BizEquipmentParameter> detail(@Valid BizEquipmentParameterIdParam equipmentEquipmentParameterIdParam) {
        return CommonResult.data(equipmentEquipmentParameterService.detail(equipmentEquipmentParameterIdParam));
    }

}
