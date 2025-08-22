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
package vip.xiaonuo.biz.modular.youren.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.xiaoymin.knife4j.annotations.ApiSupport;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.youren.param.DeviceQueryParam;
import vip.xiaonuo.biz.modular.youren.param.DeviceLastDataPointParam;
import vip.xiaonuo.biz.modular.youren.param.DeviceHistoryDataParam;
import vip.xiaonuo.biz.modular.youren.param.DeviceHistoryChartParam;
import vip.xiaonuo.biz.modular.youren.service.YouRenService;
import vip.xiaonuo.common.pojo.CommonResult;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Map;

/**
 * 人员控制器
 *
 * @author xuyuxiang
 * @date 2022/4/22 9:34
 **/
@Slf4j
@Tag(name = "有人云控制器")
@ApiSupport(author = "SNOWY_TEAM", order = 9)
@RestController
@Validated
public class YouRenController {

    @Resource
    private YouRenService youRenService;

    @Operation(summary = "获取有人Iot组织信息")
    @GetMapping("/youren/orgPage")
    public CommonResult<List<Map>> orgPage() {

        return CommonResult.data(youRenService.orgPage());
    }

    @Operation(summary = "获取设备列表")
    @GetMapping("/youren/devicePage")
    public CommonResult<Page<Map>> devicePage(DeviceQueryParam deviceQueryParam) {
        return CommonResult.data(youRenService.devicePage(deviceQueryParam));
    }

    @Operation(summary = "获取所有设备列表")
    @GetMapping("/youren/getAllDevices")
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
    @GetMapping("/youren/getCusdevicesInfo")
    public CommonResult<List<Map<String, String>>> getCusdevicesInfo(String projectid) {
        return CommonResult.data(youRenService.getDeviceStatistics(projectid));
    }

    @Operation(summary = "获取设备历史记录最新数据")
    @PostMapping("/youren/getDeviceLastDataPoint")
    public CommonResult<List<Map>> getDeviceLastDataPoint(@RequestBody DeviceLastDataPointParam deviceLastDataPointParam) {
        return CommonResult.data(youRenService.getDeviceLastDataPoint(deviceLastDataPointParam));
    }

    @Operation(summary = "获取设备历史数据")
    @PostMapping("/youren/getDeviceHistoryData")
    public CommonResult<List<Map>> getDeviceHistoryData(@RequestBody DeviceHistoryDataParam deviceHistoryDataParam) {
        return CommonResult.data(youRenService.getDeviceHistoryData(deviceHistoryDataParam));
    }

    @Operation(summary = "根据设备ID和变量ID获取最新数据值")
    @GetMapping("/youren/getDeviceLastValue")
    public CommonResult<Map<String, Object>> getDeviceLastValue(String cusdeviceNo, String dataPointId) {
        return CommonResult.data(youRenService.getDeviceLastValue(cusdeviceNo, dataPointId));
    }

    @Operation(summary = "获取两个设备的历史数据用于图表显示（默认查询当天数据）")
    @GetMapping("/youren/getDeviceHistoryDataForChart")
    public CommonResult<Map<String, Object>> getDeviceHistoryDataForChart(String device1Id, String dataPoint1Id, String device1Name, String device2Id, String dataPoint2Id, String device2Name) {
        return CommonResult.data(youRenService.getDeviceHistoryDataForChart(device1Id, dataPoint1Id, device1Name, device2Id, dataPoint2Id, device2Name));
    }

    @Operation(summary = "获取当天设备稼动率信息")
    @GetMapping("/youren/getDeviceUtilizationRate")
    public CommonResult<List<Map<String, Object>>> getDeviceUtilizationRate(String projectId) {
        return CommonResult.data(youRenService.getDeviceUtilizationRate(projectId));
    }

    @Operation(summary = "获取设备名称和设备编号列表")
    @GetMapping("/youren/getCursDeviceNameAndUtilizationRate")
    public CommonResult<Map<String, Object>> getCursDeviceNameAndUtilizationRate(String projectId) {
        return CommonResult.data(youRenService.getCursDeviceNameAndUtilizationRate(projectId));
    }

    @Operation(summary = "获取根据项目ID的设备列表")
    @GetMapping("/youren/getAllDevicesById")
    public CommonResult<List<Map>> getAllDevicesById(String projectId) {
        return CommonResult.data(youRenService.getAllDevicesById(projectId));
    }

    @Operation(summary = "获取大屏展示设备列表")
    @GetMapping("/youren/getDeviceListForDisplay")
    public CommonResult<List<Map<String, String>>> getDeviceListForDisplay(
                                                                           @io.swagger.v3.oas.annotations.Parameter(description = "组织ID", required = true) String projectId) {
        if (projectId == null || projectId.trim().isEmpty()) {
            return CommonResult.error("组织ID不能为空");
        }
        return CommonResult.data(youRenService.getDeviceListForDisplay(projectId));
    }

}
