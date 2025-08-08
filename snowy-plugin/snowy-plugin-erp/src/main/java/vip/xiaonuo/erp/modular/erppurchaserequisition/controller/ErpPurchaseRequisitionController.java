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
package vip.xiaonuo.erp.modular.erppurchaserequisition.controller;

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
import vip.xiaonuo.erp.modular.erppurchaserequisition.entity.ErpPurchaseRequisition;
import vip.xiaonuo.erp.modular.erppurchaserequisition.param.ErpPurchaseRequisitionAddParam;
import vip.xiaonuo.erp.modular.erppurchaserequisition.param.ErpPurchaseRequisitionEditParam;
import vip.xiaonuo.erp.modular.erppurchaserequisition.param.ErpPurchaseRequisitionIdParam;
import vip.xiaonuo.erp.modular.erppurchaserequisition.param.ErpPurchaseRequisitionPageParam;
import vip.xiaonuo.erp.modular.erppurchaserequisition.service.ErpPurchaseRequisitionService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * ERP采购申请表控制器
 *
 * @author zhangp
 * @date  2025/04/28 17:43
 */
@Tag(name = "ERP采购申请表控制器")
@RestController
@Validated
public class ErpPurchaseRequisitionController {

    @Resource
    private ErpPurchaseRequisitionService erpPurchaseRequisitionService;

    /**
     * 获取ERP采购申请表分页
     *
     * @author zhangp
     * @date  2025/04/28 17:43
     */
    @Operation(summary = "获取ERP采购申请表分页")
    @SaCheckPermission("/erp/erppurchaserequisition/page")
    @GetMapping("/erp/erppurchaserequisition/page")
    public CommonResult<Page<ErpPurchaseRequisition>> page(ErpPurchaseRequisitionPageParam erpPurchaseRequisitionPageParam) {
        return CommonResult.data(erpPurchaseRequisitionService.page(erpPurchaseRequisitionPageParam));
    }

    /**
     * 添加ERP采购申请表
     *
     * @author zhangp
     * @date  2025/04/28 17:43
     */
    @Operation(summary = "添加ERP采购申请表")
    @CommonLog("添加ERP采购申请表")
    @SaCheckPermission("/erp/erppurchaserequisition/add")
    @PostMapping("/erp/erppurchaserequisition/add")
    public CommonResult<String> add(@RequestBody @Valid ErpPurchaseRequisitionAddParam erpPurchaseRequisitionAddParam) {
        erpPurchaseRequisitionService.add(erpPurchaseRequisitionAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑ERP采购申请表
     *
     * @author zhangp
     * @date  2025/04/28 17:43
     */
    @Operation(summary = "编辑ERP采购申请表")
    @CommonLog("编辑ERP采购申请表")
    @SaCheckPermission("/erp/erppurchaserequisition/edit")
    @PostMapping("/erp/erppurchaserequisition/edit")
    public CommonResult<String> edit(@RequestBody @Valid ErpPurchaseRequisitionEditParam erpPurchaseRequisitionEditParam) {
        erpPurchaseRequisitionService.edit(erpPurchaseRequisitionEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除ERP采购申请表
     *
     * @author zhangp
     * @date  2025/04/28 17:43
     */
    @Operation(summary = "删除ERP采购申请表")
    @CommonLog("删除ERP采购申请表")
    @SaCheckPermission("/erp/erppurchaserequisition/delete")
    @PostMapping("/erp/erppurchaserequisition/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                               List<ErpPurchaseRequisitionIdParam> erpPurchaseRequisitionIdParamList) {
        erpPurchaseRequisitionService.delete(erpPurchaseRequisitionIdParamList);
        return CommonResult.ok();
    }

    @Operation(summary = "审核ERP采购申请表")
    @CommonLog("审核ERP采购申请表")
    @SaCheckPermission("/erp/erppurchaserequisition/review")
    @PostMapping("/erp/erppurchaserequisition/review")
    public CommonResult<String> review(@RequestBody @Valid
                                               ErpPurchaseRequisition erpPurchaseRequisitionIdreview) {
        erpPurchaseRequisitionService.review(erpPurchaseRequisitionIdreview);
        return CommonResult.ok();
    }

    /**
     * 获取ERP采购申请表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:43
     */
    @Operation(summary = "获取ERP采购申请表详情")
    @SaCheckPermission("/erp/erppurchaserequisition/detail")
    @GetMapping("/erp/erppurchaserequisition/detail")
    public CommonResult<ErpPurchaseRequisition> detail(@Valid ErpPurchaseRequisitionIdParam erpPurchaseRequisitionIdParam) {
        return CommonResult.data(erpPurchaseRequisitionService.detail(erpPurchaseRequisitionIdParam));
    }

}
