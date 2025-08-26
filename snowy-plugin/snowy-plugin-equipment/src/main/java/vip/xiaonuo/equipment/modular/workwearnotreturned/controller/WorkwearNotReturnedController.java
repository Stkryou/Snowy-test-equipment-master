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
package vip.xiaonuo.equipment.modular.workwearnotreturned.controller;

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
import vip.xiaonuo.equipment.modular.workwearnotreturned.entity.WorkwearNotReturned;
import vip.xiaonuo.equipment.modular.workwearnotreturned.param.WorkwearNotReturnedAddParam;
import vip.xiaonuo.equipment.modular.workwearnotreturned.param.WorkwearNotReturnedEditParam;
import vip.xiaonuo.equipment.modular.workwearnotreturned.param.WorkwearNotReturnedIdParam;
import vip.xiaonuo.equipment.modular.workwearnotreturned.param.WorkwearNotReturnedPageParam;
import vip.xiaonuo.equipment.modular.workwearnotreturned.service.WorkwearNotReturnedService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 工装出库未归还控制器
 *
 * @author anran
 * @date  2025/08/26 10:32
 */
@Tag(name = "工装出库未归还控制器")
@RestController
@Validated
public class WorkwearNotReturnedController {

    @Resource
    private WorkwearNotReturnedService workwearNotReturnedService;

    /**
     * 获取工装出库未归还分页
     *
     * @author anran
     * @date  2025/08/26 10:32
     */
    @Operation(summary = "获取工装出库未归还分页")
    @SaCheckPermission("/equipment/workwearnotreturned/page")
    @GetMapping("/equipment/workwearnotreturned/page")
    public CommonResult<Page<WorkwearNotReturned>> page(WorkwearNotReturnedPageParam workwearNotReturnedPageParam) {
        return CommonResult.data(workwearNotReturnedService.page(workwearNotReturnedPageParam));
    }

    /**
     * 添加工装出库未归还
     *
     * @author anran
     * @date  2025/08/26 10:32
     */
    @Operation(summary = "添加工装出库未归还")
    @CommonLog("添加工装出库未归还")
    @SaCheckPermission("/equipment/workwearnotreturned/add")
    @PostMapping("/equipment/workwearnotreturned/add")
    public CommonResult<String> add(@RequestBody @Valid WorkwearNotReturnedAddParam workwearNotReturnedAddParam) {
        workwearNotReturnedService.add(workwearNotReturnedAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑工装出库未归还
     *
     * @author anran
     * @date  2025/08/26 10:32
     */
    @Operation(summary = "编辑工装出库未归还")
    @CommonLog("编辑工装出库未归还")
    @SaCheckPermission("/equipment/workwearnotreturned/edit")
    @PostMapping("/equipment/workwearnotreturned/edit")
    public CommonResult<String> edit(@RequestBody @Valid WorkwearNotReturnedEditParam workwearNotReturnedEditParam) {
        workwearNotReturnedService.edit(workwearNotReturnedEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除工装出库未归还
     *
     * @author anran
     * @date  2025/08/26 10:32
     */
    @Operation(summary = "删除工装出库未归还")
    @CommonLog("删除工装出库未归还")
    @SaCheckPermission("/equipment/workwearnotreturned/delete")
    @PostMapping("/equipment/workwearnotreturned/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<WorkwearNotReturnedIdParam> workwearNotReturnedIdParamList) {
        workwearNotReturnedService.delete(workwearNotReturnedIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取工装出库未归还详情
     *
     * @author anran
     * @date  2025/08/26 10:32
     */
    @Operation(summary = "获取工装出库未归还详情")
    @SaCheckPermission("/equipment/workwearnotreturned/detail")
    @GetMapping("/equipment/workwearnotreturned/detail")
    public CommonResult<WorkwearNotReturned> detail(@Valid WorkwearNotReturnedIdParam workwearNotReturnedIdParam) {
        return CommonResult.data(workwearNotReturnedService.detail(workwearNotReturnedIdParam));
    }

}
