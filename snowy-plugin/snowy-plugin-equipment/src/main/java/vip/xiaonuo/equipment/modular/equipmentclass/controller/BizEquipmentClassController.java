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
package vip.xiaonuo.equipment.modular.equipmentclass.controller;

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
import vip.xiaonuo.equipment.modular.equipmentclass.entity.BizEquipmentClass;
import vip.xiaonuo.equipment.modular.equipmentclass.param.BizEquipmentClassAddParam;
import vip.xiaonuo.equipment.modular.equipmentclass.param.BizEquipmentClassEditParam;
import vip.xiaonuo.equipment.modular.equipmentclass.param.BizEquipmentClassIdParam;
import vip.xiaonuo.equipment.modular.equipmentclass.param.BizEquipmentClassPageParam;
import vip.xiaonuo.equipment.modular.equipmentclass.service.BizEquipmentClassService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 班组管理控制器
 *
 * @author wsx
 * @date  2024/12/28 15:58
 */
@Tag(name = "班组管理控制器")
@RestController
@Validated
public class BizEquipmentClassController {

    @Resource
    private BizEquipmentClassService equipmentEquipmentClassService;

    /**
     * 获取班组管理分页
     *
     * @author wsx
     * @date  2024/12/28 15:58
     */
    @Operation(summary = "获取班组管理分页")
    @SaCheckPermission("/equipment/equipmentclass/page")
    @GetMapping("/equipment/equipmentclass/page")
    public CommonResult<Page<BizEquipmentClass>> page(BizEquipmentClassPageParam equipmentEquipmentClassPageParam) {
        return CommonResult.data(equipmentEquipmentClassService.page(equipmentEquipmentClassPageParam));
    }

    /**
     * 添加班组管理
     *
     * @author wsx
     * @date  2024/12/28 15:58
     */
    @Operation(summary = "添加班组管理")
    @CommonLog("添加班组管理")
    @SaCheckPermission("/equipment/equipmentclass/add")
    @PostMapping("/equipment/equipmentclass/add")
    public CommonResult<String> add(@RequestBody @Valid BizEquipmentClassAddParam equipmentEquipmentClassAddParam) {
        equipmentEquipmentClassService.add(equipmentEquipmentClassAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑班组管理
     *
     * @author wsx
     * @date  2024/12/28 15:58
     */
    @Operation(summary = "编辑班组管理")
    @CommonLog("编辑班组管理")
    @SaCheckPermission("/equipment/equipmentclass/edit")
    @PostMapping("/equipment/equipmentclass/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizEquipmentClassEditParam equipmentEquipmentClassEditParam) {
        equipmentEquipmentClassService.edit(equipmentEquipmentClassEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除班组管理
     *
     * @author wsx
     * @date  2024/12/28 15:58
     */
    @Operation(summary = "删除班组管理")
    @CommonLog("删除班组管理")
    @SaCheckPermission("/equipment/equipmentclass/delete")
    @PostMapping("/equipment/equipmentclass/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizEquipmentClassIdParam> equipmentEquipmentClassIdParamList) {
        equipmentEquipmentClassService.delete(equipmentEquipmentClassIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取班组管理详情
     *
     * @author wsx
     * @date  2024/12/28 15:58
     */
    @Operation(summary = "获取班组管理详情")
    @SaCheckPermission("/equipment/equipmentclass/detail")
    @GetMapping("/equipment/equipmentclass/detail")
    public CommonResult<BizEquipmentClass> detail(@Valid BizEquipmentClassIdParam equipmentEquipmentClassIdParam) {
        return CommonResult.data(equipmentEquipmentClassService.detail(equipmentEquipmentClassIdParam));
    }

    /**
     * 获取班组管理详情
     *
     * @author wsx
     * @date  2024/12/28 15:58
     */
    @Operation(summary = "获取班组列表")
    @SaCheckPermission("/equipment/equipmentclass/list")
    @GetMapping("/equipment/equipmentclass/list")
    public CommonResult<List<BizEquipmentClass>> list() {
        return CommonResult.data(equipmentEquipmentClassService.list());
    }

}
