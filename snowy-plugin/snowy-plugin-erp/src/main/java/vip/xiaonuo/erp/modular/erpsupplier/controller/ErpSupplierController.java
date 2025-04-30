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
package vip.xiaonuo.erp.modular.erpsupplier.controller;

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
import vip.xiaonuo.erp.modular.erpsupplier.entity.ErpSupplier;
import vip.xiaonuo.erp.modular.erpsupplier.param.ErpSupplierAddParam;
import vip.xiaonuo.erp.modular.erpsupplier.param.ErpSupplierEditParam;
import vip.xiaonuo.erp.modular.erpsupplier.param.ErpSupplierIdParam;
import vip.xiaonuo.erp.modular.erpsupplier.param.ErpSupplierPageParam;
import vip.xiaonuo.erp.modular.erpsupplier.service.ErpSupplierService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * EPR供应商管理表控制器
 *
 * @author zhangp
 * @date  2025/04/28 17:53
 */
@Tag(name = "EPR供应商管理表控制器")
@RestController
@Validated
public class ErpSupplierController {

    @Resource
    private ErpSupplierService erpSupplierService;

    /**
     * 获取EPR供应商管理表分页
     *
     * @author zhangp
     * @date  2025/04/28 17:53
     */
    @Operation(summary = "获取EPR供应商管理表分页")
    @SaCheckPermission("/erp/erpsupplier/page")
    @GetMapping("/erp/erpsupplier/page")
    public CommonResult<Page<ErpSupplier>> page(ErpSupplierPageParam erpSupplierPageParam) {
        return CommonResult.data(erpSupplierService.page(erpSupplierPageParam));
    }

    /**
     * 添加EPR供应商管理表
     *
     * @author zhangp
     * @date  2025/04/28 17:53
     */
    @Operation(summary = "添加EPR供应商管理表")
    @CommonLog("添加EPR供应商管理表")
    @SaCheckPermission("/erp/erpsupplier/add")
    @PostMapping("/erp/erpsupplier/add")
    public CommonResult<String> add(@RequestBody @Valid ErpSupplierAddParam erpSupplierAddParam) {
        erpSupplierService.add(erpSupplierAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑EPR供应商管理表
     *
     * @author zhangp
     * @date  2025/04/28 17:53
     */
    @Operation(summary = "编辑EPR供应商管理表")
    @CommonLog("编辑EPR供应商管理表")
    @SaCheckPermission("/erp/erpsupplier/edit")
    @PostMapping("/erp/erpsupplier/edit")
    public CommonResult<String> edit(@RequestBody @Valid ErpSupplierEditParam erpSupplierEditParam) {
        erpSupplierService.edit(erpSupplierEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除EPR供应商管理表
     *
     * @author zhangp
     * @date  2025/04/28 17:53
     */
    @Operation(summary = "删除EPR供应商管理表")
    @CommonLog("删除EPR供应商管理表")
    @SaCheckPermission("/erp/erpsupplier/delete")
    @PostMapping("/erp/erpsupplier/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<ErpSupplierIdParam> erpSupplierIdParamList) {
        erpSupplierService.delete(erpSupplierIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取EPR供应商管理表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:53
     */
    @Operation(summary = "获取EPR供应商管理表详情")
    @SaCheckPermission("/erp/erpsupplier/detail")
    @GetMapping("/erp/erpsupplier/detail")
    public CommonResult<ErpSupplier> detail(@Valid ErpSupplierIdParam erpSupplierIdParam) {
        return CommonResult.data(erpSupplierService.detail(erpSupplierIdParam));
    }

}
