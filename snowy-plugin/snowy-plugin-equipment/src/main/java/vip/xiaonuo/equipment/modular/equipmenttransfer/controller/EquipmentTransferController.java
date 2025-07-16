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
package vip.xiaonuo.equipment.modular.equipmenttransfer.controller;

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

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import vip.xiaonuo.equipment.modular.equipmenttransfer.entity.EquipmentTransfer;
import vip.xiaonuo.equipment.modular.equipmenttransfer.param.EquipmentTransferAddParam;
import vip.xiaonuo.equipment.modular.equipmenttransfer.param.EquipmentTransferEditParam;
import vip.xiaonuo.equipment.modular.equipmenttransfer.param.EquipmentTransferIdParam;
import vip.xiaonuo.equipment.modular.equipmenttransfer.param.EquipmentTransferPageParam;
import vip.xiaonuo.equipment.modular.equipmenttransfer.service.EquipmentTransferService;

import java.util.List;

/**
 * 设备管理-调拨与迁移控制器
 *
 * @author zhangp
 * @date  2025/07/10 14:06
 */
@Tag(name = "设备管理-调拨与迁移控制器")
@RestController
@Validated
public class EquipmentTransferController {

    @Resource
    private EquipmentTransferService equipmentTransferService;

    /**
     * 获取设备管理-调拨与迁移分页
     *
     * @author zhangp
     * @date  2025/07/10 14:06
     */
    @Operation(summary = "获取设备管理-调拨与迁移分页")
    @SaCheckPermission("/biz/equipmenttransfer/page")
    @GetMapping("/biz/equipmenttransfer/page")
    public CommonResult<Page<EquipmentTransfer>> page(EquipmentTransferPageParam equipmentTransferPageParam) {
        return CommonResult.data(equipmentTransferService.page(equipmentTransferPageParam));
    }

    /**
     * 添加设备管理-调拨与迁移
     *
     * @author zhangp
     * @date  2025/07/10 14:06
     */
    @Operation(summary = "添加设备管理-调拨与迁移")
    @CommonLog("添加设备管理-调拨与迁移")
    @SaCheckPermission("/biz/equipmenttransfer/add")
    @PostMapping("/biz/equipmenttransfer/add")
    public CommonResult<String> add(@RequestBody @Valid EquipmentTransferAddParam equipmentTransferAddParam) {
        equipmentTransferService.add(equipmentTransferAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑设备管理-调拨与迁移
     *
     * @author zhangp
     * @date  2025/07/10 14:06
     */
    @Operation(summary = "编辑设备管理-调拨与迁移")
    @CommonLog("编辑设备管理-调拨与迁移")
    @SaCheckPermission("/biz/equipmenttransfer/edit")
    @PostMapping("/biz/equipmenttransfer/edit")
    public CommonResult<String> edit(@RequestBody @Valid EquipmentTransferEditParam equipmentTransferEditParam) {
        equipmentTransferService.edit(equipmentTransferEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除设备管理-调拨与迁移
     *
     * @author zhangp
     * @date  2025/07/10 14:06
     */
    @Operation(summary = "删除设备管理-调拨与迁移")
    @CommonLog("删除设备管理-调拨与迁移")
    @SaCheckPermission("/biz/equipmenttransfer/delete")
    @PostMapping("/biz/equipmenttransfer/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<EquipmentTransferIdParam> equipmentTransferIdParamList) {
        equipmentTransferService.delete(equipmentTransferIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取设备管理-调拨与迁移详情
     *
     * @author zhangp
     * @date  2025/07/10 14:06
     */
    @Operation(summary = "获取设备管理-调拨与迁移详情")
    @SaCheckPermission("/biz/equipmenttransfer/detail")
    @GetMapping("/biz/equipmenttransfer/detail")
    public CommonResult<EquipmentTransfer> detail(@Valid EquipmentTransferIdParam equipmentTransferIdParam) {
        return CommonResult.data(equipmentTransferService.detail(equipmentTransferIdParam));
    }

}
