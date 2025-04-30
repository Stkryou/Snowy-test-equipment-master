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
package vip.xiaonuo.erp.modular.erpstockin.controller;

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
import vip.xiaonuo.erp.modular.erpstockin.entity.ErpStockIn;
import vip.xiaonuo.erp.modular.erpstockin.param.ErpStockInAddParam;
import vip.xiaonuo.erp.modular.erpstockin.param.ErpStockInEditParam;
import vip.xiaonuo.erp.modular.erpstockin.param.ErpStockInIdParam;
import vip.xiaonuo.erp.modular.erpstockin.param.ErpStockInPageParam;
import vip.xiaonuo.erp.modular.erpstockin.service.ErpStockInService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * ERP其他入库单表控制器
 *
 * @author zhangp
 * @date  2025/04/28 17:51
 */
@Tag(name = "ERP其他入库单表控制器")
@RestController
@Validated
public class ErpStockInController {

    @Resource
    private ErpStockInService erpStockInService;

    /**
     * 获取ERP其他入库单表分页
     *
     * @author zhangp
     * @date  2025/04/28 17:51
     */
    @Operation(summary = "获取ERP其他入库单表分页")
    @SaCheckPermission("/erp/erpstockin/page")
    @GetMapping("/erp/erpstockin/page")
    public CommonResult<Page<ErpStockIn>> page(ErpStockInPageParam erpStockInPageParam) {
        return CommonResult.data(erpStockInService.page(erpStockInPageParam));
    }

    /**
     * 添加ERP其他入库单表
     *
     * @author zhangp
     * @date  2025/04/28 17:51
     */
    @Operation(summary = "添加ERP其他入库单表")
    @CommonLog("添加ERP其他入库单表")
    @SaCheckPermission("/erp/erpstockin/add")
    @PostMapping("/erp/erpstockin/add")
    public CommonResult<String> add(@RequestBody @Valid ErpStockInAddParam erpStockInAddParam) {
        erpStockInService.add(erpStockInAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑ERP其他入库单表
     *
     * @author zhangp
     * @date  2025/04/28 17:51
     */
    @Operation(summary = "编辑ERP其他入库单表")
    @CommonLog("编辑ERP其他入库单表")
    @SaCheckPermission("/erp/erpstockin/edit")
    @PostMapping("/erp/erpstockin/edit")
    public CommonResult<String> edit(@RequestBody @Valid ErpStockInEditParam erpStockInEditParam) {
        erpStockInService.edit(erpStockInEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除ERP其他入库单表
     *
     * @author zhangp
     * @date  2025/04/28 17:51
     */
    @Operation(summary = "删除ERP其他入库单表")
    @CommonLog("删除ERP其他入库单表")
    @SaCheckPermission("/erp/erpstockin/delete")
    @PostMapping("/erp/erpstockin/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<ErpStockInIdParam> erpStockInIdParamList) {
        erpStockInService.delete(erpStockInIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取ERP其他入库单表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:51
     */
    @Operation(summary = "获取ERP其他入库单表详情")
    @SaCheckPermission("/erp/erpstockin/detail")
    @GetMapping("/erp/erpstockin/detail")
    public CommonResult<ErpStockIn> detail(@Valid ErpStockInIdParam erpStockInIdParam) {
        return CommonResult.data(erpStockInService.detail(erpStockInIdParam));
    }

}
