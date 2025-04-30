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
package vip.xiaonuo.erp.modular.erpsaleout.controller;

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
import vip.xiaonuo.erp.modular.erpsaleout.entity.ErpSaleOut;
import vip.xiaonuo.erp.modular.erpsaleout.param.ErpSaleOutAddParam;
import vip.xiaonuo.erp.modular.erpsaleout.param.ErpSaleOutEditParam;
import vip.xiaonuo.erp.modular.erpsaleout.param.ErpSaleOutIdParam;
import vip.xiaonuo.erp.modular.erpsaleout.param.ErpSaleOutPageParam;
import vip.xiaonuo.erp.modular.erpsaleout.service.ErpSaleOutService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * ERP销售出库表控制器
 *
 * @author zhangp
 * @date  2025/04/28 17:47
 */
@Tag(name = "ERP销售出库表控制器")
@RestController
@Validated
public class ErpSaleOutController {

    @Resource
    private ErpSaleOutService erpSaleOutService;

    /**
     * 获取ERP销售出库表分页
     *
     * @author zhangp
     * @date  2025/04/28 17:47
     */
    @Operation(summary = "获取ERP销售出库表分页")
    @SaCheckPermission("/erp/erpsaleout/page")
    @GetMapping("/erp/erpsaleout/page")
    public CommonResult<Page<ErpSaleOut>> page(ErpSaleOutPageParam erpSaleOutPageParam) {
        return CommonResult.data(erpSaleOutService.page(erpSaleOutPageParam));
    }

    /**
     * 添加ERP销售出库表
     *
     * @author zhangp
     * @date  2025/04/28 17:47
     */
    @Operation(summary = "添加ERP销售出库表")
    @CommonLog("添加ERP销售出库表")
    @SaCheckPermission("/erp/erpsaleout/add")
    @PostMapping("/erp/erpsaleout/add")
    public CommonResult<String> add(@RequestBody @Valid ErpSaleOutAddParam erpSaleOutAddParam) {
        erpSaleOutService.add(erpSaleOutAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑ERP销售出库表
     *
     * @author zhangp
     * @date  2025/04/28 17:47
     */
    @Operation(summary = "编辑ERP销售出库表")
    @CommonLog("编辑ERP销售出库表")
    @SaCheckPermission("/erp/erpsaleout/edit")
    @PostMapping("/erp/erpsaleout/edit")
    public CommonResult<String> edit(@RequestBody @Valid ErpSaleOutEditParam erpSaleOutEditParam) {
        erpSaleOutService.edit(erpSaleOutEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除ERP销售出库表
     *
     * @author zhangp
     * @date  2025/04/28 17:47
     */
    @Operation(summary = "删除ERP销售出库表")
    @CommonLog("删除ERP销售出库表")
    @SaCheckPermission("/erp/erpsaleout/delete")
    @PostMapping("/erp/erpsaleout/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<ErpSaleOutIdParam> erpSaleOutIdParamList) {
        erpSaleOutService.delete(erpSaleOutIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取ERP销售出库表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:47
     */
    @Operation(summary = "获取ERP销售出库表详情")
    @SaCheckPermission("/erp/erpsaleout/detail")
    @GetMapping("/erp/erpsaleout/detail")
    public CommonResult<ErpSaleOut> detail(@Valid ErpSaleOutIdParam erpSaleOutIdParam) {
        return CommonResult.data(erpSaleOutService.detail(erpSaleOutIdParam));
    }

}
