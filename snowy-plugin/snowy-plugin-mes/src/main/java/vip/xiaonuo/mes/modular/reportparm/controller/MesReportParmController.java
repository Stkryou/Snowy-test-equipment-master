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
package vip.xiaonuo.mes.modular.reportparm.controller;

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
import vip.xiaonuo.mes.modular.reportparm.entity.MesReportParm;
import vip.xiaonuo.mes.modular.reportparm.param.MesReportParmAddParam;
import vip.xiaonuo.mes.modular.reportparm.param.MesReportParmEditParam;
import vip.xiaonuo.mes.modular.reportparm.param.MesReportParmIdParam;
import vip.xiaonuo.mes.modular.reportparm.param.MesReportParmPageParam;
import vip.xiaonuo.mes.modular.reportparm.service.MesReportParmService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 报表参数表控制器
 *
 * @author yong
 * @date  2025/03/07 16:11
 */
@Tag(name = "报表参数表控制器")
@RestController
@Validated
public class MesReportParmController {

    @Resource
    private MesReportParmService mesReportParmService;

    /**
     * 获取报表参数表分页
     *
     * @author yong
     * @date  2025/03/07 16:11
     */
    @Operation(summary = "获取报表参数表分页")
    @SaCheckPermission("/mes/reportparm/page")
    @GetMapping("/mes/reportparm/page")
    public CommonResult<Page<MesReportParm>> page(MesReportParmPageParam mesReportParmPageParam) {
        return CommonResult.data(mesReportParmService.page(mesReportParmPageParam));
    }

    /**
     * 添加报表参数表
     *
     * @author yong
     * @date  2025/03/07 16:11
     */
    @Operation(summary = "添加报表参数表")
    @CommonLog("添加报表参数表")
    @SaCheckPermission("/mes/reportparm/add")
    @PostMapping("/mes/reportparm/add")
    public CommonResult<String> add(@RequestBody @Valid MesReportParmAddParam mesReportParmAddParam) {
        mesReportParmService.add(mesReportParmAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑报表参数表
     *
     * @author yong
     * @date  2025/03/07 16:11
     */
    @Operation(summary = "编辑报表参数表")
    @CommonLog("编辑报表参数表")
    @SaCheckPermission("/mes/reportparm/edit")
    @PostMapping("/mes/reportparm/edit")
    public CommonResult<String> edit(@RequestBody @Valid MesReportParmEditParam mesReportParmEditParam) {
        mesReportParmService.edit(mesReportParmEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除报表参数表
     *
     * @author yong
     * @date  2025/03/07 16:11
     */
    @Operation(summary = "删除报表参数表")
    @CommonLog("删除报表参数表")
    @SaCheckPermission("/mes/reportparm/delete")
    @PostMapping("/mes/reportparm/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<MesReportParmIdParam> mesReportParmIdParamList) {
        mesReportParmService.delete(mesReportParmIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取报表参数表详情
     *
     * @author yong
     * @date  2025/03/07 16:11
     */
    @Operation(summary = "获取报表参数表详情")
    @SaCheckPermission("/mes/reportparm/detail")
    @GetMapping("/mes/reportparm/detail")
    public CommonResult<MesReportParm> detail(@Valid MesReportParmIdParam mesReportParmIdParam) {
        return CommonResult.data(mesReportParmService.detail(mesReportParmIdParam));
    }

}
