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
package vip.xiaonuo.erp.modular.erpcustom.controller;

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
import vip.xiaonuo.erp.modular.erpcustom.entity.ErpCustom;
import vip.xiaonuo.erp.modular.erpcustom.param.ErpCustomAddParam;
import vip.xiaonuo.erp.modular.erpcustom.param.ErpCustomEditParam;
import vip.xiaonuo.erp.modular.erpcustom.param.ErpCustomIdParam;
import vip.xiaonuo.erp.modular.erpcustom.param.ErpCustomPageParam;
import vip.xiaonuo.erp.modular.erpcustom.service.ErpCustomService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * ERP客户表控制器
 *
 * @author zhangp
 * @date  2025/04/28 17:19
 */
@Tag(name = "ERP客户表控制器")
@RestController
@Validated
public class ErpCustomController {

    @Resource
    private ErpCustomService erpCustomService;

    /**
     * 获取ERP客户表分页
     *
     * @author zhangp
     * @date  2025/04/28 17:19
     */
    @Operation(summary = "获取ERP客户表分页")
    @SaCheckPermission("/erp/erpcustom/page")
    @GetMapping("/erp/erpcustom/page")
    public CommonResult<Page<ErpCustom>> page(ErpCustomPageParam erpCustomPageParam) {
        return CommonResult.data(erpCustomService.page(erpCustomPageParam));
    }

    /**
     * 添加ERP客户表
     *
     * @author zhangp
     * @date  2025/04/28 17:19
     */
    @Operation(summary = "添加ERP客户表")
    @CommonLog("添加ERP客户表")
    @SaCheckPermission("/erp/erpcustom/add")
    @PostMapping("/erp/erpcustom/add")
    public CommonResult<String> add(@RequestBody @Valid ErpCustomAddParam erpCustomAddParam) {
        erpCustomService.add(erpCustomAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑ERP客户表
     *
     * @author zhangp
     * @date  2025/04/28 17:19
     */
    @Operation(summary = "编辑ERP客户表")
    @CommonLog("编辑ERP客户表")
    @SaCheckPermission("/erp/erpcustom/edit")
    @PostMapping("/erp/erpcustom/edit")
    public CommonResult<String> edit(@RequestBody @Valid ErpCustomEditParam erpCustomEditParam) {
        erpCustomService.edit(erpCustomEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除ERP客户表
     *
     * @author zhangp
     * @date  2025/04/28 17:19
     */
    @Operation(summary = "删除ERP客户表")
    @CommonLog("删除ERP客户表")
    @SaCheckPermission("/erp/erpcustom/delete")
    @PostMapping("/erp/erpcustom/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<ErpCustomIdParam> erpCustomIdParamList) {
        erpCustomService.delete(erpCustomIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取ERP客户表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:19
     */
    @Operation(summary = "获取ERP客户表详情")
    @SaCheckPermission("/erp/erpcustom/detail")
    @GetMapping("/erp/erpcustom/detail")
    public CommonResult<ErpCustom> detail(@Valid ErpCustomIdParam erpCustomIdParam) {
        return CommonResult.data(erpCustomService.detail(erpCustomIdParam));
    }

    /**
     * 导入客户表
     */
    @Operation(summary = "导入客户表")
    @SaCheckPermission("/erp/erpcustom/import")
    @PostMapping("/erp/erpcustom/import")
    public CommonResult<JSONObject> importCustom(MultipartFile file) {
        return CommonResult.data(erpCustomService.importCustom(file));
    }

}
