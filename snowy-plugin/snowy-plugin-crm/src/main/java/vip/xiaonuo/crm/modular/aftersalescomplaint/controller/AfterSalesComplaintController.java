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
package vip.xiaonuo.crm.modular.aftersalescomplaint.controller;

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
import vip.xiaonuo.crm.modular.aftersalescomplaint.entity.AfterSalesComplaint;
import vip.xiaonuo.crm.modular.aftersalescomplaint.param.AfterSalesComplaintAddParam;
import vip.xiaonuo.crm.modular.aftersalescomplaint.param.AfterSalesComplaintEditParam;
import vip.xiaonuo.crm.modular.aftersalescomplaint.param.AfterSalesComplaintIdParam;
import vip.xiaonuo.crm.modular.aftersalescomplaint.param.AfterSalesComplaintPageParam;
import vip.xiaonuo.crm.modular.aftersalescomplaint.service.AfterSalesComplaintService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 客户投诉控制器
 *
 * @author yong
 * @date  2025/07/24 15:15
 */
@Tag(name = "客户投诉控制器")
@RestController
@Validated
public class AfterSalesComplaintController {

    @Resource
    private AfterSalesComplaintService afterSalesComplaintService;

    /**
     * 获取客户投诉分页
     *
     * @author yong
     * @date  2025/07/24 15:15
     */
    @Operation(summary = "获取客户投诉分页")
    @SaCheckPermission("/crm/aftersalescomplaint/page")
    @GetMapping("/crm/aftersalescomplaint/page")
    public CommonResult<Page<AfterSalesComplaint>> page(AfterSalesComplaintPageParam afterSalesComplaintPageParam) {
        return CommonResult.data(afterSalesComplaintService.page(afterSalesComplaintPageParam));
    }

    /**
     * 添加客户投诉
     *
     * @author yong
     * @date  2025/07/24 15:15
     */
    @Operation(summary = "添加客户投诉")
    @CommonLog("添加客户投诉")
    @SaCheckPermission("/crm/aftersalescomplaint/add")
    @PostMapping("/crm/aftersalescomplaint/add")
    public CommonResult<String> add(@RequestBody @Valid AfterSalesComplaintAddParam afterSalesComplaintAddParam) {
        afterSalesComplaintService.add(afterSalesComplaintAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑客户投诉
     *
     * @author yong
     * @date  2025/07/24 15:15
     */
    @Operation(summary = "编辑客户投诉")
    @CommonLog("编辑客户投诉")
    @SaCheckPermission("/crm/aftersalescomplaint/edit")
    @PostMapping("/crm/aftersalescomplaint/edit")
    public CommonResult<String> edit(@RequestBody @Valid AfterSalesComplaintEditParam afterSalesComplaintEditParam) {
        afterSalesComplaintService.edit(afterSalesComplaintEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除客户投诉
     *
     * @author yong
     * @date  2025/07/24 15:15
     */
    @Operation(summary = "删除客户投诉")
    @CommonLog("删除客户投诉")
    @SaCheckPermission("/crm/aftersalescomplaint/delete")
    @PostMapping("/crm/aftersalescomplaint/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<AfterSalesComplaintIdParam> afterSalesComplaintIdParamList) {
        afterSalesComplaintService.delete(afterSalesComplaintIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取客户投诉详情
     *
     * @author yong
     * @date  2025/07/24 15:15
     */
    @Operation(summary = "获取客户投诉详情")
    @SaCheckPermission("/crm/aftersalescomplaint/detail")
    @GetMapping("/crm/aftersalescomplaint/detail")
    public CommonResult<AfterSalesComplaint> detail(@Valid AfterSalesComplaintIdParam afterSalesComplaintIdParam) {
        return CommonResult.data(afterSalesComplaintService.detail(afterSalesComplaintIdParam));
    }

}
