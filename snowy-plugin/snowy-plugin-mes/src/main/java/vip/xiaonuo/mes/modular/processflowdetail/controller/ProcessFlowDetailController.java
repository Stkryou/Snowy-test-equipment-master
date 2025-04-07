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
package vip.xiaonuo.mes.modular.processflowdetail.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.constraints.NotEmpty;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.mes.modular.mesfile.entity.BizMesFile;
import vip.xiaonuo.mes.modular.processflowdetail.entity.ProcessFlowDetail;
import vip.xiaonuo.mes.modular.processflowdetail.param.*;
import vip.xiaonuo.mes.modular.processflowdetail.service.ProcessFlowDetailService;

import javax.validation.Valid;
import java.util.List;

/**
 * 工艺流程明细表控制器
 *
 * @author yong
 * @date  2025/02/12 17:08
 */
@Tag(name = "工艺流程明细表控制器")
@RestController
@Validated
public class ProcessFlowDetailController {

    @Resource
    private ProcessFlowDetailService processFlowDetailService;

    /**
     * 获取工艺流程明细表分页
     *
     * @author yong
     * @date  2025/02/12 17:08
     */
    @Operation(summary = "获取工艺流程明细表分页")
    @SaCheckPermission("/mes/processflowdetail/page")
    @GetMapping("/mes/processflowdetail/page")
    public CommonResult<Page<ProcessFlowDetail>> page(ProcessFlowDetailPageParam processFlowDetailPageParam) {
        return CommonResult.data(processFlowDetailService.page(processFlowDetailPageParam));
    }

    /**
     * 添加工艺流程明细表
     *
     * @author yong
     * @date  2025/02/12 17:08
     */
    @Operation(summary = "添加工艺流程明细表")
    @CommonLog("添加工艺流程明细表")
    @SaCheckPermission("/mes/processflowdetail/add")
    @PostMapping("/mes/processflowdetail/add")
    public CommonResult<String> add(@RequestBody @Valid ProcessFlowDetailAddParam processFlowDetailAddParam) {
        processFlowDetailService.add(processFlowDetailAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑工艺流程明细表
     *
     * @author yong
     * @date  2025/02/12 17:08
     */
    @Operation(summary = "编辑工艺流程明细表")
    @CommonLog("编辑工艺流程明细表")
    @SaCheckPermission("/mes/processflowdetail/edit")
    @PostMapping("/mes/processflowdetail/edit")
    public CommonResult<String> edit(@RequestBody @Valid ProcessFlowDetailEditParam processFlowDetailEditParam) {
        processFlowDetailService.edit(processFlowDetailEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除工艺流程明细表
     *
     * @author yong
     * @date  2025/02/12 17:08
     */
    @Operation(summary = "删除工艺流程明细表")
    @CommonLog("删除工艺流程明细表")
    @SaCheckPermission("/mes/processflowdetail/delete")
    @PostMapping("/mes/processflowdetail/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<ProcessFlowDetailIdParam> processFlowDetailIdParamList) {
        processFlowDetailService.delete(processFlowDetailIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取工艺流程明细表详情
     *
     * @author yong
     * @date  2025/02/12 17:08
     */
    @Operation(summary = "获取工艺流程明细表详情")
    @SaCheckPermission("/mes/processflowdetail/detail")
    @GetMapping("/mes/processflowdetail/detail")
    public CommonResult<ProcessFlowDetail> detail(@Valid ProcessFlowDetailIdParam processFlowDetailIdParam) {
        return CommonResult.data(processFlowDetailService.detail(processFlowDetailIdParam));
    }

    /**
     * 根据工艺流程明细获取ESOP
     *
     * @author yong
     * @date  2025/02/12 17:08
     */
    @Operation(summary = "根据工艺流程明细获取ESOP")
    @SaCheckPermission("/mes/processflowdetail/getEsopByProcessDetailId")
    @GetMapping("/mes/processflowdetail/getEsopByProcessDetailId")
    public CommonResult<List<BizMesFile>> getEsopByProcessDetailId(@RequestParam String flowChatId,@RequestParam String processId) {
        return CommonResult.data(processFlowDetailService.getEsopByProcessDetailId(flowChatId,processId));
    }

    /**
     * 保存或更新工艺流程明细数据
     *
     * @author yong
     * @date  2025/02/12 17:08
     */
    @Operation(summary = "保存或更新工艺流程明细数据")
    @SaCheckPermission("/mes/processflowdetail/saveOrUpdateFlowDetail")
    @PostMapping("/mes/processflowdetail/saveOrUpdateFlowDetail")
    public CommonResult<String> saveOrUpdate(@RequestBody ProcessFlowDetailSaveOrUpdateParam saveOrUpdateParam){
        processFlowDetailService.saveOrUpdate(saveOrUpdateParam);
        return CommonResult.ok();
    }

    /**
     * 获取工艺流程明细表列表
     *
     * @author yong
     * @date  2025/02/12 17:08
     */
    @Operation(summary = "获取工艺流程明细表列表")
    @SaCheckPermission("/mes/processflowdetail/list")
    @GetMapping("/mes/processflowdetail/list")
    public CommonResult<List<ProcessFlowDetail>> list(ProcessFlowDetailPageParam processFlowDetailPageParam) {
        return CommonResult.data(processFlowDetailService.list(processFlowDetailPageParam));
    }
}
