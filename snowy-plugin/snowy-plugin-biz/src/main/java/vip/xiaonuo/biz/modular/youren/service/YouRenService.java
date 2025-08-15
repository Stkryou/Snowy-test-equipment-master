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
package vip.xiaonuo.biz.modular.youren.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import vip.xiaonuo.biz.modular.youren.param.DeviceQueryParam;
import vip.xiaonuo.biz.modular.youren.param.DeviceHistoryDataParam;
import vip.xiaonuo.biz.modular.youren.param.DeviceLastDataPointParam;
import vip.xiaonuo.biz.modular.youren.param.DeviceHistoryChartParam;

import java.util.List;
import java.util.Map;

/**
 * 人员Service接口
 *
 * @author xuyuxiang
 * @date 2022/4/21 18:35
 **/
public interface YouRenService {

    List<Map> orgPage();

    Page<Map> devicePage(DeviceQueryParam deviceQueryParam);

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
    List<Map<String, String>> getDeviceStatistics(String projectId);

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

    /**
     * 根据设备ID和变量ID获取最新数据值
     *
     * @param cusdeviceNo 设备ID
     * @param dataPointId 变量ID
     * @return 包含value值的Map对象
     */
    Map<String, Object> getDeviceLastValue(String cusdeviceNo, String dataPointId);

    /**
     * 获取两个设备的历史数据并按照图表格式返回（默认查询当天数据）
     *
     * @param deviceHistoryChartParam 图表查询参数
     * @return 图表格式的数据
     */
    Map<String, Object> getDeviceHistoryDataForChart(String device1Id, String dataPoint1Id, String device1Name, String device2Id, String dataPoint2Id, String device2Name);

    /**
     * 根据项目ID获取设备列表（传项目ID）
     *
     * @param projectId 项目ID
     * @return 设备列表
     */
    List<Map> getAllDevicesById(String projectId);

    /**
     * 获取所有设备稼动率当天信息
     *
     * @param projectId 项目ID
     * @return 设备稼动率当天信息
     */
    List<Map<String, Object>> getDeviceUtilizationRate(String projectId);

    /**
     * 根据项目ID获取设备名称和设备编号列表
     *
     * @param projectId 项目ID
     * @return 设备名称和设备编号列表
     */
    Map<String, Object> getCursDeviceNameAndUtilizationRate(String projectId);

    /**
     * 根据组织ID查询设备列表，过滤出当前组织的所有设备并返回大屏展示格式
     *
     * @param projectId 组织ID
     * @return 大屏展示格式的设备列表
     */
    List<Map<String, String>> getDeviceListForDisplay(String projectId);

}
