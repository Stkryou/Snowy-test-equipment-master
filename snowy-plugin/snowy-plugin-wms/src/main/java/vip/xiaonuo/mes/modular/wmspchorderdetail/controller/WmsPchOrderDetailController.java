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
package vip.xiaonuo.mes.modular.wmspchorderdetail.controller;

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
import vip.xiaonuo.mes.modular.wmspchorderdetail.entity.WmsPchOrderDetail;
import vip.xiaonuo.mes.modular.wmspchorderdetail.param.WmsPchOrderDetailAddParam;
import vip.xiaonuo.mes.modular.wmspchorderdetail.param.WmsPchOrderDetailEditParam;
import vip.xiaonuo.mes.modular.wmspchorderdetail.param.WmsPchOrderDetailIdParam;
import vip.xiaonuo.mes.modular.wmspchorderdetail.param.WmsPchOrderDetailPageParam;
import vip.xiaonuo.mes.modular.wmspchorderdetail.service.WmsPchOrderDetailService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 采购订单明细控制器
 *
 * @author yong
 * @date  2025/04/07 18:39
 */
@Tag(name = "采购订单明细控制器")
@RestController
@Validated
public class WmsPchOrderDetailController {

    @Resource
    private WmsPchOrderDetailService wmsPchOrderDetailService;

    /**
     * 获取采购订单明细分页
     *
     * @author yong
     * @date  2025/04/07 18:39
     */
    @Operation(summary = "获取采购订单明细分页")
    @SaCheckPermission("/wms/wmspchorderdetail/page")
    @GetMapping("/wms/wmspchorderdetail/page")
    public CommonResult<Page<WmsPchOrderDetail>> page(WmsPchOrderDetailPageParam wmsPchOrderDetailPageParam) {
        return CommonResult.data(wmsPchOrderDetailService.page(wmsPchOrderDetailPageParam));
    }

    /**
     * 添加采购订单明细
     *
     * @author yong
     * @date  2025/04/07 18:39
     */
    @Operation(summary = "添加采购订单明细")
    @CommonLog("添加采购订单明细")
    @SaCheckPermission("/wms/wmspchorderdetail/add")
    @PostMapping("/wms/wmspchorderdetail/add")
    public CommonResult<String> add(@RequestBody @Valid WmsPchOrderDetailAddParam wmsPchOrderDetailAddParam) {
        wmsPchOrderDetailService.add(wmsPchOrderDetailAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑采购订单明细
     *
     * @author yong
     * @date  2025/04/07 18:39
     */
    @Operation(summary = "编辑采购订单明细")
    @CommonLog("编辑采购订单明细")
    @SaCheckPermission("/wms/wmspchorderdetail/edit")
    @PostMapping("/wms/wmspchorderdetail/edit")
    public CommonResult<String> edit(@RequestBody @Valid WmsPchOrderDetailEditParam wmsPchOrderDetailEditParam) {
        wmsPchOrderDetailService.edit(wmsPchOrderDetailEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除采购订单明细
     *
     * @author yong
     * @date  2025/04/07 18:39
     */
    @Operation(summary = "删除采购订单明细")
    @CommonLog("删除采购订单明细")
    @SaCheckPermission("/wms/wmspchorderdetail/delete")
    @PostMapping("/wms/wmspchorderdetail/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<WmsPchOrderDetailIdParam> wmsPchOrderDetailIdParamList) {
        wmsPchOrderDetailService.delete(wmsPchOrderDetailIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取采购订单明细详情
     *
     * @author yong
     * @date  2025/04/07 18:39
     */
    @Operation(summary = "获取采购订单明细详情")
    @SaCheckPermission("/wms/wmspchorderdetail/detail")
    @GetMapping("/wms/wmspchorderdetail/detail")
    public CommonResult<WmsPchOrderDetail> detail(@Valid WmsPchOrderDetailIdParam wmsPchOrderDetailIdParam) {
        return CommonResult.data(wmsPchOrderDetailService.detail(wmsPchOrderDetailIdParam));
    }

    /**
     * 通过订单ID获取采购订单明细列表
     *
     * @author yong
     * @date  2025/04/07 18:39
     */
    @Operation(summary = "通过订单ID获取采购订单明细列表")
    @SaCheckPermission("/wms/wmspchorderdetail/getDetailByOrderId")
    @GetMapping("/wms/wmspchorderdetail/getDetailByOrderId")
    public CommonResult<List<WmsPchOrderDetail>> getDetailByOrderId(String orderId) {
        return CommonResult.data(wmsPchOrderDetailService.getDetailByOrderId(orderId));
    }
}
