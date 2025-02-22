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
package vip.xiaonuo.crm.modular.crmbusinessgoods.controller;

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
import vip.xiaonuo.crm.modular.crmbusinessgoods.entity.CrmBusinessGoods;
import vip.xiaonuo.crm.modular.crmbusinessgoods.param.CrmBusinessGoodsAddParam;
import vip.xiaonuo.crm.modular.crmbusinessgoods.param.CrmBusinessGoodsEditParam;
import vip.xiaonuo.crm.modular.crmbusinessgoods.param.CrmBusinessGoodsIdParam;
import vip.xiaonuo.crm.modular.crmbusinessgoods.param.CrmBusinessGoodsPageParam;
import vip.xiaonuo.crm.modular.crmbusinessgoods.service.CrmBusinessGoodsService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 商机产品控制器
 *
 * @author wsx
 * @date  2025/02/22 17:13
 */
@Tag(name = "商机产品控制器")
@RestController
@Validated
public class CrmBusinessGoodsController {

    @Resource
    private CrmBusinessGoodsService crmBusinessGoodsService;

    /**
     * 获取商机产品分页
     *
     * @author wsx
     * @date  2025/02/22 17:13
     */
    @Operation(summary = "获取商机产品分页")
    @SaCheckPermission("/crm/crmbusinessgoods/page")
    @GetMapping("/crm/crmbusinessgoods/page")
    public CommonResult<Page<CrmBusinessGoods>> page(CrmBusinessGoodsPageParam crmBusinessGoodsPageParam) {
        return CommonResult.data(crmBusinessGoodsService.page(crmBusinessGoodsPageParam));
    }

    /**
     * 添加商机产品
     *
     * @author wsx
     * @date  2025/02/22 17:13
     */
    @Operation(summary = "添加商机产品")
    @CommonLog("添加商机产品")
    @SaCheckPermission("/crm/crmbusinessgoods/add")
    @PostMapping("/crm/crmbusinessgoods/add")
    public CommonResult<String> add(@RequestBody @Valid List<CrmBusinessGoodsAddParam> crmBusinessGoodsAddParamList) {
        crmBusinessGoodsService.add(crmBusinessGoodsAddParamList);
        return CommonResult.ok();
    }

    /**
     * 编辑商机产品
     *
     * @author wsx
     * @date  2025/02/22 17:13
     */
    @Operation(summary = "编辑商机产品")
    @CommonLog("编辑商机产品")
    @SaCheckPermission("/crm/crmbusinessgoods/edit")
    @PostMapping("/crm/crmbusinessgoods/edit")
    public CommonResult<String> edit(@RequestBody @Valid CrmBusinessGoodsEditParam crmBusinessGoodsEditParam) {
        crmBusinessGoodsService.edit(crmBusinessGoodsEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除商机产品
     *
     * @author wsx
     * @date  2025/02/22 17:13
     */
    @Operation(summary = "删除商机产品")
    @CommonLog("删除商机产品")
    @SaCheckPermission("/crm/crmbusinessgoods/delete")
    @PostMapping("/crm/crmbusinessgoods/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<CrmBusinessGoodsIdParam> crmBusinessGoodsIdParamList) {
        crmBusinessGoodsService.delete(crmBusinessGoodsIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取商机产品详情
     *
     * @author wsx
     * @date  2025/02/22 17:13
     */
    @Operation(summary = "获取商机产品详情")
    @SaCheckPermission("/crm/crmbusinessgoods/detail")
    @GetMapping("/crm/crmbusinessgoods/detail")
    public CommonResult<CrmBusinessGoods> detail(@Valid CrmBusinessGoodsIdParam crmBusinessGoodsIdParam) {
        return CommonResult.data(crmBusinessGoodsService.detail(crmBusinessGoodsIdParam));
    }

}
