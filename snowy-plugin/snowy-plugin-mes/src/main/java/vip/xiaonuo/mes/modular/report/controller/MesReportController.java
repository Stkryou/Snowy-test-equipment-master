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
package vip.xiaonuo.mes.modular.report.controller;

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
import vip.xiaonuo.mes.modular.report.entity.MesReport;
import vip.xiaonuo.mes.modular.report.param.MesReportAddParam;
import vip.xiaonuo.mes.modular.report.param.MesReportEditParam;
import vip.xiaonuo.mes.modular.report.param.MesReportIdParam;
import vip.xiaonuo.mes.modular.report.param.MesReportPageParam;
import vip.xiaonuo.mes.modular.report.service.MesReportService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;
import java.util.Map;

/**
 * 报表控制器
 *
 * @author qf
 * @date  2025/03/06 22:03
 */
@Tag(name = "报表控制器")
@RestController
@Validated
public class MesReportController {

    @Resource
    private MesReportService mesReportService;

    /**
     * 获取报表分页
     *
     * @author qf
     * @date  2025/03/06 22:03
     */
    @Operation(summary = "获取报表分页")
    @SaCheckPermission("/mes/report/page")
    @GetMapping("/mes/report/page")
    public CommonResult<Page<MesReport>> page(MesReportPageParam mesReportPageParam) {
        return CommonResult.data(mesReportService.page(mesReportPageParam));
    }

    /**
     * 添加报表
     *
     * @author qf
     * @date  2025/03/06 22:03
     */
    @Operation(summary = "添加报表")
    @CommonLog("添加报表")
    @SaCheckPermission("/mes/report/add")
    @PostMapping("/mes/report/add")
    public CommonResult<String> add(@RequestBody @Valid MesReportAddParam mesReportAddParam) {
        mesReportService.add(mesReportAddParam);
        return CommonResult.ok();
    }

    /**
     * 配置报表
     *
     * @author qf
     * @date  2025/03/06 22:03
     */
    @Operation(summary = "配置报表")
    @CommonLog("配置报表")
    @SaCheckPermission("/mes/report/updateContent")
    @PostMapping("/mes/report/updateContent")
    public CommonResult<String> updateContent(@RequestBody @Valid MesReportEditParam mesReportEditParam) {
        mesReportService.updateContent(mesReportEditParam);
        return CommonResult.ok();
    }



    /**
     * 编辑报表
     *
     * @author qf
     * @date  2025/03/06 22:03
     */
    @Operation(summary = "编辑报表")
    @CommonLog("编辑报表")
    @SaCheckPermission("/mes/report/edit")
    @PostMapping("/mes/report/edit")
    public CommonResult<String> edit(@RequestBody @Valid MesReportEditParam mesReportEditParam) {
        mesReportService.edit(mesReportEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除报表
     *
     * @author qf
     * @date  2025/03/06 22:03
     */
    @Operation(summary = "删除报表")
    @CommonLog("删除报表")
    @SaCheckPermission("/mes/report/delete")
    @PostMapping("/mes/report/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<MesReportIdParam> mesReportIdParamList) {
        mesReportService.delete(mesReportIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取报表详情
     *
     * @author qf
     * @date  2025/03/06 22:03
     */
    @Operation(summary = "获取报表详情")
    @SaCheckPermission("/mes/report/detail")
    @GetMapping("/mes/report/detail")
    public CommonResult<Map<String, List<Map<String, Object>>>> detail(@Valid MesReportIdParam mesReportIdParam) {
        return CommonResult.data(mesReportService.detail(mesReportIdParam));
    }

    /**
     * 根据分类ID获取报表列表
     *
     * @author qf
     * @date  2025/03/06 22:03
     */
    @Operation(summary = "根据分类ID获取报表列表")
    @SaCheckPermission("/mes/report/getListByCategoryId")
    @GetMapping("/mes/report/getListByCategoryId")
    public CommonResult<List<MesReport>> getListByCategoryId(String categoryId) {
        return CommonResult.data(mesReportService.getListByCategoryId(categoryId));
    }

}
