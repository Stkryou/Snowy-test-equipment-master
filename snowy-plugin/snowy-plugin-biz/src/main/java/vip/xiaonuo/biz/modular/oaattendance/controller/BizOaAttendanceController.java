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
package vip.xiaonuo.biz.modular.oaattendance.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.oaattendance.vo.BizOaAttendanceVO;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.oaattendance.entity.BizOaAttendance;
import vip.xiaonuo.biz.modular.oaattendance.param.BizOaAttendanceAddParam;
import vip.xiaonuo.biz.modular.oaattendance.param.BizOaAttendanceEditParam;
import vip.xiaonuo.biz.modular.oaattendance.param.BizOaAttendanceIdParam;
import vip.xiaonuo.biz.modular.oaattendance.param.BizOaAttendancePageParam;
import vip.xiaonuo.biz.modular.oaattendance.service.BizOaAttendanceService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 考勤主表控制器
 *
 * @author wsx
 * @date  2025/08/28 10:49
 */
@Tag(name = "考勤主表控制器")
@RestController
@Validated
public class BizOaAttendanceController {

    @Resource
    private BizOaAttendanceService bizOaAttendanceService;

    /**
     * 获取考勤主表分页
     *
     * @author wsx
     * @date  2025/08/28 10:49
     */
    @Operation(summary = "获取考勤主表分页")
    @SaCheckPermission("/biz/oaattendance/page")
    @GetMapping("/biz/oaattendance/page")
    public CommonResult<Page<BizOaAttendanceVO>> page(BizOaAttendancePageParam bizOaAttendancePageParam) {
        return CommonResult.data(bizOaAttendanceService.page(bizOaAttendancePageParam));
    }

    /**
     * 添加考勤主表
     *
     * @author wsx
     * @date  2025/08/28 10:49
     */
    @Operation(summary = "打卡")
    @CommonLog("打卡")
    @SaCheckPermission("/biz/oaattendance/add")
    @PostMapping("/biz/oaattendance/add")
    public CommonResult<String> add(@RequestBody @Valid BizOaAttendanceAddParam bizOaAttendanceAddParam) {
        bizOaAttendanceService.add(bizOaAttendanceAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑考勤主表
     *
     * @author wsx
     * @date  2025/08/28 10:49
     */
    @Operation(summary = "编辑考勤主表")
    @CommonLog("编辑考勤主表")
    @SaCheckPermission("/biz/oaattendance/edit")
    @PostMapping("/biz/oaattendance/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizOaAttendanceEditParam bizOaAttendanceEditParam) {
        bizOaAttendanceService.edit(bizOaAttendanceEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除考勤主表
     *
     * @author wsx
     * @date  2025/08/28 10:49
     */
    @Operation(summary = "删除考勤主表")
    @CommonLog("删除考勤主表")
    @SaCheckPermission("/biz/oaattendance/delete")
    @PostMapping("/biz/oaattendance/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizOaAttendanceIdParam> bizOaAttendanceIdParamList) {
        bizOaAttendanceService.delete(bizOaAttendanceIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取考勤主表详情
     *
     * @author wsx
     * @date  2025/08/28 10:49
     */
    @Operation(summary = "获取考勤主表详情")
    @SaCheckPermission("/biz/oaattendance/detail")
    @GetMapping("/biz/oaattendance/detail")
    public CommonResult<BizOaAttendance> detail(@Valid BizOaAttendanceIdParam bizOaAttendanceIdParam) {
        return CommonResult.data(bizOaAttendanceService.detail(bizOaAttendanceIdParam));
    }

}
