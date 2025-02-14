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
package vip.xiaonuo.biz.modular.seal.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.sealborrow.param.BizSealBorrowIdParam;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.seal.entity.BizSeal;
import vip.xiaonuo.biz.modular.seal.param.BizSealAddParam;
import vip.xiaonuo.biz.modular.seal.param.BizSealEditParam;
import vip.xiaonuo.biz.modular.seal.param.BizSealIdParam;
import vip.xiaonuo.biz.modular.seal.param.BizSealPageParam;
import vip.xiaonuo.biz.modular.seal.service.BizSealService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 印章管理控制器
 *
 * @author wsx
 * @date  2025/01/24 14:38
 */
@Tag(name = "印章管理控制器")
@RestController
@Validated
public class BizSealController {

    @Resource
    private BizSealService bizSealService;

    /**
     * 获取印章管理分页
     *
     * @author wsx
     * @date  2025/01/24 14:38
     */
    @Operation(summary = "获取印章管理分页")
    @SaCheckPermission("/biz/seal/page")
    @GetMapping("/biz/seal/page")
    public CommonResult<Page<BizSeal>> page(BizSealPageParam bizSealPageParam) {
        return CommonResult.data(bizSealService.page(bizSealPageParam));
    }

    /**
     * 添加印章管理
     *
     * @author wsx
     * @date  2025/01/24 14:38
     */
    @Operation(summary = "添加印章管理")
    @CommonLog("添加印章管理")
    @SaCheckPermission("/biz/seal/add")
    @PostMapping("/biz/seal/add")
    public CommonResult<String> add(@RequestBody @Valid BizSealAddParam bizSealAddParam) {
        bizSealService.add(bizSealAddParam);
        return CommonResult.ok();
    }


    /**
     * 编辑印章管理
     *
     * @author wsx
     * @date  2025/01/24 14:38
     */
    @Operation(summary = "编辑印章管理")
    @CommonLog("编辑印章管理")
    @SaCheckPermission("/biz/seal/edit")
    @PostMapping("/biz/seal/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizSealEditParam bizSealEditParam) {
        bizSealService.edit(bizSealEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除印章管理
     *
     * @author wsx
     * @date  2025/01/24 14:38
     */
    @Operation(summary = "删除印章管理")
    @CommonLog("删除印章管理")
    @SaCheckPermission("/biz/seal/delete")
    @PostMapping("/biz/seal/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizSealIdParam> bizSealIdParamList) {
        bizSealService.delete(bizSealIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取印章管理详情
     *
     * @author wsx
     * @date  2025/01/24 14:38
     */
    @Operation(summary = "获取印章管理详情")
    @SaCheckPermission("/biz/seal/detail")
    @GetMapping("/biz/seal/detail")
    public CommonResult<BizSeal> detail(@Valid BizSealIdParam bizSealIdParam) {
        return CommonResult.data(bizSealService.detail(bizSealIdParam));
    }
    @Operation(summary = "印章列表")
    @SaCheckPermission("/biz/seal/list")
    @GetMapping("/biz/seal/list")
    public CommonResult<List<BizSeal>> list() {
        return CommonResult.data(bizSealService.list());
    }

}
