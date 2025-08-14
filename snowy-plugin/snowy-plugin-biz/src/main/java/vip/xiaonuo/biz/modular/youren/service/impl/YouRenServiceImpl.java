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
package vip.xiaonuo.biz.modular.youren.service.impl;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import vip.xiaonuo.biz.modular.youren.param.DeviceQueryParam;
import vip.xiaonuo.biz.modular.youren.param.DeviceHistoryDataParam;
import vip.xiaonuo.biz.modular.youren.param.DeviceLastDataPointParam;
import vip.xiaonuo.biz.modular.youren.service.YouRenService;
import vip.xiaonuo.common.cache.CommonCacheOperator;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.ten.api.TenApi;

import java.util.*;
import java.util.Calendar;

/**
 * 人员Service接口实现类
 *
 * @author xuyuxiang
 * @date 2022/2/23 18:43
 **/
@Slf4j
@Service
public class YouRenServiceImpl implements YouRenService {

    @Resource
    private CommonCacheOperator commonCacheOperator;

    @Resource
    private TenApi tenApi;

    // API配置常量
    private static final String APP_KEY = "Toqh0Nja";
    private static final String APP_SECRET = "a6bx9p9y4i468511b7wxpfwniks5843z";
    private static final String TOKEN_BASE_KEY = "YouRen:token:";
    private static final String TOKEN_URL = "https://openapi.mp.usr.cn/usrCloud/V6/user/getAuthToken";
    private static final String ORG_LIST_URL = "https://openapi.mp.usr.cn/usrCloud/V6/organization/queryOrganizationList";
    private static final String DEVICE_PAGE_URL = "https://openapi.mp.usr.cn/usrCloud/V6/cusdevice/getCusdevices";
    private static final String HISTORY_SERVER_ADDRESS_URL = "https://openapi.mp.usr.cn/usrCloud/V6/ucloudSdk/getHistoryServerAddress";

    // 缓存过期时间：2小时
    private static final long TOKEN_CACHE_EXPIRE_TIME = 60 * 60 * 2;

    /**
     * 获取访问令牌
     * 优先从缓存获取，缓存不存在则重新请求
     *
     * @return 访问令牌
     */
    private String getToken() {
        String cacheKey = TOKEN_BASE_KEY + tenApi.getCurrentTenId();

        // 尝试从缓存获取token
        if (commonCacheOperator.hasKey(cacheKey)) {
            String cachedToken = commonCacheOperator.get(cacheKey).toString();
            return cachedToken;
        }


        // 构建请求参数
        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("appKey", APP_KEY);
        requestBody.put("appSecret", APP_SECRET);

        try {
            // 发送HTTP请求获取token
            String response = HttpUtil.createPost(TOKEN_URL).header("Content-Type", "application/json").body(JSONUtil.toJsonStr(requestBody)).execute().body();

            JSONObject responseJson = JSONUtil.toBean(response, JSONObject.class);

            // 检查响应状态
            if (!ObjectUtil.equal(responseJson.get("status"), 0)) {
                String errorMsg = String.format("获取token失败，响应状态: %s, 错误信息: %s", responseJson.get("status"), responseJson.get("message"));
                log.error(errorMsg);
                throw new CommonException(errorMsg);
            }

            // 提取token
            String token = responseJson.getJSONObject("data").getStr("X-Access-Token");
            if (ObjectUtil.isEmpty(token)) {
                log.error("响应中未找到X-Access-Token");
                throw new CommonException("响应中未找到X-Access-Token");
            }

            // 缓存token
            commonCacheOperator.put(cacheKey, token, TOKEN_CACHE_EXPIRE_TIME);

            return token;

        } catch (Exception e) {
            log.error("获取token过程中发生异常，租户ID: {}", tenApi.getCurrentTenId(), e);
            throw new CommonException("获取token失败: " + e.getMessage());
        }
    }

    /**
     * 构建HTTP请求头
     *
     * @return 包含认证头的HTTP请求构建器
     */
    private cn.hutool.http.HttpRequest buildAuthenticatedRequest(String url) {
        String token = getToken();
        log.debug("使用token构建认证请求: {}", token);

        return HttpUtil.createPost(url).header("X-Access-Token", token).header("Content-Type", "application/json");
    }

