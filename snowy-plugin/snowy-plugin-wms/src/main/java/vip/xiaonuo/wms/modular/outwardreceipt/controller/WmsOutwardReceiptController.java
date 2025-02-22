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
package vip.xiaonuo.wms.modular.outwardreceipt.controller;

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
import vip.xiaonuo.wms.modular.outwardreceipt.entity.WmsOutwardReceipt;
import vip.xiaonuo.wms.modular.outwardreceipt.param.WmsOutwardReceiptAddParam;
import vip.xiaonuo.wms.modular.outwardreceipt.param.WmsOutwardReceiptEditParam;
import vip.xiaonuo.wms.modular.outwardreceipt.param.WmsOutwardReceiptIdParam;
import vip.xiaonuo.wms.modular.outwardreceipt.param.WmsOutwardReceiptPageParam;
import vip.xiaonuo.wms.modular.outwardreceipt.service.WmsOutwardReceiptService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 仓库管理-出库单控制器
 *
 * @author qf
 * @date  2025/02/22 09:35
 */
@Tag(name = "仓库管理-出库单控制器")
@RestController
@Validated
public class WmsOutwardReceiptController {

    @Resource
    private WmsOutwardReceiptService wmsOutwardReceiptService;

    /**
     * 获取仓库管理-出库单分页
     *
     * @author qf
     * @date  2025/02/22 09:35
     */
    @Operation(summary = "获取仓库管理-出库单分页")
    @SaCheckPermission("/wms/outwardreceipt/page")
    @GetMapping("/wms/outwardreceipt/page")
    public CommonResult<Page<WmsOutwardReceipt>> page(WmsOutwardReceiptPageParam wmsOutwardReceiptPageParam) {
        return CommonResult.data(wmsOutwardReceiptService.page(wmsOutwardReceiptPageParam));
    }

    /**
     * 添加仓库管理-出库单
     *
     * @author qf
     * @date  2025/02/22 09:35
     */
    @Operation(summary = "添加仓库管理-出库单")
    @CommonLog("添加仓库管理-出库单")
    @SaCheckPermission("/wms/outwardreceipt/add")
    @PostMapping("/wms/outwardreceipt/add")
    public CommonResult<String> add(@RequestBody @Valid WmsOutwardReceiptAddParam wmsOutwardReceiptAddParam) {
        wmsOutwardReceiptService.add(wmsOutwardReceiptAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑仓库管理-出库单
     *
     * @author qf
     * @date  2025/02/22 09:35
     */
    @Operation(summary = "编辑仓库管理-出库单")
    @CommonLog("编辑仓库管理-出库单")
    @SaCheckPermission("/wms/outwardreceipt/edit")
    @PostMapping("/wms/outwardreceipt/edit")
    public CommonResult<String> edit(@RequestBody @Valid WmsOutwardReceiptEditParam wmsOutwardReceiptEditParam) {
        wmsOutwardReceiptService.edit(wmsOutwardReceiptEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除仓库管理-出库单
     *
     * @author qf
     * @date  2025/02/22 09:35
     */
    @Operation(summary = "删除仓库管理-出库单")
    @CommonLog("删除仓库管理-出库单")
    @SaCheckPermission("/wms/outwardreceipt/delete")
    @PostMapping("/wms/outwardreceipt/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<WmsOutwardReceiptIdParam> wmsOutwardReceiptIdParamList) {
        wmsOutwardReceiptService.delete(wmsOutwardReceiptIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取仓库管理-出库单详情
     *
     * @author qf
     * @date  2025/02/22 09:35
     */
    @Operation(summary = "获取仓库管理-出库单详情")
    @SaCheckPermission("/wms/outwardreceipt/detail")
    @GetMapping("/wms/outwardreceipt/detail")
    public CommonResult<WmsOutwardReceipt> detail(@Valid WmsOutwardReceiptIdParam wmsOutwardReceiptIdParam) {
        return CommonResult.data(wmsOutwardReceiptService.detail(wmsOutwardReceiptIdParam));
    }

    /**
     * 出库单审核
     *
     * @author qf
     * @date  2025/02/22 09:33
     */
    @Operation(summary = "出库单审核")
    @SaCheckPermission("/wms/outwardreceipt/audit")
    @GetMapping("/wms/outwardreceipt/audit")
    public CommonResult<String> audit(String id) {
        wmsOutwardReceiptService.audit(id);
        return CommonResult.ok();
    }
}
