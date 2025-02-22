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
package vip.xiaonuo.crm.modular.crmcustomer.controller;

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
import vip.xiaonuo.crm.modular.crmcustomer.entity.BizCrmCustomer;
import vip.xiaonuo.crm.modular.crmcustomer.param.*;
import vip.xiaonuo.crm.modular.crmcustomer.service.BizCrmCustomerService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 客户档案控制器
 *
 * @author yjy
 * @date  2025/02/21 17:14
 */
@Tag(name = "客户档案控制器")
@RestController
@Validated
public class BizCrmCustomerController {

    @Resource
    private BizCrmCustomerService bizCrmCustomerService;

    /**
     * 获取客户档案分页
     *
     * @author yjy
     * @date  2025/02/21 17:14
     */
    @Operation(summary = "获取客户档案分页")
    @SaCheckPermission("/crm/crmcustomer/page")
    @GetMapping("/crm/crmcustomer/page")
    public CommonResult<Page<BizCrmCustomer>> page(BizCrmCustomerPageParam bizCrmCustomerPageParam) {
        return CommonResult.data(bizCrmCustomerService.page(bizCrmCustomerPageParam));
    }

    /**
     * 获取客户档案分页
     *
     * @author yjy
     * @date  2025/02/21 17:14
     */
    @Operation(summary = "获取私海客户档案分页")
    @SaCheckPermission("/crm/crmcustomer/privateSeaPage")
    @GetMapping("/crm/crmcustomer/privateSeaPage")
    public CommonResult<Page<BizCrmCustomer>> privateSeaPage(BizCrmCustomerPageParam bizCrmCustomerPageParam) {
        return CommonResult.data(bizCrmCustomerService.privateSeaPage(bizCrmCustomerPageParam));
    }

    /**
     * 获取私海客户档案列表
     *
     * @author yjy
     * @date  2025/02/21 17:14
     */
    @Operation(summary = "获取私海客户档案分页")
    @SaCheckPermission("/crm/crmcustomer/privateSeaList")
    @GetMapping("/crm/crmcustomer/privateSeaList")
    public CommonResult<List<BizCrmCustomer>> privateSeaList() {
        return CommonResult.data(bizCrmCustomerService.privateSeaList());
    }
    /**
     * 获取客户档案分页
     *
     * @author yjy
     * @date  2025/02/21 17:14
     */
    @Operation(summary = "获取公海客户档案分页")
    @SaCheckPermission("/crm/crmcustomer/publicSeaPage")
    @GetMapping("/crm/crmcustomer/publicSeaPage")
    public CommonResult<Page<BizCrmCustomer>> publicSeaPage(BizCrmCustomerPageParam bizCrmCustomerPageParam) {
        return CommonResult.data(bizCrmCustomerService.publicSeaPage(bizCrmCustomerPageParam));
    }

    /**
     * 添加客户档案
     *
     * @author yjy
     * @date  2025/02/21 17:14
     */
    @Operation(summary = "添加客户档案")
    @CommonLog("添加客户档案")
    @SaCheckPermission("/crm/crmcustomer/add")
    @PostMapping("/crm/crmcustomer/add")
    public CommonResult<String> add(@RequestBody @Valid BizCrmCustomerAddParam bizCrmCustomerAddParam) {
        bizCrmCustomerService.add(bizCrmCustomerAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑客户档案
     *
     * @author yjy
     * @date  2025/02/21 17:14
     */
    @Operation(summary = "编辑客户档案")
    @CommonLog("编辑客户档案")
    @SaCheckPermission("/crm/crmcustomer/edit")
    @PostMapping("/crm/crmcustomer/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizCrmCustomerEditParam bizCrmCustomerEditParam) {
        bizCrmCustomerService.edit(bizCrmCustomerEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除客户档案
     *
     * @author yjy
     * @date  2025/02/21 17:14
     */
    @Operation(summary = "删除客户档案")
    @CommonLog("删除客户档案")
    @SaCheckPermission("/crm/crmcustomer/delete")
    @PostMapping("/crm/crmcustomer/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizCrmCustomerIdParam> bizCrmCustomerIdParamList) {
        bizCrmCustomerService.delete(bizCrmCustomerIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取客户档案详情
     *
     * @author yjy
     * @date  2025/02/21 17:14
     */
    @Operation(summary = "获取客户档案详情")
    @SaCheckPermission("/crm/crmcustomer/detail")
    @GetMapping("/crm/crmcustomer/detail")
    public CommonResult<BizCrmCustomer> detail(@Valid BizCrmCustomerIdParam bizCrmCustomerIdParam) {
        return CommonResult.data(bizCrmCustomerService.detail(bizCrmCustomerIdParam));
    }

    /**
     * 客户放入公海
     */
    @Operation(summary = "客户放入公海")
    @CommonLog("客户放入公海")
    @SaCheckPermission("/crm/crmcustomer/putIntoPublicSea")
    @PostMapping("/crm/crmcustomer/putIntoPublicSea")
    public CommonResult<String> putIntoPublicSea(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                     List<BizCrmCustomerIdParam> bizCrmCustomerIdParamList){
        bizCrmCustomerService.putIntoPublicSea(bizCrmCustomerIdParamList);
        return CommonResult.ok();

    }

    @Operation(summary = "公海领取")
    @CommonLog("公海领取")
    @SaCheckPermission("/crm/crmcustomer/receivePublicSea")
    @PostMapping("/crm/crmcustomer/receivePublicSea")
    public CommonResult<String> receivePublicSea(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                     List<BizCrmCustomerIdParam> bizCrmCustomerIdParamList){
        bizCrmCustomerService.receivePublicSea(bizCrmCustomerIdParamList);
        return CommonResult.ok();
    }

    @Operation(summary = "客户分配")
    @CommonLog("客户分配")
    @SaCheckPermission("/crm/crmcustomer/allocation")
    @PostMapping("/crm/crmcustomer/allocation")
    public CommonResult<String> allocation(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                     List<BizCrmCustomerAllocationParam> bizCrmCustomerAllocationParams){
        bizCrmCustomerService.allocation(bizCrmCustomerAllocationParams);
        return CommonResult.ok();
    }

    /**
     * 获取客户档案列表
     *
     * @author yjy
     * @date  2025/02/21 17:14
     */
    @Operation(summary = "获取客户档案列表")
    @SaCheckPermission("/crm/crmcustomer/list")
    @GetMapping("/crm/crmcustomer/list")
    public CommonResult<List<BizCrmCustomer>> list() {
        return CommonResult.data(bizCrmCustomerService.list());
    }




}
