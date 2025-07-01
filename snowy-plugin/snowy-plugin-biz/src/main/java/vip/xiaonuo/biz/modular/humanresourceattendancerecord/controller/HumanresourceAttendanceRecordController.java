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
package vip.xiaonuo.biz.modular.humanresourceattendancerecord.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.humanresourceattendancerecord.param.*;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.humanresourceattendancerecord.entity.HumanresourceAttendanceRecord;
import vip.xiaonuo.biz.modular.humanresourceattendancerecord.service.HumanresourceAttendanceRecordService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.io.IOException;
import java.util.List;

/**
 * 人事管理-考勤记录表控制器
 *
 * @author zhangp
 * @date  2025/06/05 08:51
 */
@Tag(name = "人事管理-考勤记录表控制器")
@RestController
@Validated
public class HumanresourceAttendanceRecordController {

    @Resource
    private HumanresourceAttendanceRecordService humanresourceAttendanceRecordService;

    /**
     * 获取人事管理-考勤记录表分页
     *
     * @author zhangp
     * @date  2025/06/05 08:51
     */
    @Operation(summary = "获取人事管理-考勤记录表分页")
    @SaCheckPermission("/biz/humanresourceattendancerecord/page")
    @GetMapping("/biz/humanresourceattendancerecord/page")
    public CommonResult<Page<HumanresourceAttendanceRecord>> page(HumanresourceAttendanceRecordPageParam humanresourceAttendanceRecordPageParam) {
        return CommonResult.data(humanresourceAttendanceRecordService.page(humanresourceAttendanceRecordPageParam));
    }

    /**
     * 添加人事管理-考勤记录表
     *
     * @author zhangp
     * @date  2025/06/05 08:51
     */
    @Operation(summary = "添加人事管理-考勤记录表")
    @CommonLog("添加人事管理-考勤记录表")
    @SaCheckPermission("/biz/humanresourceattendancerecord/add")
    @PostMapping("/biz/humanresourceattendancerecord/add")
    public CommonResult<String> add(@RequestBody @Valid HumanresourceAttendanceRecordAddParam humanresourceAttendanceRecordAddParam) {
        humanresourceAttendanceRecordService.add(humanresourceAttendanceRecordAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑人事管理-考勤记录表
     *
     * @author zhangp
     * @date  2025/06/05 08:51
     */
    @Operation(summary = "编辑人事管理-考勤记录表")
    @CommonLog("编辑人事管理-考勤记录表")
    @SaCheckPermission("/biz/humanresourceattendancerecord/edit")
    @PostMapping("/biz/humanresourceattendancerecord/edit")
    public CommonResult<String> edit(@RequestBody @Valid HumanresourceAttendanceRecordEditParam humanresourceAttendanceRecordEditParam) {
        humanresourceAttendanceRecordService.edit(humanresourceAttendanceRecordEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除人事管理-考勤记录表
     *
     * @author zhangp
     * @date  2025/06/05 08:51
     */
    @Operation(summary = "删除人事管理-考勤记录表")
    @CommonLog("删除人事管理-考勤记录表")
    @SaCheckPermission("/biz/humanresourceattendancerecord/delete")
    @PostMapping("/biz/humanresourceattendancerecord/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<HumanresourceAttendanceRecordIdParam> humanresourceAttendanceRecordIdParamList) {
        humanresourceAttendanceRecordService.delete(humanresourceAttendanceRecordIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取人事管理-考勤记录表详情
     *
     * @author zhangp
     * @date  2025/06/05 08:51
     */
    @Operation(summary = "获取人事管理-考勤记录表详情")
    @SaCheckPermission("/biz/humanresourceattendancerecord/detail")
    @GetMapping("/biz/humanresourceattendancerecord/detail")
    public CommonResult<HumanresourceAttendanceRecord> detail(@Valid HumanresourceAttendanceRecordIdParam humanresourceAttendanceRecordIdParam) {
        return CommonResult.data(humanresourceAttendanceRecordService.detail(humanresourceAttendanceRecordIdParam));
    }

    /**
     * 获取人事管理-单日考勤数据
     */
    @Operation(summary = "获取人事管理-单日考勤数据")
    @SaCheckPermission("/biz/humanresourceattendancerecord/day")
    @GetMapping("/biz/humanresourceattendancerecord/day")
    public CommonResult<List<JSONObject>> getDayData(@Valid HumanresourceAttendanceRecordDayParam dayParam){
        return CommonResult.data(humanresourceAttendanceRecordService.getDayData(dayParam));
    }

    /**
     * 获取人事管理-月度考勤数据
     */
    @Operation(summary = "获取人事管理-月度考勤数据")
    @SaCheckPermission("/biz/humanresourceattendancerecord/month")
    @GetMapping("/biz/humanresourceattendancerecord/month")
    public CommonResult<List<JSONObject>> getMonthData(@Valid HumanresourceAttendanceRecordMonthParam monthParam){
        return CommonResult.data(humanresourceAttendanceRecordService.getMonthData(monthParam));
    }

    /**
     * 获取人事管理-迟到数据
     */
    @Operation(summary = "获取人事管理-迟到数据")
    @SaCheckPermission("/biz/humanresourceattendancerecord/late")
    @GetMapping("/biz/humanresourceattendancerecord/late")
    public CommonResult<List<JSONObject>> getLateData(@Valid HumanresourceAttendanceRecordLateParam lateParam){
        return CommonResult.data(humanresourceAttendanceRecordService.getLateData(lateParam));
    }

    /**
     * 获取人事管理-个人数据
     */
    @Operation(summary = "获取人事管理-个人数据")
    @SaCheckPermission("/biz/humanresourceattendancerecord/person")
    @GetMapping("/biz/humanresourceattendancerecord/person")
    public CommonResult<List<JSONObject>> getPersonData(@Valid HumanresourceAttendanceRecordPersonParam personParam){
        return CommonResult.data(humanresourceAttendanceRecordService.gePersonData(personParam));
    }

    /**
     * 插入考勤事件数据
     */
    @PostMapping("/biz/humanresourceattendancerecord/getEventList")
    public CommonResult<JSONObject> getEventList(@RequestBody @Valid  List<HumanresourceAttendanceOriginEventParam> originEventParams){
        return CommonResult.data(humanresourceAttendanceRecordService.getEventList(originEventParams));
    }

    /**打卡数据导出**/
    @Operation(summary = "人事管理-打卡数据导出")
    @SaCheckPermission("/biz/humanresourceattendancerecord/export")
    @GetMapping("/biz/humanresourceattendancerecord/export")
    public void export(HumanresourceAttendanceRecordPageParam pageParam, String exportType, HttpServletResponse response) throws IOException {
        humanresourceAttendanceRecordService.export(pageParam, exportType, response);
    }

}
