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
package vip.xiaonuo.qms.modular.qmsincomingmaterialinspection.controller;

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
import vip.xiaonuo.qms.modular.qmsincomingmaterialinspection.entity.QmsErpIncomingMaterialInspection;
import vip.xiaonuo.qms.modular.qmsincomingmaterialinspection.param.*;
import vip.xiaonuo.qms.modular.qmsincomingmaterialinspection.service.QmsErpIncomingMaterialInspectionService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 来料检验良率控制器
 *
 * @author anran
 * @date  2025/08/16 17:10
 */
@Tag(name = "来料检验良率控制器")
@RestController
@Validated
public class QmsErpIncomingMaterialInspectionController {

    @Resource
    private QmsErpIncomingMaterialInspectionService qmsErpIncomingMaterialInspectionService;

    /**
     * 获取来料检验良率分页
     *
     * @author anran
     * @date  2025/08/16 17:10
     */
    @Operation(summary = "获取来料检验良率分页")
    @SaCheckPermission("/qms/qmsincomingmaterialinspection/page")
    @GetMapping("/qms/qmsincomingmaterialinspection/page")
    public CommonResult<Page<QmsErpIncomingMaterialInspection>> page(QmsErpIncomingMaterialInspectionPageParam qmsErpIncomingMaterialInspectionPageParam) {
        return CommonResult.data(qmsErpIncomingMaterialInspectionService.page(qmsErpIncomingMaterialInspectionPageParam));
    }

    /**
     * 添加来料检验良率
     *
     * @author anran
     * @date  2025/08/16 17:10
     */
    @Operation(summary = "添加来料检验良率")
    @CommonLog("添加来料检验良率")
    @SaCheckPermission("/qms/qmsincomingmaterialinspection/add")
    @PostMapping("/qms/qmsincomingmaterialinspection/add")
    public CommonResult<String> add(@RequestBody @Valid QmsErpIncomingMaterialInspectionAddParam qmsErpIncomingMaterialInspectionAddParam) {
        qmsErpIncomingMaterialInspectionService.add(qmsErpIncomingMaterialInspectionAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑来料检验良率
     *
     * @author anran
     * @date  2025/08/16 17:10
     */
    @Operation(summary = "编辑来料检验良率")
    @CommonLog("编辑来料检验良率")
    @SaCheckPermission("/qms/qmsincomingmaterialinspection/edit")
    @PostMapping("/qms/qmsincomingmaterialinspection/edit")
    public CommonResult<String> edit(@RequestBody @Valid QmsErpIncomingMaterialInspectionEditParam qmsErpIncomingMaterialInspectionEditParam) {
        qmsErpIncomingMaterialInspectionService.edit(qmsErpIncomingMaterialInspectionEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除来料检验良率
     *
     * @author anran
     * @date  2025/08/16 17:10
     */
    @Operation(summary = "删除来料检验良率")
    @CommonLog("删除来料检验良率")
    @SaCheckPermission("/qms/qmsincomingmaterialinspection/delete")
    @PostMapping("/qms/qmsincomingmaterialinspection/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<QmsErpIncomingMaterialInspectionIdParam> qmsErpIncomingMaterialInspectionIdParamList) {
        qmsErpIncomingMaterialInspectionService.delete(qmsErpIncomingMaterialInspectionIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取来料检验良率详情
     *
     * @author anran
     * @date  2025/08/16 17:10
     */
    @Operation(summary = "获取来料检验良率详情")
    @SaCheckPermission("/qms/qmsincomingmaterialinspection/detail")
    @GetMapping("/qms/qmsincomingmaterialinspection/detail")
    public CommonResult<QmsErpIncomingMaterialInspection> detail(@Valid QmsErpIncomingMaterialInspectionIdParam qmsErpIncomingMaterialInspectionIdParam) {
        return CommonResult.data(qmsErpIncomingMaterialInspectionService.detail(qmsErpIncomingMaterialInspectionIdParam));
    }

    /**
     * 通过工单编号获取检验记录
     *
     */
    @Operation(summary = "通过工单编号获取检验记录")
    @SaCheckPermission("/qms/qmsincomingmaterialinspection/getAllIdByNumber")
    @GetMapping("/qms/qmsincomingmaterialinspection/getAllIdByNumber")
    public CommonResult<Page<QmsErpIncomingMaterialInspectionAddParam>> getAllIdByNumber(String incomingNumber) {
        return CommonResult.data(qmsErpIncomingMaterialInspectionService.getAllIdByNumber(incomingNumber));
    }

    @Operation(summary = "通过工单获取检验记录")
    @SaCheckPermission("/qms/qmsincomingmaterialinspection/getAllIdByInspection")
    @GetMapping("/qms/qmsincomingmaterialinspection/getAllIdByInspection")
    public CommonResult<Page<QmsErpIncomingMaterialInspection>> getAllIdByInspection(QmsErpIncomingMaterialInspectionFindParam findParam) {
        return CommonResult.data(qmsErpIncomingMaterialInspectionService.getAllIdByInspection(findParam));
    }

    @Operation(summary = "获取大屏数据")
    @SaCheckPermission("/qms/qmsincomingmaterialinspection/getAll")
    @GetMapping("/qms/qmsincomingmaterialinspection/getAll")
    public CommonResult<List<QmsErpIncomingMaterialInspectionScreenParam>> getAll() {
        return CommonResult.data(qmsErpIncomingMaterialInspectionService.getAll());
    }
}
