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
package vip.xiaonuo.equipment.modular.equipmentresult.controller;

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
import vip.xiaonuo.equipment.modular.equipmentresult.entity.BizEquipmentResult;
import vip.xiaonuo.equipment.modular.equipmentresult.param.*;
import vip.xiaonuo.equipment.modular.equipmentresult.service.BizEquipmentResultService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import vip.xiaonuo.equipment.modular.equipmentresult.vo.BizEquipmentResultVO;

import java.util.List;

/**
 * 检查结果控制器
 *
 * @author wsx
 * @date  2024/12/28 13:53
 */
@Tag(name = "检查结果控制器")
@RestController
@Validated
public class BizEquipmentResultController {

    @Resource
    private BizEquipmentResultService equipmentEquipmentResultService;

    /**
     * 获取检查结果分页
     *
     * @author wsx
     * @date  2024/12/28 13:53
     */
    @Operation(summary = "获取检查结果分页")
    @SaCheckPermission("/equipment/equipmentresult/page")
    @GetMapping("/equipment/equipmentresult/page")
    public CommonResult<Page<BizEquipmentResult>> page(BizEquipmentResultPageParam equipmentEquipmentResultPageParam) {
        return CommonResult.data(equipmentEquipmentResultService.page(equipmentEquipmentResultPageParam));
    }


    /**
     * 添加检查结果
     *
     * @author wsx
     * @date  2024/12/28 13:53
     */
    @Operation(summary = "添加检查结果")
    @CommonLog("添加检查结果")
    @SaCheckPermission("/equipment/equipmentresult/add")
    @PostMapping("/equipment/equipmentresult/add")
    public CommonResult<String> add(@RequestBody @Valid BizEquipmentResultAddParam equipmentEquipmentResultAddParam) {
        equipmentEquipmentResultService.add(equipmentEquipmentResultAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑检查结果
     *
     * @author wsx
     * @date  2024/12/28 13:53
     */
    @Operation(summary = "编辑检查结果")
    @CommonLog("编辑检查结果")
    @SaCheckPermission("/equipment/equipmentresult/edit")
    @PostMapping("/equipment/equipmentresult/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizEquipmentResultEditParam equipmentEquipmentResultEditParam) {
        equipmentEquipmentResultService.edit(equipmentEquipmentResultEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除检查结果
     *
     * @author wsx
     * @date  2024/12/28 13:53
     */
    @Operation(summary = "删除检查结果")
    @CommonLog("删除检查结果")
    @SaCheckPermission("/equipment/equipmentresult/delete")
    @PostMapping("/equipment/equipmentresult/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizEquipmentResultIdParam> equipmentEquipmentResultIdParamList) {
        equipmentEquipmentResultService.delete(equipmentEquipmentResultIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取检查结果详情
     *
     * @author wsx
     * @date  2024/12/28 13:53
     */
    @Operation(summary = "获取检查结果详情")
    @SaCheckPermission("/equipment/equipmentresult/detail")
    @GetMapping("/equipment/equipmentresult/detail")
    public CommonResult<BizEquipmentResult> detail(@Valid BizEquipmentResultIdParam equipmentEquipmentResultIdParam) {
        return CommonResult.data(equipmentEquipmentResultService.detail(equipmentEquipmentResultIdParam));
    }


    /**
     * 通过任务ID获取检查结果列表
     *
     * @author wsx
     * @date  2024/12/28 13:53
     */
    @Operation(summary = "通过任务ID获取检查结果列表")
//    @SaCheckPermission("/equipment/equipmentresult/list")
    @GetMapping("/equipment/equipmentresult/list")
    public CommonResult<List<BizEquipmentResultVO>> list(BizEquipmentResultListParam bizEquipmentResultListParam) {
        return CommonResult.data(equipmentEquipmentResultService.list(bizEquipmentResultListParam));
    }

    @Operation(summary = "通过任务ID获取检查点检结果列表")
//    @SaCheckPermission("/equipment/equipmentresult/listspot")
    @GetMapping("/equipment/equipmentresult/listspot")
    public CommonResult<List<BizEquipmentResultVO>> listspot(BizEquipmentResultListParam bizEquipmentResultListParam) {
        return CommonResult.data(equipmentEquipmentResultService.listSpot(bizEquipmentResultListParam));
    }
}
