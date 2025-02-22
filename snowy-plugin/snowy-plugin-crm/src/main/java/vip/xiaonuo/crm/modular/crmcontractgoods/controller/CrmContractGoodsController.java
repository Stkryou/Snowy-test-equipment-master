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
package vip.xiaonuo.crm.modular.crmcontractgoods.controller;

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
import vip.xiaonuo.crm.modular.crmcontractgoods.entity.CrmContractGoods;
import vip.xiaonuo.crm.modular.crmcontractgoods.param.CrmContractGoodsAddParam;
import vip.xiaonuo.crm.modular.crmcontractgoods.param.CrmContractGoodsEditParam;
import vip.xiaonuo.crm.modular.crmcontractgoods.param.CrmContractGoodsIdParam;
import vip.xiaonuo.crm.modular.crmcontractgoods.param.CrmContractGoodsPageParam;
import vip.xiaonuo.crm.modular.crmcontractgoods.service.CrmContractGoodsService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 合同产品控制器
 *
 * @author wsx
 * @date  2025/02/22 19:28
 */
@Tag(name = "合同产品控制器")
@RestController
@Validated
public class CrmContractGoodsController {

    @Resource
    private CrmContractGoodsService crmContractGoodsService;

    /**
     * 获取合同产品分页
     *
     * @author wsx
     * @date  2025/02/22 19:28
     */
    @Operation(summary = "获取合同产品分页")
    @SaCheckPermission("/crm/crmcontractgoods/page")
    @GetMapping("/crm/crmcontractgoods/page")
    public CommonResult<Page<CrmContractGoods>> page(CrmContractGoodsPageParam crmContractGoodsPageParam) {
        return CommonResult.data(crmContractGoodsService.page(crmContractGoodsPageParam));
    }

    /**
     * 添加合同产品
     *
     * @author wsx
     * @date  2025/02/22 19:28
     */
    @Operation(summary = "添加合同产品")
    @CommonLog("添加合同产品")
    @SaCheckPermission("/crm/crmcontractgoods/add")
    @PostMapping("/crm/crmcontractgoods/add")
    public CommonResult<String> add(@RequestBody @Valid CrmContractGoodsAddParam crmContractGoodsAddParam) {
        crmContractGoodsService.add(crmContractGoodsAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑合同产品
     *
     * @author wsx
     * @date  2025/02/22 19:28
     */
    @Operation(summary = "编辑合同产品")
    @CommonLog("编辑合同产品")
    @SaCheckPermission("/crm/crmcontractgoods/edit")
    @PostMapping("/crm/crmcontractgoods/edit")
    public CommonResult<String> edit(@RequestBody @Valid CrmContractGoodsEditParam crmContractGoodsEditParam) {
        crmContractGoodsService.edit(crmContractGoodsEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除合同产品
     *
     * @author wsx
     * @date  2025/02/22 19:28
     */
    @Operation(summary = "删除合同产品")
    @CommonLog("删除合同产品")
    @SaCheckPermission("/crm/crmcontractgoods/delete")
    @PostMapping("/crm/crmcontractgoods/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<CrmContractGoodsIdParam> crmContractGoodsIdParamList) {
        crmContractGoodsService.delete(crmContractGoodsIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取合同产品详情
     *
     * @author wsx
     * @date  2025/02/22 19:28
     */
    @Operation(summary = "获取合同产品详情")
    @SaCheckPermission("/crm/crmcontractgoods/detail")
    @GetMapping("/crm/crmcontractgoods/detail")
    public CommonResult<CrmContractGoods> detail(@Valid CrmContractGoodsIdParam crmContractGoodsIdParam) {
        return CommonResult.data(crmContractGoodsService.detail(crmContractGoodsIdParam));
    }

}