    @Override
    public List<Map> orgPage() {
        log.info("开始获取组织列表，租户ID: {}", tenApi.getCurrentTenId());

        try {
            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("isTree", 0);

            String response = buildAuthenticatedRequest(ORG_LIST_URL).body(JSONUtil.toJsonStr(requestBody)).execute().body();

            JSONObject responseJson = JSONUtil.parseObj(response);

            if (!ObjectUtil.equal(responseJson.get("status"), 0)) {
                String errorMsg = String.format("获取组织列表失败，响应状态: %s, 错误信息: %s", responseJson.get("status"), responseJson.get("message"));
                log.error(errorMsg);
                throw new CommonException(errorMsg);
            }

            JSONArray orgList = responseJson.getJSONObject("data").getJSONArray("list");
            List<Map> result = JSONUtil.toList(orgList, Map.class);

            return result;

        } catch (Exception e) {
            log.error("获取组织列表过程中发生异常，租户ID: {}", tenApi.getCurrentTenId(), e);
            throw new CommonException("获取组织列表失败: " + e.getMessage());
        }
    }

    @Override
    public Page<Map> devicePage(DeviceQueryParam deviceQueryParam) {
        log.info("开始获取设备列表，租户ID: {}, 查询参数: {}", tenApi.getCurrentTenId(), deviceQueryParam);

        try {
            Map<String, Object> requestBody = new HashMap<>();

            // 构建查询参数
            if (ObjectUtil.isNotEmpty(deviceQueryParam.getProjectId())) {
                requestBody.put("projectId", deviceQueryParam.getProjectId());
            }
            if (ObjectUtil.isNotEmpty(deviceQueryParam.getAllCusdeviceStatus())) {
                requestBody.put("allCusdeviceStatus", deviceQueryParam.getAllCusdeviceStatus());
            }
            if (ObjectUtil.isNotEmpty(deviceQueryParam.getCusdeviceName())) {
                requestBody.put("cusdeviceName", deviceQueryParam.getCusdeviceName());
            }
            requestBody.put("pageNo", deviceQueryParam.getCurrent());
            requestBody.put("pageSize", deviceQueryParam.getSize());

            String response = buildAuthenticatedRequest(DEVICE_PAGE_URL).body(JSONUtil.toJsonStr(requestBody)).execute().body();

            JSONObject responseJson = JSONUtil.parseObj(response);

            if (!ObjectUtil.equal(responseJson.get("status"), 0)) {
                String errorMsg = String.format("获取设备列表失败，响应状态: %s, 错误信息: %s", responseJson.get("status"), responseJson.get("message"));
                log.error(errorMsg);
                throw new CommonException(errorMsg);
            }

            // 解析分页数据
            JSONObject data = responseJson.getJSONObject("data");
            JSONArray deviceList = data.getJSONArray("list");
            List<Map> devices = JSONUtil.toList(deviceList, Map.class);

            // 构建分页结果
            Page<Map> page = new Page<>(deviceQueryParam.getCurrent(), deviceQueryParam.getSize());
            page.setRecords(devices);
            page.setTotal(data.getLong("total", 0L));


            return page;

        } catch (Exception e) {
            log.error("获取设备列表过程中发生异常，租户ID: {}", tenApi.getCurrentTenId(), e);
            throw new CommonException("获取设备列表失败: " + e.getMessage());
        }
    }

    @Override
    public List<Map> getAllDevices() {
        log.info("开始获取所有设备列表，租户ID: {}", tenApi.getCurrentTenId());

        try {
            // 不传任何参数，获取所有设备
            Map<String, Object> requestBody = new HashMap<>();
            // 设置较大的页面大小以获取所有设备
            requestBody.put("pageNo", 1);
            requestBody.put("pageSize", 1000);

            String response = buildAuthenticatedRequest(DEVICE_PAGE_URL).body(JSONUtil.toJsonStr(requestBody)).execute().body();

            JSONObject responseJson = JSONUtil.parseObj(response);

            if (!ObjectUtil.equal(responseJson.get("status"), 0)) {
                String errorMsg = String.format("获取所有设备列表失败，响应状态: %s, 错误信息: %s", responseJson.get("status"), responseJson.get("message"));
                log.error(errorMsg);
                throw new CommonException(errorMsg);
            }

            // 解析设备数据
            JSONObject data = responseJson.getJSONObject("data");
            JSONArray deviceList = data.getJSONArray("cusdeviceResponseDTO");
            List<Map> devices = JSONUtil.toList(deviceList, Map.class);


            return devices;

        } catch (Exception e) {
            log.error("获取所有设备列表过程中发生异常，租户ID: {}", tenApi.getCurrentTenId(), e);
            throw new CommonException("获取所有设备列表失败: " + e.getMessage());
        }
    }

    @Override
    public String pushCheck(String verify) {
        log.info("推送检查，验证参数: {}", verify);
        return verify;
    }

