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
package vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.controller;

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
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.entity.QmsQualityManagmentInspectionProductOrder;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.param.QmsQualityManagmentInspectionProductOrderAddParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.param.QmsQualityManagmentInspectionProductOrderEditParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.param.QmsQualityManagmentInspectionProductOrderIdParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.param.QmsQualityManagmentInspectionProductOrderPageParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.service.QmsQualityManagmentInspectionProductOrderService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.io.IOException;
import java.util.List;

/**
 * 质检产品工单控制器
 *
 * @author zhangp
 * @date  2025/03/26 14:35
 */
@Tag(name = "质检产品工单控制器")
@RestController
@Validated
public class QmsQualityManagmentInspectionProductOrderController {

    @Resource
    private QmsQualityManagmentInspectionProductOrderService qmsQualityManagmentInspectionProductOrderService;

    /**
     * 获取质检产品工单分页
     *
     * @author zhangp
     * @date  2025/03/26 14:35
     */
    @Operation(summary = "获取质检产品工单分页")
    @SaCheckPermission("/qms/qualitymanagmentinspectionproductorder/page")
    @GetMapping("/qms/qualitymanagmentinspectionproductorder/page")
    public CommonResult<Page<QmsQualityManagmentInspectionProductOrder>> page(QmsQualityManagmentInspectionProductOrderPageParam qmsQualityManagmentInspectionProductOrderPageParam) {

        return CommonResult.data(qmsQualityManagmentInspectionProductOrderService.page(qmsQualityManagmentInspectionProductOrderPageParam));
    }

    /**
     * 添加质检产品工单
     *
     * @author zhangp
     * @date  2025/03/26 14:35
     */
    @Operation(summary = "添加质检产品工单")
    @CommonLog("添加质检产品工单")
    @SaCheckPermission("/qms/qualitymanagmentinspectionproductorder/add")
    @PostMapping("/qms/qualitymanagmentinspectionproductorder/add")
    public CommonResult<String> add(@RequestBody @Valid QmsQualityManagmentInspectionProductOrderAddParam qmsQualityManagmentInspectionProductOrderAddParam) {
        qmsQualityManagmentInspectionProductOrderService.add(qmsQualityManagmentInspectionProductOrderAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑质检产品工单
     *
     * @author zhangp
     * @date  2025/03/26 14:35
     */
    @Operation(summary = "编辑质检产品工单")
    @CommonLog("编辑质检产品工单")
    @SaCheckPermission("/qms/qualitymanagmentinspectionproductorder/edit")
    @PostMapping("/qms/qualitymanagmentinspectionproductorder/edit")
    public CommonResult<String> edit(@RequestBody @Valid QmsQualityManagmentInspectionProductOrderEditParam qmsQualityManagmentInspectionProductOrderEditParam) {
        qmsQualityManagmentInspectionProductOrderService.edit(qmsQualityManagmentInspectionProductOrderEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除质检产品工单
     *
     * @author zhangp
     * @date  2025/03/26 14:35
     */
    @Operation(summary = "删除质检产品工单")
    @CommonLog("删除质检产品工单")
    @SaCheckPermission("/qms/qualitymanagmentinspectionproductorder/delete")
    @PostMapping("/qms/qualitymanagmentinspectionproductorder/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<QmsQualityManagmentInspectionProductOrderIdParam> qmsQualityManagmentInspectionProductOrderIdParamList) {
        qmsQualityManagmentInspectionProductOrderService.delete(qmsQualityManagmentInspectionProductOrderIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取质检产品工单详情
     *
     * @author zhangp
     * @date  2025/03/26 14:35
     */
    @Operation(summary = "获取质检产品工单详情")
    @SaCheckPermission("/qms/qualitymanagmentinspectionproductorder/detail")
    @GetMapping("/qms/qualitymanagmentinspectionproductorder/detail")
    public CommonResult<QmsQualityManagmentInspectionProductOrder> detail(@Valid QmsQualityManagmentInspectionProductOrderIdParam qmsQualityManagmentInspectionProductOrderIdParam) {
        return CommonResult.data(qmsQualityManagmentInspectionProductOrderService.detail(qmsQualityManagmentInspectionProductOrderIdParam));
    }

    /**
     * 创建生产任务
     */
    @Operation(summary = "创建生产任务")
    @SaCheckPermission("/qms/qualitymanagmentinspectionproductorder/createTask")
    @GetMapping("/qms/qualitymanagmentinspectionproductorder/createTask")
    public void createTask(){

    }
    /**
     * 下载导入质检任务模版
     */
    @ApiOperationSupport(order = 15)
    @Operation(summary = "下载质检任务导入模版")
    @CommonLog("下载质检任务导入模版")
    @GetMapping(value = "/qms/qualitymanagmentinspectionproductorder/getQmsModTemplate", produces = MediaType.APPLICATION_OCTET_STREAM_VALUE)
    public void getQmsModTemplate(HttpServletResponse response) throws IOException {
        qmsQualityManagmentInspectionProductOrderService.getQmsModTemplate(response);
    }

    /**
     * 模板解析_质检任务_模版详情
     * @param file
     * @return
     */
    @Operation(summary = "模板解析_质检任务_模版详情")
    @PostMapping("/qms/qualitymanagmentinspectionproductorder/parse")
    public CommonResult<JSONObject> parseDefModel(@RequestPart("file") MultipartFile file){
        return CommonResult.data(qmsQualityManagmentInspectionProductOrderService.parseDefModel(file));
    }

}
