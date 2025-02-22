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
package vip.xiaonuo.srm.modular.suppliercertification.controller;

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
import vip.xiaonuo.srm.modular.suppliercertification.entity.SupplierCertification;
import vip.xiaonuo.srm.modular.suppliercertification.param.SupplierCertificationAddParam;
import vip.xiaonuo.srm.modular.suppliercertification.param.SupplierCertificationEditParam;
import vip.xiaonuo.srm.modular.suppliercertification.param.SupplierCertificationIdParam;
import vip.xiaonuo.srm.modular.suppliercertification.param.SupplierCertificationPageParam;
import vip.xiaonuo.srm.modular.suppliercertification.service.SupplierCertificationService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 供应商资质控制器
 *
 * @author yong
 * @date  2025/02/22 22:08
 */
@Tag(name = "供应商资质控制器")
@RestController
@Validated
public class SupplierCertificationController {

    @Resource
    private SupplierCertificationService supplierCertificationService;

    /**
     * 获取供应商资质分页
     *
     * @author yong
     * @date  2025/02/22 22:08
     */
    @Operation(summary = "获取供应商资质分页")
    @SaCheckPermission("/srm/suppliercertification/page")
    @GetMapping("/srm/suppliercertification/page")
    public CommonResult<Page<SupplierCertification>> page(SupplierCertificationPageParam supplierCertificationPageParam) {
        return CommonResult.data(supplierCertificationService.page(supplierCertificationPageParam));
    }

    /**
     * 添加供应商资质
     *
     * @author yong
     * @date  2025/02/22 22:08
     */
    @Operation(summary = "添加供应商资质")
    @CommonLog("添加供应商资质")
    @SaCheckPermission("/srm/suppliercertification/add")
    @PostMapping("/srm/suppliercertification/add")
    public CommonResult<String> add(@RequestBody @Valid SupplierCertificationAddParam supplierCertificationAddParam) {
        supplierCertificationService.add(supplierCertificationAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑供应商资质
     *
     * @author yong
     * @date  2025/02/22 22:08
     */
    @Operation(summary = "编辑供应商资质")
    @CommonLog("编辑供应商资质")
    @SaCheckPermission("/srm/suppliercertification/edit")
    @PostMapping("/srm/suppliercertification/edit")
    public CommonResult<String> edit(@RequestBody @Valid SupplierCertificationEditParam supplierCertificationEditParam) {
        supplierCertificationService.edit(supplierCertificationEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除供应商资质
     *
     * @author yong
     * @date  2025/02/22 22:08
     */
    @Operation(summary = "删除供应商资质")
    @CommonLog("删除供应商资质")
    @SaCheckPermission("/srm/suppliercertification/delete")
    @PostMapping("/srm/suppliercertification/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<SupplierCertificationIdParam> supplierCertificationIdParamList) {
        supplierCertificationService.delete(supplierCertificationIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取供应商资质详情
     *
     * @author yong
     * @date  2025/02/22 22:08
     */
    @Operation(summary = "获取供应商资质详情")
    @SaCheckPermission("/srm/suppliercertification/detail")
    @GetMapping("/srm/suppliercertification/detail")
    public CommonResult<SupplierCertification> detail(@Valid SupplierCertificationIdParam supplierCertificationIdParam) {
        return CommonResult.data(supplierCertificationService.detail(supplierCertificationIdParam));
    }

}
