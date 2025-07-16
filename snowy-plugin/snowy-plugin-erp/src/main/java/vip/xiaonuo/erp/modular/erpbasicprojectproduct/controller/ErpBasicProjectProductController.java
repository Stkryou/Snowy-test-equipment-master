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
package vip.xiaonuo.erp.modular.erpbasicprojectproduct.controller;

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
import vip.xiaonuo.erp.modular.erpbasicprojectproduct.entity.ErpBasicProjectProduct;
import vip.xiaonuo.erp.modular.erpbasicprojectproduct.param.ErpBasicProjectProductAddParam;
import vip.xiaonuo.erp.modular.erpbasicprojectproduct.param.ErpBasicProjectProductEditParam;
import vip.xiaonuo.erp.modular.erpbasicprojectproduct.param.ErpBasicProjectProductIdParam;
import vip.xiaonuo.erp.modular.erpbasicprojectproduct.param.ErpBasicProjectProductPageParam;
import vip.xiaonuo.erp.modular.erpbasicprojectproduct.service.ErpBasicProjectProductService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * ERP方案产品关联表控制器
 *
 * @author zhangp
 * @date  2025/07/09 16:11
 */
@Tag(name = "ERP方案产品关联表控制器")
@RestController
@Validated
public class ErpBasicProjectProductController {

    @Resource
    private ErpBasicProjectProductService erpBasicProjectProductService;

    /**
     * 获取ERP方案产品关联表分页
     *
     * @author zhangp
     * @date  2025/07/09 16:11
     */
    @Operation(summary = "获取ERP方案产品关联表分页")
    @SaCheckPermission("/erp/erpbasicprojectproduct/page")
    @GetMapping("/erp/erpbasicprojectproduct/page")
    public CommonResult<Page<ErpBasicProjectProduct>> page(ErpBasicProjectProductPageParam erpBasicProjectProductPageParam) {
        return CommonResult.data(erpBasicProjectProductService.page(erpBasicProjectProductPageParam));
    }

    /**
     * 添加ERP方案产品关联表
     *
     * @author zhangp
     * @date  2025/07/09 16:11
     */
    @Operation(summary = "添加ERP方案产品关联表")
    @CommonLog("添加ERP方案产品关联表")
    @SaCheckPermission("/erp/erpbasicprojectproduct/add")
    @PostMapping("/erp/erpbasicprojectproduct/add")
    public CommonResult<String> add(@RequestBody @Valid ErpBasicProjectProductAddParam erpBasicProjectProductAddParam) {
        erpBasicProjectProductService.add(erpBasicProjectProductAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑ERP方案产品关联表
     *
     * @author zhangp
     * @date  2025/07/09 16:11
     */
    @Operation(summary = "编辑ERP方案产品关联表")
    @CommonLog("编辑ERP方案产品关联表")
    @SaCheckPermission("/erp/erpbasicprojectproduct/edit")
    @PostMapping("/erp/erpbasicprojectproduct/edit")
    public CommonResult<String> edit(@RequestBody @Valid ErpBasicProjectProductEditParam erpBasicProjectProductEditParam) {
        erpBasicProjectProductService.edit(erpBasicProjectProductEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除ERP方案产品关联表
     *
     * @author zhangp
     * @date  2025/07/09 16:11
     */
    @Operation(summary = "删除ERP方案产品关联表")
    @CommonLog("删除ERP方案产品关联表")
    @SaCheckPermission("/erp/erpbasicprojectproduct/delete")
    @PostMapping("/erp/erpbasicprojectproduct/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<ErpBasicProjectProductIdParam> erpBasicProjectProductIdParamList) {
        erpBasicProjectProductService.delete(erpBasicProjectProductIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取ERP方案产品关联表详情
     *
     * @author zhangp
     * @date  2025/07/09 16:11
     */
    @Operation(summary = "获取ERP方案产品关联表详情")
    @SaCheckPermission("/erp/erpbasicprojectproduct/detail")
    @GetMapping("/erp/erpbasicprojectproduct/detail")
    public CommonResult<ErpBasicProjectProduct> detail(@Valid ErpBasicProjectProductIdParam erpBasicProjectProductIdParam) {
        return CommonResult.data(erpBasicProjectProductService.detail(erpBasicProjectProductIdParam));
    }

}
