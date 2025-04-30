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
package vip.xiaonuo.erp.modular.erppurchasein.controller;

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
import vip.xiaonuo.erp.modular.erppurchasein.entity.ErpPurchaseIn;
import vip.xiaonuo.erp.modular.erppurchasein.param.ErpPurchaseInAddParam;
import vip.xiaonuo.erp.modular.erppurchasein.param.ErpPurchaseInEditParam;
import vip.xiaonuo.erp.modular.erppurchasein.param.ErpPurchaseInIdParam;
import vip.xiaonuo.erp.modular.erppurchasein.param.ErpPurchaseInPageParam;
import vip.xiaonuo.erp.modular.erppurchasein.service.ErpPurchaseInService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * ERP采购入库表控制器
 *
 * @author zhangp
 * @date  2025/04/28 17:41
 */
@Tag(name = "ERP采购入库表控制器")
@RestController
@Validated
public class ErpPurchaseInController {

    @Resource
    private ErpPurchaseInService erpPurchaseInService;

    /**
     * 获取ERP采购入库表分页
     *
     * @author zhangp
     * @date  2025/04/28 17:41
     */
    @Operation(summary = "获取ERP采购入库表分页")
    @SaCheckPermission("/erp/erppurchasein/page")
    @GetMapping("/erp/erppurchasein/page")
    public CommonResult<Page<ErpPurchaseIn>> page(ErpPurchaseInPageParam erpPurchaseInPageParam) {
        return CommonResult.data(erpPurchaseInService.page(erpPurchaseInPageParam));
    }

    /**
     * 添加ERP采购入库表
     *
     * @author zhangp
     * @date  2025/04/28 17:41
     */
    @Operation(summary = "添加ERP采购入库表")
    @CommonLog("添加ERP采购入库表")
    @SaCheckPermission("/erp/erppurchasein/add")
    @PostMapping("/erp/erppurchasein/add")
    public CommonResult<String> add(@RequestBody @Valid ErpPurchaseInAddParam erpPurchaseInAddParam) {
        erpPurchaseInService.add(erpPurchaseInAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑ERP采购入库表
     *
     * @author zhangp
     * @date  2025/04/28 17:41
     */
    @Operation(summary = "编辑ERP采购入库表")
    @CommonLog("编辑ERP采购入库表")
    @SaCheckPermission("/erp/erppurchasein/edit")
    @PostMapping("/erp/erppurchasein/edit")
    public CommonResult<String> edit(@RequestBody @Valid ErpPurchaseInEditParam erpPurchaseInEditParam) {
        erpPurchaseInService.edit(erpPurchaseInEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除ERP采购入库表
     *
     * @author zhangp
     * @date  2025/04/28 17:41
     */
    @Operation(summary = "删除ERP采购入库表")
    @CommonLog("删除ERP采购入库表")
    @SaCheckPermission("/erp/erppurchasein/delete")
    @PostMapping("/erp/erppurchasein/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<ErpPurchaseInIdParam> erpPurchaseInIdParamList) {
        erpPurchaseInService.delete(erpPurchaseInIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取ERP采购入库表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:41
     */
    @Operation(summary = "获取ERP采购入库表详情")
    @SaCheckPermission("/erp/erppurchasein/detail")
    @GetMapping("/erp/erppurchasein/detail")
    public CommonResult<ErpPurchaseIn> detail(@Valid ErpPurchaseInIdParam erpPurchaseInIdParam) {
        return CommonResult.data(erpPurchaseInService.detail(erpPurchaseInIdParam));
    }

}
