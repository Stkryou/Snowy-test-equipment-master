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
package vip.xiaonuo.biz.modular.systemmanagement.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.official.param.BizOfficialUpdateParam;
import vip.xiaonuo.biz.modular.systemmanagement.param.*;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.systemmanagement.entity.BizSystemManagement;
import vip.xiaonuo.biz.modular.systemmanagement.service.BizSystemManagementService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 制度管理控制器
 *
 * @author anran
 * @date  2025/08/28 14:54
 */
@Tag(name = "制度管理控制器")
@RestController
@Validated
public class BizSystemManagementController {

    @Resource
    private BizSystemManagementService bizSystemManagementService;

    /**
     * 获取制度管理分页
     *
     * @author anran
     * @date  2025/08/28 14:54
     */
    @Operation(summary = "获取制度管理分页")
    @SaCheckPermission("/biz/systemmanagement/page")
    @GetMapping("/biz/systemmanagement/page")
    public CommonResult<Page<BizSystemManagement>> page(BizSystemManagementPageParam bizSystemManagementPageParam) {
        return CommonResult.data(bizSystemManagementService.page(bizSystemManagementPageParam));
    }

    /**
     * 添加制度管理
     *
     * @author anran
     * @date  2025/08/28 14:54
     */
    @Operation(summary = "添加制度管理")
    @CommonLog("添加制度管理")
    @SaCheckPermission("/biz/systemmanagement/add")
    @PostMapping("/biz/systemmanagement/add")
    public CommonResult<String> add(@RequestBody @Valid BizSystemManagementAddParam bizSystemManagementAddParam) {
        bizSystemManagementService.add(bizSystemManagementAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑制度管理
     *
     * @author anran
     * @date  2025/08/28 14:54
     */
    @Operation(summary = "编辑制度管理")
    @CommonLog("编辑制度管理")
    @SaCheckPermission("/biz/systemmanagement/edit")
    @PostMapping("/biz/systemmanagement/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizSystemManagementEditParam bizSystemManagementEditParam) {
        bizSystemManagementService.edit(bizSystemManagementEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除制度管理
     *
     * @author anran
     * @date  2025/08/28 14:54
     */
    @Operation(summary = "删除制度管理")
    @CommonLog("删除制度管理")
    @SaCheckPermission("/biz/systemmanagement/delete")
    @PostMapping("/biz/systemmanagement/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizSystemManagementIdParam> bizSystemManagementIdParamList) {
        bizSystemManagementService.delete(bizSystemManagementIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取制度管理详情
     *
     * @author anran
     * @date  2025/08/28 14:54
     */
    @Operation(summary = "获取制度管理详情")
    @SaCheckPermission("/biz/systemmanagement/detail")
    @GetMapping("/biz/systemmanagement/detail")
    public CommonResult<BizSystemManagement> detail(@Valid BizSystemManagementIdParam bizSystemManagementIdParam) {
        return CommonResult.data(bizSystemManagementService.detail(bizSystemManagementIdParam));
    }

    @Operation(summary = "更新状态")
    @SaCheckPermission("/biz/systemmanagement/changeStatus")
    @PostMapping("/biz/systemmanagement/changeStatus")
    public CommonResult<String> changeStatus(@RequestBody @Valid BizSystemManagementUpdateParam bizSystemManagementUpdateParam) {
        bizSystemManagementService.changeStatus(bizSystemManagementUpdateParam);
        return CommonResult.ok();
    }
}
