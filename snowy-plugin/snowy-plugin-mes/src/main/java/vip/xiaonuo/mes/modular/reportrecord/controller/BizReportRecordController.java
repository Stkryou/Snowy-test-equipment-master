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
package vip.xiaonuo.mes.modular.reportrecord.controller;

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
import vip.xiaonuo.mes.modular.reportrecord.entity.BizReportRecord;
import vip.xiaonuo.mes.modular.reportrecord.param.*;
import vip.xiaonuo.mes.modular.reportrecord.service.BizReportRecordService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;
import java.util.Map;

/**
 * 报表记录控制器
 *
 * @author yong
 * @date  2025/03/12 09:47
 */
@Tag(name = "报表记录控制器")
@RestController
@Validated
public class BizReportRecordController {

    @Resource
    private BizReportRecordService bizReportRecordService;

    /**
     * 获取报表记录分页
     *
     * @author yong
     * @date  2025/03/12 09:47
     */
    @Operation(summary = "获取报表记录分页")
    @SaCheckPermission("/mes/reportrecord/page")
    @GetMapping("/mes/reportrecord/page")
    public CommonResult<Page<BizReportRecord>> page(BizReportRecordPageParam bizReportRecordPageParam) {
        return CommonResult.data(bizReportRecordService.page(bizReportRecordPageParam));
    }

    /**
     * 添加报表记录
     *
     * @author yong
     * @date  2025/03/12 09:47
     */
    @Operation(summary = "添加报表记录")
    @CommonLog("添加报表记录")
    @SaCheckPermission("/mes/reportrecord/add")
    @PostMapping("/mes/reportrecord/add")
    public CommonResult<String> add(@RequestBody @Valid BizReportRecordAddParam bizReportRecordAddParam) {
        bizReportRecordService.add(bizReportRecordAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑报表记录
     *
     * @author yong
     * @date  2025/03/12 09:47
     */
    @Operation(summary = "编辑报表记录")
    @CommonLog("编辑报表记录")
    @SaCheckPermission("/mes/reportrecord/edit")
    @PostMapping("/mes/reportrecord/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizReportRecordEditParam bizReportRecordEditParam) {
        bizReportRecordService.edit(bizReportRecordEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除报表记录
     *
     * @author yong
     * @date  2025/03/12 09:47
     */
    @Operation(summary = "删除报表记录")
    @CommonLog("删除报表记录")
    @SaCheckPermission("/mes/reportrecord/delete")
    @PostMapping("/mes/reportrecord/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizReportRecordIdParam> bizReportRecordIdParamList) {
        bizReportRecordService.delete(bizReportRecordIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取报表记录详情
     *
     * @author yong
     * @date  2025/03/12 09:47
     */
    @Operation(summary = "获取报表记录详情")
    @SaCheckPermission("/mes/reportrecord/detail")
    @GetMapping("/mes/reportrecord/detail")
    public CommonResult<BizReportRecord> detail(@Valid BizReportRecordIdParam bizReportRecordIdParam) {
        return CommonResult.data(bizReportRecordService.detail(bizReportRecordIdParam));
    }

    /**
     * 根据日期获取报表记录详情
     *
     * @author yong
     * @date  2025/03/12 09:47
     */
    @Operation(summary = "根据日期获取报表记录详情")
    @SaCheckPermission("/mes/reportrecord/getRecordByDate")
    @GetMapping("/mes/reportrecord/getRecordByDate")
    public CommonResult<List<Map<String, Object>>> getRecordByDate(@Valid BizReportRecordDetailParam bizReportRecordDetailParam) {
        return CommonResult.data(bizReportRecordService.getRecordByDate(bizReportRecordDetailParam));
    }

    /**
     * 添加/更新报表记录
     *
     * @author yong
     * @date  2025/03/12 09:47
     */
    @Operation(summary = "添加/更新报表记录")
    @CommonLog("添加/更新报表记录")
    @SaCheckPermission("/mes/reportrecord/addOrUpdate")
    @PostMapping("/mes/reportrecord/addOrUpdate")
    public CommonResult<String> addOrUpdate(@RequestBody BizReportRecordAddOrUpdateParam bizReportRecordAddOrUpdateParam) {
        bizReportRecordService.addOrUpdate(bizReportRecordAddOrUpdateParam);
        return CommonResult.ok();
    }
}
