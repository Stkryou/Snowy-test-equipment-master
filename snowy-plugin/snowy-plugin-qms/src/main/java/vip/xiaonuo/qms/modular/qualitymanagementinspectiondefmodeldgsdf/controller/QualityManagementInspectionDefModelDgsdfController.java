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
package vip.xiaonuo.qms.modular.qualitymanagementinspectiondefmodeldgsdf.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.qms.modular.glglinspectionreport.param.QmsGlglInspectionReportIdParam;
import vip.xiaonuo.qms.modular.qualitymanagementinspectiondefmodeldgsdf.entity.QualityManagementInspectionDefModelDgsdf;
import vip.xiaonuo.qms.modular.qualitymanagementinspectiondefmodeldgsdf.param.QualityManagementInspectionDefModelDgsdfAddParam;
import vip.xiaonuo.qms.modular.qualitymanagementinspectiondefmodeldgsdf.param.QualityManagementInspectionDefModelDgsdfEditParam;
import vip.xiaonuo.qms.modular.qualitymanagementinspectiondefmodeldgsdf.param.QualityManagementInspectionDefModelDgsdfIdParam;
import vip.xiaonuo.qms.modular.qualitymanagementinspectiondefmodeldgsdf.param.QualityManagementInspectionDefModelDgsdfPageParam;
import vip.xiaonuo.qms.modular.qualitymanagementinspectiondefmodeldgsdf.service.QualityManagementInspectionDefModelDgsdfService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import vip.xiaonuo.qms.modular.qualitymanagementinspectiondefmodeldgsdf.service.impl.QualityManagementInspectionDefModelDgsdfServiceImpl;

import java.io.IOException;
import java.util.List;

/**
 * 质量管理-顶古山淀粉检验报告控制器
 *
 * @author zhangp
 * @date  2025/06/03 15:29
 */
@Tag(name = "质量管理-顶古山淀粉检验报告控制器")
@RestController
@Validated
public class QualityManagementInspectionDefModelDgsdfController {

    @Resource
    private QualityManagementInspectionDefModelDgsdfService qualityManagementInspectionDefModelDgsdfService;

    /**
     * 获取质量管理-顶古山淀粉检验报告分页
     *
     * @author zhangp
     * @date  2025/06/03 15:29
     */
    @Operation(summary = "获取质量管理-顶古山淀粉检验报告分页")
    @SaCheckPermission("/qms/qualitymanagementinspectiondefmodeldgsdf/page")
    @GetMapping("/qms/qualitymanagementinspectiondefmodeldgsdf/page")
    public CommonResult<Page<QualityManagementInspectionDefModelDgsdf>> page(QualityManagementInspectionDefModelDgsdfPageParam qualityManagementInspectionDefModelDgsdfPageParam) {
        return CommonResult.data(qualityManagementInspectionDefModelDgsdfService.page(qualityManagementInspectionDefModelDgsdfPageParam));
    }

    /**
     * 添加质量管理-顶古山淀粉检验报告
     *
     * @author zhangp
     * @date  2025/06/03 15:29
     */
    @Operation(summary = "添加质量管理-顶古山淀粉检验报告")
    @CommonLog("添加质量管理-顶古山淀粉检验报告")
    @SaCheckPermission("/qms/qualitymanagementinspectiondefmodeldgsdf/add")
    @PostMapping("/qms/qualitymanagementinspectiondefmodeldgsdf/add")
    public CommonResult<String> add(@RequestBody @Valid QualityManagementInspectionDefModelDgsdfAddParam qualityManagementInspectionDefModelDgsdfAddParam) {
        qualityManagementInspectionDefModelDgsdfService.add(qualityManagementInspectionDefModelDgsdfAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑质量管理-顶古山淀粉检验报告
     *
     * @author zhangp
     * @date  2025/06/03 15:29
     */
    @Operation(summary = "编辑质量管理-顶古山淀粉检验报告")
    @CommonLog("编辑质量管理-顶古山淀粉检验报告")
    @SaCheckPermission("/qms/qualitymanagementinspectiondefmodeldgsdf/edit")
    @PostMapping("/qms/qualitymanagementinspectiondefmodeldgsdf/edit")
    public CommonResult<String> edit(@RequestBody @Valid QualityManagementInspectionDefModelDgsdfEditParam qualityManagementInspectionDefModelDgsdfEditParam) {
        qualityManagementInspectionDefModelDgsdfService.edit(qualityManagementInspectionDefModelDgsdfEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除质量管理-顶古山淀粉检验报告
     *
     * @author zhangp
     * @date  2025/06/03 15:29
     */
    @Operation(summary = "删除质量管理-顶古山淀粉检验报告")
    @CommonLog("删除质量管理-顶古山淀粉检验报告")
    @SaCheckPermission("/qms/qualitymanagementinspectiondefmodeldgsdf/delete")
    @PostMapping("/qms/qualitymanagementinspectiondefmodeldgsdf/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<QualityManagementInspectionDefModelDgsdfIdParam> qualityManagementInspectionDefModelDgsdfIdParamList) {
        qualityManagementInspectionDefModelDgsdfService.delete(qualityManagementInspectionDefModelDgsdfIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取质量管理-顶古山淀粉检验报告详情
     *
     * @author zhangp
     * @date  2025/06/03 15:29
     */
    @Operation(summary = "获取质量管理-顶古山淀粉检验报告详情")
    @SaCheckPermission("/qms/qualitymanagementinspectiondefmodeldgsdf/detail")
    @GetMapping("/qms/qualitymanagementinspectiondefmodeldgsdf/detail")
    public CommonResult<QualityManagementInspectionDefModelDgsdf> detail(@Valid QualityManagementInspectionDefModelDgsdfIdParam qualityManagementInspectionDefModelDgsdfIdParam) {
        return CommonResult.data(qualityManagementInspectionDefModelDgsdfService.detail(qualityManagementInspectionDefModelDgsdfIdParam));
    }

    /**
     * 获取质量管理-顶古山检验报告pdf打印
     *
     * @author zhangp
     * @date  2025/05/29 15:02
     */
    @Operation(summary = "获取质量管理-顶古山检验报告淀粉pdf打印")
    @SaCheckPermission("/qms/qualitymanagementinspectiondefmodeldgsdf/exportpdf")
    @GetMapping("/qms/qualitymanagementinspectiondefmodeldgsdf/exportpdf")
    public void exportPdf(QualityManagementInspectionDefModelDgsdfIdParam idParam, HttpServletResponse response) throws IOException {
        qualityManagementInspectionDefModelDgsdfService.exportPdf(idParam, response);
    }

}
