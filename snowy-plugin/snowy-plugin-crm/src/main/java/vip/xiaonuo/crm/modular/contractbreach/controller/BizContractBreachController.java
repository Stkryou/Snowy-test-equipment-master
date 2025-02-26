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
package vip.xiaonuo.biz.modular.contractbreach.controller;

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
import vip.xiaonuo.biz.modular.contractbreach.entity.BizContractBreach;
import vip.xiaonuo.biz.modular.contractbreach.param.BizContractBreachAddParam;
import vip.xiaonuo.biz.modular.contractbreach.param.BizContractBreachEditParam;
import vip.xiaonuo.biz.modular.contractbreach.param.BizContractBreachIdParam;
import vip.xiaonuo.biz.modular.contractbreach.param.BizContractBreachPageParam;
import vip.xiaonuo.biz.modular.contractbreach.service.BizContractBreachService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 合同违约控制器
 *
 * @author yjy
 * @date  2025/02/26 11:11
 */
@Tag(name = "合同违约控制器")
@RestController
@Validated
public class BizContractBreachController {

    @Resource
    private BizContractBreachService bizContractBreachService;

    /**
     * 获取合同违约分页
     *
     * @author yjy
     * @date  2025/02/26 11:11
     */
    @Operation(summary = "获取合同违约分页")
    @SaCheckPermission("/biz/contractbreach/page")
    @GetMapping("/biz/contractbreach/page")
    public CommonResult<Page<BizContractBreach>> page(BizContractBreachPageParam bizContractBreachPageParam) {
        return CommonResult.data(bizContractBreachService.page(bizContractBreachPageParam));
    }

    /**
     * 添加合同违约
     *
     * @author yjy
     * @date  2025/02/26 11:11
     */
    @Operation(summary = "添加合同违约")
    @CommonLog("添加合同违约")
    @SaCheckPermission("/biz/contractbreach/add")
    @PostMapping("/biz/contractbreach/add")
    public CommonResult<String> add(@RequestBody @Valid BizContractBreachAddParam bizContractBreachAddParam) {
        bizContractBreachService.add(bizContractBreachAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑合同违约
     *
     * @author yjy
     * @date  2025/02/26 11:11
     */
    @Operation(summary = "编辑合同违约")
    @CommonLog("编辑合同违约")
    @SaCheckPermission("/biz/contractbreach/edit")
    @PostMapping("/biz/contractbreach/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizContractBreachEditParam bizContractBreachEditParam) {
        bizContractBreachService.edit(bizContractBreachEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除合同违约
     *
     * @author yjy
     * @date  2025/02/26 11:11
     */
    @Operation(summary = "删除合同违约")
    @CommonLog("删除合同违约")
    @SaCheckPermission("/biz/contractbreach/delete")
    @PostMapping("/biz/contractbreach/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizContractBreachIdParam> bizContractBreachIdParamList) {
        bizContractBreachService.delete(bizContractBreachIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取合同违约详情
     *
     * @author yjy
     * @date  2025/02/26 11:11
     */
    @Operation(summary = "获取合同违约详情")
    @SaCheckPermission("/biz/contractbreach/detail")
    @GetMapping("/biz/contractbreach/detail")
    public CommonResult<BizContractBreach> detail(@Valid BizContractBreachIdParam bizContractBreachIdParam) {
        return CommonResult.data(bizContractBreachService.detail(bizContractBreachIdParam));
    }

}
