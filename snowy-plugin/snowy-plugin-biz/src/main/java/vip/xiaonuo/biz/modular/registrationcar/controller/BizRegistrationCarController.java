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
package vip.xiaonuo.biz.modular.registrationcar.controller;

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
import vip.xiaonuo.biz.modular.registrationcar.entity.BizRegistrationCar;
import vip.xiaonuo.biz.modular.registrationcar.param.BizRegistrationCarAddParam;
import vip.xiaonuo.biz.modular.registrationcar.param.BizRegistrationCarEditParam;
import vip.xiaonuo.biz.modular.registrationcar.param.BizRegistrationCarIdParam;
import vip.xiaonuo.biz.modular.registrationcar.param.BizRegistrationCarPageParam;
import vip.xiaonuo.biz.modular.registrationcar.service.BizRegistrationCarService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 用车登记控制器
 *
 * @author yjy
 * @date  2025/01/21 15:49
 */
@Tag(name = "用车登记控制器")
@RestController
@Validated
public class BizRegistrationCarController {

    @Resource
    private BizRegistrationCarService bizRegistrationCarService;

    /**
     * 获取用车登记分页
     *
     * @author yjy
     * @date  2025/01/21 15:49
     */
    @Operation(summary = "获取用车登记分页")
    @SaCheckPermission("/biz/registrationcar/page")
    @GetMapping("/biz/registrationcar/page")
    public CommonResult<Page<BizRegistrationCar>> page(BizRegistrationCarPageParam bizRegistrationCarPageParam) {
        return CommonResult.data(bizRegistrationCarService.page(bizRegistrationCarPageParam));
    }

    /**
     * 添加用车登记
     *
     * @author yjy
     * @date  2025/01/21 15:49
     */
    @Operation(summary = "添加用车登记")
    @CommonLog("添加用车登记")
    @SaCheckPermission("/biz/registrationcar/add")
    @PostMapping("/biz/registrationcar/add")
    public CommonResult<String> add(@RequestBody @Valid BizRegistrationCarAddParam bizRegistrationCarAddParam) {
        bizRegistrationCarService.add(bizRegistrationCarAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑用车登记
     *
     * @author yjy
     * @date  2025/01/21 15:49
     */
    @Operation(summary = "编辑用车登记")
    @CommonLog("编辑用车登记")
    @SaCheckPermission("/biz/registrationcar/edit")
    @PostMapping("/biz/registrationcar/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizRegistrationCarEditParam bizRegistrationCarEditParam) {
        bizRegistrationCarService.edit(bizRegistrationCarEditParam);
        return CommonResult.ok();
    }


    /**
     * 删除用车登记
     *
     * @author yjy
     * @date  2025/01/21 15:49
     */
    @Operation(summary = "删除用车登记")
    @CommonLog("删除用车登记")
    @SaCheckPermission("/biz/registrationcar/delete")
    @PostMapping("/biz/registrationcar/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizRegistrationCarIdParam> bizRegistrationCarIdParamList) {
        bizRegistrationCarService.delete(bizRegistrationCarIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取用车登记详情
     *
     * @author yjy
     * @date  2025/01/21 15:49
     */
    @Operation(summary = "获取用车登记详情")
    @SaCheckPermission("/biz/registrationcar/detail")
    @GetMapping("/biz/registrationcar/detail")
    public CommonResult<BizRegistrationCar> detail(@Valid BizRegistrationCarIdParam bizRegistrationCarIdParam) {
        return CommonResult.data(bizRegistrationCarService.detail(bizRegistrationCarIdParam));
    }

}
