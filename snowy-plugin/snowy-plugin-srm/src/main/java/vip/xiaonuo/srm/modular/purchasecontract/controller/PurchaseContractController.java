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
package vip.xiaonuo.srm.modular.purchasecontract.controller;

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
import vip.xiaonuo.srm.modular.purchasecontract.entity.PurchaseContract;
import vip.xiaonuo.srm.modular.purchasecontract.param.PurchaseContractAddParam;
import vip.xiaonuo.srm.modular.purchasecontract.param.PurchaseContractEditParam;
import vip.xiaonuo.srm.modular.purchasecontract.param.PurchaseContractIdParam;
import vip.xiaonuo.srm.modular.purchasecontract.param.PurchaseContractPageParam;
import vip.xiaonuo.srm.modular.purchasecontract.service.PurchaseContractService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 采购合同管理表控制器
 *
 * @author wsx
 * @date  2025/02/26 16:24
 */
@Tag(name = "采购合同管理表控制器")
@RestController
@Validated
public class PurchaseContractController {

    @Resource
    private PurchaseContractService purchaseContractService;

    /**
     * 获取采购合同管理表分页
     *
     * @author wsx
     * @date  2025/02/26 16:24
     */
    @Operation(summary = "获取采购合同管理表分页")
    @SaCheckPermission("/srm/purchasecontract/page")
    @GetMapping("/srm/purchasecontract/page")
    public CommonResult<Page<PurchaseContract>> page(PurchaseContractPageParam purchaseContractPageParam) {
        return CommonResult.data(purchaseContractService.page(purchaseContractPageParam));
    }

    /**
     * 添加采购合同管理表
     *
     * @author wsx
     * @date  2025/02/26 16:24
     */
    @Operation(summary = "添加采购合同管理表")
    @CommonLog("添加采购合同管理表")
    @SaCheckPermission("/srm/purchasecontract/add")
    @PostMapping("/srm/purchasecontract/add")
    public CommonResult<String> add(@RequestBody @Valid PurchaseContractAddParam purchaseContractAddParam) {
        purchaseContractService.add(purchaseContractAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑采购合同管理表
     *
     * @author wsx
     * @date  2025/02/26 16:24
     */
    @Operation(summary = "编辑采购合同管理表")
    @CommonLog("编辑采购合同管理表")
    @SaCheckPermission("/srm/purchasecontract/edit")
    @PostMapping("/srm/purchasecontract/edit")
    public CommonResult<String> edit(@RequestBody @Valid PurchaseContractEditParam purchaseContractEditParam) {
        purchaseContractService.edit(purchaseContractEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除采购合同管理表
     *
     * @author wsx
     * @date  2025/02/26 16:24
     */
    @Operation(summary = "删除采购合同管理表")
    @CommonLog("删除采购合同管理表")
    @SaCheckPermission("/srm/purchasecontract/delete")
    @PostMapping("/srm/purchasecontract/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<PurchaseContractIdParam> purchaseContractIdParamList) {
        purchaseContractService.delete(purchaseContractIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取采购合同管理表详情
     *
     * @author wsx
     * @date  2025/02/26 16:24
     */
    @Operation(summary = "获取采购合同管理表详情")
    @SaCheckPermission("/srm/purchasecontract/detail")
    @GetMapping("/srm/purchasecontract/detail")
    public CommonResult<PurchaseContract> detail(@Valid PurchaseContractIdParam purchaseContractIdParam) {
        return CommonResult.data(purchaseContractService.detail(purchaseContractIdParam));
    }

    /**
     * 获取采购合同管理表列表
     *
     * @author wsx
     * @date  2025/02/26 16:24
     */
    @Operation(summary = "获取采购合同管理表列表")
    @SaCheckPermission("/srm/purchasecontract/list")
    @GetMapping("/srm/purchasecontract/list")
    public CommonResult<List<PurchaseContract>> list(PurchaseContractPageParam purchaseContractPageParam) {
        return CommonResult.data(purchaseContractService.list(purchaseContractPageParam));
    }

}
