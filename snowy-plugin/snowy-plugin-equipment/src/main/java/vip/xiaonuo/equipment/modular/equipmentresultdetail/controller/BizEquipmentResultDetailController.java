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
package vip.xiaonuo.equipment.modular.equipmentresultdetail.controller;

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
import vip.xiaonuo.equipment.modular.equipmentresultdetail.entity.BizEquipmentResultDetail;
import vip.xiaonuo.equipment.modular.equipmentresultdetail.param.*;
import vip.xiaonuo.equipment.modular.equipmentresultdetail.service.BizEquipmentResultDetailService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 检查结果详情控制器
 *
 * @author wsx
 * @date  2024/12/28 13:53
 */
@Tag(name = "检查结果详情控制器")
@RestController
@Validated
public class BizEquipmentResultDetailController {

    @Resource
    private BizEquipmentResultDetailService equipmentEquipmentResultDetailService;

    /**
     * 获取检查结果详情分页
     *
     * @author wsx
     * @date  2024/12/28 13:53
     */
    @Operation(summary = "获取检查结果详情分页")
    @SaCheckPermission("/equipment/equipmentresultdetail/page")
    @GetMapping("/equipment/equipmentresultdetail/page")
    public CommonResult<Page<BizEquipmentResultDetail>> page(BizEquipmentResultDetailPageParam equipmentEquipmentResultDetailPageParam) {
        return CommonResult.data(equipmentEquipmentResultDetailService.page(equipmentEquipmentResultDetailPageParam));
    }

    /**
     * 添加检查结果详情
     *
     * @author wsx
     * @date  2024/12/28 13:53
     */
    @Operation(summary = "添加检查结果详情")
    @CommonLog("添加检查结果详情")
    @SaCheckPermission("/equipment/equipmentresultdetail/add")
    @PostMapping("/equipment/equipmentresultdetail/add")
    public CommonResult<String> add(@RequestBody @Valid BizEquipmentResultDetailAddParam equipmentEquipmentResultDetailAddParam) {
        equipmentEquipmentResultDetailService.add(equipmentEquipmentResultDetailAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑检查结果详情
     *
     * @author wsx
     * @date  2024/12/28 13:53
     */
    @Operation(summary = "编辑检查结果详情")
    @CommonLog("编辑检查结果详情")
    @SaCheckPermission("/equipment/equipmentresultdetail/edit")
    @PostMapping("/equipment/equipmentresultdetail/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizEquipmentResultDetailEditParam equipmentEquipmentResultDetailEditParam) {
        equipmentEquipmentResultDetailService.edit(equipmentEquipmentResultDetailEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除检查结果详情
     *
     * @author wsx
     * @date  2024/12/28 13:53
     */
    @Operation(summary = "删除检查结果详情")
    @CommonLog("删除检查结果详情")
    @SaCheckPermission("/equipment/equipmentresultdetail/delete")
    @PostMapping("/equipment/equipmentresultdetail/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizEquipmentResultDetailIdParam> equipmentEquipmentResultDetailIdParamList) {
        equipmentEquipmentResultDetailService.delete(equipmentEquipmentResultDetailIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取检查结果详情详情
     *
     * @author wsx
     * @date  2024/12/28 13:53
     */
    @Operation(summary = "获取检查结果详情详情")
    @SaCheckPermission("/equipment/equipmentresultdetail/detail")
    @GetMapping("/equipment/equipmentresultdetail/detail")
    public CommonResult<BizEquipmentResultDetail> detail(@Valid BizEquipmentResultDetailIdParam equipmentEquipmentResultDetailIdParam) {
        return CommonResult.data(equipmentEquipmentResultDetailService.detail(equipmentEquipmentResultDetailIdParam));
    }

    /**
     * 获取检查结果详情详情
     *
     * @author wsx
     * @date  2024/12/28 13:53
     */
    @Operation(summary = "获取检查结果详情详情")
    @SaCheckPermission("/equipment/equipmentresultdetail/list")
    @GetMapping("/equipment/equipmentresultdetail/list")
    public CommonResult<List<BizEquipmentResultDetail>> list(@Valid BizEquipmentResultDetailListParam equipmentEquipmentResultDetailListParam) {
        return CommonResult.data(equipmentEquipmentResultDetailService.list(equipmentEquipmentResultDetailListParam));
    }

    /**
     * 提交记录
     *
     * @author wsx
     * @date  2024/12/28 13:53
     */
    @Operation(summary = "提交检查结果详情")
    @CommonLog("提交检查结果详情")
    @SaCheckPermission("/equipment/equipmentresultdetail/submit")
    @PostMapping("/equipment/equipmentresultdetail/submit")
    public CommonResult<String> submit(@RequestBody @Valid List<BizEquipmentResultDetailSubmitParam> equipmentResultDetailSubmitParamList) {
        equipmentEquipmentResultDetailService.submit(equipmentResultDetailSubmitParamList);
        return CommonResult.ok();
    }

    @Operation(summary = "提交检查点检结果详情")
    @CommonLog("提交检查结果详情")
    @SaCheckPermission("/equipment/equipmentresultdetail/submitspot")
    @PostMapping("/equipment/equipmentresultdetail/submitspot")
    public CommonResult<String> submitSpot(@RequestBody @Valid List<BizEquipmentResultDetailSubmitParam> equipmentResultDetailSubmitParamList) {
        equipmentEquipmentResultDetailService.submitSpot(equipmentResultDetailSubmitParamList);
        return CommonResult.ok();
    }
}
