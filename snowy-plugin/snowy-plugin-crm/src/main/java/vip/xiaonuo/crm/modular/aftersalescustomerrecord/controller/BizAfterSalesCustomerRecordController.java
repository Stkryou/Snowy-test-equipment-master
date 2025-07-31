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
package vip.xiaonuo.crm.modular.aftersalescustomerrecord.controller;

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
import vip.xiaonuo.crm.modular.aftersalescustomerrecord.entity.BizAfterSalesCustomerRecord;
import vip.xiaonuo.crm.modular.aftersalescustomerrecord.param.BizAfterSalesCustomerRecordAddParam;
import vip.xiaonuo.crm.modular.aftersalescustomerrecord.param.BizAfterSalesCustomerRecordEditParam;
import vip.xiaonuo.crm.modular.aftersalescustomerrecord.param.BizAfterSalesCustomerRecordIdParam;
import vip.xiaonuo.crm.modular.aftersalescustomerrecord.param.BizAfterSalesCustomerRecordPageParam;
import vip.xiaonuo.crm.modular.aftersalescustomerrecord.service.BizAfterSalesCustomerRecordService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 售后客户满意度调查表控制器
 *
 * @author wsx
 * @date  2025/07/25 14:15
 */
@Tag(name = "售后客户满意度调查表控制器")
@RestController
@Validated
public class BizAfterSalesCustomerRecordController {

    @Resource
    private BizAfterSalesCustomerRecordService bizAfterSalesCustomerRecordService;

    /**
     * 获取售后客户满意度调查表分页
     *
     * @author wsx
     * @date  2025/07/25 14:15
     */
    @Operation(summary = "获取售后客户满意度调查表分页")
    @SaCheckPermission("/biz/aftersalescustomerrecord/page")
    @GetMapping("/biz/aftersalescustomerrecord/page")
    public CommonResult<Page<BizAfterSalesCustomerRecord>> page(BizAfterSalesCustomerRecordPageParam bizAfterSalesCustomerRecordPageParam) {
        return CommonResult.data(bizAfterSalesCustomerRecordService.page(bizAfterSalesCustomerRecordPageParam));
    }

    /**
     * 添加售后客户满意度调查表
     *
     * @author wsx
     * @date  2025/07/25 14:15
     */
    @Operation(summary = "添加售后客户满意度调查表")
    @CommonLog("添加售后客户满意度调查表")
    @SaCheckPermission("/biz/aftersalescustomerrecord/add")
    @PostMapping("/biz/aftersalescustomerrecord/add")
    public CommonResult<String> add(@RequestBody @Valid BizAfterSalesCustomerRecordAddParam bizAfterSalesCustomerRecordAddParam) {
        bizAfterSalesCustomerRecordService.add(bizAfterSalesCustomerRecordAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑售后客户满意度调查表
     *
     * @author wsx
     * @date  2025/07/25 14:15
     */
    @Operation(summary = "编辑售后客户满意度调查表")
    @CommonLog("编辑售后客户满意度调查表")
    @SaCheckPermission("/biz/aftersalescustomerrecord/edit")
    @PostMapping("/biz/aftersalescustomerrecord/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizAfterSalesCustomerRecordEditParam bizAfterSalesCustomerRecordEditParam) {
        bizAfterSalesCustomerRecordService.edit(bizAfterSalesCustomerRecordEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除售后客户满意度调查表
     *
     * @author wsx
     * @date  2025/07/25 14:15
     */
    @Operation(summary = "删除售后客户满意度调查表")
    @CommonLog("删除售后客户满意度调查表")
    @SaCheckPermission("/biz/aftersalescustomerrecord/delete")
    @PostMapping("/biz/aftersalescustomerrecord/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizAfterSalesCustomerRecordIdParam> bizAfterSalesCustomerRecordIdParamList) {
        bizAfterSalesCustomerRecordService.delete(bizAfterSalesCustomerRecordIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取售后客户满意度调查表详情
     *
     * @author wsx
     * @date  2025/07/25 14:15
     */
    @Operation(summary = "获取售后客户满意度调查表详情")
    @SaCheckPermission("/biz/aftersalescustomerrecord/detail")
    @GetMapping("/biz/aftersalescustomerrecord/detail")
    public CommonResult<BizAfterSalesCustomerRecord> detail(@Valid BizAfterSalesCustomerRecordIdParam bizAfterSalesCustomerRecordIdParam) {
        return CommonResult.data(bizAfterSalesCustomerRecordService.detail(bizAfterSalesCustomerRecordIdParam));
    }

}
