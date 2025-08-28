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
package vip.xiaonuo.biz.modular.official.controller;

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
import vip.xiaonuo.biz.modular.official.entity.BizOfficial;
import vip.xiaonuo.biz.modular.official.param.BizOfficialAddParam;
import vip.xiaonuo.biz.modular.official.param.BizOfficialEditParam;
import vip.xiaonuo.biz.modular.official.param.BizOfficialUpdateParam;
import vip.xiaonuo.biz.modular.official.param.BizOfficialIdParam;
import vip.xiaonuo.biz.modular.official.param.BizOfficialPageParam;
import vip.xiaonuo.biz.modular.official.service.BizOfficialService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 发文管理控制器
 *
 * @author anran
 * @date 2025/08/27 15:20
 */
@Tag(name = "发文管理控制器")
@RestController
@Validated
public class BizOfficialController {

    @Resource
    private BizOfficialService bizOfficialService;

    /**
     * 获取发文管理分页
     *
     * @author anran
     * @date 2025/08/27 15:20
     */
    @Operation(summary = "获取发文管理分页")
    @SaCheckPermission("/biz/official/page")
    @GetMapping("/biz/official/page")
    public CommonResult<Page<BizOfficial>> page(BizOfficialPageParam bizOfficialPageParam) {
        return CommonResult.data(bizOfficialService.page(bizOfficialPageParam));
    }

    /**
     * 添加发文管理
     *
     * @author anran
     * @date 2025/08/27 15:20
     */
    @Operation(summary = "添加发文管理")
    @CommonLog("添加发文管理")
    @SaCheckPermission("/biz/official/add")
    @PostMapping("/biz/official/add")
    public CommonResult<String> add(@RequestBody @Valid BizOfficialAddParam bizOfficialAddParam) {
        bizOfficialService.add(bizOfficialAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑发文管理
     *
     * @author anran
     * @date 2025/08/27 15:20
     */
    @Operation(summary = "编辑发文管理")
    @CommonLog("编辑发文管理")
    @SaCheckPermission("/biz/official/edit")
    @PostMapping("/biz/official/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizOfficialEditParam bizOfficialEditParam) {
        bizOfficialService.edit(bizOfficialEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除发文管理
     *
     * @author anran
     * @date 2025/08/27 15:20
     */
    @Operation(summary = "删除发文管理")
    @CommonLog("删除发文管理")
    @SaCheckPermission("/biz/official/delete")
    @PostMapping("/biz/official/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空") List<BizOfficialIdParam> bizOfficialIdParamList) {
        bizOfficialService.delete(bizOfficialIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取发文管理详情
     *
     * @author anran
     * @date 2025/08/27 15:20
     */
    @Operation(summary = "获取发文管理详情")
    @SaCheckPermission("/biz/official/detail")
    @GetMapping("/biz/official/detail")
    public CommonResult<BizOfficial> detail(@Valid BizOfficialIdParam bizOfficialIdParam) {
        return CommonResult.data(bizOfficialService.detail(bizOfficialIdParam));
    }

    @Operation(summary = "更新状态")
    @SaCheckPermission("/biz/official/changeStatus")
    @PostMapping("/biz/official/changeStatus")
    public CommonResult<String> changeStatus(@RequestBody @Valid BizOfficialUpdateParam bizOfficialUpdateParam) {
        bizOfficialService.changeStatus(bizOfficialUpdateParam);
        return CommonResult.ok();
    }
}
