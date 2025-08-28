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
package vip.xiaonuo.biz.modular.bxsqledger.controller;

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
import vip.xiaonuo.biz.modular.bxsqledger.entity.BizBxsqLedger;
import vip.xiaonuo.biz.modular.bxsqledger.param.BizBxsqLedgerAddParam;
import vip.xiaonuo.biz.modular.bxsqledger.param.BizBxsqLedgerEditParam;
import vip.xiaonuo.biz.modular.bxsqledger.param.BizBxsqLedgerIdParam;
import vip.xiaonuo.biz.modular.bxsqledger.param.BizBxsqLedgerPageParam;
import vip.xiaonuo.biz.modular.bxsqledger.service.BizBxsqLedgerService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 报销台账控制器
 *
 * @author anran
 * @date  2025/08/28 10:53
 */
@Tag(name = "报销台账控制器")
@RestController
@Validated
public class BizBxsqLedgerController {

    @Resource
    private BizBxsqLedgerService bizBxsqLedgerService;

    /**
     * 获取报销台账分页
     *
     * @author anran
     * @date  2025/08/28 10:53
     */
    @Operation(summary = "获取报销台账分页")
    @SaCheckPermission("/biz/bxsqledger/page")
    @GetMapping("/biz/bxsqledger/page")
    public CommonResult<Page<BizBxsqLedger>> page(BizBxsqLedgerPageParam bizBxsqLedgerPageParam) {
        return CommonResult.data(bizBxsqLedgerService.page(bizBxsqLedgerPageParam));
    }

    /**
     * 添加报销台账
     *
     * @author anran
     * @date  2025/08/28 10:53
     */
    @Operation(summary = "添加报销台账")
    @CommonLog("添加报销台账")
    @SaCheckPermission("/biz/bxsqledger/add")
    @PostMapping("/biz/bxsqledger/add")
    public CommonResult<String> add(@RequestBody @Valid BizBxsqLedgerAddParam bizBxsqLedgerAddParam) {
        bizBxsqLedgerService.add(bizBxsqLedgerAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑报销台账
     *
     * @author anran
     * @date  2025/08/28 10:53
     */
    @Operation(summary = "编辑报销台账")
    @CommonLog("编辑报销台账")
    @SaCheckPermission("/biz/bxsqledger/edit")
    @PostMapping("/biz/bxsqledger/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizBxsqLedgerEditParam bizBxsqLedgerEditParam) {
        bizBxsqLedgerService.edit(bizBxsqLedgerEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除报销台账
     *
     * @author anran
     * @date  2025/08/28 10:53
     */
    @Operation(summary = "删除报销台账")
    @CommonLog("删除报销台账")
    @SaCheckPermission("/biz/bxsqledger/delete")
    @PostMapping("/biz/bxsqledger/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizBxsqLedgerIdParam> bizBxsqLedgerIdParamList) {
        bizBxsqLedgerService.delete(bizBxsqLedgerIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取报销台账详情
     *
     * @author anran
     * @date  2025/08/28 10:53
     */
    @Operation(summary = "获取报销台账详情")
    @SaCheckPermission("/biz/bxsqledger/detail")
    @GetMapping("/biz/bxsqledger/detail")
    public CommonResult<BizBxsqLedger> detail(@Valid BizBxsqLedgerIdParam bizBxsqLedgerIdParam) {
        return CommonResult.data(bizBxsqLedgerService.detail(bizBxsqLedgerIdParam));
    }

}
