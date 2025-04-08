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
package vip.xiaonuo.mes.modular.financepaying.controller;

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
import vip.xiaonuo.mes.modular.financepaying.entity.FinancePaying;
import vip.xiaonuo.mes.modular.financepaying.param.FinancePayingAddParam;
import vip.xiaonuo.mes.modular.financepaying.param.FinancePayingEditParam;
import vip.xiaonuo.mes.modular.financepaying.param.FinancePayingIdParam;
import vip.xiaonuo.mes.modular.financepaying.param.FinancePayingPageParam;
import vip.xiaonuo.mes.modular.financepaying.service.FinancePayingService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 采购应付款控制器
 *
 * @author yong
 * @date  2025/04/07 19:46
 */
@Tag(name = "采购应付款控制器")
@RestController
@Validated
public class FinancePayingController {

    @Resource
    private FinancePayingService financePayingService;

    /**
     * 获取采购应付款分页
     *
     * @author yong
     * @date  2025/04/07 19:46
     */
    @Operation(summary = "获取采购应付款分页")
    @SaCheckPermission("/wms/financepaying/page")
    @GetMapping("/wms/financepaying/page")
    public CommonResult<Page<FinancePaying>> page(FinancePayingPageParam financePayingPageParam) {
        return CommonResult.data(financePayingService.page(financePayingPageParam));
    }

    /**
     * 添加采购应付款
     *
     * @author yong
     * @date  2025/04/07 19:46
     */
    @Operation(summary = "添加采购应付款")
    @CommonLog("添加采购应付款")
    @SaCheckPermission("/wms/financepaying/add")
    @PostMapping("/wms/financepaying/add")
    public CommonResult<String> add(@RequestBody @Valid FinancePayingAddParam financePayingAddParam) {
        financePayingService.add(financePayingAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑采购应付款
     *
     * @author yong
     * @date  2025/04/07 19:46
     */
    @Operation(summary = "编辑采购应付款")
    @CommonLog("编辑采购应付款")
    @SaCheckPermission("/wms/financepaying/edit")
    @PostMapping("/wms/financepaying/edit")
    public CommonResult<String> edit(@RequestBody @Valid FinancePayingEditParam financePayingEditParam) {
        financePayingService.edit(financePayingEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除采购应付款
     *
     * @author yong
     * @date  2025/04/07 19:46
     */
    @Operation(summary = "删除采购应付款")
    @CommonLog("删除采购应付款")
    @SaCheckPermission("/wms/financepaying/delete")
    @PostMapping("/wms/financepaying/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<FinancePayingIdParam> financePayingIdParamList) {
        financePayingService.delete(financePayingIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取采购应付款详情
     *
     * @author yong
     * @date  2025/04/07 19:46
     */
    @Operation(summary = "获取采购应付款详情")
    @SaCheckPermission("/wms/financepaying/detail")
    @GetMapping("/wms/financepaying/detail")
    public CommonResult<FinancePaying> detail(@Valid FinancePayingIdParam financePayingIdParam) {
        return CommonResult.data(financePayingService.detail(financePayingIdParam));
    }

}
