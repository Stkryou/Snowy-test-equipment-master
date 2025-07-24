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
package vip.xiaonuo.crm.modular.aftersalesreturnvisitrecord.controller;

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
import vip.xiaonuo.crm.modular.aftersalesreturnvisitrecord.entity.BizAfterSalesReturnVisitRecord;
import vip.xiaonuo.crm.modular.aftersalesreturnvisitrecord.param.BizAfterSalesReturnVisitRecordAddParam;
import vip.xiaonuo.crm.modular.aftersalesreturnvisitrecord.param.BizAfterSalesReturnVisitRecordEditParam;
import vip.xiaonuo.crm.modular.aftersalesreturnvisitrecord.param.BizAfterSalesReturnVisitRecordIdParam;
import vip.xiaonuo.crm.modular.aftersalesreturnvisitrecord.param.BizAfterSalesReturnVisitRecordPageParam;
import vip.xiaonuo.crm.modular.aftersalesreturnvisitrecord.service.BizAfterSalesReturnVisitRecordService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 售后管理-回访记录控制器
 *
 * @author wsx
 * @date  2025/07/24 16:30
 */
@Tag(name = "售后管理-回访记录控制器")
@RestController
@Validated
public class BizAfterSalesReturnVisitRecordController {

    @Resource
    private BizAfterSalesReturnVisitRecordService bizAfterSalesReturnVisitRecordService;

    /**
     * 获取售后管理-回访记录分页
     *
     * @author wsx
     * @date  2025/07/24 16:30
     */
    @Operation(summary = "获取售后管理-回访记录分页")
    @SaCheckPermission("/biz/aftersalesreturnvisitrecord/page")
    @GetMapping("/biz/aftersalesreturnvisitrecord/page")
    public CommonResult<Page<BizAfterSalesReturnVisitRecord>> page(BizAfterSalesReturnVisitRecordPageParam bizAfterSalesReturnVisitRecordPageParam) {
        return CommonResult.data(bizAfterSalesReturnVisitRecordService.page(bizAfterSalesReturnVisitRecordPageParam));
    }

    /**
     * 添加售后管理-回访记录
     *
     * @author wsx
     * @date  2025/07/24 16:30
     */
    @Operation(summary = "添加售后管理-回访记录")
    @CommonLog("添加售后管理-回访记录")
    @SaCheckPermission("/biz/aftersalesreturnvisitrecord/add")
    @PostMapping("/biz/aftersalesreturnvisitrecord/add")
    public CommonResult<String> add(@RequestBody @Valid BizAfterSalesReturnVisitRecordAddParam bizAfterSalesReturnVisitRecordAddParam) {
        bizAfterSalesReturnVisitRecordService.add(bizAfterSalesReturnVisitRecordAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑售后管理-回访记录
     *
     * @author wsx
     * @date  2025/07/24 16:30
     */
    @Operation(summary = "编辑售后管理-回访记录")
    @CommonLog("编辑售后管理-回访记录")
    @SaCheckPermission("/biz/aftersalesreturnvisitrecord/edit")
    @PostMapping("/biz/aftersalesreturnvisitrecord/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizAfterSalesReturnVisitRecordEditParam bizAfterSalesReturnVisitRecordEditParam) {
        bizAfterSalesReturnVisitRecordService.edit(bizAfterSalesReturnVisitRecordEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除售后管理-回访记录
     *
     * @author wsx
     * @date  2025/07/24 16:30
     */
    @Operation(summary = "删除售后管理-回访记录")
    @CommonLog("删除售后管理-回访记录")
    @SaCheckPermission("/biz/aftersalesreturnvisitrecord/delete")
    @PostMapping("/biz/aftersalesreturnvisitrecord/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizAfterSalesReturnVisitRecordIdParam> bizAfterSalesReturnVisitRecordIdParamList) {
        bizAfterSalesReturnVisitRecordService.delete(bizAfterSalesReturnVisitRecordIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取售后管理-回访记录详情
     *
     * @author wsx
     * @date  2025/07/24 16:30
     */
    @Operation(summary = "获取售后管理-回访记录详情")
    @SaCheckPermission("/biz/aftersalesreturnvisitrecord/detail")
    @GetMapping("/biz/aftersalesreturnvisitrecord/detail")
    public CommonResult<BizAfterSalesReturnVisitRecord> detail(@Valid BizAfterSalesReturnVisitRecordIdParam bizAfterSalesReturnVisitRecordIdParam) {
        return CommonResult.data(bizAfterSalesReturnVisitRecordService.detail(bizAfterSalesReturnVisitRecordIdParam));
    }

}