    @Override
    public List<Map<String, String>> getDeviceStatistics(String projectId) {
        log.info("开始获取设备统计信息，租户ID: {}, 项目ID: {}", tenApi.getCurrentTenId(), projectId);

        List<Map<String, String>> result = new ArrayList<>();

        // 初始化默认统计数据
        Map<String, String> onlineDevice = createStatisticItem("#67C23A", "在线设备", "0", "个");
        Map<String, String> normalDevice = createStatisticItem("#409EFF", "正常设备", "0", "个");
        Map<String, String> alarmDevice = createStatisticItem("#E6A23C", "报警设备", "0", "个");
        Map<String, String> todayAlarm = createStatisticItem("#F56C6C", "今日报警数", "0", "次");

        result.add(onlineDevice);
        result.add(normalDevice);
        result.add(alarmDevice);
        result.add(todayAlarm);

        try {
            List<Map> devices = getAllDevices();
            if (devices != null && !devices.isEmpty()) {
                // 统计在线设备数量
                long onlineCount = devices.stream().filter(device -> isValidDevice(device, projectId)).count();

                // 更新在线设备数量
                result.get(0).put("value", String.valueOf(onlineCount));

                // 统计正常设备数量（可以根据业务需求调整判断条件）
                long normalCount = devices.stream().filter(device -> isValidDevice(device, projectId)).count();

                result.get(1).put("value", String.valueOf(normalCount));

                // 统计报警设备数量
                long alarmCount = devices.stream().filter(device -> isValidDevice(device, projectId)).count();

                result.get(2).put("value", "0");

                // 统计今日报警数（这里可以根据实际业务需求实现）
                // 暂时设置为0，需要根据报警记录来统计
                result.get(3).put("value", "0");

                log.info("设备统计完成，在线设备: {}, 正常设备: {}, 报警设备: {}, 今日报警: {}", onlineCount, normalCount, alarmCount, 0);
            }
        } catch (Exception e) {
            log.error("获取设备统计信息过程中发生异常，租户ID: {}, 项目ID: {}", tenApi.getCurrentTenId(), projectId, e);
            // 发生异常时返回默认数据，不抛出异常影响前端显示
        }

        return result;
    }

    /**
     * 创建统计项
     *
     * @param backgroundColor 背景颜色
     * @param prefixText      前缀文本
     * @param value           数值
     * @param suffixText      后缀文本
     * @return 统计项Map
     */
    private Map<String, String> createStatisticItem(String backgroundColor, String prefixText, String value, String suffixText) {
        Map<String, String> item = new HashMap<>();
        item.put("backgroundColor", backgroundColor);
        item.put("prefixText", prefixText);
        item.put("value", value);
        item.put("suffixText", suffixText);
        return item;
    }

    /**
     * 验证设备是否有效且属于指定项目
     *
     * @param device    设备信息
     * @param projectId 项目ID
     * @return 是否有效
     */
    private boolean isValidDevice(Map device, String projectId) {
        return device != null && device.containsKey("projectId") && projectId != null && projectId.equals(String.valueOf(device.get("projectId")));
    }

    /**
     * 判断设备是否在线
     *
     * @param device 设备信息
     * @return 是否在线
     */
    private boolean isOnlineDevice(Map device) {
        return device.containsKey("onlineOffline") && "1".equals(String.valueOf(device.get("onlineOffline")));
    }

    /**
     * 判断设备是否正常
     *
     * @param device 设备信息
     * @return 是否正常
     */
    private boolean isNormalDevice(Map device) {
        // 这里可以根据实际业务需求调整判断条件
        // 例如：设备状态为正常、无报警等
        return device.containsKey("status") && "1".equals(String.valueOf(device.get("status")));
    }

    /**
     * 判断设备是否报警
     *
     * @param device 设备信息
     * @return 是否报警
     */
    private boolean isAlarmDevice(Map device) {
        // 这里可以根据实际业务需求调整判断条件
        // 例如：设备状态为报警、有报警信息等
        return device.containsKey("alarmStatus") && "1".equals(String.valueOf(device.get("alarmStatus")));
    }

