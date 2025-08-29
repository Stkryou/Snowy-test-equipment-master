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
package vip.xiaonuo.biz.modular.oacompany.controller;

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
import vip.xiaonuo.biz.modular.oacompany.entity.BizOaCompany;
import vip.xiaonuo.biz.modular.oacompany.param.BizOaCompanyAddParam;
import vip.xiaonuo.biz.modular.oacompany.param.BizOaCompanyEditParam;
import vip.xiaonuo.biz.modular.oacompany.param.BizOaCompanyIdParam;
import vip.xiaonuo.biz.modular.oacompany.param.BizOaCompanyPageParam;
import vip.xiaonuo.biz.modular.oacompany.service.BizOaCompanyService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 公司考勤配置控制器
 *
 * @author wsx
 * @date  2025/08/28 10:46
 */
@Tag(name = "公司考勤配置控制器")
@RestController
@Validated
public class BizOaCompanyController {

    @Resource
    private BizOaCompanyService bizOaCompanyService;

    /**
     * 获取公司考勤配置分页
     *
     * @author wsx
     * @date  2025/08/28 10:46
     */
    @Operation(summary = "获取公司考勤配置分页")
    @SaCheckPermission("/biz/oacompany/page")
    @GetMapping("/biz/oacompany/page")
    public CommonResult<Page<BizOaCompany>> page(BizOaCompanyPageParam bizOaCompanyPageParam) {
        return CommonResult.data(bizOaCompanyService.page(bizOaCompanyPageParam));
    }

    /**
     * 添加公司考勤配置
     *
     * @author wsx
     * @date  2025/08/28 10:46
     */
    @Operation(summary = "添加公司考勤配置")
    @CommonLog("添加公司考勤配置")
    @SaCheckPermission("/biz/oacompany/add")
    @PostMapping("/biz/oacompany/add")
    public CommonResult<String> add(@RequestBody @Valid BizOaCompanyAddParam bizOaCompanyAddParam) {
        bizOaCompanyService.add(bizOaCompanyAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑公司考勤配置
     *
     * @author wsx
     * @date  2025/08/28 10:46
     */
    @Operation(summary = "编辑公司考勤配置")
    @CommonLog("编辑公司考勤配置")
    @SaCheckPermission("/biz/oacompany/edit")
    @PostMapping("/biz/oacompany/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizOaCompanyEditParam bizOaCompanyEditParam) {
        bizOaCompanyService.edit(bizOaCompanyEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除公司考勤配置
     *
     * @author wsx
     * @date  2025/08/28 10:46
     */
    @Operation(summary = "删除公司考勤配置")
    @CommonLog("删除公司考勤配置")
    @SaCheckPermission("/biz/oacompany/delete")
    @PostMapping("/biz/oacompany/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizOaCompanyIdParam> bizOaCompanyIdParamList) {
        bizOaCompanyService.delete(bizOaCompanyIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取公司考勤配置详情
     *
     * @author wsx
     * @date  2025/08/28 10:46
     */
    @Operation(summary = "获取公司考勤配置详情")
    @SaCheckPermission("/biz/oacompany/detail")
    @GetMapping("/biz/oacompany/detail")
    public CommonResult<BizOaCompany> detail(@Valid BizOaCompanyIdParam bizOaCompanyIdParam) {
        return CommonResult.data(bizOaCompanyService.detail(bizOaCompanyIdParam));
    }

}
