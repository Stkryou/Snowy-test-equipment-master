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
package vip.xiaonuo.biz.modular.car.controller;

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
import vip.xiaonuo.biz.modular.car.entity.BizCar;
import vip.xiaonuo.biz.modular.car.param.BizCarAddParam;
import vip.xiaonuo.biz.modular.car.param.BizCarEditParam;
import vip.xiaonuo.biz.modular.car.param.BizCarIdParam;
import vip.xiaonuo.biz.modular.car.param.BizCarPageParam;
import vip.xiaonuo.biz.modular.car.service.BizCarService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 车辆信息 控制器
 *
 * @author yjy
 * @date  2025/01/21 12:15
 */
@Tag(name = "车辆信息 控制器")
@RestController
@Validated
public class BizCarController {

    @Resource
    private BizCarService bizCarService;

    /**
     * 获取车辆信息 分页
     *
     * @author yjy
     * @date  2025/01/21 12:15
     */
    @Operation(summary = "获取车辆信息 分页")
    @SaCheckPermission("/biz/car/page")
    @GetMapping("/biz/car/page")
    public CommonResult<Page<BizCar>> page(BizCarPageParam bizCarPageParam) {
        return CommonResult.data(bizCarService.page(bizCarPageParam));
    }

    /**
     * 添加车辆信息 
     *
     * @author yjy
     * @date  2025/01/21 12:15
     */
    @Operation(summary = "添加车辆信息 ")
    @CommonLog("添加车辆信息 ")
    @SaCheckPermission("/biz/car/add")
    @PostMapping("/biz/car/add")
    public CommonResult<String> add(@RequestBody @Valid BizCarAddParam bizCarAddParam) {
        bizCarService.add(bizCarAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑车辆信息 
     *
     * @author yjy
     * @date  2025/01/21 12:15
     */
    @Operation(summary = "编辑车辆信息 ")
    @CommonLog("编辑车辆信息 ")
    @SaCheckPermission("/biz/car/edit")
    @PostMapping("/biz/car/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizCarEditParam bizCarEditParam) {
        bizCarService.edit(bizCarEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除车辆信息 
     *
     * @author yjy
     * @date  2025/01/21 12:15
     */
    @Operation(summary = "删除车辆信息 ")
    @CommonLog("删除车辆信息 ")
    @SaCheckPermission("/biz/car/delete")
    @PostMapping("/biz/car/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizCarIdParam> bizCarIdParamList) {
        bizCarService.delete(bizCarIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取车辆信息 详情
     *
     * @author yjy
     * @date  2025/01/21 12:15
     */
    @Operation(summary = "获取车辆信息 详情")
    @SaCheckPermission("/biz/car/detail")
    @GetMapping("/biz/car/detail")
    public CommonResult<BizCar> detail(@Valid BizCarIdParam bizCarIdParam) {
        return CommonResult.data(bizCarService.detail(bizCarIdParam));
    }

    /**
     * 获取有效车辆信息
     *
     * @author yong
     * @date  2025/02/17 16:15
     */
    @Operation(summary = "获取有效车辆信息")
    @SaCheckPermission("/biz/car/validList")
    @GetMapping("/biz/car/validList")
    public CommonResult<List<BizCar>> validList() {
        return CommonResult.data(bizCarService.validList());
    }
}
