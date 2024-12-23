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
package vip.xiaonuo.flw.modular.seal.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.core.lang.tree.Tree;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.constraints.NotEmpty;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.flw.modular.seal.entity.FlwSeal;
import vip.xiaonuo.flw.modular.seal.param.FlwSealAddParam;
import vip.xiaonuo.flw.modular.seal.param.FlwSealEditParam;
import vip.xiaonuo.flw.modular.seal.param.FlwSealIdParam;
import vip.xiaonuo.flw.modular.seal.param.FlwSealPageParam;
import vip.xiaonuo.flw.modular.seal.service.FlwSealService;

import javax.validation.Valid;
import java.util.List;

/**
 * 印章管理控制器
 *
 * @author yubaoshan
 * @date  2024/08/04 23:24
 */
@Tag(name = "印章管理控制器")
@RestController
@Validated
public class FlwSealController {

    @Resource
    private FlwSealService flwSealService;

    /**
     * 获取印章管理分页
     *
     * @author yubaoshan
     * @date  2024/08/04 23:24
     */
    @Operation(summary = "获取印章管理分页")
    @SaCheckPermission("/flw/seal/page")
    @GetMapping("/flw/seal/page")
    public CommonResult<Page<FlwSeal>> page(FlwSealPageParam flwSealPageParam) {
        return CommonResult.data(flwSealService.page(flwSealPageParam));
    }

    /**
     * 添加印章管理
     *
     * @author yubaoshan
     * @date  2024/08/04 23:24
     */
    @Operation(summary = "添加印章管理")
    @CommonLog("添加印章管理")
    @SaCheckPermission("/flw/seal/add")
    @PostMapping("/flw/seal/add")
    public CommonResult<String> add(@RequestBody @Valid FlwSealAddParam flwSealAddParam) {
        flwSealService.add(flwSealAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑印章管理
     *
     * @author yubaoshan
     * @date  2024/08/04 23:24
     */
    @Operation(summary = "编辑印章管理")
    @CommonLog("编辑印章管理")
    @SaCheckPermission("/flw/seal/edit")
    @PostMapping("/flw/seal/edit")
    public CommonResult<String> edit(@RequestBody @Valid FlwSealEditParam flwSealEditParam) {
        flwSealService.edit(flwSealEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除印章管理
     *
     * @author yubaoshan
     * @date  2024/08/04 23:24
     */
    @Operation(summary = "删除印章管理")
    @CommonLog("删除印章管理")
    @SaCheckPermission("/flw/seal/delete")
    @PostMapping("/flw/seal/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<FlwSealIdParam> flwSealIdParamList) {
        flwSealService.delete(flwSealIdParamList);
        return CommonResult.ok();
    }

    /**
     * 印章设为默认
     *
     * @author yubaoshan
     * @date  2024/08/04 23:24
     */
    @Operation(summary = "印章设为默认")
    @CommonLog("印章设为默认")
    @SaCheckPermission("/flw/seal/setAsDefault")
    @PostMapping("/flw/seal/setAsDefault")
    public CommonResult<String> setAsDefault(@RequestBody @Valid FlwSealIdParam flwSealIdParam) {
        flwSealService.setAsDefault(flwSealIdParam);
        return CommonResult.ok();
    }

    /**
     * 获取印章管理详情
     *
     * @author yubaoshan
     * @date  2024/08/04 23:24
     */
    @Operation(summary = "获取印章管理详情")
    @SaCheckPermission("/flw/seal/detail")
    @GetMapping("/flw/seal/detail")
    public CommonResult<FlwSeal> detail(@Valid FlwSealIdParam flwSealIdParam) {
        return CommonResult.data(flwSealService.detail(flwSealIdParam));
    }

    /**
     * 获取印章管理机构树
     *
     * @author yubaoshan
     * @date  2024/08/04 23:24
     */
    @Operation(summary = "获取印章管理机构树")
    @SaCheckPermission("/flw/seal/orgTreeSelector")
    @GetMapping("/flw/seal/orgTreeSelector")
    public CommonResult<List<Tree<String>>> orgTreeSelector() {
        return CommonResult.data(flwSealService.orgTreeSelector());
    }
}
