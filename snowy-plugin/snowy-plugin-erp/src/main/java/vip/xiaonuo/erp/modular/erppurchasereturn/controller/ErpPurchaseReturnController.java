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
package vip.xiaonuo.erp.modular.erppurchasereturn.controller;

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
import vip.xiaonuo.erp.modular.erppurchasereturn.entity.ErpPurchaseReturn;
import vip.xiaonuo.erp.modular.erppurchasereturn.param.ErpPurchaseReturnAddParam;
import vip.xiaonuo.erp.modular.erppurchasereturn.param.ErpPurchaseReturnEditParam;
import vip.xiaonuo.erp.modular.erppurchasereturn.param.ErpPurchaseReturnIdParam;
import vip.xiaonuo.erp.modular.erppurchasereturn.param.ErpPurchaseReturnPageParam;
import vip.xiaonuo.erp.modular.erppurchasereturn.service.ErpPurchaseReturnService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * ERP采购退货表控制器
 *
 * @author zhangp
 * @date  2025/04/28 17:45
 */
@Tag(name = "ERP采购退货表控制器")
@RestController
@Validated
public class ErpPurchaseReturnController {

    @Resource
    private ErpPurchaseReturnService erpPurchaseReturnService;

    /**
     * 获取ERP采购退货表分页
     *
     * @author zhangp
     * @date  2025/04/28 17:45
     */
    @Operation(summary = "获取ERP采购退货表分页")
    @SaCheckPermission("/erp/erppurchasereturn/page")
    @GetMapping("/erp/erppurchasereturn/page")
    public CommonResult<Page<ErpPurchaseReturn>> page(ErpPurchaseReturnPageParam erpPurchaseReturnPageParam) {
        return CommonResult.data(erpPurchaseReturnService.page(erpPurchaseReturnPageParam));
    }

    /**
     * 添加ERP采购退货表
     *
     * @author zhangp
     * @date  2025/04/28 17:45
     */
    @Operation(summary = "添加ERP采购退货表")
    @CommonLog("添加ERP采购退货表")
    @SaCheckPermission("/erp/erppurchasereturn/add")
    @PostMapping("/erp/erppurchasereturn/add")
    public CommonResult<String> add(@RequestBody @Valid ErpPurchaseReturnAddParam erpPurchaseReturnAddParam) {
        erpPurchaseReturnService.add(erpPurchaseReturnAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑ERP采购退货表
     *
     * @author zhangp
     * @date  2025/04/28 17:45
     */
    @Operation(summary = "编辑ERP采购退货表")
    @CommonLog("编辑ERP采购退货表")
    @SaCheckPermission("/erp/erppurchasereturn/edit")
    @PostMapping("/erp/erppurchasereturn/edit")
    public CommonResult<String> edit(@RequestBody @Valid ErpPurchaseReturnEditParam erpPurchaseReturnEditParam) {
        erpPurchaseReturnService.edit(erpPurchaseReturnEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除ERP采购退货表
     *
     * @author zhangp
     * @date  2025/04/28 17:45
     */
    @Operation(summary = "删除ERP采购退货表")
    @CommonLog("删除ERP采购退货表")
    @SaCheckPermission("/erp/erppurchasereturn/delete")
    @PostMapping("/erp/erppurchasereturn/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<ErpPurchaseReturnIdParam> erpPurchaseReturnIdParamList) {
        erpPurchaseReturnService.delete(erpPurchaseReturnIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取ERP采购退货表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:45
     */
    @Operation(summary = "获取ERP采购退货表详情")
    @SaCheckPermission("/erp/erppurchasereturn/detail")
    @GetMapping("/erp/erppurchasereturn/detail")
    public CommonResult<ErpPurchaseReturn> detail(@Valid ErpPurchaseReturnIdParam erpPurchaseReturnIdParam) {
        return CommonResult.data(erpPurchaseReturnService.detail(erpPurchaseReturnIdParam));
    }

}
