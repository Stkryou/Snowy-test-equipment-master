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
package vip.xiaonuo.erp.modular.erpstockmove.controller;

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
import vip.xiaonuo.erp.modular.erpstockmove.entity.ErpStockMove;
import vip.xiaonuo.erp.modular.erpstockmove.param.ErpStockMoveAddParam;
import vip.xiaonuo.erp.modular.erpstockmove.param.ErpStockMoveEditParam;
import vip.xiaonuo.erp.modular.erpstockmove.param.ErpStockMoveIdParam;
import vip.xiaonuo.erp.modular.erpstockmove.param.ErpStockMovePageParam;
import vip.xiaonuo.erp.modular.erpstockmove.service.ErpStockMoveService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * ERP库存调拨单表控制器
 *
 * @author zhangp
 * @date  2025/04/28 17:52
 */
@Tag(name = "ERP库存调拨单表控制器")
@RestController
@Validated
public class ErpStockMoveController {

    @Resource
    private ErpStockMoveService erpStockMoveService;

    /**
     * 获取ERP库存调拨单表分页
     *
     * @author zhangp
     * @date  2025/04/28 17:52
     */
    @Operation(summary = "获取ERP库存调拨单表分页")
    @SaCheckPermission("/erp/erpstockmove/page")
    @GetMapping("/erp/erpstockmove/page")
    public CommonResult<Page<ErpStockMove>> page(ErpStockMovePageParam erpStockMovePageParam) {
        return CommonResult.data(erpStockMoveService.page(erpStockMovePageParam));
    }

    /**
     * 添加ERP库存调拨单表
     *
     * @author zhangp
     * @date  2025/04/28 17:52
     */
    @Operation(summary = "添加ERP库存调拨单表")
    @CommonLog("添加ERP库存调拨单表")
    @SaCheckPermission("/erp/erpstockmove/add")
    @PostMapping("/erp/erpstockmove/add")
    public CommonResult<String> add(@RequestBody @Valid ErpStockMoveAddParam erpStockMoveAddParam) {
        erpStockMoveService.add(erpStockMoveAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑ERP库存调拨单表
     *
     * @author zhangp
     * @date  2025/04/28 17:52
     */
    @Operation(summary = "编辑ERP库存调拨单表")
    @CommonLog("编辑ERP库存调拨单表")
    @SaCheckPermission("/erp/erpstockmove/edit")
    @PostMapping("/erp/erpstockmove/edit")
    public CommonResult<String> edit(@RequestBody @Valid ErpStockMoveEditParam erpStockMoveEditParam) {
        erpStockMoveService.edit(erpStockMoveEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除ERP库存调拨单表
     *
     * @author zhangp
     * @date  2025/04/28 17:52
     */
    @Operation(summary = "删除ERP库存调拨单表")
    @CommonLog("删除ERP库存调拨单表")
    @SaCheckPermission("/erp/erpstockmove/delete")
    @PostMapping("/erp/erpstockmove/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<ErpStockMoveIdParam> erpStockMoveIdParamList) {
        erpStockMoveService.delete(erpStockMoveIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取ERP库存调拨单表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:52
     */
    @Operation(summary = "获取ERP库存调拨单表详情")
    @SaCheckPermission("/erp/erpstockmove/detail")
    @GetMapping("/erp/erpstockmove/detail")
    public CommonResult<ErpStockMove> detail(@Valid ErpStockMoveIdParam erpStockMoveIdParam) {
        return CommonResult.data(erpStockMoveService.detail(erpStockMoveIdParam));
    }

}