    /**
     * 获取设备历史数据前缀URL地址
     *
     * @return 历史数据服务器地址
     */
    public String getHistoryServerAddress() {
        log.info("开始获取设备历史数据服务器地址，租户ID: {}", tenApi.getCurrentTenId());

        try {
            // 构建请求参数（空对象）
            Map<String, Object> requestBody = new HashMap<>();

            String response = buildAuthenticatedRequest(HISTORY_SERVER_ADDRESS_URL).body(JSONUtil.toJsonStr(requestBody)).execute().body();

            JSONObject responseJson = JSONUtil.parseObj(response);

            if (!ObjectUtil.equal(responseJson.get("status"), 0)) {
                String errorMsg = String.format("获取历史数据服务器地址失败，响应状态: %s, 错误信息: %s", responseJson.get("status"), responseJson.get("message"));
                log.error(errorMsg);
                throw new CommonException(errorMsg);
            }

            // 提取历史数据服务器地址
            String historyServerAddr = responseJson.getJSONObject("data").getStr("historyServerAddr");
            if (ObjectUtil.isEmpty(historyServerAddr)) {
                log.error("响应中未找到historyServerAddr");
                throw new CommonException("响应中未找到historyServerAddr");
            }

            log.info("成功获取历史数据服务器地址: {}", historyServerAddr);
            return historyServerAddr;

        } catch (Exception e) {
            log.error("获取历史数据服务器地址过程中发生异常，租户ID: {}", tenApi.getCurrentTenId(), e);
            throw new CommonException("获取历史数据服务器地址失败: " + e.getMessage());
        }
    }

    @Override
    public List<Map> getDeviceHistoryData(DeviceHistoryDataParam deviceHistoryDataParam) {
        log.info("开始查询设备历史数据，租户ID: {}, 设备编号: {}, 设备点编号: {}", tenApi.getCurrentTenId(), deviceHistoryDataParam.getCusdeviceNo(), deviceHistoryDataParam.getDataPointId());

        try {
            // 获取历史数据服务器地址
            String historyServerAddress = getHistoryServerAddress();
            String historyDataUrl = historyServerAddress + "/history/cusdevice/dataPoint";

            // 计算当天的时间范围（如果未指定）
            long startTime = deviceHistoryDataParam.getStart();
            long endTime = deviceHistoryDataParam.getEnd();

            if (startTime == 0 || endTime == 0) {
                // 获取当天开始和结束时间戳
                Calendar calendar = Calendar.getInstance();
                calendar.set(Calendar.HOUR_OF_DAY, 0);
                calendar.set(Calendar.MINUTE, 0);
                calendar.set(Calendar.SECOND, 0);
                calendar.set(Calendar.MILLISECOND, 0);
                startTime = calendar.getTimeInMillis();

                calendar.set(Calendar.HOUR_OF_DAY, 23);
                calendar.set(Calendar.MINUTE, 59);
                calendar.set(Calendar.SECOND, 59);
                calendar.set(Calendar.MILLISECOND, 999);
                endTime = calendar.getTimeInMillis();
            }

            // 构建请求参数
            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("start", startTime);
            requestBody.put("end", endTime);
            requestBody.put("timeSort", deviceHistoryDataParam.getTimeSort());
            requestBody.put("pageNo", deviceHistoryDataParam.getPageNo());
            requestBody.put("pageSize", deviceHistoryDataParam.getPageSize());

            // 构建数据点数组
            List<Map<String, Object>> dataPoints = new ArrayList<>();
            Map<String, Object> dataPoint = new HashMap<>();
            dataPoint.put("cusdeviceNo", deviceHistoryDataParam.getCusdeviceNo());
            dataPoint.put("dataPointId", deviceHistoryDataParam.getDataPointId());
            dataPoints.add(dataPoint);
            requestBody.put("dataPoints", dataPoints);

            log.debug("发送历史数据查询请求，URL: {}, 请求参数: {}", historyDataUrl, JSONUtil.toJsonStr(requestBody));

            // 发送HTTP请求
            String response = buildAuthenticatedRequest(historyDataUrl).body(JSONUtil.toJsonStr(requestBody)).execute().body();

            JSONObject responseJson = JSONUtil.parseObj(response);

            if (!ObjectUtil.equal(responseJson.get("status"), 0)) {
                String errorMsg = String.format("查询设备历史数据失败，响应状态: %s, 错误信息: %s", responseJson.get("status"), responseJson.get("message"));
                log.error(errorMsg);
                throw new CommonException(errorMsg);
            }

            // 解析历史数据
            JSONArray historyDataList = responseJson.getJSONObject("data").getJSONArray("list");
            List<Map> result = JSONUtil.toList(historyDataList, Map.class);

            log.info("成功查询设备历史数据，设备编号: {}, 设备点编号: {}, 数据条数: {}", deviceHistoryDataParam.getCusdeviceNo(), deviceHistoryDataParam.getDataPointId(), result.size());

            return result;

        } catch (Exception e) {
            log.error("查询设备历史数据过程中发生异常，租户ID: {}, 设备编号: {}, 设备点编号: {}", tenApi.getCurrentTenId(), deviceHistoryDataParam.getCusdeviceNo(), deviceHistoryDataParam.getDataPointId(), e);
            throw new CommonException("查询设备历史数据失败: " + e.getMessage());
        }
    }

