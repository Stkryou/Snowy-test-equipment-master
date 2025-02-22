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
package vip.xiaonuo.biz.modular.customers.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.customers.param.*;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.customers.entity.BizAfterSalesCustomers;
import vip.xiaonuo.biz.modular.customers.service.BizAfterSalesCustomersService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 售后管理-客户信息控制器
 *
 * @author yjy
 * @date  2025/02/20 18:36
 */
@Tag(name = "售后管理-客户信息控制器")
@RestController
@Validated
public class BizAfterSalesCustomersController {

    @Resource
    private BizAfterSalesCustomersService bizAfterSalesCustomersService;

    /**
     * 获取售后管理-客户信息分页
     *
     * @author yjy
     * @date  2025/02/20 18:36
     */
    @Operation(summary = "获取售后管理-客户信息分页")
    @SaCheckPermission("/biz/aftersalescustomers/page")
    @GetMapping("/biz/aftersalescustomers/page")
    public CommonResult<Page<BizAfterSalesCustomers>> page(BizAfterSalesCustomersPageParam bizAfterSalesCustomersPageParam) {
        return CommonResult.data(bizAfterSalesCustomersService.page(bizAfterSalesCustomersPageParam));
    }

    /**
     * 添加售后管理-客户信息
     *
     * @author yjy
     * @date  2025/02/20 18:36
     */
    @Operation(summary = "添加售后管理-客户信息")
    @CommonLog("添加售后管理-客户信息")
    @SaCheckPermission("/biz/aftersalescustomers/add")
    @PostMapping("/biz/aftersalescustomers/add")
    public CommonResult<String> add(@RequestBody @Valid BizAfterSalesCustomersAddParam bizAfterSalesCustomersAddParam) {
        bizAfterSalesCustomersService.add(bizAfterSalesCustomersAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑售后管理-客户信息
     *
     * @author yjy
     * @date  2025/02/20 18:36
     */
    @Operation(summary = "编辑售后管理-客户信息")
    @CommonLog("编辑售后管理-客户信息")
    @SaCheckPermission("/biz/aftersalescustomers/edit")
    @PostMapping("/biz/aftersalescustomers/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizAfterSalesCustomersEditParam bizAfterSalesCustomersEditParam) {
        bizAfterSalesCustomersService.edit(bizAfterSalesCustomersEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除售后管理-客户信息
     *
     * @author yjy
     * @date  2025/02/20 18:36
     */
    @Operation(summary = "删除售后管理-客户信息")
    @CommonLog("删除售后管理-客户信息")
    @SaCheckPermission("/biz/aftersalescustomers/delete")
    @PostMapping("/biz/aftersalescustomers/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizAfterSalesCustomersIdParam> bizAfterSalesCustomersIdParamList) {
        bizAfterSalesCustomersService.delete(bizAfterSalesCustomersIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取售后管理-客户信息详情
     *
     * @author yjy
     * @date  2025/02/20 18:36
     */
    @Operation(summary = "获取售后管理-客户信息详情")
    @SaCheckPermission("/biz/aftersalescustomers/detail")
    @GetMapping("/biz/aftersalescustomers/detail")
    public CommonResult<BizAfterSalesCustomers> detail(@Valid BizAfterSalesCustomersIdParam bizAfterSalesCustomersIdParam) {
        return CommonResult.data(bizAfterSalesCustomersService.detail(bizAfterSalesCustomersIdParam));
    }

    /**
     * 获取客户列表
     *
     * @author yjy
     * @date  2025/02/20 18:36
     */
    @Operation(summary = "获取售后管理-获取客户列表")
    @SaCheckPermission("/biz/aftersalescustomers/list")
    @GetMapping("/biz/aftersalescustomers/list")
    public CommonResult<List<BizAfterSalesCustomers>> list(BizAfterSalesCustomersListParam bizAfterSalesCustomersListParam){
        return CommonResult.data(bizAfterSalesCustomersService.list(bizAfterSalesCustomersListParam));
    }
}
