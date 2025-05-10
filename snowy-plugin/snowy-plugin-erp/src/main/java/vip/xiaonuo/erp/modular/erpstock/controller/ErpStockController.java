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
package vip.xiaonuo.erp.modular.erpstock.controller;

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
import vip.xiaonuo.erp.modular.erpstock.entity.ErpStock;
import vip.xiaonuo.erp.modular.erpstock.param.ErpStockAddParam;
import vip.xiaonuo.erp.modular.erpstock.param.ErpStockEditParam;
import vip.xiaonuo.erp.modular.erpstock.param.ErpStockIdParam;
import vip.xiaonuo.erp.modular.erpstock.param.ErpStockPageParam;
import vip.xiaonuo.erp.modular.erpstock.service.ErpStockService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * ERP产品库存表控制器
 *
 * @author zhangp
 * @date  2025/04/28 17:49
 */
@Tag(name = "ERP产品库存表控制器")
@RestController
@Validated
public class ErpStockController {

    @Resource
    private ErpStockService erpStockService;

    /**
     * 获取ERP产品库存表分页
     *
     * @author zhangp
     * @date  2025/04/28 17:49
     */
    @Operation(summary = "获取ERP产品库存表分页")
    @SaCheckPermission("/erp/erpstock/page")
    @GetMapping("/erp/erpstock/page")
    public CommonResult<Page<ErpStock>> page(ErpStockPageParam erpStockPageParam) {
        return CommonResult.data(erpStockService.page(erpStockPageParam));
    }

    /**
     * 添加ERP产品库存表
     *
     * @author zhangp
     * @date  2025/04/28 17:49
     */
    @Operation(summary = "添加ERP产品库存表")
    @CommonLog("添加ERP产品库存表")
    @SaCheckPermission("/erp/erpstock/add")
    @PostMapping("/erp/erpstock/add")
    public CommonResult<String> add(@RequestBody @Valid ErpStockAddParam erpStockAddParam) {
        erpStockService.add(erpStockAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑ERP产品库存表
     *
     * @author zhangp
     * @date  2025/04/28 17:49
     */
    @Operation(summary = "编辑ERP产品库存表")
    @CommonLog("编辑ERP产品库存表")
    @SaCheckPermission("/erp/erpstock/edit")
    @PostMapping("/erp/erpstock/edit")
    public CommonResult<String> edit(@RequestBody @Valid ErpStockEditParam erpStockEditParam) {
        erpStockService.edit(erpStockEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除ERP产品库存表
     *
     * @author zhangp
     * @date  2025/04/28 17:49
     */
    @Operation(summary = "删除ERP产品库存表")
    @CommonLog("删除ERP产品库存表")
    @SaCheckPermission("/erp/erpstock/delete")
    @PostMapping("/erp/erpstock/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<ErpStockIdParam> erpStockIdParamList) {
        erpStockService.delete(erpStockIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取ERP产品库存表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:49
     */
    @Operation(summary = "获取ERP产品库存表详情")
    @SaCheckPermission("/erp/erpstock/detail")
    @GetMapping("/erp/erpstock/detail")
    public CommonResult<ErpStock> detail(@Valid ErpStockIdParam erpStockIdParam) {
        return CommonResult.data(erpStockService.detail(erpStockIdParam));
    }

    /**
     * 导入仓库表
     */
    @Operation(summary = "ERP导入仓库表")
    @SaCheckPermission("/erp/erpstock/import")
    @PostMapping("/erp/erpstock/import")
    public CommonResult<JSONObject> importStock(MultipartFile file) {
        return CommonResult.data(erpStockService.importStock(file));
    }

    /**
     * Erp仓库列表
     */
    @Operation(summary = "ERP仓库列表")
    @SaCheckPermission("/erp/erpstock/list")
    @GetMapping("/erp/erpstock/list")
    public CommonResult<List<ErpStock>> erpStockList() {
        return CommonResult.data(erpStockService.erpStockList());
    }
}
