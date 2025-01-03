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
package vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpointdetail.controller;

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
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpointdetail.entity.BizEquipmentPatrolInspectionPointDetail;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpointdetail.param.BizEquipmentPatrolInspectionPointDetailAddParam;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpointdetail.param.BizEquipmentPatrolInspectionPointDetailEditParam;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpointdetail.param.BizEquipmentPatrolInspectionPointDetailIdParam;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpointdetail.param.BizEquipmentPatrolInspectionPointDetailPageParam;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpointdetail.service.BizEquipmentPatrolInspectionPointDetailService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 设备巡检点巡检详情控制器
 *
 * @author wsx
 * @date  2024/12/28 13:52
 */
@Tag(name = "设备巡检点巡检详情控制器")
@RestController
@Validated
public class BizEquipmentPatrolInspectionPointDetailController {

    @Resource
    private BizEquipmentPatrolInspectionPointDetailService equipmentEquipmentPatrolInspectionPointDetailService;

    /**
     * 获取设备巡检点巡检详情分页
     *
     * @author wsx
     * @date  2024/12/28 13:52
     */
    @Operation(summary = "获取设备巡检点巡检详情分页")
    @SaCheckPermission("/equipment/equipmentpatrolinspectionpointdetail/page")
    @GetMapping("/equipment/equipmentpatrolinspectionpointdetail/page")
    public CommonResult<Page<BizEquipmentPatrolInspectionPointDetail>> page(BizEquipmentPatrolInspectionPointDetailPageParam equipmentEquipmentPatrolInspectionPointDetailPageParam) {
        return CommonResult.data(equipmentEquipmentPatrolInspectionPointDetailService.page(equipmentEquipmentPatrolInspectionPointDetailPageParam));
    }

    /**
     * 添加设备巡检点巡检详情
     *
     * @author wsx
     * @date  2024/12/28 13:52
     */
    @Operation(summary = "添加设备巡检点巡检详情")
    @CommonLog("添加设备巡检点巡检详情")
    @SaCheckPermission("/equipment/equipmentpatrolinspectionpointdetail/add")
    @PostMapping("/equipment/equipmentpatrolinspectionpointdetail/add")
    public CommonResult<String> add(@RequestBody @Valid BizEquipmentPatrolInspectionPointDetailAddParam equipmentEquipmentPatrolInspectionPointDetailAddParam) {
        equipmentEquipmentPatrolInspectionPointDetailService.add(equipmentEquipmentPatrolInspectionPointDetailAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑设备巡检点巡检详情
     *
     * @author wsx
     * @date  2024/12/28 13:52
     */
    @Operation(summary = "编辑设备巡检点巡检详情")
    @CommonLog("编辑设备巡检点巡检详情")
    @SaCheckPermission("/equipment/equipmentpatrolinspectionpointdetail/edit")
    @PostMapping("/equipment/equipmentpatrolinspectionpointdetail/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizEquipmentPatrolInspectionPointDetailEditParam equipmentEquipmentPatrolInspectionPointDetailEditParam) {
        equipmentEquipmentPatrolInspectionPointDetailService.edit(equipmentEquipmentPatrolInspectionPointDetailEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除设备巡检点巡检详情
     *
     * @author wsx
     * @date  2024/12/28 13:52
     */
    @Operation(summary = "删除设备巡检点巡检详情")
    @CommonLog("删除设备巡检点巡检详情")
    @SaCheckPermission("/equipment/equipmentpatrolinspectionpointdetail/delete")
    @PostMapping("/equipment/equipmentpatrolinspectionpointdetail/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizEquipmentPatrolInspectionPointDetailIdParam> equipmentEquipmentPatrolInspectionPointDetailIdParamList) {
        equipmentEquipmentPatrolInspectionPointDetailService.delete(equipmentEquipmentPatrolInspectionPointDetailIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取设备巡检点巡检详情详情
     *
     * @author wsx
     * @date  2024/12/28 13:52
     */
    @Operation(summary = "获取设备巡检点巡检详情详情")
    @SaCheckPermission("/equipment/equipmentpatrolinspectionpointdetail/detail")
    @GetMapping("/equipment/equipmentpatrolinspectionpointdetail/detail")
    public CommonResult<BizEquipmentPatrolInspectionPointDetail> detail(@Valid BizEquipmentPatrolInspectionPointDetailIdParam equipmentEquipmentPatrolInspectionPointDetailIdParam) {
        return CommonResult.data(equipmentEquipmentPatrolInspectionPointDetailService.detail(equipmentEquipmentPatrolInspectionPointDetailIdParam));
    }

    /**
     * 获取设备巡检点巡检详情详情
     *
     * @author wsx
     * @date  2024/12/28 13:52
     */
    @Operation(summary = "获取设备巡检点巡检详情列表")
    @SaCheckPermission("/equipment/equipmentpatrolinspectionpointdetail/list")
    @GetMapping("/equipment/equipmentpatrolinspectionpointdetail/list")
    public CommonResult<List<BizEquipmentPatrolInspectionPointDetail>> list( ) {
        return CommonResult.data(equipmentEquipmentPatrolInspectionPointDetailService.list());
    }


}
