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
package vip.xiaonuo.erp.modular.erpbasicproduct.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.json.JSONObject;
//import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.erp.modular.erpbasicproduct.entity.ErpBasicProduct;
import vip.xiaonuo.erp.modular.erpbasicproduct.param.ErpBasicProductAddParam;
import vip.xiaonuo.erp.modular.erpbasicproduct.param.ErpBasicProductEditParam;
import vip.xiaonuo.erp.modular.erpbasicproduct.param.ErpBasicProductIdParam;
import vip.xiaonuo.erp.modular.erpbasicproduct.param.ErpBasicProductPageParam;
import vip.xiaonuo.erp.modular.erpbasicproduct.service.ErpBasicProductService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.io.IOException;
import java.util.List;

/**
 * ERP基础数据产品表控制器
 *
 * @author zhangp
 * @date  2025/04/28 17:13
 */
@Tag(name = "ERP基础数据产品表控制器")
@RestController
@Validated
public class ErpBasicProductController {

    @Resource
    private ErpBasicProductService erpBasicProductService;

    /**
     * 获取ERP基础数据产品表分页
     *
     * @author zhangp
     * @date  2025/04/28 17:13
     */
    @Operation(summary = "获取ERP基础数据产品表分页")
    @SaCheckPermission("/erp/erpbasicproduct/page")
    @GetMapping("/erp/erpbasicproduct/page")
    public CommonResult<Page<ErpBasicProduct>> page(ErpBasicProductPageParam erpBasicProductPageParam) {
        return CommonResult.data(erpBasicProductService.page(erpBasicProductPageParam));
    }

    /**
     * 添加ERP基础数据产品表
     *
     * @author zhangp
     * @date  2025/04/28 17:13
     */
    @Operation(summary = "添加ERP基础数据产品表")
    @CommonLog("添加ERP基础数据产品表")
    @SaCheckPermission("/erp/erpbasicproduct/add")
    @PostMapping("/erp/erpbasicproduct/add")
    public CommonResult<String> add(@RequestBody @Valid ErpBasicProductAddParam erpBasicProductAddParam) {
        erpBasicProductService.add(erpBasicProductAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑ERP基础数据产品表
     *
     * @author zhangp
     * @date  2025/04/28 17:13
     */
    @Operation(summary = "编辑ERP基础数据产品表")
    @CommonLog("编辑ERP基础数据产品表")
    @SaCheckPermission("/erp/erpbasicproduct/edit")
    @PostMapping("/erp/erpbasicproduct/edit")
    public CommonResult<String> edit(@RequestBody @Valid ErpBasicProductEditParam erpBasicProductEditParam) {
        erpBasicProductService.edit(erpBasicProductEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除ERP基础数据产品表
     *
     * @author zhangp
     * @date  2025/04/28 17:13
     */
    @Operation(summary = "删除ERP基础数据产品表")
    @CommonLog("删除ERP基础数据产品表")
    @SaCheckPermission("/erp/erpbasicproduct/delete")
    @PostMapping("/erp/erpbasicproduct/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<ErpBasicProductIdParam> erpBasicProductIdParamList) {
        erpBasicProductService.delete(erpBasicProductIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取ERP基础数据产品表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:13
     */
    @Operation(summary = "获取ERP基础数据产品表详情")
    @SaCheckPermission("/erp/erpbasicproduct/detail")
    @GetMapping("/erp/erpbasicproduct/detail")
    public CommonResult<ErpBasicProduct> detail(@Valid ErpBasicProductIdParam erpBasicProductIdParam) {
        return CommonResult.data(erpBasicProductService.detail(erpBasicProductIdParam));
    }

    /**
     * 导入ERP基础数据产品信息
     *
     * @author zhangp
     * @date  2025/04/28 17:13
     */
    @Operation(summary = "导入产品信息")
    @SaCheckPermission("/erp/erpbasicproduct/import")
    @PostMapping("/erp/erpbasicproduct/import")
    public CommonResult<JSONObject> importProduct(MultipartFile file) {
        return CommonResult.data(erpBasicProductService.importProduct(file));
    }

    /**
     * 导出ERP基础数据产品信息
     *
     * @author zhangp
     * @date  2025/04/28 17:13
     */
    @Operation(summary = "导入产品信息")
    @SaCheckPermission("/erp/erpbasicproduct/export")
    @GetMapping("/erp/erpbasicproduct/export")
    public void exportProduct(HttpServletResponse response) throws IOException {
        erpBasicProductService.exportProduct(response);
    }

    @Operation(summary = "获取产品属性分类信息")
    @SaCheckPermission("/erp/erpbasicproduct/getProductCategories")
    @GetMapping("/erp/erpbasicproduct/getProductCategories")
    public CommonResult<JSONObject> getProductCategories(){
        return CommonResult.data(erpBasicProductService.getProductCategories());
    }




}
