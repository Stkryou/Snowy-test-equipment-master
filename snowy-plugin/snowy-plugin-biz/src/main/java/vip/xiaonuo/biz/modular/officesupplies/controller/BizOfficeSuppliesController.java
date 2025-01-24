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
package vip.xiaonuo.biz.modular.officesupplies.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.officesupplies.param.*;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.officesupplies.entity.BizOfficeSupplies;
import vip.xiaonuo.biz.modular.officesupplies.service.BizOfficeSuppliesService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 办公用品控制器
 *
 * @author wsx
 * @date  2025/01/23 11:41
 */
@Tag(name = "办公用品控制器")
@RestController
@Validated
public class BizOfficeSuppliesController {

    @Resource
    private BizOfficeSuppliesService bizOfficeSuppliesService;

    /**
     * 获取办公用品分页
     *
     * @author wsx
     * @date  2025/01/23 11:41
     */
    @Operation(summary = "获取办公用品分页")
    @SaCheckPermission("/biz/officesupplies/page")
    @GetMapping("/biz/officesupplies/page")
    public CommonResult<Page<BizOfficeSupplies>> page(BizOfficeSuppliesPageParam bizOfficeSuppliesPageParam) {
        return CommonResult.data(bizOfficeSuppliesService.page(bizOfficeSuppliesPageParam));
    }

    /**
     * 添加办公用品
     *
     * @author wsx
     * @date  2025/01/23 11:41
     */
    @Operation(summary = "添加办公用品")
    @CommonLog("添加办公用品")
    @SaCheckPermission("/biz/officesupplies/add")
    @PostMapping("/biz/officesupplies/add")
    public CommonResult<String> add(@RequestBody @Valid BizOfficeSuppliesAddParam bizOfficeSuppliesAddParam) {
        bizOfficeSuppliesService.add(bizOfficeSuppliesAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑办公用品
     *
     * @author wsx
     * @date  2025/01/23 11:41
     */
    @Operation(summary = "编辑办公用品")
    @CommonLog("编辑办公用品")
    @SaCheckPermission("/biz/officesupplies/edit")
    @PostMapping("/biz/officesupplies/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizOfficeSuppliesEditParam bizOfficeSuppliesEditParam) {
        bizOfficeSuppliesService.edit(bizOfficeSuppliesEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除办公用品
     *
     * @author wsx
     * @date  2025/01/23 11:41
     */
    @Operation(summary = "删除办公用品")
    @CommonLog("删除办公用品")
    @SaCheckPermission("/biz/officesupplies/delete")
    @PostMapping("/biz/officesupplies/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizOfficeSuppliesIdParam> bizOfficeSuppliesIdParamList) {
        bizOfficeSuppliesService.delete(bizOfficeSuppliesIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取办公用品详情
     *
     * @author wsx
     * @date  2025/01/23 11:41
     */
    @Operation(summary = "获取办公用品详情")
    @SaCheckPermission("/biz/officesupplies/detail")
    @GetMapping("/biz/officesupplies/detail")
    public CommonResult<BizOfficeSupplies> detail(@Valid BizOfficeSuppliesIdParam bizOfficeSuppliesIdParam) {
        return CommonResult.data(bizOfficeSuppliesService.detail(bizOfficeSuppliesIdParam));
    }

    @Operation(summary = "办公用品列表")
    @SaCheckPermission("/biz/officesupplies/list")
    @GetMapping("/biz/officesupplies/list")
    public CommonResult<List<BizOfficeSupplies>> list(BizOfficeSuppliesListParam bizOfficeSuppliesListParam) {
        return CommonResult.data(bizOfficeSuppliesService.list(bizOfficeSuppliesListParam));
    }

}
