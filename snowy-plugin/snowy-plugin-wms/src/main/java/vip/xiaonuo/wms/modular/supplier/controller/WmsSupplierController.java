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
package vip.xiaonuo.wms.modular.supplier.controller;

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
import vip.xiaonuo.wms.modular.supplier.entity.WmsSupplier;
import vip.xiaonuo.wms.modular.supplier.param.WmsSupplierAddParam;
import vip.xiaonuo.wms.modular.supplier.param.WmsSupplierEditParam;
import vip.xiaonuo.wms.modular.supplier.param.WmsSupplierIdParam;
import vip.xiaonuo.wms.modular.supplier.param.WmsSupplierPageParam;
import vip.xiaonuo.wms.modular.supplier.service.WmsSupplierService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 仓库管理-供应商控制器
 *
 * @author yong
 * @date  2025/02/21 13:59
 */
@Tag(name = "仓库管理-供应商控制器")
@RestController
@Validated
public class WmsSupplierController {

    @Resource
    private WmsSupplierService wmsSupplierService;

    /**
     * 获取仓库管理-供应商分页
     *
     * @author yong
     * @date  2025/02/21 13:59
     */
    @Operation(summary = "获取仓库管理-供应商分页")
    @SaCheckPermission("/wms/supplier/page")
    @GetMapping("/wms/supplier/page")
    public CommonResult<Page<WmsSupplier>> page(WmsSupplierPageParam wmsSupplierPageParam) {
        return CommonResult.data(wmsSupplierService.page(wmsSupplierPageParam));
    }

    /**
     * 添加仓库管理-供应商
     *
     * @author yong
     * @date  2025/02/21 13:59
     */
    @Operation(summary = "添加仓库管理-供应商")
    @CommonLog("添加仓库管理-供应商")
    @SaCheckPermission("/wms/supplier/add")
    @PostMapping("/wms/supplier/add")
    public CommonResult<String> add(@RequestBody @Valid WmsSupplierAddParam wmsSupplierAddParam) {
        wmsSupplierService.add(wmsSupplierAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑仓库管理-供应商
     *
     * @author yong
     * @date  2025/02/21 13:59
     */
    @Operation(summary = "编辑仓库管理-供应商")
    @CommonLog("编辑仓库管理-供应商")
    @SaCheckPermission("/wms/supplier/edit")
    @PostMapping("/wms/supplier/edit")
    public CommonResult<String> edit(@RequestBody @Valid WmsSupplierEditParam wmsSupplierEditParam) {
        wmsSupplierService.edit(wmsSupplierEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除仓库管理-供应商
     *
     * @author yong
     * @date  2025/02/21 13:59
     */
    @Operation(summary = "删除仓库管理-供应商")
    @CommonLog("删除仓库管理-供应商")
    @SaCheckPermission("/wms/supplier/delete")
    @PostMapping("/wms/supplier/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<WmsSupplierIdParam> wmsSupplierIdParamList) {
        wmsSupplierService.delete(wmsSupplierIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取仓库管理-供应商详情
     *
     * @author yong
     * @date  2025/02/21 13:59
     */
    @Operation(summary = "获取仓库管理-供应商详情")
    @SaCheckPermission("/wms/supplier/detail")
    @GetMapping("/wms/supplier/detail")
    public CommonResult<WmsSupplier> detail(@Valid WmsSupplierIdParam wmsSupplierIdParam) {
        return CommonResult.data(wmsSupplierService.detail(wmsSupplierIdParam));
    }

    /**
     * 获取供应商列表
     *
     * @author yong
     * @date  2025/02/21 13:59
     */
    @Operation(summary = "获取供应商列表")
    @SaCheckPermission("/wms/supplier/list")
    @GetMapping("/wms/supplier/list")
    public CommonResult<List<WmsSupplier>> list() {
        return CommonResult.data(wmsSupplierService.list());
    }
}
