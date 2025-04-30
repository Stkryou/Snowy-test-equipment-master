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
package vip.xiaonuo.erp.modular.erpproductmaterialget.controller;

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
import vip.xiaonuo.erp.modular.erpproductmaterialget.entity.ErpProductMaterialGet;
import vip.xiaonuo.erp.modular.erpproductmaterialget.param.ErpProductMaterialGetAddParam;
import vip.xiaonuo.erp.modular.erpproductmaterialget.param.ErpProductMaterialGetEditParam;
import vip.xiaonuo.erp.modular.erpproductmaterialget.param.ErpProductMaterialGetIdParam;
import vip.xiaonuo.erp.modular.erpproductmaterialget.param.ErpProductMaterialGetPageParam;
import vip.xiaonuo.erp.modular.erpproductmaterialget.service.ErpProductMaterialGetService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * ERP生产管理生产领料表控制器
 *
 * @author zhangp
 * @date  2025/04/29 16:54
 */
@Tag(name = "ERP生产管理生产领料表控制器")
@RestController
@Validated
public class ErpProductMaterialGetController {

    @Resource
    private ErpProductMaterialGetService erpProductMaterialGetService;

    /**
     * 获取ERP生产管理生产领料表分页
     *
     * @author zhangp
     * @date  2025/04/29 16:54
     */
    @Operation(summary = "获取ERP生产管理生产领料表分页")
    @SaCheckPermission("/erp/erpproductmaterialget/page")
    @GetMapping("/erp/erpproductmaterialget/page")
    public CommonResult<Page<ErpProductMaterialGet>> page(ErpProductMaterialGetPageParam erpProductMaterialGetPageParam) {
        return CommonResult.data(erpProductMaterialGetService.page(erpProductMaterialGetPageParam));
    }

    /**
     * 添加ERP生产管理生产领料表
     *
     * @author zhangp
     * @date  2025/04/29 16:54
     */
    @Operation(summary = "添加ERP生产管理生产领料表")
    @CommonLog("添加ERP生产管理生产领料表")
    @SaCheckPermission("/erp/erpproductmaterialget/add")
    @PostMapping("/erp/erpproductmaterialget/add")
    public CommonResult<String> add(@RequestBody @Valid ErpProductMaterialGetAddParam erpProductMaterialGetAddParam) {
        erpProductMaterialGetService.add(erpProductMaterialGetAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑ERP生产管理生产领料表
     *
     * @author zhangp
     * @date  2025/04/29 16:54
     */
    @Operation(summary = "编辑ERP生产管理生产领料表")
    @CommonLog("编辑ERP生产管理生产领料表")
    @SaCheckPermission("/erp/erpproductmaterialget/edit")
    @PostMapping("/erp/erpproductmaterialget/edit")
    public CommonResult<String> edit(@RequestBody @Valid ErpProductMaterialGetEditParam erpProductMaterialGetEditParam) {
        erpProductMaterialGetService.edit(erpProductMaterialGetEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除ERP生产管理生产领料表
     *
     * @author zhangp
     * @date  2025/04/29 16:54
     */
    @Operation(summary = "删除ERP生产管理生产领料表")
    @CommonLog("删除ERP生产管理生产领料表")
    @SaCheckPermission("/erp/erpproductmaterialget/delete")
    @PostMapping("/erp/erpproductmaterialget/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<ErpProductMaterialGetIdParam> erpProductMaterialGetIdParamList) {
        erpProductMaterialGetService.delete(erpProductMaterialGetIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取ERP生产管理生产领料表详情
     *
     * @author zhangp
     * @date  2025/04/29 16:54
     */
    @Operation(summary = "获取ERP生产管理生产领料表详情")
    @SaCheckPermission("/erp/erpproductmaterialget/detail")
    @GetMapping("/erp/erpproductmaterialget/detail")
    public CommonResult<ErpProductMaterialGet> detail(@Valid ErpProductMaterialGetIdParam erpProductMaterialGetIdParam) {
        return CommonResult.data(erpProductMaterialGetService.detail(erpProductMaterialGetIdParam));
    }

}
