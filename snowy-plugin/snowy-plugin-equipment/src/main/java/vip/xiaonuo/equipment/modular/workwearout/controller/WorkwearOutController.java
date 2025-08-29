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
package vip.xiaonuo.equipment.modular.workwearout.controller;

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
import vip.xiaonuo.equipment.modular.workwearout.entity.WorkwearOut;
import vip.xiaonuo.equipment.modular.workwearout.param.*;
import vip.xiaonuo.equipment.modular.workwearout.service.WorkwearOutService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;
import java.util.Map;

/**
 * 工装出库控制器
 *
 * @author anran
 * @date  2025/08/26 10:29
 */
@Tag(name = "工装出库控制器")
@RestController
@Validated
public class WorkwearOutController {

    @Resource
    private WorkwearOutService workwearOutService;

    /**
     * 获取工装出库分页
     *
     * @author anran
     * @date  2025/08/26 10:29
     */
    @Operation(summary = "获取工装出库分页")
    @SaCheckPermission("/equipment/workwearout/page")
    @GetMapping("/equipment/workwearout/page")
    public CommonResult<Page<WorkwearOut>> page(WorkwearOutPageParam workwearOutPageParam) {
        return CommonResult.data(workwearOutService.page(workwearOutPageParam));
    }

    /**
     * 添加工装出库
     *
     * @author anran
     * @date  2025/08/26 10:29
     */
    @Operation(summary = "添加工装出库")
    @CommonLog("添加工装出库")
    @SaCheckPermission("/equipment/workwearout/add")
    @PostMapping("/equipment/workwearout/add")
    public CommonResult<String> add(@RequestBody @Valid WorkwearOutAddParam workwearOutAddParam) {
        workwearOutService.add(workwearOutAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑工装出库
     *
     * @author anran
     * @date  2025/08/26 10:29
     */
    @Operation(summary = "编辑工装出库")
    @CommonLog("编辑工装出库")
    @SaCheckPermission("/equipment/workwearout/edit")
    @PostMapping("/equipment/workwearout/edit")
    public CommonResult<String> edit(@RequestBody @Valid WorkwearOutEditParam workwearOutEditParam) {
        workwearOutService.edit(workwearOutEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除工装出库
     *
     * @author anran
     * @date  2025/08/26 10:29
     */
    @Operation(summary = "删除工装出库")
    @CommonLog("删除工装出库")
    @SaCheckPermission("/equipment/workwearout/delete")
    @PostMapping("/equipment/workwearout/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<WorkwearOutIdParam> workwearOutIdParamList) {
        workwearOutService.delete(workwearOutIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取工装出库详情
     *
     * @author anran
     * @date  2025/08/26 10:29
     */
    @Operation(summary = "获取工装出库详情")
    @SaCheckPermission("/equipment/workwearout/detail")
    @GetMapping("/equipment/workwearout/detail")
    public CommonResult<WorkwearOut> detail(@Valid WorkwearOutIdParam workwearOutIdParam) {
        return CommonResult.data(workwearOutService.detail(workwearOutIdParam));
    }

    @Operation(summary = "获取工装出库数量统计")
    @SaCheckPermission("/equipment/workwearout/getWorkwearNameAndCount")
    @GetMapping("/equipment/workwearout/getWorkwearNameAndCount")
    public CommonResult<List<Map<String, Object>>> detail() {
        return CommonResult.data(workwearOutService.getWorkwearNameAndCount());
    }

    @Operation(summary = "获取工装出库数量统计根据月")
    @SaCheckPermission("/equipment/workwearout/getWorkwearNameAndCountByMonth")
    @GetMapping("/equipment/workwearout/getWorkwearNameAndCountByMonth")
    public CommonResult<List<Map<String, Object>>> getWorkwearNameAndCountByMonth() {
        return CommonResult.data(workwearOutService.getWorkwearNameAndCountByMonth());
    }

    @Operation(summary = "获取工装出库数据")
    @SaCheckPermission("/equipment/workwearout/getWorkwearNameAndCountByMonth")
    @GetMapping("/equipment/workwearout/getWorkwearOutCollectionParam")
    public CommonResult<List<WorkwearOutCollectionParam>> getWorkwearOutCollectionParam() {
        return CommonResult.data(workwearOutService.getWorkwearOutCollectionParam());
    }


}
