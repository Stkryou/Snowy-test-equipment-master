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
package vip.xiaonuo.biz.modular.certificateborrow.controller;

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
import vip.xiaonuo.biz.modular.certificateborrow.entity.BizCertificateBorrow;
import vip.xiaonuo.biz.modular.certificateborrow.param.BizCertificateBorrowAddParam;
import vip.xiaonuo.biz.modular.certificateborrow.param.BizCertificateBorrowEditParam;
import vip.xiaonuo.biz.modular.certificateborrow.param.BizCertificateBorrowIdParam;
import vip.xiaonuo.biz.modular.certificateborrow.param.BizCertificateBorrowPageParam;
import vip.xiaonuo.biz.modular.certificateborrow.service.BizCertificateBorrowService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 证书借用控制器
 *
 * @author yong
 * @date  2025/02/28 11:36
 */
@Tag(name = "证书借用控制器")
@RestController
@Validated
public class BizCertificateBorrowController {

    @Resource
    private BizCertificateBorrowService bizCertificateBorrowService;

    /**
     * 获取证书借用分页
     *
     * @author yong
     * @date  2025/02/28 11:36
     */
    @Operation(summary = "获取证书借用分页")
    @SaCheckPermission("/biz/certificateborrow/page")
    @GetMapping("/biz/certificateborrow/page")
    public CommonResult<Page<BizCertificateBorrow>> page(BizCertificateBorrowPageParam bizCertificateBorrowPageParam) {
        return CommonResult.data(bizCertificateBorrowService.page(bizCertificateBorrowPageParam));
    }

    /**
     * 添加证书借用
     *
     * @author yong
     * @date  2025/02/28 11:36
     */
    @Operation(summary = "添加证书借用")
    @CommonLog("添加证书借用")
    @SaCheckPermission("/biz/certificateborrow/add")
    @PostMapping("/biz/certificateborrow/add")
    public CommonResult<String> add(@RequestBody @Valid BizCertificateBorrowAddParam bizCertificateBorrowAddParam) {
        bizCertificateBorrowService.add(bizCertificateBorrowAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑证书借用
     *
     * @author yong
     * @date  2025/02/28 11:36
     */
    @Operation(summary = "编辑证书借用")
    @CommonLog("编辑证书借用")
    @SaCheckPermission("/biz/certificateborrow/edit")
    @PostMapping("/biz/certificateborrow/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizCertificateBorrowEditParam bizCertificateBorrowEditParam) {
        bizCertificateBorrowService.edit(bizCertificateBorrowEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除证书借用
     *
     * @author yong
     * @date  2025/02/28 11:36
     */
    @Operation(summary = "删除证书借用")
    @CommonLog("删除证书借用")
    @SaCheckPermission("/biz/certificateborrow/delete")
    @PostMapping("/biz/certificateborrow/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizCertificateBorrowIdParam> bizCertificateBorrowIdParamList) {
        bizCertificateBorrowService.delete(bizCertificateBorrowIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取证书借用详情
     *
     * @author yong
     * @date  2025/02/28 11:36
     */
    @Operation(summary = "获取证书借用详情")
    @SaCheckPermission("/biz/certificateborrow/detail")
    @GetMapping("/biz/certificateborrow/detail")
    public CommonResult<BizCertificateBorrow> detail(@Valid BizCertificateBorrowIdParam bizCertificateBorrowIdParam) {
        return CommonResult.data(bizCertificateBorrowService.detail(bizCertificateBorrowIdParam));
    }

}
