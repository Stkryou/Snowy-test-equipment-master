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
package vip.xiaonuo.biz.modular.fangdu.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.xiaoymin.knife4j.annotations.ApiSupport;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import vip.xiaonuo.biz.modular.fangdu.param.DeviceHistoryDataParam;
import vip.xiaonuo.biz.modular.fangdu.param.DeviceLastDataPointParam;
import vip.xiaonuo.biz.modular.fangdu.param.DeviceQueryParam;
import vip.xiaonuo.biz.modular.fangdu.param.HistoryDataParam;
import vip.xiaonuo.biz.modular.fangdu.service.FangDuService;
import vip.xiaonuo.common.pojo.CommonResult;

import java.util.List;
import java.util.Map;

/**
 * 人员控制器
 *
 * @author xuyuxiang
 * @date 2022/4/22 9:34
 **/
@Slf4j
@Tag(name = "方度控制器")
@ApiSupport(author = "SNOWY_TEAM", order = 9)
@RestController
@Validated
public class FangDuController {

    @Resource
    private FangDuService youRenService;

    @Operation(summary = "获取有人Iot组织信息")
    @GetMapping("/fangdu/orgPage")
    public CommonResult<List<Map>> orgPage() {

        return CommonResult.data(youRenService.orgPage());
    }

    @Operation(summary = "获取设备列表")
    @GetMapping("/fangdu/devicePage")
    public CommonResult<Page<Map>> devicePage(DeviceQueryParam deviceQueryParam) {
        return CommonResult.data(youRenService.devicePage(deviceQueryParam));
    }

    @Operation(summary = "获取所有设备列表")
    @GetMapping("/fangdu/getAllDevices")
    public CommonResult<List<Map>> getAllDevices() {
        return CommonResult.data(youRenService.getAllDevices());
    }

    //    @Operation(summary = "推送校验")
    //    @GetMapping("/youren/pushCheck")
    //    public String pushCheck(String verify) {
    //        return youRenService.pushCheck(verify);
    //    }
    //
    //    @Operation(summary = "推送校验")
    //    @PostMapping("/youren/pushCheck")
    //    public String dataPush(String verify) {
    //        return youRenService.pushCheck(verify);
    //    }

    @Operation(summary = "获取设备统计信息")
    @PostMapping("/fangdu/getCusdevicesInfo")
    public CommonResult<List<Map<String, String>>> getCusdevicesInfo(@RequestBody  DeviceHistoryDataParam projectid) {
        return CommonResult.data(youRenService.getDeviceStatistics(projectid));
    }

    @Operation(summary = "获取设备历史记录最新数据")
    @PostMapping("/fangdu/getDeviceLastDataPoint")
    public CommonResult<List<Map>> getDeviceLastDataPoint(@RequestBody DeviceLastDataPointParam deviceLastDataPointParam) {
        return CommonResult.data(youRenService.getDeviceLastDataPoint(deviceLastDataPointParam));
    }

    @Operation(summary = "获取设备历史数据")
    @PostMapping("/fangdu/getDeviceHistoryData")
    public CommonResult<HistoryDataParam> getDeviceHistoryData(@RequestBody DeviceHistoryDataParam deviceHistoryDataParam) {
        return CommonResult.data(youRenService.getDeviceHistoryData(deviceHistoryDataParam));
    }

    @Operation(summary = "根据设备ID和变量ID获取最新数据值")
    @PostMapping("/fangdu/getDeviceLastValue")
    public CommonResult<List<Map>> getDeviceLastValue(@RequestBody DeviceHistoryDataParam projectId) {
        return CommonResult.data(youRenService.getDeviceLastValue(projectId));
    }

    @Operation(summary = "获取设备30日稼动率")
    @PostMapping("/fangdu/getDeviceRunRate")
    public CommonResult<HistoryDataParam> getDevice30DaysRunRate(@RequestBody DeviceHistoryDataParam projectId) {
        return CommonResult.data(youRenService.getDevice30DaysRunRate(projectId));
    }

    @Operation(summary = "当天设备稼动率")
    @PostMapping("/fangdu/getDeviceRunRateToday")
    public CommonResult<List<Map>> getDeviceRunRateToday(@RequestBody DeviceHistoryDataParam projectId) {
        return CommonResult.data(youRenService.getDeviceRunRateToday(projectId));
    }

    @Operation(summary = "获取大屏展示设备列表")
    @GetMapping("/fangdu/getDeviceListForDisplay")
    public CommonResult<List<Map<String, String>>> getDeviceListForDisplay(String projectId) {
        return CommonResult.data(youRenService.getDeviceListForDisplay(projectId));
    }
}
