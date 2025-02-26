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
package vip.xiaonuo.crm.modular.clue.controller;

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
import vip.xiaonuo.crm.modular.clue.entity.BizClue;
import vip.xiaonuo.crm.modular.clue.param.BizClueAddParam;
import vip.xiaonuo.crm.modular.clue.param.BizClueEditParam;
import vip.xiaonuo.crm.modular.clue.param.BizClueIdParam;
import vip.xiaonuo.crm.modular.clue.param.BizCluePageParam;
import vip.xiaonuo.crm.modular.clue.service.BizClueService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

/**
 * 客户线索管理控制器
 *
 * @author yjy
 * @date  2025/02/21 17:16
 */
@Tag(name = "客户线索管理控制器")
@RestController
@Validated
public class BizClueController {

    @Resource
    private BizClueService bizClueService;

    /**
     * 获取客户线索管理分页
     *
     * @author yjy
     * @date  2025/02/21 17:16
     */
    @Operation(summary = "获取客户线索管理分页")
    @SaCheckPermission("/crm/clue/page")
    @GetMapping("/crm/clue/page")
    public CommonResult<Page<BizClue>> page(BizCluePageParam bizCluePageParam) {
        return CommonResult.data(bizClueService.page(bizCluePageParam));
    }

    /**
     * 添加客户线索管理
     *
     * @author yjy
     * @date  2025/02/21 17:16
     */
    @Operation(summary = "添加客户线索管理")
    @CommonLog("添加客户线索管理")
    @SaCheckPermission("/crm/clue/add")
    @PostMapping("/crm/clue/add")
    public CommonResult<String> add(@RequestBody @Valid BizClueAddParam bizClueAddParam) {
        bizClueService.add(bizClueAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑客户线索管理
     *
     * @author yjy
     * @date  2025/02/21 17:16
     */
    @Operation(summary = "编辑客户线索管理")
    @CommonLog("编辑客户线索管理")
    @SaCheckPermission("/crm/clue/edit")
    @PostMapping("/crm/clue/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizClueEditParam bizClueEditParam) {
        bizClueService.edit(bizClueEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除客户线索管理
     *
     * @author yjy
     * @date  2025/02/21 17:16
     */
    @Operation(summary = "删除客户线索管理")
    @CommonLog("删除客户线索管理")
    @SaCheckPermission("/crm/clue/delete")
    @PostMapping("/crm/clue/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizClueIdParam> bizClueIdParamList) {
        bizClueService.delete(bizClueIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取客户线索管理详情
     *
     * @author yjy
     * @date  2025/02/21 17:16
     */
    @Operation(summary = "获取客户线索管理详情")
    @SaCheckPermission("/crm/clue/detail")
    @GetMapping("/crm/clue/detail")
    public CommonResult<BizClue> detail(@Valid BizClueIdParam bizClueIdParam) {
        return CommonResult.data(bizClueService.detail(bizClueIdParam));
    }

    /**
     * 转化客户
     */
    @Operation(summary = "转化客户")
    @CommonLog("转化客户")
    @SaCheckPermission("/crm/clue/convertCustomer")
    @PostMapping("/crm/clue/convertCustomer")
    public CommonResult<String> convertCustomer(@RequestBody @Valid List<BizClueIdParam> bizClueIdParam) {
        bizClueService.convertCustomer(bizClueIdParam);
        return CommonResult.ok();
    }

}
