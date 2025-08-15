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
package vip.xiaonuo.equipment.modular.iotconfig.controller;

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
import vip.xiaonuo.equipment.modular.iotconfig.entity.BizIotConfig;
import vip.xiaonuo.equipment.modular.iotconfig.param.BizIotConfigAddParam;
import vip.xiaonuo.equipment.modular.iotconfig.param.BizIotConfigEditParam;
import vip.xiaonuo.equipment.modular.iotconfig.param.BizIotConfigIdParam;
import vip.xiaonuo.equipment.modular.iotconfig.param.BizIotConfigPageParam;
import vip.xiaonuo.equipment.modular.iotconfig.service.BizIotConfigService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * iot配置表控制器
 *
 * @author wsx
 * @date  2025/08/14 10:12
 */
@Tag(name = "iot配置表控制器")
@RestController
@Validated
public class BizIotConfigController {

    @Resource
    private BizIotConfigService bizIotConfigService;

    /**
     * 获取iot配置表分页
     *
     * @author wsx
     * @date  2025/08/14 10:12
     */
    @Operation(summary = "获取iot配置表分页")
    @SaCheckPermission("/equipment/iotconfig/page")
    @GetMapping("/equipment/iotconfig/page")
    public CommonResult<Page<BizIotConfig>> page(BizIotConfigPageParam bizIotConfigPageParam) {
        return CommonResult.data(bizIotConfigService.page(bizIotConfigPageParam));
    }

    /**
     * 添加iot配置表
     *
     * @author wsx
     * @date  2025/08/14 10:12
     */
    @Operation(summary = "添加iot配置表")
    @CommonLog("添加iot配置表")
    @SaCheckPermission("/equipment/iotconfig/add")
    @PostMapping("/equipment/iotconfig/add")
    public CommonResult<String> add(@RequestBody @Valid BizIotConfigAddParam bizIotConfigAddParam) {
        bizIotConfigService.add(bizIotConfigAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑iot配置表
     *
     * @author wsx
     * @date  2025/08/14 10:12
     */
    @Operation(summary = "编辑iot配置表")
    @CommonLog("编辑iot配置表")
    @SaCheckPermission("/equipment/iotconfig/edit")
    @PostMapping("/equipment/iotconfig/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizIotConfigEditParam bizIotConfigEditParam) {
        bizIotConfigService.edit(bizIotConfigEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除iot配置表
     *
     * @author wsx
     * @date  2025/08/14 10:12
     */
    @Operation(summary = "删除iot配置表")
    @CommonLog("删除iot配置表")
    @SaCheckPermission("/equipment/iotconfig/delete")
    @PostMapping("/equipment/iotconfig/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizIotConfigIdParam> bizIotConfigIdParamList) {
        bizIotConfigService.delete(bizIotConfigIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取iot配置表详情
     *
     * @author wsx
     * @date  2025/08/14 10:12
     */
    @Operation(summary = "获取iot配置表详情")
    @SaCheckPermission("/equipment/iotconfig/detail")
    @GetMapping("/equipment/iotconfig/detail")
    public CommonResult<BizIotConfig> detail(@Valid BizIotConfigIdParam bizIotConfigIdParam) {
        return CommonResult.data(bizIotConfigService.detail(bizIotConfigIdParam));
    }

}
