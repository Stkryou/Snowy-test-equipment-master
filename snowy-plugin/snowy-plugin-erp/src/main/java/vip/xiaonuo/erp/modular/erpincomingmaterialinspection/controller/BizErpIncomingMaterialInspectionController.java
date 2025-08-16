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
package vip.xiaonuo.erp.modular.erpincomingmaterialinspection.controller;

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
import vip.xiaonuo.erp.modular.erpfinishproductinspectionrecord.param.BizErpFinishProductInspectionRecordAddParam;
import vip.xiaonuo.erp.modular.erpfinishproductinspectionrecord.param.BizErpFinishProductInspectionRecordFindParam;
import vip.xiaonuo.erp.modular.erpincomingmaterialinspection.entity.BizErpIncomingMaterialInspection;
import vip.xiaonuo.erp.modular.erpincomingmaterialinspection.param.*;
import vip.xiaonuo.erp.modular.erpincomingmaterialinspection.service.BizErpIncomingMaterialInspectionService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 来料检验良率控制器
 *
 * @author anran
 * @date  2025/08/16 12:10
 */
@Tag(name = "来料检验良率控制器")
@RestController
@Validated
public class BizErpIncomingMaterialInspectionController {

    @Resource
    private BizErpIncomingMaterialInspectionService bizErpIncomingMaterialInspectionService;

    /**
     * 获取来料检验良率分页
     *
     * @author anran
     * @date  2025/08/16 12:10
     */
    @Operation(summary = "获取来料检验良率分页")
    @SaCheckPermission("/erp/erpincomingmaterialinspection/page")
    @GetMapping("/erp/erpincomingmaterialinspection/page")
    public CommonResult<Page<BizErpIncomingMaterialInspection>> page(BizErpIncomingMaterialInspectionPageParam bizErpIncomingMaterialInspectionPageParam) {
        return CommonResult.data(bizErpIncomingMaterialInspectionService.page(bizErpIncomingMaterialInspectionPageParam));
    }

    /**
     * 添加来料检验良率
     *
     * @author anran
     * @date  2025/08/16 12:10
     */
    @Operation(summary = "添加来料检验良率")
    @CommonLog("添加来料检验良率")
    @SaCheckPermission("/erp/erpincomingmaterialinspection/add")
    @PostMapping("/erp/erpincomingmaterialinspection/add")
    public CommonResult<String> add(@RequestBody @Valid BizErpIncomingMaterialInspectionAddParam bizErpIncomingMaterialInspectionAddParam) {
        bizErpIncomingMaterialInspectionService.add(bizErpIncomingMaterialInspectionAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑来料检验良率
     *
     * @author anran
     * @date  2025/08/16 12:10
     */
    @Operation(summary = "编辑来料检验良率")
    @CommonLog("编辑来料检验良率")
    @SaCheckPermission("/erp/erpincomingmaterialinspection/edit")
    @PostMapping("/erp/erpincomingmaterialinspection/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizErpIncomingMaterialInspectionEditParam bizErpIncomingMaterialInspectionEditParam) {
        bizErpIncomingMaterialInspectionService.edit(bizErpIncomingMaterialInspectionEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除来料检验良率
     *
     * @author anran
     * @date  2025/08/16 12:10
     */
    @Operation(summary = "删除来料检验良率")
    @CommonLog("删除来料检验良率")
    @SaCheckPermission("/erp/erpincomingmaterialinspection/delete")
    @PostMapping("/erp/erpincomingmaterialinspection/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizErpIncomingMaterialInspectionIdParam> bizErpIncomingMaterialInspectionIdParamList) {
        bizErpIncomingMaterialInspectionService.delete(bizErpIncomingMaterialInspectionIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取来料检验良率详情
     *
     * @author anran
     * @date  2025/08/16 12:10
     */
    @Operation(summary = "获取来料检验良率详情")
    @SaCheckPermission("/erp/erpincomingmaterialinspection/detail")
    @GetMapping("/erp/erpincomingmaterialinspection/detail")
    public CommonResult<BizErpIncomingMaterialInspection> detail(@Valid BizErpIncomingMaterialInspectionIdParam bizErpIncomingMaterialInspectionIdParam) {
        return CommonResult.data(bizErpIncomingMaterialInspectionService.detail(bizErpIncomingMaterialInspectionIdParam));
    }

    /**
     * 通过工单编号获取检验记录
     *
     */
    @Operation(summary = "通过工单编号获取检验记录")
    @SaCheckPermission("/erp/erpincomingmaterialinspection/getAllIdByNumber")
    @GetMapping("/erp/erpfinishproductinspectionrecord/getAllIdByNumber")
    public CommonResult<Page<BizErpIncomingMaterialInspectionAddParam>> getAllIdByNumber(String incomingNumber) {
        return CommonResult.data(bizErpIncomingMaterialInspectionService.getAllIdByNumber(incomingNumber));
    }

    @Operation(summary = "通过工单获取检验记录")
    @SaCheckPermission("/erp/erpincomingmaterialinspection/getAllIdByInspection")
    @GetMapping("/erp/erpincomingmaterialinspection/getAllIdByInspection")
    public CommonResult<Page<BizErpIncomingMaterialInspection>> getAllIdByInspection(BizErpIncomingMaterialInspectionFindParam findParam) {
        return CommonResult.data(bizErpIncomingMaterialInspectionService.getAllIdByInspection(findParam));
    }
}
