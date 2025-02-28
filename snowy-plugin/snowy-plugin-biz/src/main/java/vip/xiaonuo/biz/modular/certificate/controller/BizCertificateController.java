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
package vip.xiaonuo.biz.modular.certificate.controller;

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
import vip.xiaonuo.biz.modular.certificate.entity.BizCertificate;
import vip.xiaonuo.biz.modular.certificate.param.BizCertificateAddParam;
import vip.xiaonuo.biz.modular.certificate.param.BizCertificateEditParam;
import vip.xiaonuo.biz.modular.certificate.param.BizCertificateIdParam;
import vip.xiaonuo.biz.modular.certificate.param.BizCertificatePageParam;
import vip.xiaonuo.biz.modular.certificate.service.BizCertificateService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 证件信息 控制器
 *
 * @author yong
 * @date  2025/02/28 11:03
 */
@Tag(name = "证件信息 控制器")
@RestController
@Validated
public class BizCertificateController {

    @Resource
    private BizCertificateService bizCertificateService;

    /**
     * 获取证件信息 分页
     *
     * @author yong
     * @date  2025/02/28 11:03
     */
    @Operation(summary = "获取证件信息 分页")
    @SaCheckPermission("/biz/certificate/page")
    @GetMapping("/biz/certificate/page")
    public CommonResult<Page<BizCertificate>> page(BizCertificatePageParam bizCertificatePageParam) {
        return CommonResult.data(bizCertificateService.page(bizCertificatePageParam));
    }

    /**
     * 添加证件信息 
     *
     * @author yong
     * @date  2025/02/28 11:03
     */
    @Operation(summary = "添加证件信息 ")
    @CommonLog("添加证件信息 ")
    @SaCheckPermission("/biz/certificate/add")
    @PostMapping("/biz/certificate/add")
    public CommonResult<String> add(@RequestBody @Valid BizCertificateAddParam bizCertificateAddParam) {
        bizCertificateService.add(bizCertificateAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑证件信息 
     *
     * @author yong
     * @date  2025/02/28 11:03
     */
    @Operation(summary = "编辑证件信息 ")
    @CommonLog("编辑证件信息 ")
    @SaCheckPermission("/biz/certificate/edit")
    @PostMapping("/biz/certificate/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizCertificateEditParam bizCertificateEditParam) {
        bizCertificateService.edit(bizCertificateEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除证件信息 
     *
     * @author yong
     * @date  2025/02/28 11:03
     */
    @Operation(summary = "删除证件信息 ")
    @CommonLog("删除证件信息 ")
    @SaCheckPermission("/biz/certificate/delete")
    @PostMapping("/biz/certificate/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizCertificateIdParam> bizCertificateIdParamList) {
        bizCertificateService.delete(bizCertificateIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取证件信息 详情
     *
     * @author yong
     * @date  2025/02/28 11:03
     */
    @Operation(summary = "获取证件信息 详情")
    @SaCheckPermission("/biz/certificate/detail")
    @GetMapping("/biz/certificate/detail")
    public CommonResult<BizCertificate> detail(@Valid BizCertificateIdParam bizCertificateIdParam) {
        return CommonResult.data(bizCertificateService.detail(bizCertificateIdParam));
    }

    /**
     * 获取证件信息列表
     *
     * @author yong
     * @date  2025/02/28 11:03
     */
    @Operation(summary = "获取证件信息列表")
    @SaCheckPermission("/biz/certificate/list")
    @GetMapping("/biz/certificate/list")
    public CommonResult<List<BizCertificate>> list(BizCertificatePageParam bizCertificatePageParam) {
        return CommonResult.data(bizCertificateService.list(bizCertificatePageParam));
    }

}
