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
package vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.entity.QmsQualityManagementInspectionDefModel;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.param.QmsQualityManagementInspectionDefModelAddParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.param.QmsQualityManagementInspectionDefModelEditParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.param.QmsQualityManagementInspectionDefModelIdParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.param.QmsQualityManagementInspectionDefModelPageParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.service.QmsQualityManagementInspectionDefModelService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.io.IOException;
import java.util.List;

/**
 * 质量管理_质检定义_模版控制器
 *
 * @author liyp
 * @date  2025/03/25 09:46
 */
@Tag(name = "质量管理_质检定义_模版控制器")
@RestController
@Validated
public class QmsQualityManagementInspectionDefModelController {

    @Resource
    private QmsQualityManagementInspectionDefModelService qmsQualityManagementInspectionDefModelService;

    /**
     * 获取质量管理_质检定义_模版分页
     *
     * @author liyp
     * @date  2025/03/25 09:46
     */
    @Operation(summary = "获取质量管理_质检定义_模版分页")
    @SaCheckPermission("/qms/qmsqualitymanagementinspectiondefmodel/page")
    @GetMapping("/qms/qmsqualitymanagementinspectiondefmodel/page")
    public CommonResult<Page<QmsQualityManagementInspectionDefModel>> page(QmsQualityManagementInspectionDefModelPageParam qmsQualityManagementInspectionDefModelPageParam) {
        return CommonResult.data(qmsQualityManagementInspectionDefModelService.page(qmsQualityManagementInspectionDefModelPageParam));
    }

    /**
     * 添加质量管理_质检定义_模版
     *
     * @author liyp
     * @date  2025/03/25 09:46
     */
    @Operation(summary = "添加质量管理_质检定义_模版")
    @CommonLog("添加质量管理_质检定义_模版")
    @SaCheckPermission("/qms/qmsqualitymanagementinspectiondefmodel/add")
    @PostMapping("/qms/qmsqualitymanagementinspectiondefmodel/add")
    public CommonResult<String> add(@RequestBody @Valid QmsQualityManagementInspectionDefModelAddParam qmsQualityManagementInspectionDefModelAddParam) {
        qmsQualityManagementInspectionDefModelService.add(qmsQualityManagementInspectionDefModelAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑质量管理_质检定义_模版
     *
     * @author liyp
     * @date  2025/03/25 09:46
     */
    @Operation(summary = "编辑质量管理_质检定义_模版")
    @CommonLog("编辑质量管理_质检定义_模版")
    @SaCheckPermission("/qms/qmsqualitymanagementinspectiondefmodel/edit")
    @PostMapping("/qms/qmsqualitymanagementinspectiondefmodel/edit")
    public CommonResult<String> edit(@RequestBody @Valid QmsQualityManagementInspectionDefModelEditParam qmsQualityManagementInspectionDefModelEditParam) {
        qmsQualityManagementInspectionDefModelService.edit(qmsQualityManagementInspectionDefModelEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除质量管理_质检定义_模版
     *
     * @author liyp
     * @date  2025/03/25 09:46
     */
    @Operation(summary = "删除质量管理_质检定义_模版")
    @CommonLog("删除质量管理_质检定义_模版")
    @SaCheckPermission("/qms/qmsqualitymanagementinspectiondefmodel/delete")
    @PostMapping("/qms/qmsqualitymanagementinspectiondefmodel/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<QmsQualityManagementInspectionDefModelIdParam> qmsQualityManagementInspectionDefModelIdParamList) {
        qmsQualityManagementInspectionDefModelService.delete(qmsQualityManagementInspectionDefModelIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取质量管理_质检定义_模版详情
     *
     * @author liyp
     * @date  2025/03/25 09:46
     */
    @Operation(summary = "获取质量管理_质检定义_模版详情")
    @SaCheckPermission("/qms/qmsqualitymanagementinspectiondefmodel/detail")
    @GetMapping("/qms/qmsqualitymanagementinspectiondefmodel/detail")
    public CommonResult<QmsQualityManagementInspectionDefModel> detail(@Valid QmsQualityManagementInspectionDefModelIdParam qmsQualityManagementInspectionDefModelIdParam) {
        return CommonResult.data(qmsQualityManagementInspectionDefModelService.detail(qmsQualityManagementInspectionDefModelIdParam));
    }

    /**
     * 解析用户定义模板
     */
    @Operation(summary = "模板解析_质检定义_模版详情")
    @SaCheckPermission("/qms/qmsqualitymanagementinspectiondefmodel/parse")
    @PostMapping("/qms/qmsqualitymanagementinspectiondefmodel/parse")
    public CommonResult<JSONObject> parseDefModel(@RequestPart("file") MultipartFile file){
        return CommonResult.data(qmsQualityManagementInspectionDefModelService.parseDefModel(file));
    }

    /**
     * 下载用户导入模板
     *
     * @author gouyu
     * @date 2022/4/24 20:00
     */
    @ApiOperationSupport(order = 15)
    @Operation(summary = "下载质检定义导入模版")
    @CommonLog("下载质检定义导入模版")
    @GetMapping(value = "/qms/qmsqualitymanagementinspectiondefmodel/getQmsModTemplate", produces = MediaType.APPLICATION_OCTET_STREAM_VALUE)
    public void getQmsModTemplate(HttpServletResponse response) throws IOException {
        qmsQualityManagementInspectionDefModelService.getQmsModTemplate(response);
    }

    @ApiOperationSupport(order = 16)
    @Operation(summary = "导出质检定义模版")
    @CommonLog("导出质检定义模版")
    @GetMapping(value = "/qms/qmsqualitymanagementinspectiondefmodel/exportModel", produces = MediaType.APPLICATION_OCTET_STREAM_VALUE)
    public void exportModel(@RequestParam String[] ids, HttpServletResponse response) throws IOException {
        qmsQualityManagementInspectionDefModelService.exportModel(ids, response);
    }


}
