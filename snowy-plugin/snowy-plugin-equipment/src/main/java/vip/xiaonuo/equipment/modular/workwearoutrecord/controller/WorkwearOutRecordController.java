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
package vip.xiaonuo.equipment.modular.workwearoutrecord.controller;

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
import vip.xiaonuo.equipment.modular.workwearoutrecord.entity.WorkwearOutRecord;
import vip.xiaonuo.equipment.modular.workwearoutrecord.param.WorkwearOutRecordAddParam;
import vip.xiaonuo.equipment.modular.workwearoutrecord.param.WorkwearOutRecordEditParam;
import vip.xiaonuo.equipment.modular.workwearoutrecord.param.WorkwearOutRecordIdParam;
import vip.xiaonuo.equipment.modular.workwearoutrecord.param.WorkwearOutRecordPageParam;
import vip.xiaonuo.equipment.modular.workwearoutrecord.service.WorkwearOutRecordService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 工装出库报表控制器
 *
 * @author anran
 * @date  2025/08/26 10:31
 */
@Tag(name = "工装出库报表控制器")
@RestController
@Validated
public class WorkwearOutRecordController {

    @Resource
    private WorkwearOutRecordService workwearOutRecordService;

    /**
     * 获取工装出库报表分页
     *
     * @author anran
     * @date  2025/08/26 10:31
     */
    @Operation(summary = "获取工装出库报表分页")
    @SaCheckPermission("/equipment/workwearoutrecord/page")
    @GetMapping("/equipment/workwearoutrecord/page")
    public CommonResult<Page<WorkwearOutRecord>> page(WorkwearOutRecordPageParam workwearOutRecordPageParam) {
        return CommonResult.data(workwearOutRecordService.page(workwearOutRecordPageParam));
    }

    /**
     * 添加工装出库报表
     *
     * @author anran
     * @date  2025/08/26 10:31
     */
    @Operation(summary = "添加工装出库报表")
    @CommonLog("添加工装出库报表")
    @SaCheckPermission("/equipment/workwearoutrecord/add")
    @PostMapping("/equipment/workwearoutrecord/add")
    public CommonResult<String> add(@RequestBody @Valid WorkwearOutRecordAddParam workwearOutRecordAddParam) {
        workwearOutRecordService.add(workwearOutRecordAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑工装出库报表
     *
     * @author anran
     * @date  2025/08/26 10:31
     */
    @Operation(summary = "编辑工装出库报表")
    @CommonLog("编辑工装出库报表")
    @SaCheckPermission("/equipment/workwearoutrecord/edit")
    @PostMapping("/equipment/workwearoutrecord/edit")
    public CommonResult<String> edit(@RequestBody @Valid WorkwearOutRecordEditParam workwearOutRecordEditParam) {
        workwearOutRecordService.edit(workwearOutRecordEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除工装出库报表
     *
     * @author anran
     * @date  2025/08/26 10:31
     */
    @Operation(summary = "删除工装出库报表")
    @CommonLog("删除工装出库报表")
    @SaCheckPermission("/equipment/workwearoutrecord/delete")
    @PostMapping("/equipment/workwearoutrecord/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<WorkwearOutRecordIdParam> workwearOutRecordIdParamList) {
        workwearOutRecordService.delete(workwearOutRecordIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取工装出库报表详情
     *
     * @author anran
     * @date  2025/08/26 10:31
     */
    @Operation(summary = "获取工装出库报表详情")
    @SaCheckPermission("/equipment/workwearoutrecord/detail")
    @GetMapping("/equipment/workwearoutrecord/detail")
    public CommonResult<WorkwearOutRecord> detail(@Valid WorkwearOutRecordIdParam workwearOutRecordIdParam) {
        return CommonResult.data(workwearOutRecordService.detail(workwearOutRecordIdParam));
    }

}
