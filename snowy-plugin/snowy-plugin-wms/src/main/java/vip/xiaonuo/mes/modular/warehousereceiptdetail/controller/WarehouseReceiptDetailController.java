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
package vip.xiaonuo.mes.modular.warehousereceiptdetail.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.mes.modular.warehousereceiptdetail.entity.WarehouseReceiptDetail;
import vip.xiaonuo.mes.modular.warehousereceiptdetail.param.WarehouseReceiptDetailAddParam;
import vip.xiaonuo.mes.modular.warehousereceiptdetail.param.WarehouseReceiptDetailEditParam;
import vip.xiaonuo.mes.modular.warehousereceiptdetail.param.WarehouseReceiptDetailIdParam;
import vip.xiaonuo.mes.modular.warehousereceiptdetail.param.WarehouseReceiptDetailPageParam;
import vip.xiaonuo.mes.modular.warehousereceiptdetail.service.WarehouseReceiptDetailService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 入库单明细表控制器
 *
 * @author yong
 * @date  2025/02/22 13:36
 */
@Tag(name = "入库单明细表控制器")
@RestController
@Validated
public class WarehouseReceiptDetailController {

    @Resource
    private WarehouseReceiptDetailService warehouseReceiptDetailService;

    /**
     * 获取入库单明细表分页
     *
     * @author yong
     * @date  2025/02/22 13:36
     */
    @Operation(summary = "获取入库单明细表分页")
    @SaCheckPermission("/wms/warehousereceiptdetail/page")
    @GetMapping("/wms/warehousereceiptdetail/page")
    public CommonResult<Page<WarehouseReceiptDetail>> page(WarehouseReceiptDetailPageParam warehouseReceiptDetailPageParam) {
        return CommonResult.data(warehouseReceiptDetailService.page(warehouseReceiptDetailPageParam));
    }

    /**
     * 添加入库单明细表
     *
     * @author yong
     * @date  2025/02/22 13:36
     */
    @Operation(summary = "添加入库单明细表")
    @CommonLog("添加入库单明细表")
    @SaCheckPermission("/wms/warehousereceiptdetail/add")
    @PostMapping("/wms/warehousereceiptdetail/add")
    public CommonResult<String> add(@RequestBody @Valid WarehouseReceiptDetailAddParam warehouseReceiptDetailAddParam) {
        warehouseReceiptDetailService.add(warehouseReceiptDetailAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑入库单明细表
     *
     * @author yong
     * @date  2025/02/22 13:36
     */
    @Operation(summary = "编辑入库单明细表")
    @CommonLog("编辑入库单明细表")
    @SaCheckPermission("/wms/warehousereceiptdetail/edit")
    @PostMapping("/wms/warehousereceiptdetail/edit")
    public CommonResult<String> edit(@RequestBody @Valid WarehouseReceiptDetailEditParam warehouseReceiptDetailEditParam) {
        warehouseReceiptDetailService.edit(warehouseReceiptDetailEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除入库单明细表
     *
     * @author yong
     * @date  2025/02/22 13:36
     */
    @Operation(summary = "删除入库单明细表")
    @CommonLog("删除入库单明细表")
    @SaCheckPermission("/wms/warehousereceiptdetail/delete")
    @PostMapping("/wms/warehousereceiptdetail/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<WarehouseReceiptDetailIdParam> warehouseReceiptDetailIdParamList) {
        warehouseReceiptDetailService.delete(warehouseReceiptDetailIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取入库单明细表详情
     *
     * @author yong
     * @date  2025/02/22 13:36
     */
    @Operation(summary = "获取入库单明细表详情")
    @SaCheckPermission("/wms/warehousereceiptdetail/detail")
    @GetMapping("/wms/warehousereceiptdetail/detail")
    public CommonResult<WarehouseReceiptDetail> detail(@Valid WarehouseReceiptDetailIdParam warehouseReceiptDetailIdParam) {
        return CommonResult.data(warehouseReceiptDetailService.detail(warehouseReceiptDetailIdParam));
    }

    /**
     * 通过入库单id获取入库单明细表详情
     *
     * @author yong
     * @date  2025/02/22 13:36
     */
    @Operation(summary = "通过入库单id获取入库单明细表详情")
    @SaCheckPermission("/wms/warehousereceiptdetail/getListByBillId")
    @GetMapping("/wms/warehousereceiptdetail/getListByBillId")
    public CommonResult<List<WarehouseReceiptDetail>> getListByBillId(@RequestParam String billId) {
        return CommonResult.data(warehouseReceiptDetailService.getListByBillId(billId));
    }

}
