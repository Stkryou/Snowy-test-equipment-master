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
package vip.xiaonuo.crm.modular.crmbusiness.controller;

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
import vip.xiaonuo.crm.modular.crmbusiness.entity.CrmBusiness;
import vip.xiaonuo.crm.modular.crmbusiness.param.CrmBusinessAddParam;
import vip.xiaonuo.crm.modular.crmbusiness.param.CrmBusinessEditParam;
import vip.xiaonuo.crm.modular.crmbusiness.param.CrmBusinessIdParam;
import vip.xiaonuo.crm.modular.crmbusiness.param.CrmBusinessPageParam;
import vip.xiaonuo.crm.modular.crmbusiness.service.CrmBusinessService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 商机管理控制器
 *
 * @author wsx
 * @date  2025/02/22 19:21
 */
@Tag(name = "商机管理控制器")
@RestController
@Validated
public class CrmBusinessController {

    @Resource
    private CrmBusinessService crmBusinessService;

    /**
     * 获取商机管理分页
     *
     * @author wsx
     * @date  2025/02/22 19:21
     */
    @Operation(summary = "获取商机管理分页")
    @SaCheckPermission("/crm/crmbusiness/page")
    @GetMapping("/crm/crmbusiness/page")
    public CommonResult<Page<CrmBusiness>> page(CrmBusinessPageParam crmBusinessPageParam) {
        return CommonResult.data(crmBusinessService.page(crmBusinessPageParam));
    }

    /**
     * 添加商机管理
     *
     * @author wsx
     * @date  2025/02/22 19:21
     */
    @Operation(summary = "添加商机管理")
    @CommonLog("添加商机管理")
    @SaCheckPermission("/crm/crmbusiness/add")
    @PostMapping("/crm/crmbusiness/add")
    public CommonResult<String> add(@RequestBody @Valid CrmBusinessAddParam crmBusinessAddParam) {
        crmBusinessService.add(crmBusinessAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑商机管理
     *
     * @author wsx
     * @date  2025/02/22 19:21
     */
    @Operation(summary = "编辑商机管理")
    @CommonLog("编辑商机管理")
    @SaCheckPermission("/crm/crmbusiness/edit")
    @PostMapping("/crm/crmbusiness/edit")
    public CommonResult<String> edit(@RequestBody @Valid CrmBusinessEditParam crmBusinessEditParam) {
        crmBusinessService.edit(crmBusinessEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除商机管理
     *
     * @author wsx
     * @date  2025/02/22 19:21
     */
    @Operation(summary = "删除商机管理")
    @CommonLog("删除商机管理")
    @SaCheckPermission("/crm/crmbusiness/delete")
    @PostMapping("/crm/crmbusiness/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<CrmBusinessIdParam> crmBusinessIdParamList) {
        crmBusinessService.delete(crmBusinessIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取商机管理详情
     *
     * @author wsx
     * @date  2025/02/22 19:21
     */
    @Operation(summary = "获取商机管理详情")
    @SaCheckPermission("/crm/crmbusiness/detail")
    @GetMapping("/crm/crmbusiness/detail")
    public CommonResult<CrmBusiness> detail(@Valid CrmBusinessIdParam crmBusinessIdParam) {
        return CommonResult.data(crmBusinessService.detail(crmBusinessIdParam));
    }

    /**
     * 创建合同
     *
     * @author wsx
     * @date  2025/02/22 19:21
     */
    @Operation(summary = "创建合同")
    @SaCheckPermission("/crm/crmbusiness/createContract")
    @PostMapping("/crm/crmbusiness/createContract")
    public CommonResult<String> createContract(@RequestBody @Valid CrmBusinessIdParam crmBusinessIdParam) {
        crmBusinessService.createContract(crmBusinessIdParam);
        return CommonResult.ok();
    }

}
