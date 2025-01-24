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
package vip.xiaonuo.biz.modular.officesuppliesreceive.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.officesuppliesreceive.param.*;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.officesuppliesreceive.entity.BizOfficeSuppliesReceive;
import vip.xiaonuo.biz.modular.officesuppliesreceive.service.BizOfficeSuppliesReceiveService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 办公用品领用控制器
 *
 * @author wsx
 * @date  2025/01/23 11:43
 */
@Tag(name = "办公用品领用控制器")
@RestController
@Validated
public class BizOfficeSuppliesReceiveController {

    @Resource
    private BizOfficeSuppliesReceiveService bizOfficeSuppliesReceiveService;

    /**
     * 获取办公用品领用分页
     *
     * @author wsx
     * @date  2025/01/23 11:43
     */
    @Operation(summary = "获取办公用品领用分页")
    @SaCheckPermission("/biz/officesuppliesreceive/page")
    @GetMapping("/biz/officesuppliesreceive/page")
    public CommonResult<Page<BizOfficeSuppliesReceive>> page(BizOfficeSuppliesReceivePageParam bizOfficeSuppliesReceivePageParam) {
        return CommonResult.data(bizOfficeSuppliesReceiveService.page(bizOfficeSuppliesReceivePageParam));
    }

    /**
     * 添加办公用品领用
     *
     * @author wsx
     * @date  2025/01/23 11:43
     */
    @Operation(summary = "添加办公用品领用")
    @CommonLog("添加办公用品领用")
    @SaCheckPermission("/biz/officesuppliesreceive/add")
    @PostMapping("/biz/officesuppliesreceive/add")
    public CommonResult<String> add(@RequestBody @Valid BizOfficeSuppliesReceiveAddParam bizOfficeSuppliesReceiveAddParam) {
        bizOfficeSuppliesReceiveService.add(bizOfficeSuppliesReceiveAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑办公用品领用
     *
     * @author wsx
     * @date  2025/01/23 11:43
     */
    @Operation(summary = "编辑办公用品领用")
    @CommonLog("编辑办公用品领用")
    @SaCheckPermission("/biz/officesuppliesreceive/edit")
    @PostMapping("/biz/officesuppliesreceive/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizOfficeSuppliesReceiveEditParam bizOfficeSuppliesReceiveEditParam) {
        bizOfficeSuppliesReceiveService.edit(bizOfficeSuppliesReceiveEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除办公用品领用
     *
     * @author wsx
     * @date  2025/01/23 11:43
     */
    @Operation(summary = "删除办公用品领用")
    @CommonLog("删除办公用品领用")
    @SaCheckPermission("/biz/officesuppliesreceive/delete")
    @PostMapping("/biz/officesuppliesreceive/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizOfficeSuppliesReceiveIdParam> bizOfficeSuppliesReceiveIdParamList) {
        bizOfficeSuppliesReceiveService.delete(bizOfficeSuppliesReceiveIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取办公用品领用详情
     *
     * @author wsx
     * @date  2025/01/23 11:43
     */
    @Operation(summary = "获取办公用品领用详情")
    @SaCheckPermission("/biz/officesuppliesreceive/detail")
    @GetMapping("/biz/officesuppliesreceive/detail")
    public CommonResult<BizOfficeSuppliesReceive> detail(@Valid BizOfficeSuppliesReceiveIdParam bizOfficeSuppliesReceiveIdParam) {
        return CommonResult.data(bizOfficeSuppliesReceiveService.detail(bizOfficeSuppliesReceiveIdParam));
    }
    /**
     * 领用审批
     */
    @Operation(summary = "领用审批")
    @SaCheckPermission("/biz/officesuppliesreceive/approval")
    @PostMapping("/biz/officesuppliesreceive/approval")
    public CommonResult<String> approval(@RequestBody @Valid BizOfficeSuppliesReceiveApproveParam bizOfficeSuppliesReceiveApproveParam) {
        bizOfficeSuppliesReceiveService.approval(bizOfficeSuppliesReceiveApproveParam);
        return CommonResult.ok();
    }

}
