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
package vip.xiaonuo.biz.modular.glglchayereportyunzhoucy.controller;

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
import vip.xiaonuo.biz.modular.glglchayereportyunzhoucy.entity.BizGlglChayeReportYunzhouCy;
import vip.xiaonuo.biz.modular.glglchayereportyunzhoucy.param.BizGlglChayeReportYunzhouCyAddParam;
import vip.xiaonuo.biz.modular.glglchayereportyunzhoucy.param.BizGlglChayeReportYunzhouCyEditParam;
import vip.xiaonuo.biz.modular.glglchayereportyunzhoucy.param.BizGlglChayeReportYunzhouCyIdParam;
import vip.xiaonuo.biz.modular.glglchayereportyunzhoucy.param.BizGlglChayeReportYunzhouCyPageParam;
import vip.xiaonuo.biz.modular.glglchayereportyunzhoucy.service.BizGlglChayeReportYunzhouCyService;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;


import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.io.IOException;
import java.util.List;

/**
 * 质量管理-云州茶业检验报告控制器
 *
 * @author gouyu
 * @date  2025/07/28 17:30
 */
@Tag(name = "质量管理-云州茶业检验报告控制器")
@RestController
@Validated
public class BizGlglChayeReportYunzhouCyController {

    @Resource
    private BizGlglChayeReportYunzhouCyService bizGlglChayeReportYunzhouCyService;

    /**
     * 获取质量管理-云州茶业检验报告分页
     *
     * @author gouyu
     * @date  2025/07/28 17:30
     */
    @Operation(summary = "获取质量管理-云州茶业检验报告分页")
    @SaCheckPermission("/bizGlglChayeReport/glglchayereportyunzhoucy/page")
    @GetMapping("/bizGlglChayeReport/glglchayereportyunzhoucy/page")
    public CommonResult<Page<BizGlglChayeReportYunzhouCy>> page(BizGlglChayeReportYunzhouCyPageParam bizGlglChayeReportYunzhouCyPageParam) {
        return CommonResult.data(bizGlglChayeReportYunzhouCyService.page(bizGlglChayeReportYunzhouCyPageParam));
    }

    /**
     * 添加质量管理-云州茶业检验报告
     *
     * @author gouyu
     * @date  2025/07/28 17:30
     */
    @Operation(summary = "添加质量管理-云州茶业检验报告")
    @CommonLog("添加质量管理-云州茶业检验报告")
    @SaCheckPermission("/bizGlglChayeReport/glglchayereportyunzhoucy/add")
    @PostMapping("/bizGlglChayeReport/glglchayereportyunzhoucy/add")
    public CommonResult<String> add(@RequestBody @Valid BizGlglChayeReportYunzhouCyAddParam bizGlglChayeReportYunzhouCyAddParam) {
        bizGlglChayeReportYunzhouCyService.add(bizGlglChayeReportYunzhouCyAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑质量管理-云州茶业检验报告
     *
     * @author gouyu
     * @date  2025/07/28 17:30
     */
    @Operation(summary = "编辑质量管理-云州茶业检验报告")
    @CommonLog("编辑质量管理-云州茶业检验报告")
    @SaCheckPermission("/bizGlglChayeReport/glglchayereportyunzhoucy/edit")
    @PostMapping("/bizGlglChayeReport/glglchayereportyunzhoucy/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizGlglChayeReportYunzhouCyEditParam bizGlglChayeReportYunzhouCyEditParam) {
        bizGlglChayeReportYunzhouCyService.edit(bizGlglChayeReportYunzhouCyEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除质量管理-云州茶业检验报告
     *
     * @author gouyu
     * @date  2025/07/28 17:30
     */
    @Operation(summary = "删除质量管理-云州茶业检验报告")
    @CommonLog("删除质量管理-云州茶业检验报告")
    @SaCheckPermission("/bizGlglChayeReport/glglchayereportyunzhoucy/delete")
    @PostMapping("/bizGlglChayeReport/glglchayereportyunzhoucy/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizGlglChayeReportYunzhouCyIdParam> bizGlglChayeReportYunzhouCyIdParamList) {
        bizGlglChayeReportYunzhouCyService.delete(bizGlglChayeReportYunzhouCyIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取质量管理-云州茶业检验报告详情
     *
     * @author gouyu
     * @date  2025/07/28 17:30
     */
    @Operation(summary = "获取质量管理-云州茶业检验报告详情")
    @SaCheckPermission("/bizGlglChayeReport/glglchayereportyunzhoucy/detail")
    @GetMapping("/bizGlglChayeReport/glglchayereportyunzhoucy/detail")
    public CommonResult<BizGlglChayeReportYunzhouCy> detail(@Valid BizGlglChayeReportYunzhouCyIdParam bizGlglChayeReportYunzhouCyIdParam) {
        return CommonResult.data(bizGlglChayeReportYunzhouCyService.detail(bizGlglChayeReportYunzhouCyIdParam));
    }


    /**
     * 获取质量管理-云州茶叶检验报告pdf打印
     *
     * @author zhangp
     * @date  2025/05/29 15:02
     */
    @Operation(summary = "获取质量管理-云州茶叶检验报告淀粉pdf打印")
    @SaCheckPermission("/bizGlglChayeReport/glglchayereportyunzhoucy/exportpdf")
    @GetMapping("/bizGlglChayeReport/glglchayereportyunzhoucy/exportpdf")
    public void exportPdf(BizGlglChayeReportYunzhouCyIdParam idParam, HttpServletResponse response) throws IOException {
        bizGlglChayeReportYunzhouCyService.exportPdf(idParam, response);
    }
}
