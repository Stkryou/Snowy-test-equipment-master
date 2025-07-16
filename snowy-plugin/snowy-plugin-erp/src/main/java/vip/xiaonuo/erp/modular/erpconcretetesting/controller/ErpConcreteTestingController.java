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
package vip.xiaonuo.erp.modular.erpconcretetesting.controller;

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
import vip.xiaonuo.erp.modular.erpconcretetesting.entity.ErpConcreteTesting;
import vip.xiaonuo.erp.modular.erpconcretetesting.param.ErpConcreteTestingAddParam;
import vip.xiaonuo.erp.modular.erpconcretetesting.param.ErpConcreteTestingEditParam;
import vip.xiaonuo.erp.modular.erpconcretetesting.param.ErpConcreteTestingIdParam;
import vip.xiaonuo.erp.modular.erpconcretetesting.param.ErpConcreteTestingPageParam;
import vip.xiaonuo.erp.modular.erpconcretetesting.service.ErpConcreteTestingService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * ERP混凝土检验记录控制器
 *
 * @author zhangp
 * @date  2025/07/11 18:22
 */
@Tag(name = "ERP混凝土检验记录控制器")
@RestController
@Validated
public class ErpConcreteTestingController {

    @Resource
    private ErpConcreteTestingService erpConcreteTestingService;

    /**
     * 获取ERP混凝土检验记录分页
     *
     * @author zhangp
     * @date  2025/07/11 18:22
     */
    @Operation(summary = "获取ERP混凝土检验记录分页")
    @SaCheckPermission("/erp/erpconcretetesting/page")
    @GetMapping("/erp/erpconcretetesting/page")
    public CommonResult<Page<ErpConcreteTesting>> page(ErpConcreteTestingPageParam erpConcreteTestingPageParam) {
        return CommonResult.data(erpConcreteTestingService.page(erpConcreteTestingPageParam));
    }

    /**
     * 添加ERP混凝土检验记录
     *
     * @author zhangp
     * @date  2025/07/11 18:22
     */
    @Operation(summary = "添加ERP混凝土检验记录")
    @CommonLog("添加ERP混凝土检验记录")
    @SaCheckPermission("/erp/erpconcretetesting/add")
    @PostMapping("/erp/erpconcretetesting/add")
    public CommonResult<String> add(@RequestBody @Valid ErpConcreteTestingAddParam erpConcreteTestingAddParam) {
        erpConcreteTestingService.add(erpConcreteTestingAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑ERP混凝土检验记录
     *
     * @author zhangp
     * @date  2025/07/11 18:22
     */
    @Operation(summary = "编辑ERP混凝土检验记录")
    @CommonLog("编辑ERP混凝土检验记录")
    @SaCheckPermission("/erp/erpconcretetesting/edit")
    @PostMapping("/erp/erpconcretetesting/edit")
    public CommonResult<String> edit(@RequestBody @Valid ErpConcreteTestingEditParam erpConcreteTestingEditParam) {
        erpConcreteTestingService.edit(erpConcreteTestingEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除ERP混凝土检验记录
     *
     * @author zhangp
     * @date  2025/07/11 18:22
     */
    @Operation(summary = "删除ERP混凝土检验记录")
    @CommonLog("删除ERP混凝土检验记录")
    @SaCheckPermission("/erp/erpconcretetesting/delete")
    @PostMapping("/erp/erpconcretetesting/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<ErpConcreteTestingIdParam> erpConcreteTestingIdParamList) {
        erpConcreteTestingService.delete(erpConcreteTestingIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取ERP混凝土检验记录详情
     *
     * @author zhangp
     * @date  2025/07/11 18:22
     */
    @Operation(summary = "获取ERP混凝土检验记录详情")
    @SaCheckPermission("/erp/erpconcretetesting/detail")
    @GetMapping("/erp/erpconcretetesting/detail")
    public CommonResult<ErpConcreteTesting> detail(@Valid ErpConcreteTestingIdParam erpConcreteTestingIdParam) {
        return CommonResult.data(erpConcreteTestingService.detail(erpConcreteTestingIdParam));
    }

}
