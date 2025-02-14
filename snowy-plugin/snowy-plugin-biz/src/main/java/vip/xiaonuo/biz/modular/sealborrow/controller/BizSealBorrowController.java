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
package vip.xiaonuo.biz.modular.sealborrow.controller;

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
import vip.xiaonuo.biz.modular.sealborrow.entity.BizSealBorrow;
import vip.xiaonuo.biz.modular.sealborrow.param.BizSealBorrowAddParam;
import vip.xiaonuo.biz.modular.sealborrow.param.BizSealBorrowEditParam;
import vip.xiaonuo.biz.modular.sealborrow.param.BizSealBorrowIdParam;
import vip.xiaonuo.biz.modular.sealborrow.param.BizSealBorrowPageParam;
import vip.xiaonuo.biz.modular.sealborrow.service.BizSealBorrowService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 印章借用控制器
 *
 * @author wsx
 * @date  2025/01/24 14:41
 */
@Tag(name = "印章借用控制器")
@RestController
@Validated
public class BizSealBorrowController {

    @Resource
    private BizSealBorrowService bizSealBorrowService;

    /**
     * 获取印章借用分页
     *
     * @author wsx
     * @date  2025/01/24 14:41
     */
    @Operation(summary = "获取印章借用分页")
    @SaCheckPermission("/biz/sealborrow/page")
    @GetMapping("/biz/sealborrow/page")
    public CommonResult<Page<BizSealBorrow>> page(BizSealBorrowPageParam bizSealBorrowPageParam) {
        return CommonResult.data(bizSealBorrowService.page(bizSealBorrowPageParam));
    }

    /**
     * 添加印章借用
     *
     * @author wsx
     * @date  2025/01/24 14:41
     */
    @Operation(summary = "添加印章借用")
    @CommonLog("添加印章借用")
    @SaCheckPermission("/biz/sealborrow/add")
    @PostMapping("/biz/sealborrow/add")
    public CommonResult<String> add(@RequestBody @Valid BizSealBorrowAddParam bizSealBorrowAddParam) {
        bizSealBorrowService.add(bizSealBorrowAddParam);
        return CommonResult.ok();
    }




    /**
     * 编辑印章借用
     *
     * @author wsx
     * @date  2025/01/24 14:41
     */
    @Operation(summary = "编辑印章借用")
    @CommonLog("编辑印章借用")
    @SaCheckPermission("/biz/sealborrow/edit")
    @PostMapping("/biz/sealborrow/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizSealBorrowEditParam bizSealBorrowEditParam) {
        bizSealBorrowService.edit(bizSealBorrowEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除印章借用
     *
     * @author wsx
     * @date  2025/01/24 14:41
     */
    @Operation(summary = "删除印章借用")
    @CommonLog("删除印章借用")
    @SaCheckPermission("/biz/sealborrow/delete")
    @PostMapping("/biz/sealborrow/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizSealBorrowIdParam> bizSealBorrowIdParamList) {
        bizSealBorrowService.delete(bizSealBorrowIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取印章借用详情
     *
     * @author wsx
     * @date  2025/01/24 14:41
     */
    @Operation(summary = "获取印章借用详情")
    @SaCheckPermission("/biz/sealborrow/detail")
    @GetMapping("/biz/sealborrow/detail")
    public CommonResult<BizSealBorrow> detail(@Valid BizSealBorrowIdParam bizSealBorrowIdParam) {
        return CommonResult.data(bizSealBorrowService.detail(bizSealBorrowIdParam));
    }

}
