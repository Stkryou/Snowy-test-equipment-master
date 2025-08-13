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
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.youren.param.DeviceQueryParam;
import vip.xiaonuo.biz.modular.youren.service.YouRenService;
import vip.xiaonuo.common.pojo.CommonResult;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 人员控制器
 *
 * @author xuyuxiang
 * @date 2022/4/22 9:34
 **/
@Slf4j
@Tag(name = "人员控制器")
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
        List<Map<String, String>> result = new ArrayList<>();
        // 默认数据
        Map<String, String> onlineDevice = new HashMap<>();
        onlineDevice.put("backgroundColor", "#67C23A");
        onlineDevice.put("prefixText", "在线设备");
        onlineDevice.put("value", "0");
        onlineDevice.put("suffixText", "个");
        result.add(onlineDevice);

        Map<String, String> normalDevice = new HashMap<>();
        normalDevice.put("backgroundColor", "#409EFF");
        normalDevice.put("prefixText", "正常设备");
        normalDevice.put("value", "0");
        normalDevice.put("suffixText", "个");
        result.add(normalDevice);

        Map<String, String> alarmDevice = new HashMap<>();
        alarmDevice.put("backgroundColor", "#E6A23C");
        alarmDevice.put("prefixText", "报警设备");
        alarmDevice.put("value", "0");
        alarmDevice.put("suffixText", "个");
        result.add(alarmDevice);

        Map<String, String> todayAlarm = new HashMap<>();
        todayAlarm.put("backgroundColor", "#F56C6C");
        todayAlarm.put("prefixText", "今日报警数");
        todayAlarm.put("value", "0");
        todayAlarm.put("suffixText", "次");
        result.add(todayAlarm);
        try {
            List<Map> devices = youRenService.getAllDevices();
            if (devices != null && !devices.isEmpty()) {
                long onlineCount = devices.stream()
                        .filter(device -> device != null && device.containsKey("projectId") &&
                                projectid != null &&
                                projectid.equals(String.valueOf(device.get("projectId"))))
                        .filter(device -> device.containsKey("onlineOffline") &&
                                "1".equals(String.valueOf(device.get("onlineOffline"))))
                        .count();
                int currentOnlineValue = Integer.parseInt(result.get(0).get("value"));
                result.get(0).put("value", String.valueOf(currentOnlineValue + onlineCount));
            }
        } catch (Exception e) {
        }

        return CommonResult.data(result);
    }
}
