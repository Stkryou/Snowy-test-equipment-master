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
package vip.xiaonuo.equipment.modular.workwearledger.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.equipment.modular.workwearin.entity.WorkwearIn;
import vip.xiaonuo.equipment.modular.workwearin.param.WorkwearInAddParam;
import vip.xiaonuo.equipment.modular.workwearledger.entity.WorkwearLedger;
import vip.xiaonuo.equipment.modular.workwearledger.param.WorkwearLedgerAddParam;
import vip.xiaonuo.equipment.modular.workwearledger.param.WorkwearLedgerEditParam;
import vip.xiaonuo.equipment.modular.workwearledger.param.WorkwearLedgerIdParam;
import vip.xiaonuo.equipment.modular.workwearledger.param.WorkwearLedgerPageParam;
import vip.xiaonuo.equipment.modular.workwearledger.service.WorkwearLedgerService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import vip.xiaonuo.equipment.modular.workwearout.param.WorkwearOutAddParam;

import java.io.IOException;
import java.util.List;

/**
 * 工装台账控制器
 *
 * @author anran
 * @date  2025/08/26 09:14
 */
@Tag(name = "工装台账控制器")
@RestController
@Validated
public class WorkwearLedgerController {

    @Resource
    private WorkwearLedgerService workwearLedgerService;

    /**
     * 获取工装台账分页
     *
     * @author anran
     * @date  2025/08/26 09:14
     */
    @Operation(summary = "获取工装台账分页")
    @SaCheckPermission("/equipment/workwearledger/page")
    @GetMapping("/equipment/workwearledger/page")
    public CommonResult<Page<WorkwearLedger>> page(WorkwearLedgerPageParam workwearLedgerPageParam) {
        return CommonResult.data(workwearLedgerService.page(workwearLedgerPageParam));
    }

    /**
     * 添加工装台账
     *
     * @author anran
     * @date  2025/08/26 09:14
     */
    @Operation(summary = "添加工装台账")
    @CommonLog("添加工装台账")
    @SaCheckPermission("/equipment/workwearledger/add")
    @PostMapping("/equipment/workwearledger/add")
    public CommonResult<String> add(@RequestBody @Valid WorkwearLedgerAddParam workwearLedgerAddParam) {
        workwearLedgerService.add(workwearLedgerAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑工装台账
     *
     * @author anran
     * @date  2025/08/26 09:14
     */
    @Operation(summary = "编辑工装台账")
    @CommonLog("编辑工装台账")
    @SaCheckPermission("/equipment/workwearledger/edit")
    @PostMapping("/equipment/workwearledger/edit")
    public CommonResult<String> edit(@RequestBody @Valid WorkwearLedgerEditParam workwearLedgerEditParam) {
        workwearLedgerService.edit(workwearLedgerEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除工装台账
     *
     * @author anran
     * @date  2025/08/26 09:14
     */
    @Operation(summary = "删除工装台账")
    @CommonLog("删除工装台账")
    @SaCheckPermission("/equipment/workwearledger/delete")
    @PostMapping("/equipment/workwearledger/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<WorkwearLedgerIdParam> workwearLedgerIdParamList) {
        workwearLedgerService.delete(workwearLedgerIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取工装台账详情
     *
     * @author anran
     * @date  2025/08/26 09:14
     */
    @Operation(summary = "获取工装台账详情")
    @SaCheckPermission("/equipment/workwearledger/detail")
    @GetMapping("/equipment/workwearledger/detail")
    public CommonResult<WorkwearLedger> detail(@Valid WorkwearLedgerIdParam workwearLedgerIdParam) {
        return CommonResult.data(workwearLedgerService.detail(workwearLedgerIdParam));
    }

    /**
     * 入库
     *
     * @author anran
     * @date  2025/08/26 09:14
     */
    @Operation(summary = "入库")
    @SaCheckPermission("/equipment/workwearledger/push")
    @PostMapping("/equipment/workwearledger/push")
    public CommonResult<String> push(@RequestBody WorkwearInAddParam pushParam) {
        workwearLedgerService.workWearPush(pushParam);
        return CommonResult.ok();
    }

    /**
     * 出库
     *
     * @author anran
     * @date  2025/08/26 09:14
     */
    @Operation(summary = "出库")
    @SaCheckPermission("/equipment/workwearledger/pop")
    @PostMapping("/equipment/workwearledger/pop")
    public CommonResult<String> pop(@RequestBody WorkwearOutAddParam popParam) {
        workwearLedgerService.workWearPop(popParam);
        return CommonResult.ok();
    }

    /**
     * 导出工装台账
     *
     * @author anran
     * @date  2025/08/26 09:14
     */
    @Operation(summary = "导出")
    @SaCheckPermission("/equipment/workwearledger/export")
    @GetMapping("/equipment/workwearledger/export")
    public void exportWorkwear(@Valid WorkwearLedgerPageParam pageParam, String exportType, HttpServletResponse response) throws IOException {
        workwearLedgerService.exportWorkwear(pageParam, exportType, response);
    }

    /**
     * 获取工装台账导入模版
     */
    @Operation(summary = "导入模版")
    @SaCheckPermission("/equipment/workwearledger/downWorkWearTemplate")
    @GetMapping("/equipment/workwearledger/downWorkWearTemplate")
    public void downWorkWearTemplate(HttpServletResponse response) throws IOException {
        workwearLedgerService.downWorkWearTemplate(response);
    }

    /**
     * 导入工装台账信息表
     * @param file
     */
    @Operation(summary = "导入工装台账信息表")
    @SaCheckPermission("/equipment/workwearledger/import")
    @PostMapping("/equipment/workwearledger/import")
    public CommonResult<JSONObject> importWorkwear(MultipartFile file){
        return CommonResult.data(workwearLedgerService.importWorkwear(file));
    }


    @Operation(summary = "归还")
    @SaCheckPermission("/equipment/workwearledger/return")
    @PostMapping("/equipment/workwearledger/return")
    public CommonResult<Void> handleNotReturnedAfterIn(@RequestBody WorkwearIn workwearIn) {
        workwearLedgerService.handleNotReturnedAfterIn(workwearIn);
        return CommonResult.ok();
    }
}
