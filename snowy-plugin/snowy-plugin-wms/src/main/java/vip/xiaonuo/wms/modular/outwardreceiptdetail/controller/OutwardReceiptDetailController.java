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
package vip.xiaonuo.wms.modular.outwardreceiptdetail.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.wms.modular.outwardreceiptdetail.entity.OutwardReceiptDetail;
import vip.xiaonuo.wms.modular.outwardreceiptdetail.param.OutwardReceiptDetailAddParam;
import vip.xiaonuo.wms.modular.outwardreceiptdetail.param.OutwardReceiptDetailEditParam;
import vip.xiaonuo.wms.modular.outwardreceiptdetail.param.OutwardReceiptDetailIdParam;
import vip.xiaonuo.wms.modular.outwardreceiptdetail.param.OutwardReceiptDetailPageParam;
import vip.xiaonuo.wms.modular.outwardreceiptdetail.service.OutwardReceiptDetailService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 出库单明细控制器
 *
 * @author yong
 * @date  2025/02/22 16:01
 */
@Tag(name = "出库单明细控制器")
@RestController
@Validated
public class OutwardReceiptDetailController {

    @Resource
    private OutwardReceiptDetailService outwardReceiptDetailService;

    /**
     * 获取出库单明细分页
     *
     * @author yong
     * @date  2025/02/22 16:01
     */
    @Operation(summary = "获取出库单明细分页")
    @SaCheckPermission("/wms/outwardreceiptdetail/page")
    @GetMapping("/wms/outwardreceiptdetail/page")
    public CommonResult<Page<OutwardReceiptDetail>> page(OutwardReceiptDetailPageParam outwardReceiptDetailPageParam) {
        return CommonResult.data(outwardReceiptDetailService.page(outwardReceiptDetailPageParam));
    }

    /**
     * 添加出库单明细
     *
     * @author yong
     * @date  2025/02/22 16:01
     */
    @Operation(summary = "添加出库单明细")
    @CommonLog("添加出库单明细")
    @SaCheckPermission("/wms/outwardreceiptdetail/add")
    @PostMapping("/wms/outwardreceiptdetail/add")
    public CommonResult<String> add(@RequestBody @Valid OutwardReceiptDetailAddParam outwardReceiptDetailAddParam) {
        outwardReceiptDetailService.add(outwardReceiptDetailAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑出库单明细
     *
     * @author yong
     * @date  2025/02/22 16:01
     */
    @Operation(summary = "编辑出库单明细")
    @CommonLog("编辑出库单明细")
    @SaCheckPermission("/wms/outwardreceiptdetail/edit")
    @PostMapping("/wms/outwardreceiptdetail/edit")
    public CommonResult<String> edit(@RequestBody @Valid OutwardReceiptDetailEditParam outwardReceiptDetailEditParam) {
        outwardReceiptDetailService.edit(outwardReceiptDetailEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除出库单明细
     *
     * @author yong
     * @date  2025/02/22 16:01
     */
    @Operation(summary = "删除出库单明细")
    @CommonLog("删除出库单明细")
    @SaCheckPermission("/wms/outwardreceiptdetail/delete")
    @PostMapping("/wms/outwardreceiptdetail/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<OutwardReceiptDetailIdParam> outwardReceiptDetailIdParamList) {
        outwardReceiptDetailService.delete(outwardReceiptDetailIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取出库单明细详情
     *
     * @author yong
     * @date  2025/02/22 16:01
     */
    @Operation(summary = "获取出库单明细详情")
    @SaCheckPermission("/wms/outwardreceiptdetail/detail")
    @GetMapping("/wms/outwardreceiptdetail/detail")
    public CommonResult<OutwardReceiptDetail> detail(@Valid OutwardReceiptDetailIdParam outwardReceiptDetailIdParam) {
        return CommonResult.data(outwardReceiptDetailService.detail(outwardReceiptDetailIdParam));
    }

    /**
     * 根据出库单id获取出库单明细详情
     *
     * @author yong
     * @date  2025/02/22 16:01
     */
    @Operation(summary = "根据出库单id获取出库单明细详情")
    @SaCheckPermission("/wms/outwardreceiptdetail/getListByBillId")
    @GetMapping("/wms/outwardreceiptdetail/getListByBillId")
    public CommonResult<List<OutwardReceiptDetail>> getListByBillId(@RequestParam String billId) {
        return CommonResult.data(outwardReceiptDetailService.getListByBillId(billId));
    }

}
