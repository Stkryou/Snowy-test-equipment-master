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
package vip.xiaonuo.mes.modular.materialinfo.controller;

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


import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import vip.xiaonuo.mes.modular.materialinfo.entity.MaterialInfo;
import vip.xiaonuo.mes.modular.materialinfo.param.MaterialInfoAddParam;
import vip.xiaonuo.mes.modular.materialinfo.param.MaterialInfoEditParam;
import vip.xiaonuo.mes.modular.materialinfo.param.MaterialInfoIdParam;
import vip.xiaonuo.mes.modular.materialinfo.param.MaterialInfoPageParam;
import vip.xiaonuo.mes.modular.materialinfo.service.MaterialInfoService;

import java.util.List;

/**
 * 物料信息控制器
 *
 * @author yong
 * @date  2025/01/02 11:15
 */
@Tag(name = "物料信息控制器")
@RestController
@Validated
public class MaterialInfoController {

    @Resource
    private MaterialInfoService materialInfoService;

    /**
     * 获取物料信息分页
     *
     * @author yong
     * @date  2025/01/02 11:15
     */
    @Operation(summary = "获取物料信息分页")
    @SaCheckPermission("/biz/materialinfo/page")
    @GetMapping("/biz/materialinfo/page")
    public CommonResult<Page<MaterialInfo>> page(MaterialInfoPageParam materialInfoPageParam) {
        return CommonResult.data(materialInfoService.page(materialInfoPageParam));
    }

    /**
     * 添加物料信息
     *
     * @author yong
     * @date  2025/01/02 11:15
     */
    @Operation(summary = "添加物料信息")
    @CommonLog("添加物料信息")
    @SaCheckPermission("/biz/materialinfo/add")
    @PostMapping("/biz/materialinfo/add")
    public CommonResult<String> add(@RequestBody @Valid MaterialInfoAddParam materialInfoAddParam) {
        materialInfoService.add(materialInfoAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑物料信息
     *
     * @author yong
     * @date  2025/01/02 11:15
     */
    @Operation(summary = "编辑物料信息")
    @CommonLog("编辑物料信息")
    @SaCheckPermission("/biz/materialinfo/edit")
    @PostMapping("/biz/materialinfo/edit")
    public CommonResult<String> edit(@RequestBody @Valid MaterialInfoEditParam materialInfoEditParam) {
        materialInfoService.edit(materialInfoEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除物料信息
     *
     * @author yong
     * @date  2025/01/02 11:15
     */
    @Operation(summary = "删除物料信息")
    @CommonLog("删除物料信息")
    @SaCheckPermission("/biz/materialinfo/delete")
    @PostMapping("/biz/materialinfo/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<MaterialInfoIdParam> materialInfoIdParamList) {
        materialInfoService.delete(materialInfoIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取物料信息详情
     *
     * @author yong
     * @date  2025/01/02 11:15
     */
    @Operation(summary = "获取物料信息详情")
    @SaCheckPermission("/biz/materialinfo/detail")
    @GetMapping("/biz/materialinfo/detail")
    public CommonResult<MaterialInfo> detail(@Valid MaterialInfoIdParam materialInfoIdParam) {
        return CommonResult.data(materialInfoService.detail(materialInfoIdParam));
    }

    /**
     * 获取物料信息列表
     *
     * @author yong
     * @date  2025/01/02 11:15
     */
    @Operation(summary = "获取物料信息列表")
    @SaCheckPermission("/biz/materialinfo/list")
    @GetMapping("/biz/materialinfo/list")
    public CommonResult<List<MaterialInfo>> list(MaterialInfoPageParam materialInfoPageParam) {
        return CommonResult.data(materialInfoService.list(materialInfoPageParam));
    }

}
