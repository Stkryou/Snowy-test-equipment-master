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
package vip.xiaonuo.equipment.modular.equipmentrectificationregister.controller;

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
import vip.xiaonuo.equipment.modular.equipmentrectificationregister.entity.BizEquipmentRectificationRegister;
import vip.xiaonuo.equipment.modular.equipmentrectificationregister.param.BizEquipmentRectificationRegisterAddParam;
import vip.xiaonuo.equipment.modular.equipmentrectificationregister.param.BizEquipmentRectificationRegisterEditParam;
import vip.xiaonuo.equipment.modular.equipmentrectificationregister.param.BizEquipmentRectificationRegisterIdParam;
import vip.xiaonuo.equipment.modular.equipmentrectificationregister.param.BizEquipmentRectificationRegisterPageParam;
import vip.xiaonuo.equipment.modular.equipmentrectificationregister.service.BizEquipmentRectificationRegisterService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 整改登记控制器
 *
 * @author wsx
 * @date  2025/01/02 15:54
 */
@Tag(name = "整改登记控制器")
@RestController
@Validated
public class BizEquipmentRectificationRegisterController {

    @Resource
    private BizEquipmentRectificationRegisterService bizEquipmentRectificationRegisterService;

    /**
     * 获取整改登记分页
     *
     * @author wsx
     * @date  2025/01/02 15:54
     */
    @Operation(summary = "获取整改登记分页")
    @SaCheckPermission("/equipment/equipmentrectificationregister/page")
    @GetMapping("/equipment/equipmentrectificationregister/page")
    public CommonResult<Page<BizEquipmentRectificationRegister>> page(BizEquipmentRectificationRegisterPageParam bizEquipmentRectificationRegisterPageParam) {
        return CommonResult.data(bizEquipmentRectificationRegisterService.page(bizEquipmentRectificationRegisterPageParam));
    }

    /**
     * 添加整改登记
     *
     * @author wsx
     * @date  2025/01/02 15:54
     */
    @Operation(summary = "添加整改登记")
    @CommonLog("添加整改登记")
    @SaCheckPermission("/equipment/equipmentrectificationregister/add")
    @PostMapping("/equipment/equipmentrectificationregister/add")
    public CommonResult<String> add(@RequestBody @Valid BizEquipmentRectificationRegisterAddParam bizEquipmentRectificationRegisterAddParam) {
        bizEquipmentRectificationRegisterService.add(bizEquipmentRectificationRegisterAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑整改登记
     *
     * @author wsx
     * @date  2025/01/02 15:54
     */
    @Operation(summary = "编辑整改登记")
    @CommonLog("编辑整改登记")
    @SaCheckPermission("/equipment/equipmentrectificationregister/edit")
    @PostMapping("/equipment/equipmentrectificationregister/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizEquipmentRectificationRegisterEditParam bizEquipmentRectificationRegisterEditParam) {
        bizEquipmentRectificationRegisterService.edit(bizEquipmentRectificationRegisterEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除整改登记
     *
     * @author wsx
     * @date  2025/01/02 15:54
     */
    @Operation(summary = "删除整改登记")
    @CommonLog("删除整改登记")
    @SaCheckPermission("/equipment/equipmentrectificationregister/delete")
    @PostMapping("/equipment/equipmentrectificationregister/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizEquipmentRectificationRegisterIdParam> bizEquipmentRectificationRegisterIdParamList) {
        bizEquipmentRectificationRegisterService.delete(bizEquipmentRectificationRegisterIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取整改登记详情
     *
     * @author wsx
     * @date  2025/01/02 15:54
     */
    @Operation(summary = "获取整改登记详情")
    @SaCheckPermission("/equipment/equipmentrectificationregister/detail")
    @GetMapping("/equipment/equipmentrectificationregister/detail")
    public CommonResult<BizEquipmentRectificationRegister> detail(@Valid BizEquipmentRectificationRegisterIdParam bizEquipmentRectificationRegisterIdParam) {
        return CommonResult.data(bizEquipmentRectificationRegisterService.detail(bizEquipmentRectificationRegisterIdParam));
    }

}
