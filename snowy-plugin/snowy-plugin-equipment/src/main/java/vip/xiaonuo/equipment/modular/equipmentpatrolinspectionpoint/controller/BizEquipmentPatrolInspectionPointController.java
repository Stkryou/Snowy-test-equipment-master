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
package vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.controller;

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
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.vo.EquipmentBasicInfoVO;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.entity.BizEquipmentPatrolInspectionPoint;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.param.BizEquipmentPatrolInspectionPointAddParam;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.param.BizEquipmentPatrolInspectionPointEditParam;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.param.BizEquipmentPatrolInspectionPointIdParam;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.param.BizEquipmentPatrolInspectionPointPageParam;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.service.BizEquipmentPatrolInspectionPointService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.vo.EquipmentStatusInfoVO;

import java.util.List;

/**
 * 设备巡检点控制器
 *
 * @author wsx
 * @date  2024/12/28 13:51
 */
@Tag(name = "设备巡检点控制器")
@RestController
@Validated
public class BizEquipmentPatrolInspectionPointController {

    @Resource
    private BizEquipmentPatrolInspectionPointService equipmentEquipmentPatrolInspectionPointService;

    /**
     * 获取设备巡检点分页
     *
     * @author wsx
     * @date  2024/12/28 13:51
     */
    @Operation(summary = "获取设备巡检点分页")
    @SaCheckPermission("/equipment/equipmentpatrolinspectionpoint/page")
    @GetMapping("/equipment/equipmentpatrolinspectionpoint/page")
    public CommonResult<Page<BizEquipmentPatrolInspectionPoint>> page(BizEquipmentPatrolInspectionPointPageParam equipmentEquipmentPatrolInspectionPointPageParam) {
        return CommonResult.data(equipmentEquipmentPatrolInspectionPointService.page(equipmentEquipmentPatrolInspectionPointPageParam));
    }

    /**
     * 获取设备巡检点设备
     *
     * @author wsx
     * @date  2024/12/28 13:51
     */
    @Operation(summary = "获取设备巡检点分页")
    @SaCheckPermission("/equipment/equipmentpatrolinspectionpoint/equipmentList")
    @GetMapping("/equipment/equipmentpatrolinspectionpoint/equipmentList")
    public CommonResult<List<EquipmentStatusInfoVO>> equipmentPage(BizEquipmentPatrolInspectionPointPageParam equipmentEquipmentPatrolInspectionPointPageParam) {
        return CommonResult.data(equipmentEquipmentPatrolInspectionPointService.equipmentPage(equipmentEquipmentPatrolInspectionPointPageParam));
    }

    /**
     * 添加设备巡检点
     *
     * @author wsx
     * @date  2024/12/28 13:51
     */
    @Operation(summary = "添加设备巡检点")
    @CommonLog("添加设备巡检点")
    @SaCheckPermission("/equipment/equipmentpatrolinspectionpoint/add")
    @PostMapping("/equipment/equipmentpatrolinspectionpoint/add")
    public CommonResult<String> add(@RequestBody @Valid BizEquipmentPatrolInspectionPointAddParam equipmentEquipmentPatrolInspectionPointAddParam) {
        equipmentEquipmentPatrolInspectionPointService.add(equipmentEquipmentPatrolInspectionPointAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑设备巡检点
     *
     * @author wsx
     * @date  2024/12/28 13:51
     */
    @Operation(summary = "编辑设备巡检点")
    @CommonLog("编辑设备巡检点")
    @SaCheckPermission("/equipment/equipmentpatrolinspectionpoint/edit")
    @PostMapping("/equipment/equipmentpatrolinspectionpoint/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizEquipmentPatrolInspectionPointEditParam equipmentEquipmentPatrolInspectionPointEditParam) {
        equipmentEquipmentPatrolInspectionPointService.edit(equipmentEquipmentPatrolInspectionPointEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除设备巡检点
     *
     * @author wsx
     * @date  2024/12/28 13:51
     */
    @Operation(summary = "删除设备巡检点")
    @CommonLog("删除设备巡检点")
    @SaCheckPermission("/equipment/equipmentpatrolinspectionpoint/delete")
    @PostMapping("/equipment/equipmentpatrolinspectionpoint/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizEquipmentPatrolInspectionPointIdParam> equipmentEquipmentPatrolInspectionPointIdParamList) {
        equipmentEquipmentPatrolInspectionPointService.delete(equipmentEquipmentPatrolInspectionPointIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取设备巡检点详情
     *
     * @author wsx
     * @date  2024/12/28 13:51
     */
    @Operation(summary = "获取设备巡检点详情")
    @SaCheckPermission("/equipment/equipmentpatrolinspectionpoint/detail")
    @GetMapping("/equipment/equipmentpatrolinspectionpoint/detail")
    public CommonResult<BizEquipmentPatrolInspectionPoint> detail(@Valid BizEquipmentPatrolInspectionPointIdParam equipmentEquipmentPatrolInspectionPointIdParam) {
        return CommonResult.data(equipmentEquipmentPatrolInspectionPointService.detail(equipmentEquipmentPatrolInspectionPointIdParam));
    }

}
