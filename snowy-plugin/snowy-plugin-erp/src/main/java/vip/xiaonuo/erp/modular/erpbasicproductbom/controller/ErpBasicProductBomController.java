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
package vip.xiaonuo.erp.modular.erpbasicproductbom.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.erp.modular.erpbasicproductbom.entity.ErpBasicProductBom;
import vip.xiaonuo.erp.modular.erpbasicproductbom.param.ErpBasicProductBomAddParam;
import vip.xiaonuo.erp.modular.erpbasicproductbom.param.ErpBasicProductBomEditParam;
import vip.xiaonuo.erp.modular.erpbasicproductbom.param.ErpBasicProductBomIdParam;
import vip.xiaonuo.erp.modular.erpbasicproductbom.param.ErpBasicProductBomPageParam;
import vip.xiaonuo.erp.modular.erpbasicproductbom.service.ErpBasicProductBomService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * ERP基础数据产品BOM表控制器
 *
 * @author zhangp
 * @date  2025/04/28 17:16
 */
@Tag(name = "ERP基础数据产品BOM表控制器")
@RestController
@Validated
public class ErpBasicProductBomController {

    @Resource
    private ErpBasicProductBomService erpBasicProductBomService;

    /**
     * 获取ERP基础数据产品BOM表分页
     *
     * @author zhangp
     * @date  2025/04/28 17:16
     */
    @Operation(summary = "获取ERP基础数据产品BOM表分页")
    @SaCheckPermission("/erp/erpbasicproductbom/page")
    @GetMapping("/erp/erpbasicproductbom/page")
    public CommonResult<Page<ErpBasicProductBom>> page(ErpBasicProductBomPageParam erpBasicProductBomPageParam) {
        return CommonResult.data(erpBasicProductBomService.page(erpBasicProductBomPageParam));
    }

    /**
     * 添加ERP基础数据产品BOM表
     *
     * @author zhangp
     * @date  2025/04/28 17:16
     */
    @Operation(summary = "添加ERP基础数据产品BOM表")
    @CommonLog("添加ERP基础数据产品BOM表")
    @SaCheckPermission("/erp/erpbasicproductbom/add")
    @PostMapping("/erp/erpbasicproductbom/add")
    public CommonResult<String> add(@RequestBody @Valid ErpBasicProductBomAddParam erpBasicProductBomAddParam) {
        erpBasicProductBomService.add(erpBasicProductBomAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑ERP基础数据产品BOM表
     *
     * @author zhangp
     * @date  2025/04/28 17:16
     */
    @Operation(summary = "编辑ERP基础数据产品BOM表")
    @CommonLog("编辑ERP基础数据产品BOM表")
    @SaCheckPermission("/erp/erpbasicproductbom/edit")
    @PostMapping("/erp/erpbasicproductbom/edit")
    public CommonResult<String> edit(@RequestBody @Valid ErpBasicProductBomEditParam erpBasicProductBomEditParam) {
        erpBasicProductBomService.edit(erpBasicProductBomEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除ERP基础数据产品BOM表
     *
     * @author zhangp
     * @date  2025/04/28 17:16
     */
    @Operation(summary = "删除ERP基础数据产品BOM表")
    @CommonLog("删除ERP基础数据产品BOM表")
    @SaCheckPermission("/erp/erpbasicproductbom/delete")
    @PostMapping("/erp/erpbasicproductbom/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<ErpBasicProductBomIdParam> erpBasicProductBomIdParamList) {
        erpBasicProductBomService.delete(erpBasicProductBomIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取ERP基础数据产品BOM表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:16
     */
    @Operation(summary = "获取ERP基础数据产品BOM表详情")
    @SaCheckPermission("/erp/erpbasicproductbom/detail")
    @GetMapping("/erp/erpbasicproductbom/detail")
    public CommonResult<ErpBasicProductBom> detail(@Valid ErpBasicProductBomIdParam erpBasicProductBomIdParam) {
        return CommonResult.data(erpBasicProductBomService.detail(erpBasicProductBomIdParam));
    }

    /**
     * 导入Bom
     */
    @Operation(summary = "获取ERP基础数据产品BOM表详情")
    @SaCheckPermission("/erp/erpbasicproductbom/import")
    @PostMapping("/erp/erpbasicproductbom/import")
    public CommonResult<JSONObject> importBom(MultipartFile file) {
        return CommonResult.data(erpBasicProductBomService.importBom(file));
    }



}
