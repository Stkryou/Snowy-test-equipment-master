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
package vip.xiaonuo.wms.modular.pchplandetail.controller;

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
import vip.xiaonuo.wms.modular.pchplandetail.entity.PchPlanDetail;
import vip.xiaonuo.wms.modular.pchplandetail.param.PchPlanDetailAddParam;
import vip.xiaonuo.wms.modular.pchplandetail.param.PchPlanDetailEditParam;
import vip.xiaonuo.wms.modular.pchplandetail.param.PchPlanDetailIdParam;
import vip.xiaonuo.wms.modular.pchplandetail.param.PchPlanDetailPageParam;
import vip.xiaonuo.wms.modular.pchplandetail.service.PchPlanDetailService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 采购计划明细控制器
 *
 * @author yong
 * @date  2025/02/25 14:36
 */
@Tag(name = "采购计划明细控制器")
@RestController
@Validated
public class PchPlanDetailController {

    @Resource
    private PchPlanDetailService pchPlanDetailService;

    /**
     * 获取采购计划明细分页
     *
     * @author yong
     * @date  2025/02/25 14:36
     */
    @Operation(summary = "获取采购计划明细分页")
    @SaCheckPermission("/wms/pchplandetail/page")
    @GetMapping("/wms/pchplandetail/page")
    public CommonResult<Page<PchPlanDetail>> page(PchPlanDetailPageParam pchPlanDetailPageParam) {
        return CommonResult.data(pchPlanDetailService.page(pchPlanDetailPageParam));
    }

    /**
     * 添加采购计划明细
     *
     * @author yong
     * @date  2025/02/25 14:36
     */
    @Operation(summary = "添加采购计划明细")
    @CommonLog("添加采购计划明细")
    @SaCheckPermission("/wms/pchplandetail/add")
    @PostMapping("/wms/pchplandetail/add")
    public CommonResult<String> add(@RequestBody @Valid PchPlanDetailAddParam pchPlanDetailAddParam) {
        pchPlanDetailService.add(pchPlanDetailAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑采购计划明细
     *
     * @author yong
     * @date  2025/02/25 14:36
     */
    @Operation(summary = "编辑采购计划明细")
    @CommonLog("编辑采购计划明细")
    @SaCheckPermission("/wms/pchplandetail/edit")
    @PostMapping("/wms/pchplandetail/edit")
    public CommonResult<String> edit(@RequestBody @Valid PchPlanDetailEditParam pchPlanDetailEditParam) {
        pchPlanDetailService.edit(pchPlanDetailEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除采购计划明细
     *
     * @author yong
     * @date  2025/02/25 14:36
     */
    @Operation(summary = "删除采购计划明细")
    @CommonLog("删除采购计划明细")
    @SaCheckPermission("/wms/pchplandetail/delete")
    @PostMapping("/wms/pchplandetail/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<PchPlanDetailIdParam> pchPlanDetailIdParamList) {
        pchPlanDetailService.delete(pchPlanDetailIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取采购计划明细详情
     *
     * @author yong
     * @date  2025/02/25 14:36
     */
    @Operation(summary = "获取采购计划明细详情")
    @SaCheckPermission("/wms/pchplandetail/detail")
    @GetMapping("/wms/pchplandetail/detail")
    public CommonResult<PchPlanDetail> detail(@Valid PchPlanDetailIdParam pchPlanDetailIdParam) {
        return CommonResult.data(pchPlanDetailService.detail(pchPlanDetailIdParam));
    }

}
