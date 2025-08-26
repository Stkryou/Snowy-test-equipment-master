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
package vip.xiaonuo.equipment.modular.workwearin.controller;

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
import vip.xiaonuo.equipment.modular.workwearin.entity.WorkwearIn;
import vip.xiaonuo.equipment.modular.workwearin.param.WorkwearInAddParam;
import vip.xiaonuo.equipment.modular.workwearin.param.WorkwearInEditParam;
import vip.xiaonuo.equipment.modular.workwearin.param.WorkwearInIdParam;
import vip.xiaonuo.equipment.modular.workwearin.param.WorkwearInPageParam;
import vip.xiaonuo.equipment.modular.workwearin.service.WorkwearInService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 工装入库控制器
 *
 * @author anran
 * @date  2025/08/26 10:05
 */
@Tag(name = "工装入库控制器")
@RestController
@Validated
public class WorkwearInController {

    @Resource
    private WorkwearInService workwearInService;

    /**
     * 获取工装入库分页
     *
     * @author anran
     * @date  2025/08/26 10:05
     */
    @Operation(summary = "获取工装入库分页")
    @SaCheckPermission("/equipment/workwearin/page")
    @GetMapping("/equipment/workwearin/page")
    public CommonResult<Page<WorkwearIn>> page(WorkwearInPageParam workwearInPageParam) {
        return CommonResult.data(workwearInService.page(workwearInPageParam));
    }

    /**
     * 添加工装入库
     *
     * @author anran
     * @date  2025/08/26 10:05
     */
    @Operation(summary = "添加工装入库")
    @CommonLog("添加工装入库")
    @SaCheckPermission("/equipment/workwearin/add")
    @PostMapping("/equipment/workwearin/add")
    public CommonResult<String> add(@RequestBody @Valid WorkwearInAddParam workwearInAddParam) {
        workwearInService.add(workwearInAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑工装入库
     *
     * @author anran
     * @date  2025/08/26 10:05
     */
    @Operation(summary = "编辑工装入库")
    @CommonLog("编辑工装入库")
    @SaCheckPermission("/equipment/workwearin/edit")
    @PostMapping("/equipment/workwearin/edit")
    public CommonResult<String> edit(@RequestBody @Valid WorkwearInEditParam workwearInEditParam) {
        workwearInService.edit(workwearInEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除工装入库
     *
     * @author anran
     * @date  2025/08/26 10:05
     */
    @Operation(summary = "删除工装入库")
    @CommonLog("删除工装入库")
    @SaCheckPermission("/equipment/workwearin/delete")
    @PostMapping("/equipment/workwearin/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<WorkwearInIdParam> workwearInIdParamList) {
        workwearInService.delete(workwearInIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取工装入库详情
     *
     * @author anran
     * @date  2025/08/26 10:05
     */
    @Operation(summary = "获取工装入库详情")
    @SaCheckPermission("/equipment/workwearin/detail")
    @GetMapping("/equipment/workwearin/detail")
    public CommonResult<WorkwearIn> detail(@Valid WorkwearInIdParam workwearInIdParam) {
        return CommonResult.data(workwearInService.detail(workwearInIdParam));
    }

}