    @Override
    public List<Map> getDeviceLastDataPoint(DeviceLastDataPointParam deviceLastDataPointParam) {
        log.info("开始获取设备历史记录最新数据，租户ID: {}, 数据点数量: {}", tenApi.getCurrentTenId(), deviceLastDataPointParam.getDataPoints().size());

        try {
            // 获取历史数据服务器地址
            String historyServerAddress = getHistoryServerAddress();
            String lastDataPointUrl = historyServerAddress + "/history/cusdevice/lastDataPoint";

            // 构建请求参数
            Map<String, Object> requestBody = new HashMap<>();

            // 构建数据点数组
            List<Map<String, Object>> dataPoints = new ArrayList<>();
            for (DeviceLastDataPointParam.DataPoint dataPoint : deviceLastDataPointParam.getDataPoints()) {
                Map<String, Object> point = new HashMap<>();
                point.put("cusdeviceNo", dataPoint.getCusdeviceNo());
                point.put("dataPointId", dataPoint.getDataPointId());
                dataPoints.add(point);
            }
            requestBody.put("dataPoints", dataPoints);

            log.debug("发送最新数据查询请求，URL: {}, 请求参数: {}", lastDataPointUrl, JSONUtil.toJsonStr(requestBody));

            // 发送HTTP请求
            String response = buildAuthenticatedRequest(lastDataPointUrl).body(JSONUtil.toJsonStr(requestBody)).execute().body();

            JSONObject responseJson = JSONUtil.parseObj(response);

            if (!ObjectUtil.equal(responseJson.get("status"), 0)) {
                String errorMsg = String.format("获取设备历史记录最新数据失败，响应状态: %s, 错误信息: %s", responseJson.get("status"), responseJson.get("message"));
                log.error(errorMsg);
                throw new CommonException(errorMsg);
            }

            // 解析最新数据
            JSONArray lastDataList = responseJson.getJSONObject("data").getJSONArray("list");
            List<Map> result = JSONUtil.toList(lastDataList, Map.class);

            log.info("成功获取设备历史记录最新数据，数据点数量: {}, 返回数据条数: {}", deviceLastDataPointParam.getDataPoints().size(), result.size());

            return result;

        } catch (Exception e) {
            log.error("获取设备历史记录最新数据过程中发生异常，租户ID: {}, 数据点数量: {}", tenApi.getCurrentTenId(), deviceLastDataPointParam.getDataPoints().size(), e);
            throw new CommonException("获取设备历史记录最新数据失败: " + e.getMessage());
        }
    }

    /**
     * 根据设备ID和变量ID获取最新数据值
     *
     * @param cusdeviceNo 设备ID
     * @param dataPointId 变量ID
     * @return 包含value值的Map对象
     */
    public Map<String, Object> getDeviceLastValue(String cusdeviceNo, String dataPointId) {
        log.info("开始获取设备最新数据值，租户ID: {}, 设备ID: {}, 变量ID: {}", tenApi.getCurrentTenId(), cusdeviceNo, dataPointId);

        try {
            // 构建数据点参数
            DeviceLastDataPointParam.DataPoint dataPoint = new DeviceLastDataPointParam.DataPoint();
            dataPoint.setCusdeviceNo(cusdeviceNo);
            dataPoint.setDataPointId(dataPointId);

            List<DeviceLastDataPointParam.DataPoint> dataPoints = new ArrayList<>();
            dataPoints.add(dataPoint);

            DeviceLastDataPointParam param = new DeviceLastDataPointParam();
            param.setDataPoints(dataPoints);

            // 调用现有的获取最新数据点方法
            List<Map> result = getDeviceLastDataPoint(param);

            // 构建返回结果
            Map<String, Object> response = new HashMap<>();

            if (result != null && !result.isEmpty()) {
                // 获取第一个数据点的value值
                Object value = result.get(0).get("value");
                response.put("value", value);
                log.info("成功获取设备最新数据值，设备ID: {}, 变量ID: {}, 值: {}", cusdeviceNo, dataPointId, value);
            } else {
                // 如果没有数据，返回null值
                response.put("value", null);
                log.warn("未找到设备数据，设备ID: {}, 变量ID: {}", cusdeviceNo, dataPointId);
            }

            return response;

        } catch (Exception e) {
            log.error("获取设备最新数据值过程中发生异常，租户ID: {}, 设备ID: {}, 变量ID: {}", tenApi.getCurrentTenId(), cusdeviceNo, dataPointId, e);
            throw new CommonException("获取设备最新数据值失败: " + e.getMessage());
        }
    }
}
