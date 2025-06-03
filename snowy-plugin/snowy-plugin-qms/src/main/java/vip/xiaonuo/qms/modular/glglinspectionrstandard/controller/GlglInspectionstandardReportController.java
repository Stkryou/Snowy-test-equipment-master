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
package vip.xiaonuo.qms.modular.glglinspectionrstandard.controller;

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
import vip.xiaonuo.qms.modular.glglinspectionrstandard.entity.GlglInspectionstandardReport;
import vip.xiaonuo.qms.modular.glglinspectionrstandard.param.GlglInspectionstandardReportAddParam;
import vip.xiaonuo.qms.modular.glglinspectionrstandard.param.GlglInspectionstandardReportEditParam;
import vip.xiaonuo.qms.modular.glglinspectionrstandard.param.GlglInspectionstandardReportIdParam;
import vip.xiaonuo.qms.modular.glglinspectionrstandard.param.GlglInspectionstandardReportPageParam;
import vip.xiaonuo.qms.modular.glglinspectionrstandard.service.GlglInspectionstandardReportService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 质量管理-检测报告控制器
 *
 * @author zhangp
 * @date  2025/05/29 15:35
 */
@Tag(name = "质量管理-检测报告控制器")
@RestController
@Validated
public class GlglInspectionstandardReportController {

    @Resource
    private GlglInspectionstandardReportService glglInspectionstandardReportService;

    /**
     * 获取质量管理-检测报告分页
     *
     * @author zhangp
     * @date  2025/05/29 15:35
     */
    @Operation(summary = "获取质量管理-检测报告分页")
    @SaCheckPermission("/qms/glglinspectionrstandard/page")
    @GetMapping("/qms/glglinspectionrstandard/page")
    public CommonResult<Page<GlglInspectionstandardReport>> page(GlglInspectionstandardReportPageParam glglInspectionstandardReportPageParam) {
        return CommonResult.data(glglInspectionstandardReportService.page(glglInspectionstandardReportPageParam));
    }

    /**
     * 添加质量管理-检测报告
     *
     * @author zhangp
     * @date  2025/05/29 15:35
     */
    @Operation(summary = "添加质量管理-检测报告")
    @CommonLog("添加质量管理-检测报告")
    @SaCheckPermission("/qms/glglinspectionrstandard/add")
    @PostMapping("/qms/glglinspectionrstandard/add")
    public CommonResult<String> add(@RequestBody @Valid GlglInspectionstandardReportAddParam glglInspectionstandardReportAddParam) {
        glglInspectionstandardReportService.add(glglInspectionstandardReportAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑质量管理-检测报告
     *
     * @author zhangp
     * @date  2025/05/29 15:35
     */
    @Operation(summary = "编辑质量管理-检测报告")
    @CommonLog("编辑质量管理-检测报告")
    @SaCheckPermission("/qms/glglinspectionrstandard/edit")
    @PostMapping("/qms/glglinspectionrstandard/edit")
    public CommonResult<String> edit(@RequestBody @Valid GlglInspectionstandardReportEditParam glglInspectionstandardReportEditParam) {
        glglInspectionstandardReportService.edit(glglInspectionstandardReportEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除质量管理-检测报告
     *
     * @author zhangp
     * @date  2025/05/29 15:35
     */
    @Operation(summary = "删除质量管理-检测报告")
    @CommonLog("删除质量管理-检测报告")
    @SaCheckPermission("/qms/glglinspectionrstandard/delete")
    @PostMapping("/qms/glglinspectionrstandard/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<GlglInspectionstandardReportIdParam> glglInspectionstandardReportIdParamList) {
        glglInspectionstandardReportService.delete(glglInspectionstandardReportIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取质量管理-检测报告详情
     *
     * @author zhangp
     * @date  2025/05/29 15:35
     */
    @Operation(summary = "获取质量管理-检测报告详情")
    @SaCheckPermission("/qms/glglinspectionrstandard/detail")
    @GetMapping("/qms/glglinspectionrstandard/detail")
    public CommonResult<GlglInspectionstandardReport> detail(@Valid GlglInspectionstandardReportIdParam glglInspectionstandardReportIdParam) {
        return CommonResult.data(glglInspectionstandardReportService.detail(glglInspectionstandardReportIdParam));
    }

}
