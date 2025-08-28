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
package vip.xiaonuo.biz.modular.trainingscheme.controller;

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
import vip.xiaonuo.biz.modular.trainingscheme.entity.BizTrainingScheme;
import vip.xiaonuo.biz.modular.trainingscheme.param.BizTrainingSchemeAddParam;
import vip.xiaonuo.biz.modular.trainingscheme.param.BizTrainingSchemeEditParam;
import vip.xiaonuo.biz.modular.trainingscheme.param.BizTrainingSchemeIdParam;
import vip.xiaonuo.biz.modular.trainingscheme.param.BizTrainingSchemePageParam;
import vip.xiaonuo.biz.modular.trainingscheme.service.BizTrainingSchemeService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 培训计划控制器
 *
 * @author wsx
 * @date  2025/08/28 17:44
 */
@Tag(name = "培训计划控制器")
@RestController
@Validated
public class BizTrainingSchemeController {

    @Resource
    private BizTrainingSchemeService bizTrainingSchemeService;

    /**
     * 获取培训计划分页
     *
     * @author wsx
     * @date  2025/08/28 17:44
     */
    @Operation(summary = "获取培训计划分页")
    @SaCheckPermission("/biz/trainingscheme/page")
    @GetMapping("/biz/trainingscheme/page")
    public CommonResult<Page<BizTrainingScheme>> page(BizTrainingSchemePageParam bizTrainingSchemePageParam) {
        return CommonResult.data(bizTrainingSchemeService.page(bizTrainingSchemePageParam));
    }

    /**
     * 添加培训计划
     *
     * @author wsx
     * @date  2025/08/28 17:44
     */
    @Operation(summary = "添加培训计划")
    @CommonLog("添加培训计划")
    @SaCheckPermission("/biz/trainingscheme/add")
    @PostMapping("/biz/trainingscheme/add")
    public CommonResult<String> add(@RequestBody @Valid BizTrainingSchemeAddParam bizTrainingSchemeAddParam) {
        bizTrainingSchemeService.add(bizTrainingSchemeAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑培训计划
     *
     * @author wsx
     * @date  2025/08/28 17:44
     */
    @Operation(summary = "编辑培训计划")
    @CommonLog("编辑培训计划")
    @SaCheckPermission("/biz/trainingscheme/edit")
    @PostMapping("/biz/trainingscheme/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizTrainingSchemeEditParam bizTrainingSchemeEditParam) {
        bizTrainingSchemeService.edit(bizTrainingSchemeEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除培训计划
     *
     * @author wsx
     * @date  2025/08/28 17:44
     */
    @Operation(summary = "删除培训计划")
    @CommonLog("删除培训计划")
    @SaCheckPermission("/biz/trainingscheme/delete")
    @PostMapping("/biz/trainingscheme/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizTrainingSchemeIdParam> bizTrainingSchemeIdParamList) {
        bizTrainingSchemeService.delete(bizTrainingSchemeIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取培训计划详情
     *
     * @author wsx
     * @date  2025/08/28 17:44
     */
    @Operation(summary = "获取培训计划详情")
    @SaCheckPermission("/biz/trainingscheme/detail")
    @GetMapping("/biz/trainingscheme/detail")
    public CommonResult<BizTrainingScheme> detail(@Valid BizTrainingSchemeIdParam bizTrainingSchemeIdParam) {
        return CommonResult.data(bizTrainingSchemeService.detail(bizTrainingSchemeIdParam));
    }

    /**
     * 获取培训计划列表
     *
     * @author wsx
     * @date  2025/08/28 17:44
     */
    @Operation(summary = "获取培训计划列表")
    @SaCheckPermission("/biz/trainingscheme/list")
    @GetMapping("/biz/trainingscheme/list")
    public CommonResult<List<BizTrainingScheme>> list() {
        return CommonResult.data(bizTrainingSchemeService.list());
    }

}
