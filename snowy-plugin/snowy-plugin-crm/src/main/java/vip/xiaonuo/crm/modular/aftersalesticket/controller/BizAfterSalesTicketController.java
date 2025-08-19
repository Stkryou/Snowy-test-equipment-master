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
package vip.xiaonuo.crm.modular.aftersalesticket.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.crm.modular.aftersalesticket.entity.BizAfterSalesTicket;
import vip.xiaonuo.crm.modular.aftersalesticket.param.BizAfterSalesTicketAddParam;
import vip.xiaonuo.crm.modular.aftersalesticket.param.BizAfterSalesTicketEditParam;
import vip.xiaonuo.crm.modular.aftersalesticket.param.BizAfterSalesTicketIdParam;
import vip.xiaonuo.crm.modular.aftersalesticket.param.BizAfterSalesTicketPageParam;
import vip.xiaonuo.crm.modular.aftersalesticket.service.BizAfterSalesTicketService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import vip.xiaonuo.crm.modular.crmcontract.entity.CrmContract;

import java.util.List;

/**
 * 售后管理-合同订单控制器
 *
 * @author anran
 * @date  2025/08/12 09:58
 */
@Tag(name = "售后工单2控制器")
@RestController
@Validated
public class BizAfterSalesTicketController {

    @Resource
    private BizAfterSalesTicketService bizAfterSalesTicketService;

    /**
     * 获取售后管理-合同订单分页
     *
     * @author anran
     * @date  2025/08/12 09:58
     */
    @Operation(summary = "获取售后工单2分页")
//    @SaCheckPermission("/crm/aftersalesticket/aftersalesticket/page")
    @GetMapping("/crm/aftersalesticket/aftersalesticket/page")
    public CommonResult<Page<BizAfterSalesTicket>> page(BizAfterSalesTicketPageParam bizAfterSalesTicketPageParam) {
        return CommonResult.data(bizAfterSalesTicketService.page(bizAfterSalesTicketPageParam));
    }

    /**
     * 添加售后管理-合同订单
     *
     * @author anran
     * @date  2025/08/12 09:58
     */
    @Operation(summary = "添加售后工单2")
    @CommonLog("添加售后工单")
//    @SaCheckPermission("/crm/aftersalesticket/aftersalesticket/add")
    @PostMapping("/crm/aftersalesticket/aftersalesticket/add")
    public CommonResult<String> add(@RequestBody @Valid BizAfterSalesTicketAddParam bizAfterSalesTicketAddParam) {
        bizAfterSalesTicketService.add(bizAfterSalesTicketAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑售后管理-合同订单
     *
     * @author anran
     * @date  2025/08/12 09:58
     */
    @Operation(summary = "编辑售后工单2")
    @CommonLog("编辑售后工单")
//    @SaCheckPermission("/crm/aftersalesticket/aftersalesticket/edit")
    @PostMapping("/crm/aftersalesticket/aftersalesticket/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizAfterSalesTicketEditParam bizAfterSalesTicketEditParam) {
        bizAfterSalesTicketService.edit(bizAfterSalesTicketEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除售后管理-合同订单
     *
     * @author anran
     * @date  2025/08/12 09:58
     */
    @Operation(summary = "删除售后工单2")
    @CommonLog("删除售后工单2")
//    @SaCheckPermission("/crm/aftersalesticket/aftersalesticket/delete")
    @PostMapping("/crm/aftersalesticket/aftersalesticket/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                           List<BizAfterSalesTicketIdParam> bizAfterSalesTicketIdParamList) {
        bizAfterSalesTicketService.delete(bizAfterSalesTicketIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取售后管理-合同订单详情
     *
     * @author anran
     * @date  2025/08/12 09:58
     */
    @Operation(summary = "获取售后工单2")
//    @SaCheckPermission("/crm/aftersalesticket/aftersalesticket/detail")
    @GetMapping("/crm/aftersalesticket/aftersalesticket/detail")
    public CommonResult<BizAfterSalesTicket> detail(@Valid BizAfterSalesTicketIdParam bizAfterSalesTicketIdParam) {
        return CommonResult.data(bizAfterSalesTicketService.detail(bizAfterSalesTicketIdParam));
    }

    @Operation(summary = "获取合同数据")
    @GetMapping("/crm/aftersalesticket/aftersalesticket/queryContractByNumber")
    public CommonResult<CrmContract> queryContractByNumber(@RequestParam String contractCode) {
        return CommonResult.data(bizAfterSalesTicketService.queryContractByNumber(contractCode));
    }
}
