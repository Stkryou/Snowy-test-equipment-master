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
package vip.xiaonuo.mes.modular.smaterial.controller;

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
import vip.xiaonuo.mes.modular.smaterial.entity.WmsMaterial;
import vip.xiaonuo.mes.modular.smaterial.param.WmsMaterialAddParam;
import vip.xiaonuo.mes.modular.smaterial.param.WmsMaterialEditParam;
import vip.xiaonuo.mes.modular.smaterial.param.WmsMaterialIdParam;
import vip.xiaonuo.mes.modular.smaterial.param.WmsMaterialPageParam;
import vip.xiaonuo.mes.modular.smaterial.service.WmsMaterialService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 物料档案控制器
 *
 * @author qf
 * @date  2025/02/21 16:23
 */
@Tag(name = "物料档案控制器")
@RestController
@Validated
public class WmsMaterialController {

    @Resource
    private WmsMaterialService wmsMaterialService;

    /**
     * 获取物料档案分页
     *
     * @author qf
     * @date  2025/02/21 16:23
     */
    @Operation(summary = "获取物料档案分页")
    @SaCheckPermission("/wms/smaterial/page")
    @GetMapping("/wms/smaterial/page")
    public CommonResult<Page<WmsMaterial>> page(WmsMaterialPageParam wmsMaterialPageParam) {
        return CommonResult.data(wmsMaterialService.page(wmsMaterialPageParam));
    }

    /**
     * 添加物料档案
     *
     * @author qf
     * @date  2025/02/21 16:23
     */
    @Operation(summary = "添加物料档案")
    @CommonLog("添加物料档案")
    @SaCheckPermission("/wms/smaterial/add")
    @PostMapping("/wms/smaterial/add")
    public CommonResult<String> add(@RequestBody @Valid WmsMaterialAddParam wmsMaterialAddParam) {
        wmsMaterialService.add(wmsMaterialAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑物料档案
     *
     * @author qf
     * @date  2025/02/21 16:23
     */
    @Operation(summary = "编辑物料档案")
    @CommonLog("编辑物料档案")
    @SaCheckPermission("/wms/smaterial/edit")
    @PostMapping("/wms/smaterial/edit")
    public CommonResult<String> edit(@RequestBody @Valid WmsMaterialEditParam wmsMaterialEditParam) {
        wmsMaterialService.edit(wmsMaterialEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除物料档案
     *
     * @author qf
     * @date  2025/02/21 16:23
     */
    @Operation(summary = "删除物料档案")
    @CommonLog("删除物料档案")
    @SaCheckPermission("/wms/smaterial/delete")
    @PostMapping("/wms/smaterial/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<WmsMaterialIdParam> wmsMaterialIdParamList) {
        wmsMaterialService.delete(wmsMaterialIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取物料档案详情
     *
     * @author qf
     * @date  2025/02/21 16:23
     */
    @Operation(summary = "获取物料档案详情")
    @SaCheckPermission("/wms/smaterial/detail")
    @GetMapping("/wms/smaterial/detail")
    public CommonResult<WmsMaterial> detail(@Valid WmsMaterialIdParam wmsMaterialIdParam) {
        return CommonResult.data(wmsMaterialService.detail(wmsMaterialIdParam));
    }

}
