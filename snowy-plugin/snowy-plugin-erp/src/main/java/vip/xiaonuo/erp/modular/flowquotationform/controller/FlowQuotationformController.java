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
package vip.xiaonuo.erp.modular.flowquotationform.controller;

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
import vip.xiaonuo.erp.modular.flowquotationform.entity.FlowQuotationform;
import vip.xiaonuo.erp.modular.flowquotationform.param.FlowQuotationformAddParam;
import vip.xiaonuo.erp.modular.flowquotationform.param.FlowQuotationformEditParam;
import vip.xiaonuo.erp.modular.flowquotationform.param.FlowQuotationformIdParam;
import vip.xiaonuo.erp.modular.flowquotationform.param.FlowQuotationformPageParam;
import vip.xiaonuo.erp.modular.flowquotationform.service.FlowQuotationformService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 工作流-ERP管理-报价单审批流程控制器
 *
 * @author zhangp
 * @date  2025/05/12 16:54
 */
@Tag(name = "工作流-ERP管理-报价单审批流程控制器")
@RestController
@Validated
public class FlowQuotationformController {

    @Resource
    private FlowQuotationformService flowQuotationformService;

    /**
     * 获取工作流-ERP管理-报价单审批流程分页
     *
     * @author zhangp
     * @date  2025/05/12 16:54
     */
    @Operation(summary = "获取工作流-ERP管理-报价单审批流程分页")
    @SaCheckPermission("/erp/flowquotationform/page")
    @GetMapping("/erp/flowquotationform/page")
    public CommonResult<Page<FlowQuotationform>> page(FlowQuotationformPageParam flowQuotationformPageParam) {
        return CommonResult.data(flowQuotationformService.page(flowQuotationformPageParam));
    }

    /**
     * 添加工作流-ERP管理-报价单审批流程
     *
     * @author zhangp
     * @date  2025/05/12 16:54
     */
    @Operation(summary = "添加工作流-ERP管理-报价单审批流程")
    @CommonLog("添加工作流-ERP管理-报价单审批流程")
    @SaCheckPermission("/erp/flowquotationform/add")
    @PostMapping("/erp/flowquotationform/add")
    public CommonResult<String> add(@RequestBody @Valid FlowQuotationformAddParam flowQuotationformAddParam) {
        flowQuotationformService.add(flowQuotationformAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑工作流-ERP管理-报价单审批流程
     *
     * @author zhangp
     * @date  2025/05/12 16:54
     */
    @Operation(summary = "编辑工作流-ERP管理-报价单审批流程")
    @CommonLog("编辑工作流-ERP管理-报价单审批流程")
    @SaCheckPermission("/erp/flowquotationform/edit")
    @PostMapping("/erp/flowquotationform/edit")
    public CommonResult<String> edit(@RequestBody @Valid FlowQuotationformEditParam flowQuotationformEditParam) {
        flowQuotationformService.edit(flowQuotationformEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除工作流-ERP管理-报价单审批流程
     *
     * @author zhangp
     * @date  2025/05/12 16:54
     */
    @Operation(summary = "删除工作流-ERP管理-报价单审批流程")
    @CommonLog("删除工作流-ERP管理-报价单审批流程")
    @SaCheckPermission("/erp/flowquotationform/delete")
    @PostMapping("/erp/flowquotationform/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<FlowQuotationformIdParam> flowQuotationformIdParamList) {
        flowQuotationformService.delete(flowQuotationformIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取工作流-ERP管理-报价单审批流程详情
     *
     * @author zhangp
     * @date  2025/05/12 16:54
     */
    @Operation(summary = "获取工作流-ERP管理-报价单审批流程详情")
    @SaCheckPermission("/erp/flowquotationform/detail")
    @GetMapping("/erp/flowquotationform/detail")
    public CommonResult<FlowQuotationform> detail(@Valid FlowQuotationformIdParam flowQuotationformIdParam) {
        return CommonResult.data(flowQuotationformService.detail(flowQuotationformIdParam));
    }

}
