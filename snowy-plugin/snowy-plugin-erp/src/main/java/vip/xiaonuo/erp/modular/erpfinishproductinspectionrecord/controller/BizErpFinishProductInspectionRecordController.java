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
package vip.xiaonuo.erp.modular.erpfinishproductinspectionrecord.controller;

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
import vip.xiaonuo.erp.modular.erpfinishproductinspectionrecord.entity.BizErpFinishProductInspectionRecord;
import vip.xiaonuo.erp.modular.erpfinishproductinspectionrecord.param.*;
import vip.xiaonuo.erp.modular.erpfinishproductinspectionrecord.service.BizErpFinishProductInspectionRecordService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 成品检验记录控制器
 *
 * @author anran
 * @date  2025/08/15 15:40
 */
@Tag(name = "成品检验记录控制器")
@RestController
@Validated
public class BizErpFinishProductInspectionRecordController {

    @Resource
    private BizErpFinishProductInspectionRecordService bizErpFinishProductInspectionRecordService;

    /**
     * 获取成品检验记录分页
     *
     * @author anran
     * @date  2025/08/15 15:40
     */
    @Operation(summary = "获取成品检验记录分页")
    @SaCheckPermission("/erp/erpfinishproductinspectionrecord/page")
    @GetMapping("/erp/erpfinishproductinspectionrecord/page")
    public CommonResult<Page<BizErpFinishProductInspectionRecord>> page(BizErpFinishProductInspectionRecordPageParam bizErpFinishProductInspectionRecordPageParam) {
        return CommonResult.data(bizErpFinishProductInspectionRecordService.page(bizErpFinishProductInspectionRecordPageParam));
    }

    /**
     * 添加成品检验记录
     *
     * @author anran
     * @date  2025/08/15 15:40
     */
    @Operation(summary = "添加成品检验记录")
    @CommonLog("添加成品检验记录")
    @SaCheckPermission("/erp/erpfinishproductinspectionrecord/add")
    @PostMapping("/erp/erpfinishproductinspectionrecord/add")
    public CommonResult<String> add(@RequestBody @Valid BizErpFinishProductInspectionRecordAddParam bizErpFinishProductInspectionRecordAddParam) {
        bizErpFinishProductInspectionRecordService.add(bizErpFinishProductInspectionRecordAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑成品检验记录
     *
     * @author anran
     * @date  2025/08/15 15:40
     */
    @Operation(summary = "编辑成品检验记录")
    @CommonLog("编辑成品检验记录")
    @SaCheckPermission("/erp/erpfinishproductinspectionrecord/edit")
    @PostMapping("/erp/erpfinishproductinspectionrecord/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizErpFinishProductInspectionRecordEditParam bizErpFinishProductInspectionRecordEditParam) {
        bizErpFinishProductInspectionRecordService.edit(bizErpFinishProductInspectionRecordEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除成品检验记录
     *
     * @author anran
     * @date  2025/08/15 15:40
     */
    @Operation(summary = "删除成品检验记录")
    @CommonLog("删除成品检验记录")
    @SaCheckPermission("/erp/erpfinishproductinspectionrecord/delete")
    @PostMapping("/erp/erpfinishproductinspectionrecord/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizErpFinishProductInspectionRecordIdParam> bizErpFinishProductInspectionRecordIdParamList) {
        bizErpFinishProductInspectionRecordService.delete(bizErpFinishProductInspectionRecordIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取成品检验记录详情
     *
     * @author anran
     * @date  2025/08/15 15:40
     */
    @Operation(summary = "获取成品检验记录详情")
    @SaCheckPermission("/erp/erpfinishproductinspectionrecord/detail")
    @GetMapping("/erp/erpfinishproductinspectionrecord/detail")
    public CommonResult<BizErpFinishProductInspectionRecord> detail(@Valid BizErpFinishProductInspectionRecordIdParam bizErpFinishProductInspectionRecordIdParam) {
        return CommonResult.data(bizErpFinishProductInspectionRecordService.detail(bizErpFinishProductInspectionRecordIdParam));
    }
    /**
     * 通过工单编号获取检验记录
     *
     */
    @Operation(summary = "通过工单编号获取检验记录")
    @SaCheckPermission("/erp/erpfinishproductinspectionrecord/getAllIdByProductOrderNumber")
    @GetMapping("/erp/erpfinishproductinspectionrecord/getAllIdByProductOrderNumber")
    public CommonResult<Page<BizErpFinishProductInspectionRecordAddParam>> getAllIdByProductOrderNumber(String productOrderNumber) {
        return CommonResult.data(bizErpFinishProductInspectionRecordService.getAllIdByProductOrderNumber(productOrderNumber));
    }

    @Operation(summary = "通过工单获取检验记录")
    @SaCheckPermission("/erp/erpfinishproductinspectionrecord/getAllIdByProduct")
    @GetMapping("/erp/erpfinishproductinspectionrecord/getAllIdByProduct")
    public CommonResult<Page<BizErpFinishProductInspectionRecord>> getAllIdByProduct(BizErpFinishProductInspectionRecordFindParam findParam) {
        return CommonResult.data(bizErpFinishProductInspectionRecordService.getAllIdByProduct(findParam));
    }

    @Operation(summary = "获取大屏数据")
    @SaCheckPermission("/erp/erpfinishproductinspectionrecord/getAll")
    @GetMapping("/erp/erpfinishproductinspectionrecord/getAll")
    public CommonResult<List<BizErpFinishProductInspectionRecordScreenParam>> getAll() {
        return CommonResult.data(bizErpFinishProductInspectionRecordService.getAll());
    }
}
