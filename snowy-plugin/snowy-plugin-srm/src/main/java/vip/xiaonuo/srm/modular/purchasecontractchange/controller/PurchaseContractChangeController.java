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
package vip.xiaonuo.srm.modular.purchasecontractchange.controller;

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
import vip.xiaonuo.srm.modular.purchasecontractchange.entity.PurchaseContractChange;
import vip.xiaonuo.srm.modular.purchasecontractchange.param.PurchaseContractChangeAddParam;
import vip.xiaonuo.srm.modular.purchasecontractchange.param.PurchaseContractChangeEditParam;
import vip.xiaonuo.srm.modular.purchasecontractchange.param.PurchaseContractChangeIdParam;
import vip.xiaonuo.srm.modular.purchasecontractchange.param.PurchaseContractChangePageParam;
import vip.xiaonuo.srm.modular.purchasecontractchange.service.PurchaseContractChangeService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 采购合同变更管理表控制器
 *
 * @author wsx
 * @date  2025/02/26 16:43
 */
@Tag(name = "采购合同变更管理表控制器")
@RestController
@Validated
public class PurchaseContractChangeController {

    @Resource
    private PurchaseContractChangeService purchaseContractChangeService;

    /**
     * 获取采购合同变更管理表分页
     *
     * @author wsx
     * @date  2025/02/26 16:43
     */
    @Operation(summary = "获取采购合同变更管理表分页")
    @SaCheckPermission("/srm/purchasecontractchange/page")
    @GetMapping("/srm/purchasecontractchange/page")
    public CommonResult<Page<PurchaseContractChange>> page(PurchaseContractChangePageParam purchaseContractChangePageParam) {
        return CommonResult.data(purchaseContractChangeService.page(purchaseContractChangePageParam));
    }

    /**
     * 添加采购合同变更管理表
     *
     * @author wsx
     * @date  2025/02/26 16:43
     */
    @Operation(summary = "添加采购合同变更管理表")
    @CommonLog("添加采购合同变更管理表")
    @SaCheckPermission("/srm/purchasecontractchange/add")
    @PostMapping("/srm/purchasecontractchange/add")
    public CommonResult<String> add(@RequestBody @Valid PurchaseContractChangeAddParam purchaseContractChangeAddParam) {
        purchaseContractChangeService.add(purchaseContractChangeAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑采购合同变更管理表
     *
     * @author wsx
     * @date  2025/02/26 16:43
     */
    @Operation(summary = "编辑采购合同变更管理表")
    @CommonLog("编辑采购合同变更管理表")
    @SaCheckPermission("/srm/purchasecontractchange/edit")
    @PostMapping("/srm/purchasecontractchange/edit")
    public CommonResult<String> edit(@RequestBody @Valid PurchaseContractChangeEditParam purchaseContractChangeEditParam) {
        purchaseContractChangeService.edit(purchaseContractChangeEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除采购合同变更管理表
     *
     * @author wsx
     * @date  2025/02/26 16:43
     */
    @Operation(summary = "删除采购合同变更管理表")
    @CommonLog("删除采购合同变更管理表")
    @SaCheckPermission("/srm/purchasecontractchange/delete")
    @PostMapping("/srm/purchasecontractchange/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<PurchaseContractChangeIdParam> purchaseContractChangeIdParamList) {
        purchaseContractChangeService.delete(purchaseContractChangeIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取采购合同变更管理表详情
     *
     * @author wsx
     * @date  2025/02/26 16:43
     */
    @Operation(summary = "获取采购合同变更管理表详情")
    @SaCheckPermission("/srm/purchasecontractchange/detail")
    @GetMapping("/srm/purchasecontractchange/detail")
    public CommonResult<PurchaseContractChange> detail(@Valid PurchaseContractChangeIdParam purchaseContractChangeIdParam) {
        return CommonResult.data(purchaseContractChangeService.detail(purchaseContractChangeIdParam));
    }

}
