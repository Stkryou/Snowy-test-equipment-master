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
package vip.xiaonuo.qms.modular.qmscommonfirtstfinalinspection.controller;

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
import vip.xiaonuo.qms.modular.qmscommonfirtstfinalinspection.entity.QmsCommonFirtstFinalInspection;
import vip.xiaonuo.qms.modular.qmscommonfirtstfinalinspection.param.QmsCommonFirtstFinalInspectionAddParam;
import vip.xiaonuo.qms.modular.qmscommonfirtstfinalinspection.param.QmsCommonFirtstFinalInspectionEditParam;
import vip.xiaonuo.qms.modular.qmscommonfirtstfinalinspection.param.QmsCommonFirtstFinalInspectionIdParam;
import vip.xiaonuo.qms.modular.qmscommonfirtstfinalinspection.param.QmsCommonFirtstFinalInspectionPageParam;
import vip.xiaonuo.qms.modular.qmscommonfirtstfinalinspection.service.QmsCommonFirtstFinalInspectionService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * qms首末检验表控制器
 *
 * @author zhangp
 * @date  2025/07/24 10:55
 */
@Tag(name = "qms首末检验表控制器")
@RestController
@Validated
public class QmsCommonFirtstFinalInspectionController {

    @Resource
    private QmsCommonFirtstFinalInspectionService qmsCommonFirtstFinalInspectionService;

    /**
     * 获取qms首末检验表分页
     *
     * @author zhangp
     * @date  2025/07/24 10:55
     */
    @Operation(summary = "获取qms首末检验表分页")
    @SaCheckPermission("/qms/qmscommonfirtstfinalinspection/page")
    @GetMapping("/qms/qmscommonfirtstfinalinspection/page")
    public CommonResult<Page<QmsCommonFirtstFinalInspection>> page(QmsCommonFirtstFinalInspectionPageParam qmsCommonFirtstFinalInspectionPageParam) {
        return CommonResult.data(qmsCommonFirtstFinalInspectionService.page(qmsCommonFirtstFinalInspectionPageParam));
    }

    /**
     * 添加qms首末检验表
     *
     * @author zhangp
     * @date  2025/07/24 10:55
     */
    @Operation(summary = "添加qms首末检验表")
    @CommonLog("添加qms首末检验表")
    @SaCheckPermission("/qms/qmscommonfirtstfinalinspection/add")
    @PostMapping("/qms/qmscommonfirtstfinalinspection/add")
    public CommonResult<String> add(@RequestBody @Valid QmsCommonFirtstFinalInspectionAddParam qmsCommonFirtstFinalInspectionAddParam) {
        qmsCommonFirtstFinalInspectionService.add(qmsCommonFirtstFinalInspectionAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑qms首末检验表
     *
     * @author zhangp
     * @date  2025/07/24 10:55
     */
    @Operation(summary = "编辑qms首末检验表")
    @CommonLog("编辑qms首末检验表")
    @SaCheckPermission("/qms/qmscommonfirtstfinalinspection/edit")
    @PostMapping("/qms/qmscommonfirtstfinalinspection/edit")
    public CommonResult<String> edit(@RequestBody @Valid QmsCommonFirtstFinalInspectionEditParam qmsCommonFirtstFinalInspectionEditParam) {
        qmsCommonFirtstFinalInspectionService.edit(qmsCommonFirtstFinalInspectionEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除qms首末检验表
     *
     * @author zhangp
     * @date  2025/07/24 10:55
     */
    @Operation(summary = "删除qms首末检验表")
    @CommonLog("删除qms首末检验表")
    @SaCheckPermission("/qms/qmscommonfirtstfinalinspection/delete")
    @PostMapping("/qms/qmscommonfirtstfinalinspection/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<QmsCommonFirtstFinalInspectionIdParam> qmsCommonFirtstFinalInspectionIdParamList) {
        qmsCommonFirtstFinalInspectionService.delete(qmsCommonFirtstFinalInspectionIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取qms首末检验表详情
     *
     * @author zhangp
     * @date  2025/07/24 10:55
     */
    @Operation(summary = "获取qms首末检验表详情")
    @SaCheckPermission("/qms/qmscommonfirtstfinalinspection/detail")
    @GetMapping("/qms/qmscommonfirtstfinalinspection/detail")
    public CommonResult<QmsCommonFirtstFinalInspection> detail(@Valid QmsCommonFirtstFinalInspectionIdParam qmsCommonFirtstFinalInspectionIdParam) {
        return CommonResult.data(qmsCommonFirtstFinalInspectionService.detail(qmsCommonFirtstFinalInspectionIdParam));
    }

}
