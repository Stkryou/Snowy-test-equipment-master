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
package vip.xiaonuo.srm.modular.flowpurchaserequestform.controller;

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
import vip.xiaonuo.srm.modular.flowpurchaserequestform.entity.FlowPurchaserequestform;
import vip.xiaonuo.srm.modular.flowpurchaserequestform.param.FlowPurchaserequestformAddParam;
import vip.xiaonuo.srm.modular.flowpurchaserequestform.param.FlowPurchaserequestformEditParam;
import vip.xiaonuo.srm.modular.flowpurchaserequestform.param.FlowPurchaserequestformIdParam;
import vip.xiaonuo.srm.modular.flowpurchaserequestform.param.FlowPurchaserequestformPageParam;
import vip.xiaonuo.srm.modular.flowpurchaserequestform.service.FlowPurchaserequestformService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 采购需求申请表控制器
 *
 * @author yjy
 * @date  2025/02/27 10:21
 */
@Tag(name = "采购需求申请表控制器")
@RestController
@Validated
public class FlowPurchaserequestformController {

    @Resource
    private FlowPurchaserequestformService flowPurchaserequestformService;

    /**
     * 获取采购需求申请表分页
     *
     * @author yjy
     * @date  2025/02/27 10:21
     */
    @Operation(summary = "获取采购需求申请表分页")
    @SaCheckPermission("/srm/flowpurchaserequestform/page")
    @GetMapping("/srm/flowpurchaserequestform/page")
    public CommonResult<Page<FlowPurchaserequestform>> page(FlowPurchaserequestformPageParam flowPurchaserequestformPageParam) {
        return CommonResult.data(flowPurchaserequestformService.page(flowPurchaserequestformPageParam));
    }

    /**
     * 添加采购需求申请表
     *
     * @author yjy
     * @date  2025/02/27 10:21
     */
    @Operation(summary = "添加采购需求申请表")
    @CommonLog("添加采购需求申请表")
    @SaCheckPermission("/srm/flowpurchaserequestform/add")
    @PostMapping("/srm/flowpurchaserequestform/add")
    public CommonResult<String> add(@RequestBody @Valid FlowPurchaserequestformAddParam flowPurchaserequestformAddParam) {
        flowPurchaserequestformService.add(flowPurchaserequestformAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑采购需求申请表
     *
     * @author yjy
     * @date  2025/02/27 10:21
     */
    @Operation(summary = "编辑采购需求申请表")
    @CommonLog("编辑采购需求申请表")
    @SaCheckPermission("/srm/flowpurchaserequestform/edit")
    @PostMapping("/srm/flowpurchaserequestform/edit")
    public CommonResult<String> edit(@RequestBody @Valid FlowPurchaserequestformEditParam flowPurchaserequestformEditParam) {
        flowPurchaserequestformService.edit(flowPurchaserequestformEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除采购需求申请表
     *
     * @author yjy
     * @date  2025/02/27 10:21
     */
    @Operation(summary = "删除采购需求申请表")
    @CommonLog("删除采购需求申请表")
    @SaCheckPermission("/srm/flowpurchaserequestform/delete")
    @PostMapping("/srm/flowpurchaserequestform/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<FlowPurchaserequestformIdParam> flowPurchaserequestformIdParamList) {
        flowPurchaserequestformService.delete(flowPurchaserequestformIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取采购需求申请表详情
     *
     * @author yjy
     * @date  2025/02/27 10:21
     */
    @Operation(summary = "获取采购需求申请表详情")
    @SaCheckPermission("/srm/flowpurchaserequestform/detail")
    @GetMapping("/srm/flowpurchaserequestform/detail")
    public CommonResult<FlowPurchaserequestform> detail(@Valid FlowPurchaserequestformIdParam flowPurchaserequestformIdParam) {
        return CommonResult.data(flowPurchaserequestformService.detail(flowPurchaserequestformIdParam));
    }

}
