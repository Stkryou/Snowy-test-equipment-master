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
package vip.xiaonuo.crm.modular.crmcontract.controller;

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
import vip.xiaonuo.crm.modular.crmcontract.entity.CrmContract;
import vip.xiaonuo.crm.modular.crmcontract.param.*;
import vip.xiaonuo.crm.modular.crmcontract.service.CrmContractService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * CRM合同管理控制器
 *
 * @author wsx
 * @date  2025/02/22 19:26
 */
@Tag(name = "CRM合同管理控制器")
@RestController
@Validated
public class CrmContractController {

    @Resource
    private CrmContractService crmContractService;

    /**
     * 获取CRM合同管理分页
     *
     * @author wsx
     * @date  2025/02/22 19:26
     */
    @Operation(summary = "获取CRM合同管理分页")
    @SaCheckPermission("/crm/crmcontract/page")
    @GetMapping("/crm/crmcontract/page")
    public CommonResult<Page<CrmContract>> page(CrmContractPageParam crmContractPageParam) {
        return CommonResult.data(crmContractService.page(crmContractPageParam));
    }

    /**
     * 添加CRM合同管理
     *
     * @author wsx
     * @date  2025/02/22 19:26
     */
    @Operation(summary = "添加CRM合同管理")
    @CommonLog("添加CRM合同管理")
    @SaCheckPermission("/crm/crmcontract/add")
    @PostMapping("/crm/crmcontract/add")
    public CommonResult<String> add(@RequestBody @Valid CrmContractAddParam crmContractAddParam) {
        crmContractService.add(crmContractAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑CRM合同管理
     *
     * @author wsx
     * @date  2025/02/22 19:26
     */
    @Operation(summary = "编辑CRM合同管理")
    @CommonLog("编辑CRM合同管理")
    @SaCheckPermission("/crm/crmcontract/edit")
    @PostMapping("/crm/crmcontract/edit")
    public CommonResult<String> edit(@RequestBody @Valid CrmContractEditParam crmContractEditParam) {
        crmContractService.edit(crmContractEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除CRM合同管理
     *
     * @author wsx
     * @date  2025/02/22 19:26
     */
    @Operation(summary = "删除CRM合同管理")
    @CommonLog("删除CRM合同管理")
    @SaCheckPermission("/crm/crmcontract/delete")
    @PostMapping("/crm/crmcontract/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<CrmContractIdParam> crmContractIdParamList) {
        crmContractService.delete(crmContractIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取CRM合同管理详情
     *
     * @author wsx
     * @date  2025/02/22 19:26
     */
    @Operation(summary = "获取CRM合同管理详情")
    @SaCheckPermission("/crm/crmcontract/detail")
    @GetMapping("/crm/crmcontract/detail")
    public CommonResult<CrmContract> detail(@Valid CrmContractIdParam crmContractIdParam) {
        return CommonResult.data(crmContractService.detail(crmContractIdParam));
    }

    /**
     * 获取CRM合同管理列表
     *
     * @author wsx
     * @date  2025/02/22 19:26
     */
    @Operation(summary = "获取CRM合同管理列表")
    @SaCheckPermission("/crm/crmcontract/list")
    @GetMapping("/crm/crmcontract/list")
    public CommonResult<List<CrmContract>> list(CrmContractPageParam crmContractPageParam) {
        return CommonResult.data(crmContractService.list(crmContractPageParam));
    }
    /**
     * 获取CRM合同名称与编号
     *
     * @author anran
     * @date
     */
    @Operation(summary = "获取CRM合同名称Id")
    @SaCheckPermission("/crm/crmcontract/listName")
    @GetMapping("/crm/crmcontract/listName")
    public CommonResult<List<CrmContractNameCodeResult>> getContractName() {
        return CommonResult.data(crmContractService.getContractName());
    }
}