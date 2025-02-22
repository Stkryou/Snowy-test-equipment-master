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
package vip.xiaonuo.wms.modular.customer.controller;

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
import vip.xiaonuo.wms.modular.customer.entity.WmsCustomer;
import vip.xiaonuo.wms.modular.customer.param.WmsCustomerAddParam;
import vip.xiaonuo.wms.modular.customer.param.WmsCustomerEditParam;
import vip.xiaonuo.wms.modular.customer.param.WmsCustomerIdParam;
import vip.xiaonuo.wms.modular.customer.param.WmsCustomerPageParam;
import vip.xiaonuo.wms.modular.customer.service.WmsCustomerService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 仓库管理-客户控制器
 *
 * @author yong
 * @date  2025/02/21 14:01
 */
@Tag(name = "仓库管理-客户控制器")
@RestController
@Validated
public class WmsCustomerController {

    @Resource
    private WmsCustomerService wmsCustomerService;

    /**
     * 获取仓库管理-客户分页
     *
     * @author yong
     * @date  2025/02/21 14:01
     */
    @Operation(summary = "获取仓库管理-客户分页")
    @SaCheckPermission("/wms/customer/page")
    @GetMapping("/wms/customer/page")
    public CommonResult<Page<WmsCustomer>> page(WmsCustomerPageParam wmsCustomerPageParam) {
        return CommonResult.data(wmsCustomerService.page(wmsCustomerPageParam));
    }

    /**
     * 添加仓库管理-客户
     *
     * @author yong
     * @date  2025/02/21 14:01
     */
    @Operation(summary = "添加仓库管理-客户")
    @CommonLog("添加仓库管理-客户")
    @SaCheckPermission("/wms/customer/add")
    @PostMapping("/wms/customer/add")
    public CommonResult<String> add(@RequestBody @Valid WmsCustomerAddParam wmsCustomerAddParam) {
        wmsCustomerService.add(wmsCustomerAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑仓库管理-客户
     *
     * @author yong
     * @date  2025/02/21 14:01
     */
    @Operation(summary = "编辑仓库管理-客户")
    @CommonLog("编辑仓库管理-客户")
    @SaCheckPermission("/wms/customer/edit")
    @PostMapping("/wms/customer/edit")
    public CommonResult<String> edit(@RequestBody @Valid WmsCustomerEditParam wmsCustomerEditParam) {
        wmsCustomerService.edit(wmsCustomerEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除仓库管理-客户
     *
     * @author yong
     * @date  2025/02/21 14:01
     */
    @Operation(summary = "删除仓库管理-客户")
    @CommonLog("删除仓库管理-客户")
    @SaCheckPermission("/wms/customer/delete")
    @PostMapping("/wms/customer/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<WmsCustomerIdParam> wmsCustomerIdParamList) {
        wmsCustomerService.delete(wmsCustomerIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取仓库管理-客户详情
     *
     * @author yong
     * @date  2025/02/21 14:01
     */
    @Operation(summary = "获取仓库管理-客户详情")
    @SaCheckPermission("/wms/customer/detail")
    @GetMapping("/wms/customer/detail")
    public CommonResult<WmsCustomer> detail(@Valid WmsCustomerIdParam wmsCustomerIdParam) {
        return CommonResult.data(wmsCustomerService.detail(wmsCustomerIdParam));
    }

}
