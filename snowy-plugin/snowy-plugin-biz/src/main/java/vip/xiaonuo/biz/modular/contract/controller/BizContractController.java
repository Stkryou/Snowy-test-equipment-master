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
package vip.xiaonuo.biz.modular.contract.controller;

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
import vip.xiaonuo.biz.modular.contract.entity.BizContract;
import vip.xiaonuo.biz.modular.contract.param.BizContractAddParam;
import vip.xiaonuo.biz.modular.contract.param.BizContractEditParam;
import vip.xiaonuo.biz.modular.contract.param.BizContractIdParam;
import vip.xiaonuo.biz.modular.contract.param.BizContractPageParam;
import vip.xiaonuo.biz.modular.contract.service.BizContractService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 合同管理控制器
 *
 * @author wsx
 * @date  2025/02/12 14:45
 */
@Tag(name = "合同管理控制器")
@RestController
@Validated
public class BizContractController {

    @Resource
    private BizContractService bizContractService;

    /**
     * 获取合同管理分页
     *
     * @author wsx
     * @date  2025/02/12 14:45
     */
    @Operation(summary = "获取合同管理分页")
    @SaCheckPermission("/biz/contract/page")
    @GetMapping("/biz/contract/page")
    public CommonResult<Page<BizContract>> page(BizContractPageParam bizContractPageParam) {
        return CommonResult.data(bizContractService.page(bizContractPageParam));
    }

    /**
     * 添加合同管理
     *
     * @author wsx
     * @date  2025/02/12 14:45
     */
    @Operation(summary = "添加合同管理")
    @CommonLog("添加合同管理")
    @SaCheckPermission("/biz/contract/add")
    @PostMapping("/biz/contract/add")
    public CommonResult<String> add(@RequestBody @Valid BizContractAddParam bizContractAddParam) {
        bizContractService.add(bizContractAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑合同管理
     *
     * @author wsx
     * @date  2025/02/12 14:45
     */
    @Operation(summary = "编辑合同管理")
    @CommonLog("编辑合同管理")
    @SaCheckPermission("/biz/contract/edit")
    @PostMapping("/biz/contract/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizContractEditParam bizContractEditParam) {
        bizContractService.edit(bizContractEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除合同管理
     *
     * @author wsx
     * @date  2025/02/12 14:45
     */
    @Operation(summary = "删除合同管理")
    @CommonLog("删除合同管理")
    @SaCheckPermission("/biz/contract/delete")
    @PostMapping("/biz/contract/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizContractIdParam> bizContractIdParamList) {
        bizContractService.delete(bizContractIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取合同管理详情
     *
     * @author wsx
     * @date  2025/02/12 14:45
     */
    @Operation(summary = "获取合同管理详情")
    @SaCheckPermission("/biz/contract/detail")
    @GetMapping("/biz/contract/detail")
    public CommonResult<BizContract> detail(@Valid BizContractIdParam bizContractIdParam) {
        return CommonResult.data(bizContractService.detail(bizContractIdParam));
    }

}
