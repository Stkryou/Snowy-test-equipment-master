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
package vip.xiaonuo.srm.modular.supplier.controller;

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
import vip.xiaonuo.srm.modular.supplier.entity.SrmSupplier;
import vip.xiaonuo.srm.modular.supplier.param.SrmSupplierAddParam;
import vip.xiaonuo.srm.modular.supplier.param.SrmSupplierEditParam;
import vip.xiaonuo.srm.modular.supplier.param.SrmSupplierIdParam;
import vip.xiaonuo.srm.modular.supplier.param.SrmSupplierPageParam;
import vip.xiaonuo.srm.modular.supplier.service.SrmSupplierService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 供应商信息控制器
 *
 * @author qf
 * @date  2025/02/23 11:40
 */
@Tag(name = "供应商信息控制器")
@RestController
@Validated
public class SrmSupplierController {

    @Resource
    private SrmSupplierService srmSupplierService;

    /**
     * 获取供应商信息分页
     *
     * @author qf
     * @date  2025/02/23 11:40
     */
    @Operation(summary = "获取供应商信息分页")
    @SaCheckPermission("/srm/supplier/page")
    @GetMapping("/srm/supplier/page")
    public CommonResult<Page<SrmSupplier>> page(SrmSupplierPageParam srmSupplierPageParam) {
        return CommonResult.data(srmSupplierService.page(srmSupplierPageParam));
    }

    /**
     * 添加供应商信息
     *
     * @author qf
     * @date  2025/02/23 11:40
     */
    @Operation(summary = "添加供应商信息")
    @CommonLog("添加供应商信息")
    @SaCheckPermission("/srm/supplier/add")
    @PostMapping("/srm/supplier/add")
    public CommonResult<String> add(@RequestBody @Valid SrmSupplierAddParam srmSupplierAddParam) {
        srmSupplierService.add(srmSupplierAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑供应商信息
     *
     * @author qf
     * @date  2025/02/23 11:40
     */
    @Operation(summary = "编辑供应商信息")
    @CommonLog("编辑供应商信息")
    @SaCheckPermission("/srm/supplier/edit")
    @PostMapping("/srm/supplier/edit")
    public CommonResult<String> edit(@RequestBody @Valid SrmSupplierEditParam srmSupplierEditParam) {
        srmSupplierService.edit(srmSupplierEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除供应商信息
     *
     * @author qf
     * @date  2025/02/23 11:40
     */
    @Operation(summary = "删除供应商信息")
    @CommonLog("删除供应商信息")
    @SaCheckPermission("/srm/supplier/delete")
    @PostMapping("/srm/supplier/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<SrmSupplierIdParam> srmSupplierIdParamList) {
        srmSupplierService.delete(srmSupplierIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取供应商信息详情
     *
     * @author qf
     * @date  2025/02/23 11:40
     */
    @Operation(summary = "获取供应商信息详情")
    @SaCheckPermission("/srm/supplier/detail")
    @GetMapping("/srm/supplier/detail")
    public CommonResult<SrmSupplier> detail(@Valid SrmSupplierIdParam srmSupplierIdParam) {
        return CommonResult.data(srmSupplierService.detail(srmSupplierIdParam));
    }

    /**
     * 获取供应商信息列表
     *
     * @author qf
     * @date  2025/02/23 11:40
     */
    @Operation(summary = "获取供应商信息分页")
    @SaCheckPermission("/srm/supplier/list")
    @GetMapping("/srm/supplier/list")
    public CommonResult<List<SrmSupplier>> list(SrmSupplierPageParam srmSupplierPageParam) {
        return CommonResult.data(srmSupplierService.list(srmSupplierPageParam));
    }
}
