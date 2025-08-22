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
package vip.xiaonuo.biz.modular.fangdu.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import vip.xiaonuo.biz.modular.fangdu.param.HistoryDataParam;
import vip.xiaonuo.biz.modular.youren.param.DeviceHistoryDataParam;
import vip.xiaonuo.biz.modular.youren.param.DeviceLastDataPointParam;
import vip.xiaonuo.biz.modular.youren.param.DeviceQueryParam;

import java.util.List;
import java.util.Map;

/**
 * 人员Service接口
 *
 * @author xuyuxiang
 * @date 2022/4/21 18:35
 **/
public interface FangDuService {


    List<Map> orgPage();

    Page<Map> devicePage(DeviceQueryParam deviceQueryParam);

    Page<Map> devicePage(vip.xiaonuo.biz.modular.fangdu.param.DeviceQueryParam deviceQueryParam);

    /**
     * 获取所有设备列表（不传参数）
     *
     * @return 设备列表
     */
    List<Map> getAllDevices();

    /**
     * 获取设备统计信息
     *
     * @param projectId 项目ID
     * @return 设备统计信息列表
     */
    List<Map<String, String>> getDeviceStatistics(vip.xiaonuo.biz.modular.fangdu.param.DeviceHistoryDataParam projectId);

    String pushCheck(String verify);

    /**
     * 获取设备历史数据前缀URL地址
     *
     * @return 历史数据服务器地址
     */
    String getHistoryServerAddress();

    /**
     * 查询当天设备变量历史数据
     *
     * @param deviceHistoryDataParam 查询参数
     * @return 历史数据列表
     */
    List<Map> getDeviceHistoryData(DeviceHistoryDataParam deviceHistoryDataParam);

    /**
     * 获取设备历史记录最新数据
     *
     * @param deviceLastDataPointParam 查询参数
     * @return 最新数据列表
     */
    List<Map> getDeviceLastDataPoint(DeviceLastDataPointParam deviceLastDataPointParam);

    HistoryDataParam getDeviceHistoryData(vip.xiaonuo.biz.modular.fangdu.param.DeviceHistoryDataParam deviceHistoryDataParam);

    List<Map> getDeviceLastDataPoint(vip.xiaonuo.biz.modular.fangdu.param.DeviceLastDataPointParam deviceLastDataPointParam);

    /**
     * 根据设备ID和变量ID获取最新数据值
     *
     * @param cusdeviceNo 设备ID
     * @param dataPointId 变量ID
     * @return 包含value值的Map对象
     */
    List<Map> getDeviceLastValue(vip.xiaonuo.biz.modular.fangdu.param.DeviceHistoryDataParam projectId);

    /**
     * 获取两个设备的历史数据并按照图表格式返回（默认查询当天数据）
     *
     * @param deviceHistoryChartParam 图表查询参数
     * @return 图表格式的数据
     */
    Map<String, Object> getDeviceHistoryDataForChart(String device1Id, String dataPoint1Id, String device1Name, String device2Id, String dataPoint2Id, String device2Name);

    HistoryDataParam getDevice30DaysRunRate(vip.xiaonuo.biz.modular.fangdu.param.DeviceHistoryDataParam projectid);

    List<Map> getDeviceRunRateToday(vip.xiaonuo.biz.modular.fangdu.param.DeviceHistoryDataParam projectId);

    List<Map<String, String>> getDeviceListForDisplay(String projectId);
}
