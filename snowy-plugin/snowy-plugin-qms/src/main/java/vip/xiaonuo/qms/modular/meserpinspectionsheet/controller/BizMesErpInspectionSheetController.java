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
package vip.xiaonuo.qms.modular.meserpinspectionsheet.controller;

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
import vip.xiaonuo.qms.modular.meserpinspectionsheet.entity.BizMesErpInspectionSheet;
import vip.xiaonuo.qms.modular.meserpinspectionsheet.param.BizMesErpInspectionSheetAddParam;
import vip.xiaonuo.qms.modular.meserpinspectionsheet.param.BizMesErpInspectionSheetEditParam;
import vip.xiaonuo.qms.modular.meserpinspectionsheet.param.BizMesErpInspectionSheetIdParam;
import vip.xiaonuo.qms.modular.meserpinspectionsheet.param.BizMesErpInspectionSheetPageParam;
import vip.xiaonuo.qms.modular.meserpinspectionsheet.service.BizMesErpInspectionSheetService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 待检单_金元纸业控制器
 *
 * @author wsx
 * @date  2025/07/30 14:25
 */
@Tag(name = "待检单_金元纸业控制器")
@RestController
@Validated
public class BizMesErpInspectionSheetController {

    @Resource
    private BizMesErpInspectionSheetService bizMesErpInspectionSheetService;

    /**
     * 获取待检单_金元纸业分页
     *
     * @author wsx
     * @date  2025/07/30 14:25
     */
    @Operation(summary = "获取待检单_金元纸业分页")
    @SaCheckPermission("/qms/meserpinspectionsheet/page")
    @GetMapping("/qms/meserpinspectionsheet/page")
    public CommonResult<Page<BizMesErpInspectionSheet>> page(BizMesErpInspectionSheetPageParam bizMesErpInspectionSheetPageParam) {
        return CommonResult.data(bizMesErpInspectionSheetService.page(bizMesErpInspectionSheetPageParam));
    }

    /**
     * 添加待检单_金元纸业
     *
     * @author wsx
     * @date  2025/07/30 14:25
     */
    @Operation(summary = "添加待检单_金元纸业")
    @CommonLog("添加待检单_金元纸业")
    @SaCheckPermission("/qms/meserpinspectionsheet/add")
    @PostMapping("/qms/meserpinspectionsheet/add")
    public CommonResult<String> add(@RequestBody @Valid BizMesErpInspectionSheetAddParam bizMesErpInspectionSheetAddParam) {
        bizMesErpInspectionSheetService.add(bizMesErpInspectionSheetAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑待检单_金元纸业
     *
     * @author wsx
     * @date  2025/07/30 14:25
     */
    @Operation(summary = "编辑待检单_金元纸业")
    @CommonLog("编辑待检单_金元纸业")
    @SaCheckPermission("/qms/meserpinspectionsheet/edit")
    @PostMapping("/qms/meserpinspectionsheet/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizMesErpInspectionSheetEditParam bizMesErpInspectionSheetEditParam) {
        bizMesErpInspectionSheetService.edit(bizMesErpInspectionSheetEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除待检单_金元纸业
     *
     * @author wsx
     * @date  2025/07/30 14:25
     */
    @Operation(summary = "删除待检单_金元纸业")
    @CommonLog("删除待检单_金元纸业")
    @SaCheckPermission("/qms/meserpinspectionsheet/delete")
    @PostMapping("/qms/meserpinspectionsheet/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizMesErpInspectionSheetIdParam> bizMesErpInspectionSheetIdParamList) {
        bizMesErpInspectionSheetService.delete(bizMesErpInspectionSheetIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取待检单_金元纸业详情
     *
     * @author wsx
     * @date  2025/07/30 14:25
     */
    @Operation(summary = "获取待检单_金元纸业详情")
    @SaCheckPermission("/qms/meserpinspectionsheet/detail")
    @GetMapping("/qms/meserpinspectionsheet/detail")
    public CommonResult<BizMesErpInspectionSheet> detail(@Valid BizMesErpInspectionSheetIdParam bizMesErpInspectionSheetIdParam) {
        return CommonResult.data(bizMesErpInspectionSheetService.detail(bizMesErpInspectionSheetIdParam));
    }

}
