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
package vip.xiaonuo.qms.modular.qmscommoncompletioninspection.controller;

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
import vip.xiaonuo.qms.modular.qmscommoncompletioninspection.entity.QmsCommonCompletionInspection;
import vip.xiaonuo.qms.modular.qmscommoncompletioninspection.param.QmsCommonCompletionInspectionAddParam;
import vip.xiaonuo.qms.modular.qmscommoncompletioninspection.param.QmsCommonCompletionInspectionEditParam;
import vip.xiaonuo.qms.modular.qmscommoncompletioninspection.param.QmsCommonCompletionInspectionIdParam;
import vip.xiaonuo.qms.modular.qmscommoncompletioninspection.param.QmsCommonCompletionInspectionPageParam;
import vip.xiaonuo.qms.modular.qmscommoncompletioninspection.service.QmsCommonCompletionInspectionService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * qms完工检验表控制器
 *
 * @author zhangp
 * @date  2025/07/24 11:00
 */
@Tag(name = "qms完工检验表控制器")
@RestController
@Validated
public class QmsCommonCompletionInspectionController {

    @Resource
    private QmsCommonCompletionInspectionService qmsCommonCompletionInspectionService;

    /**
     * 获取qms完工检验表分页
     *
     * @author zhangp
     * @date  2025/07/24 11:00
     */
    @Operation(summary = "获取qms完工检验表分页")
    @SaCheckPermission("/qms/qmscommoncompletioninspection/page")
    @GetMapping("/qms/qmscommoncompletioninspection/page")
    public CommonResult<Page<QmsCommonCompletionInspection>> page(QmsCommonCompletionInspectionPageParam qmsCommonCompletionInspectionPageParam) {
        return CommonResult.data(qmsCommonCompletionInspectionService.page(qmsCommonCompletionInspectionPageParam));
    }

    /**
     * 添加qms完工检验表
     *
     * @author zhangp
     * @date  2025/07/24 11:00
     */
    @Operation(summary = "添加qms完工检验表")
    @CommonLog("添加qms完工检验表")
    @SaCheckPermission("/qms/qmscommoncompletioninspection/add")
    @PostMapping("/qms/qmscommoncompletioninspection/add")
    public CommonResult<String> add(@RequestBody @Valid QmsCommonCompletionInspectionAddParam qmsCommonCompletionInspectionAddParam) {
        qmsCommonCompletionInspectionService.add(qmsCommonCompletionInspectionAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑qms完工检验表
     *
     * @author zhangp
     * @date  2025/07/24 11:00
     */
    @Operation(summary = "编辑qms完工检验表")
    @CommonLog("编辑qms完工检验表")
    @SaCheckPermission("/qms/qmscommoncompletioninspection/edit")
    @PostMapping("/qms/qmscommoncompletioninspection/edit")
    public CommonResult<String> edit(@RequestBody @Valid QmsCommonCompletionInspectionEditParam qmsCommonCompletionInspectionEditParam) {
        qmsCommonCompletionInspectionService.edit(qmsCommonCompletionInspectionEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除qms完工检验表
     *
     * @author zhangp
     * @date  2025/07/24 11:00
     */
    @Operation(summary = "删除qms完工检验表")
    @CommonLog("删除qms完工检验表")
    @SaCheckPermission("/qms/qmscommoncompletioninspection/delete")
    @PostMapping("/qms/qmscommoncompletioninspection/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<QmsCommonCompletionInspectionIdParam> qmsCommonCompletionInspectionIdParamList) {
        qmsCommonCompletionInspectionService.delete(qmsCommonCompletionInspectionIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取qms完工检验表详情
     *
     * @author zhangp
     * @date  2025/07/24 11:00
     */
    @Operation(summary = "获取qms完工检验表详情")
    @SaCheckPermission("/qms/qmscommoncompletioninspection/detail")
    @GetMapping("/qms/qmscommoncompletioninspection/detail")
    public CommonResult<QmsCommonCompletionInspection> detail(@Valid QmsCommonCompletionInspectionIdParam qmsCommonCompletionInspectionIdParam) {
        return CommonResult.data(qmsCommonCompletionInspectionService.detail(qmsCommonCompletionInspectionIdParam));
    }

}
