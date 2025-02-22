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
package vip.xiaonuo.wms.modular.stockremain.controller;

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
import vip.xiaonuo.wms.modular.stockremain.entity.StockRemain;
import vip.xiaonuo.wms.modular.stockremain.param.StockRemainAddParam;
import vip.xiaonuo.wms.modular.stockremain.param.StockRemainEditParam;
import vip.xiaonuo.wms.modular.stockremain.param.StockRemainIdParam;
import vip.xiaonuo.wms.modular.stockremain.param.StockRemainPageParam;
import vip.xiaonuo.wms.modular.stockremain.service.StockRemainService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 库存表控制器
 *
 * @author yong
 * @date  2025/02/22 20:20
 */
@Tag(name = "库存表控制器")
@RestController
@Validated
public class StockRemainController {

    @Resource
    private StockRemainService stockRemainService;

    /**
     * 获取库存表分页
     *
     * @author yong
     * @date  2025/02/22 20:20
     */
    @Operation(summary = "获取库存表分页")
    @SaCheckPermission("/wms/stockremain/page")
    @GetMapping("/wms/stockremain/page")
    public CommonResult<Page<StockRemain>> page(StockRemainPageParam stockRemainPageParam) {
        return CommonResult.data(stockRemainService.page(stockRemainPageParam));
    }

    /**
     * 添加库存表
     *
     * @author yong
     * @date  2025/02/22 20:20
     */
    @Operation(summary = "添加库存表")
    @CommonLog("添加库存表")
    @SaCheckPermission("/wms/stockremain/add")
    @PostMapping("/wms/stockremain/add")
    public CommonResult<String> add(@RequestBody @Valid StockRemainAddParam stockRemainAddParam) {
        stockRemainService.add(stockRemainAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑库存表
     *
     * @author yong
     * @date  2025/02/22 20:20
     */
    @Operation(summary = "编辑库存表")
    @CommonLog("编辑库存表")
    @SaCheckPermission("/wms/stockremain/edit")
    @PostMapping("/wms/stockremain/edit")
    public CommonResult<String> edit(@RequestBody @Valid StockRemainEditParam stockRemainEditParam) {
        stockRemainService.edit(stockRemainEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除库存表
     *
     * @author yong
     * @date  2025/02/22 20:20
     */
    @Operation(summary = "删除库存表")
    @CommonLog("删除库存表")
    @SaCheckPermission("/wms/stockremain/delete")
    @PostMapping("/wms/stockremain/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<StockRemainIdParam> stockRemainIdParamList) {
        stockRemainService.delete(stockRemainIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取库存表详情
     *
     * @author yong
     * @date  2025/02/22 20:20
     */
    @Operation(summary = "获取库存表详情")
    @SaCheckPermission("/wms/stockremain/detail")
    @GetMapping("/wms/stockremain/detail")
    public CommonResult<StockRemain> detail(@Valid StockRemainIdParam stockRemainIdParam) {
        return CommonResult.data(stockRemainService.detail(stockRemainIdParam));
    }

}
