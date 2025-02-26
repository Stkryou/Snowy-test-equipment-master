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
package vip.xiaonuo.crm.modular.contractinvoice.controller;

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
import vip.xiaonuo.crm.modular.contractinvoice.entity.ContractInvoice;
import vip.xiaonuo.crm.modular.contractinvoice.param.ContractInvoiceAddParam;
import vip.xiaonuo.crm.modular.contractinvoice.param.ContractInvoiceEditParam;
import vip.xiaonuo.crm.modular.contractinvoice.param.ContractInvoiceIdParam;
import vip.xiaonuo.crm.modular.contractinvoice.param.ContractInvoicePageParam;
import vip.xiaonuo.crm.modular.contractinvoice.service.ContractInvoiceService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 合同发票控制器
 *
 * @author wsx
 * @date  2025/02/26 15:45
 */
@Tag(name = "合同发票控制器")
@RestController
@Validated
public class ContractInvoiceController {

    @Resource
    private ContractInvoiceService contractInvoiceService;

    /**
     * 获取合同发票分页
     *
     * @author wsx
     * @date  2025/02/26 15:45
     */
    @Operation(summary = "获取合同发票分页")
    @SaCheckPermission("/crm/contractinvoice/page")
    @GetMapping("/crm/contractinvoice/page")
    public CommonResult<Page<ContractInvoice>> page(ContractInvoicePageParam contractInvoicePageParam) {
        return CommonResult.data(contractInvoiceService.page(contractInvoicePageParam));
    }

    /**
     * 添加合同发票
     *
     * @author wsx
     * @date  2025/02/26 15:45
     */
    @Operation(summary = "添加合同发票")
    @CommonLog("添加合同发票")
    @SaCheckPermission("/crm/contractinvoice/add")
    @PostMapping("/crm/contractinvoice/add")
    public CommonResult<String> add(@RequestBody @Valid ContractInvoiceAddParam contractInvoiceAddParam) {
        contractInvoiceService.add(contractInvoiceAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑合同发票
     *
     * @author wsx
     * @date  2025/02/26 15:45
     */
    @Operation(summary = "编辑合同发票")
    @CommonLog("编辑合同发票")
    @SaCheckPermission("/crm/contractinvoice/edit")
    @PostMapping("/crm/contractinvoice/edit")
    public CommonResult<String> edit(@RequestBody @Valid ContractInvoiceEditParam contractInvoiceEditParam) {
        contractInvoiceService.edit(contractInvoiceEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除合同发票
     *
     * @author wsx
     * @date  2025/02/26 15:45
     */
    @Operation(summary = "删除合同发票")
    @CommonLog("删除合同发票")
    @SaCheckPermission("/crm/contractinvoice/delete")
    @PostMapping("/crm/contractinvoice/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<ContractInvoiceIdParam> contractInvoiceIdParamList) {
        contractInvoiceService.delete(contractInvoiceIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取合同发票详情
     *
     * @author wsx
     * @date  2025/02/26 15:45
     */
    @Operation(summary = "获取合同发票详情")
    @SaCheckPermission("/crm/contractinvoice/detail")
    @GetMapping("/crm/contractinvoice/detail")
    public CommonResult<ContractInvoice> detail(@Valid ContractInvoiceIdParam contractInvoiceIdParam) {
        return CommonResult.data(contractInvoiceService.detail(contractInvoiceIdParam));
    }

}
