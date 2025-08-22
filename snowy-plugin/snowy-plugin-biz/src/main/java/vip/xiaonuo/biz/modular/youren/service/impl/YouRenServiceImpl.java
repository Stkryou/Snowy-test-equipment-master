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
import vip.xiaonuo.biz.modular.youren.param.DeviceHistoryChartParam;
import vip.xiaonuo.biz.modular.youren.service.YouRenService;
import vip.xiaonuo.common.cache.CommonCacheOperator;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.ten.api.TenApi;

import java.util.*;
import java.util.Calendar;
import java.util.LinkedHashSet;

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
    // 数据缓存过期时间：30分钟
    private static final long DATA_CACHE_EXPIRE_TIME = 60 * 30;

    // Redis缓存Key前缀
    private static final String CACHE_ORG_LIST_KEY = "YouRen:org:list:";
    private static final String CACHE_DEVICE_LIST_KEY = "YouRen:device:list:";
    private static final String CACHE_ALL_DEVICES_KEY = "YouRen:device:all:";
    private static final String CACHE_DEVICE_STATISTICS_KEY = "YouRen:device:statistics:";
    private static final String CACHE_DEVICE_DISPLAY_KEY = "YouRen:device:display:";
    private static final String CACHE_HISTORY_SERVER_KEY = "YouRen:history:server:";

    /**
     * 生成默认组织列表数据
     *
     * @return 默认组织列表
     */
    private List<Map> getDefaultOrgList() {
        List<Map> defaultOrgList = new ArrayList<>();
        Map<String, Object> defaultOrg = new HashMap<>();
        defaultOrg.put("projectId", "default");
        defaultOrg.put("projectName", "默认组织");
        defaultOrg.put("description", "系统默认组织，用于展示");
        defaultOrgList.add(defaultOrg);
        return defaultOrgList;
    }

    /**
     * 生成默认设备列表数据
     *
     * @return 默认设备列表
     */
    private List<Map> getDefaultDeviceList() {
        List<Map> defaultDevices = new ArrayList<>();
        for (int i = 1; i <= 3; i++) {
            Map<String, Object> device = new HashMap<>();
            device.put("cusdeviceNo", "DEVICE_" + String.format("%03d", i));
            device.put("cusdeviceName", "默认设备" + i);
            device.put("projectId", "default");
            device.put("deviceName", "默认网关" + i);
            device.put("deviceNo", "GATEWAY_" + String.format("%03d", i));
            device.put("templateId", "DEFAULT_TEMPLATE");

            // 设备状态
            Map<String, Object> status = new HashMap<>();
            status.put("cusdeviceConfigStatus", 0);
            status.put("onlineOffline", 0);
            status.put("scadaAlarm", 0);
            device.put("cusdeviceStatus", status);

            defaultDevices.add(device);
        }
        return defaultDevices;
    }

    /**
     * 生成默认设备统计数据
     *
     * @return 默认设备统计数据
     */
    private List<Map<String, String>> getDefaultDeviceStatistics() {
        List<Map<String, String>> defaultStats = new ArrayList<>();
        defaultStats.add(createStatisticItem("#67C23A", "在线设备", "0", "个"));
        defaultStats.add(createStatisticItem("#409EFF", "正常设备", "0", "个"));
        defaultStats.add(createStatisticItem("#E6A23C", "报警设备", "0", "个"));
        defaultStats.add(createStatisticItem("#F56C6C", "今日报警数", "0", "次"));
        return defaultStats;
    }

    /**
     * 生成默认大屏展示设备列表
     *
     * @return 默认大屏展示设备列表
     */
    private List<Map<String, String>> getDefaultDeviceListForDisplay() {
        List<Map<String, String>> defaultDisplayList = new ArrayList<>();
        for (int i = 1; i <= 3; i++) {
            Map<String, String> displayItem = new HashMap<>();
            displayItem.put("设备状态", "离线");
            displayItem.put("设备名称", "默认设备" + i);
            displayItem.put("设备编号", "DEVICE_" + String.format("%03d", i));
            displayItem.put("网关", "默认网关" + i);
            displayItem.put("网关编号", "GATEWAY_" + String.format("%03d", i));
            displayItem.put("设备模版", "DEFAULT_TEMPLATE");
            defaultDisplayList.add(displayItem);
        }
        return defaultDisplayList;
    }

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
            try {
                String cachedToken = commonCacheOperator.get(cacheKey).toString();
                log.debug("从缓存获取token成功，租户ID: {}", tenApi.getCurrentTenId());
                return cachedToken;
            } catch (Exception e) {
                log.warn("从缓存获取token失败，将重新请求，租户ID: {}", tenApi.getCurrentTenId(), e);
            }
        }

        // 构建请求参数
        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("appKey", APP_KEY);
        requestBody.put("appSecret", APP_SECRET);

        try {
            // 发送HTTP请求获取token
            String response = HttpUtil.createPost(TOKEN_URL).header("Content-Type", "application/json").body(JSONUtil.toJsonStr(requestBody)).timeout(30000) // 设置30秒超时
                    .execute().body();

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
            log.info("token已存入缓存，租户ID: {}", tenApi.getCurrentTenId());

            return token;

        } catch (Exception e) {
            log.error("获取token过程中发生异常，租户ID: {}", tenApi.getCurrentTenId(), e);
            throw new CommonException("获取token失败: " + e.getMessage());
        }
    }

    @Override
    public List<Map<String, Object>> getDeviceUtilizationRate(String projectId) {
        log.info("开始获取设备稼动率信息，项目ID: {}", projectId);
        try {
            // 1. 获取项目下的所有设备信息
            List<Map> devices = getAllDevicesById(projectId);

            // 2. 计算每个设备的稼动率信息
            List<Map<String, Object>> result = new ArrayList<>();

            for (Map device : devices) {
                Map<String, Object> deviceRateInfo = calculateDeviceUtilizationRate(device);
                if (deviceRateInfo != null) {
                    result.add(deviceRateInfo);
                }
            }

            return result;
        } catch (Exception e) {
            log.error("获取设备稼动率信息过程中发生异常，项目ID: {}", projectId, e);
            throw new CommonException("获取设备稼动率信息失败: " + e.getMessage());
        }
    }


    @Override
    public Map<String, Object> getCursDeviceNameAndUtilizationRate(String projectId) {
        try {
            // 1. 获取项目下的所有设备信息
            List<Map> devices = getAllDevicesById(projectId);

            List<String> categories = new ArrayList<>();
            List<Double> data = new ArrayList<>();

            for (Map device : devices) {
                Map<String, Object> deviceRateInfo = calculateDeviceUtilizationRate(device);
                if (deviceRateInfo != null) {
                    // 设备名称
                    categories.add(String.valueOf(device.get("cusdeviceName")));

                    // 稼动率：把字符串转成 Double
                    Object rateObj = deviceRateInfo.get("稼动率");
                    Double rateVal = rateObj == null ? 0.0 : (rateObj instanceof Number) ? ((Number) rateObj).doubleValue() : Double.parseDouble(rateObj.toString());
                    data.add(rateVal);
                }
            }

            // 2. 组装成目标格式
            Map<String, Object> seriesItem = new LinkedHashMap<>();
            seriesItem.put("name", "日平均稼动率");
            seriesItem.put("data", data);

            Map<String, Object> result = new LinkedHashMap<>();
            result.put("categories", categories);
            result.put("series", Collections.singletonList(seriesItem));

            return result;
        } catch (Exception e) {
            log.error("获取设备名称和稼动率信息过程中发生异常，项目ID: {}", projectId, e);
            throw new CommonException("获取设备名称和稼动率信息失败: " + e.getMessage());
        }
    }

    /**
     * 计算单个设备的稼动率信息
     *
     * @param device 设备信息
     * @return 设备稼动率信息
     */
    private Map<String, Object> calculateDeviceUtilizationRate(Map device) {
        try {
            String cusdeviceNo = (String) device.get("cusdeviceNo");
            if (ObjectUtil.isEmpty(cusdeviceNo)) {
                return null;
            }

            // 计算运行时间和稼动率
            Map<String, Object> rateInfo = new HashMap<>();
            rateInfo.put("设备编号", cusdeviceNo);
            Calendar calendar = Calendar.getInstance();
            calendar.set(Calendar.HOUR_OF_DAY, 0);
            calendar.set(Calendar.MINUTE, 0);
            calendar.set(Calendar.SECOND, 0);
            calendar.set(Calendar.MILLISECOND, 0);
            long startTime = calendar.getTimeInMillis();

            calendar.set(Calendar.HOUR_OF_DAY, 23);
            calendar.set(Calendar.MINUTE, 59);
            calendar.set(Calendar.SECOND, 59);
            calendar.set(Calendar.MILLISECOND, 999);
            long endTime = calendar.getTimeInMillis();
            // 计算运行时间（小时）
            long firstTime = startTime;
            long lastTime = endTime;
            double runTimeHours = (lastTime - firstTime) / (1000.0 * 60 * 60);

            // 稼动率 = 运行时间 / 10小时 （根据需求）
            double utilizationRate = runTimeHours / 10.0;

            double runTimeFmt = Math.round(runTimeHours * 10) / 10.0;
            double idleTimeFmt = Math.round((24 - runTimeHours) * 10) / 10.0;
            String rateFmt = String.format("%.2f", utilizationRate);
            rateInfo.put("运行状态", "在线");
            rateInfo.put("稼动率", rateFmt);
            rateInfo.put("运行时间", runTimeFmt);
            rateInfo.put("空闲时间", idleTimeFmt);

            return rateInfo;
        } catch (Exception e) {
            log.error("计算设备稼动率信息过程中发生异常，设备信息: {}", device, e);
            return null;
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

        return HttpUtil.createPost(url).header("X-Access-Token", token).header("Content-Type", "application/json").timeout(30000); // 设置30秒超时
    }

    @Override
    public List<Map> orgPage() {
        log.info("开始获取组织列表，租户ID: {}", tenApi.getCurrentTenId());

        String cacheKey = CACHE_ORG_LIST_KEY + tenApi.getCurrentTenId();

        // 先尝试从缓存获取
        if (commonCacheOperator.hasKey(cacheKey)) {
            try {
                @SuppressWarnings("unchecked") List<Map> cachedResult = (List<Map>) commonCacheOperator.get(cacheKey);
                log.info("从缓存获取组织列表成功，租户ID: {}, 数据条数: {}", tenApi.getCurrentTenId(), cachedResult.size());
                return cachedResult;
            } catch (Exception e) {
                log.warn("从缓存获取组织列表失败，将重新请求，租户ID: {}", tenApi.getCurrentTenId(), e);
            }
        }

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

            // 将结果存入缓存
            commonCacheOperator.put(cacheKey, result, DATA_CACHE_EXPIRE_TIME);
            log.info("组织列表已存入缓存，租户ID: {}, 数据条数: {}", tenApi.getCurrentTenId(), result.size());

            return result;

        } catch (Exception e) {
            log.error("获取组织列表过程中发生异常，租户ID: {}, 返回默认数据", tenApi.getCurrentTenId(), e);
            // 返回默认数据
            List<Map> defaultResult = getDefaultOrgList();
            log.warn("API调用失败，返回默认组织数据，租户ID: {}, 数据条数: {}", tenApi.getCurrentTenId(), defaultResult.size());
            return defaultResult;
        }
    }

    @Override
    public Page<Map> devicePage(DeviceQueryParam deviceQueryParam) {
        log.info("开始获取设备列表，租户ID: {}, 查询参数: {}", tenApi.getCurrentTenId(), deviceQueryParam);

        // 构建缓存key，包含查询参数
        String cacheKey = CACHE_DEVICE_LIST_KEY + tenApi.getCurrentTenId() + ":" + ObjectUtil.defaultIfNull(deviceQueryParam.getProjectId(), "") + ":" + ObjectUtil.defaultIfNull(deviceQueryParam.getAllCusdeviceStatus(), "") + ":" + ObjectUtil.defaultIfNull(deviceQueryParam.getCusdeviceName(), "") + ":" + deviceQueryParam.getCurrent() + ":" + deviceQueryParam.getSize();

        // 先尝试从缓存获取
        if (commonCacheOperator.hasKey(cacheKey)) {
            try {
                @SuppressWarnings("unchecked") Page<Map> cachedResult = (Page<Map>) commonCacheOperator.get(cacheKey);
                log.info("从缓存获取设备列表成功，租户ID: {}, 数据条数: {}", tenApi.getCurrentTenId(), cachedResult.getRecords().size());
                return cachedResult;
            } catch (Exception e) {
                log.warn("从缓存获取设备列表失败，将重新请求，租户ID: {}", tenApi.getCurrentTenId(), e);
            }
        }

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

            // 将结果存入缓存
            commonCacheOperator.put(cacheKey, page, DATA_CACHE_EXPIRE_TIME);
            log.info("设备列表已存入缓存，租户ID: {}, 数据条数: {}", tenApi.getCurrentTenId(), devices.size());

            return page;

        } catch (Exception e) {
            log.error("获取设备列表过程中发生异常，租户ID: {}, 返回默认数据", tenApi.getCurrentTenId(), e);
            // 返回默认数据
            List<Map> defaultDevices = getDefaultDeviceList();
            Page<Map> defaultPage = new Page<>(deviceQueryParam.getCurrent(), deviceQueryParam.getSize());
            defaultPage.setRecords(defaultDevices);
            defaultPage.setTotal(defaultDevices.size());
            log.warn("API调用失败，返回默认设备分页数据，租户ID: {}, 数据条数: {}", tenApi.getCurrentTenId(), defaultDevices.size());
            return defaultPage;
        }
    }

    @Override
    public List<Map> getAllDevices() {
        log.info("开始获取所有设备列表，租户ID: {}", tenApi.getCurrentTenId());

        String cacheKey = CACHE_ALL_DEVICES_KEY + tenApi.getCurrentTenId();

        // 先尝试从缓存获取
        if (commonCacheOperator.hasKey(cacheKey)) {
            try {
                @SuppressWarnings("unchecked") List<Map> cachedResult = (List<Map>) commonCacheOperator.get(cacheKey);
                log.info("从缓存获取所有设备列表成功，租户ID: {}, 数据条数: {}", tenApi.getCurrentTenId(), cachedResult.size());
                return cachedResult;
            } catch (Exception e) {
                log.warn("从缓存获取所有设备列表失败，将重新请求，租户ID: {}", tenApi.getCurrentTenId(), e);
            }
        }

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

            // 将结果存入缓存
            commonCacheOperator.put(cacheKey, devices, DATA_CACHE_EXPIRE_TIME);
            log.info("所有设备列表已存入缓存，租户ID: {}, 数据条数: {}", tenApi.getCurrentTenId(), devices.size());

            return devices;

        } catch (Exception e) {
            log.error("获取所有设备列表过程中发生异常，租户ID: {}, 返回默认数据", tenApi.getCurrentTenId(), e);
            // 返回默认数据
            List<Map> defaultResult = getDefaultDeviceList();
            log.warn("API调用失败，返回默认设备数据，租户ID: {}, 数据条数: {}", tenApi.getCurrentTenId(), defaultResult.size());
            return defaultResult;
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

        String cacheKey = CACHE_DEVICE_STATISTICS_KEY + tenApi.getCurrentTenId() + ":" + projectId;

        // 先尝试从缓存获取
        if (commonCacheOperator.hasKey(cacheKey)) {
            try {
                @SuppressWarnings("unchecked") List<Map<String, String>> cachedResult = (List<Map<String, String>>) commonCacheOperator.get(cacheKey);
                log.info("从缓存获取设备统计信息成功，租户ID: {}, 项目ID: {}, 数据条数: {}", tenApi.getCurrentTenId(), projectId, cachedResult.size());
                return cachedResult;
            } catch (Exception e) {
                log.warn("从缓存获取设备统计信息失败，将重新计算，租户ID: {}, 项目ID: {}", tenApi.getCurrentTenId(), projectId, e);
            }
        }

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
                long onlineCount = devices.stream().filter(device -> isValidDevice(device, projectId)).filter(device -> isOnlineDevice(device)).count();

                // 更新在线设备数量
                result.get(0).put("value", String.valueOf(onlineCount));

                // 统计正常设备数量（已配置且无报警的设备）
                long normalCount = devices.stream().filter(device -> isValidDevice(device, projectId)).filter(device -> isNormalDevice(device)).count();

                result.get(1).put("value", String.valueOf(normalCount));

                // 统计报警设备数量
                long alarmCount = devices.stream().filter(device -> isValidDevice(device, projectId)).filter(device -> isAlarmDevice(device)).count();

                result.get(2).put("value", String.valueOf(alarmCount));

                // 统计今日报警数（这里可以根据实际业务需求实现）
                // 暂时设置为0，需要根据报警记录来统计
                result.get(3).put("value", "0");

                log.info("设备统计完成，在线设备: {}, 正常设备: {}, 报警设备: {}, 今日报警: {}", onlineCount, normalCount, alarmCount, 0);
            }

            // 将结果存入缓存
            commonCacheOperator.put(cacheKey, result, DATA_CACHE_EXPIRE_TIME);
            log.info("设备统计信息已存入缓存，租户ID: {}, 项目ID: {}", tenApi.getCurrentTenId(), projectId);

        } catch (Exception e) {
            log.error("获取设备统计信息过程中发生异常，租户ID: {}, 项目ID: {}, 返回默认数据", tenApi.getCurrentTenId(), projectId, e);
            // 发生异常时返回默认数据，不抛出异常影响前端显示
            result = getDefaultDeviceStatistics();
            log.warn("API调用失败，返回默认设备统计数据，租户ID: {}, 项目ID: {}", tenApi.getCurrentTenId(), projectId);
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
        // 获取设备状态
        Object cusdeviceStatus = device.get("cusdeviceStatus");
        if (cusdeviceStatus != null) {
            if (cusdeviceStatus instanceof JSONObject) {
                JSONObject statusObj = (JSONObject) cusdeviceStatus;
                // 根据新的状态字段进行判断
                Integer configStatus = statusObj.getInt("cusdeviceConfigStatus", 0);
                Integer onlineStatus = statusObj.getInt("onlineOffline", 0);
                Integer alarmStatus = statusObj.getInt("scadaAlarm", 0);

                log.debug("设备状态解析 - 配置状态: {}, 在线状态: {}, 报警状态: {}", configStatus, onlineStatus, alarmStatus);

                // 优先级：报警 > 配置状态 > 在线状态
                // 只有在配置状态为1且在线状态为1且无报警时，才认为设备在线
                return configStatus == 1 && onlineStatus == 1 && alarmStatus == 0;
            } else if (cusdeviceStatus instanceof Map) {
                Map statusMap = (Map) cusdeviceStatus;
                Integer configStatus = getIntegerValue(statusMap.get("cusdeviceConfigStatus"), 0);
                Integer onlineStatus = getIntegerValue(statusMap.get("onlineOffline"), 0);
                Integer alarmStatus = getIntegerValue(statusMap.get("scadaAlarm"), 0);

                log.debug("设备状态解析 - 配置状态: {}, 在线状态: {}, 报警状态: {}", configStatus, onlineStatus, alarmStatus);

                // 优先级：报警 > 配置状态 > 在线状态
                // 只有在配置状态为1且在线状态为1且无报警时，才认为设备在线
                return configStatus == 1 && onlineStatus == 1 && alarmStatus == 0;
            }
        }

        // 如果无法解析状态信息，使用原有的简单判断逻辑作为后备
        return device.containsKey("onlineOffline") && "1".equals(String.valueOf(device.get("onlineOffline")));
    }

    /**
     * 判断设备是否报警
     *
     * @param device 设备信息
     * @return 是否报警
     */
    private boolean isAlarmDevice(Map device) {
        // 获取设备状态
        Object cusdeviceStatus = device.get("cusdeviceStatus");
        if (cusdeviceStatus != null) {
            if (cusdeviceStatus instanceof JSONObject) {
                JSONObject statusObj = (JSONObject) cusdeviceStatus;
                // 根据新的状态字段进行判断
                Integer alarmStatus = statusObj.getInt("scadaAlarm", 0);

                log.debug("设备报警状态解析 - 报警状态: {}", alarmStatus);

                // 报警状态为1的设备认为是报警设备
                return alarmStatus == 1;
            } else if (cusdeviceStatus instanceof Map) {
                Map statusMap = (Map) cusdeviceStatus;
                Integer alarmStatus = getIntegerValue(statusMap.get("scadaAlarm"), 0);

                log.debug("设备报警状态解析 - 报警状态: {}", alarmStatus);

                // 报警状态为1的设备认为是报警设备
                return alarmStatus == 1;
            }
        }

        // 如果无法解析状态信息，返回false
        return false;
    }

    /**
     * 判断设备是否正常
     *
     * @param device 设备信息
     * @return 是否正常
     */
    private boolean isNormalDevice(Map device) {
        // 获取设备状态
        Object cusdeviceStatus = device.get("cusdeviceStatus");
        if (cusdeviceStatus != null) {
            if (cusdeviceStatus instanceof JSONObject) {
                JSONObject statusObj = (JSONObject) cusdeviceStatus;
                // 根据新的状态字段进行判断
                Integer configStatus = statusObj.getInt("cusdeviceConfigStatus", 0);
                Integer alarmStatus = statusObj.getInt("scadaAlarm", 0);

                log.debug("设备正常状态解析 - 配置状态: {}, 报警状态: {}", configStatus, alarmStatus);

                // 已配置且无报警的设备认为是正常设备
                return configStatus == 1 && alarmStatus == 0;
            } else if (cusdeviceStatus instanceof Map) {
                Map statusMap = (Map) cusdeviceStatus;
                Integer configStatus = getIntegerValue(statusMap.get("cusdeviceConfigStatus"), 0);
                Integer alarmStatus = getIntegerValue(statusMap.get("scadaAlarm"), 0);

                log.debug("设备正常状态解析 - 配置状态: {}, 报警状态: {}", configStatus, alarmStatus);

                // 已配置且无报警的设备认为是正常设备
                return configStatus == 1 && alarmStatus == 0;
            }
        }

        // 如果无法解析状态信息，使用原有的简单判断逻辑作为后备
        return device.containsKey("status") && "1".equals(String.valueOf(device.get("status")));
    }


    /**
     * 获取设备历史数据前缀URL地址
     *
     * @return 历史数据服务器地址
     */
    @Override
    public String getHistoryServerAddress() {
        log.info("开始获取设备历史数据服务器地址，租户ID: {}", tenApi.getCurrentTenId());

        String cacheKey = CACHE_HISTORY_SERVER_KEY + tenApi.getCurrentTenId();

        // 先尝试从缓存获取
        if (commonCacheOperator.hasKey(cacheKey)) {
            try {
                String cachedResult = commonCacheOperator.get(cacheKey).toString();
                log.info("从缓存获取历史数据服务器地址成功，租户ID: {}, 地址: {}", tenApi.getCurrentTenId(), cachedResult);
                return cachedResult;
            } catch (Exception e) {
                log.warn("从缓存获取历史数据服务器地址失败，将重新请求，租户ID: {}", tenApi.getCurrentTenId(), e);
            }
        }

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

            // 将结果存入缓存
            commonCacheOperator.put(cacheKey, historyServerAddr, DATA_CACHE_EXPIRE_TIME);
            log.info("历史数据服务器地址已存入缓存，租户ID: {}, 地址: {}", tenApi.getCurrentTenId(), historyServerAddr);

            return historyServerAddr;

        } catch (Exception e) {
            log.error("获取历史数据服务器地址过程中发生异常，租户ID: {}, 返回默认地址", tenApi.getCurrentTenId(), e);
            // 返回默认的历史数据服务器地址
            String defaultServerAddr = "https://history.mp.usr.cn";
            log.warn("API调用失败，返回默认历史数据服务器地址: {}", defaultServerAddr);
            return defaultServerAddr;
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

    /**
     * 获取两个设备的历史数据并按照图表格式返回（默认查询当天数据）
     *
     * @param device1Id    设备1 ID
     * @param dataPoint1Id 设备1 数据点ID
     * @param device1Name  设备1 名称
     * @param device2Id    设备2 ID
     * @param dataPoint2Id 设备2 数据点ID
     * @param device2Name  设备2 名称
     * @return 图表格式的数据
     */
    @Override
    public Map<String, Object> getDeviceHistoryDataForChart(String device1Id, String dataPoint1Id, String device1Name, String device2Id, String dataPoint2Id, String device2Name) {
        log.info("开始获取两个设备的历史数据用于图表显示，租户ID: {}, 设备1: {}({}), 设备2: {}({})", tenApi.getCurrentTenId(), device1Id, device1Name, device2Id, device2Name);

        try {
            // 获取历史数据服务器地址
            String historyServerAddress = getHistoryServerAddress();
            String historyDataUrl = historyServerAddress + "/history/cusdevice/dataPoint";

            // 计算当天的时间范围
            Calendar calendar = Calendar.getInstance();
            calendar.set(Calendar.HOUR_OF_DAY, 0);
            calendar.set(Calendar.MINUTE, 0);
            calendar.set(Calendar.SECOND, 0);
            calendar.set(Calendar.MILLISECOND, 0);
            long startTime = calendar.getTimeInMillis();

            calendar.set(Calendar.HOUR_OF_DAY, 23);
            calendar.set(Calendar.MINUTE, 59);
            calendar.set(Calendar.SECOND, 59);
            calendar.set(Calendar.MILLISECOND, 999);
            long endTime = calendar.getTimeInMillis();

            // 构建请求参数
            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("start", startTime);
            requestBody.put("end", endTime);
            requestBody.put("timeSort", 1); // 按时间升序
            requestBody.put("pageNo", 1);
            requestBody.put("pageSize", 1000); // 设置较大的页面大小以获取更多数据

            // 构建数据点数组
            List<Map<String, Object>> dataPoints = new ArrayList<>();

            // 添加设备1的数据点
            Map<String, Object> dataPoint1 = new HashMap<>();
            dataPoint1.put("cusdeviceNo", device1Id);
            dataPoint1.put("dataPointId", dataPoint1Id);
            dataPoints.add(dataPoint1);

            // 添加设备2的数据点
            Map<String, Object> dataPoint2 = new HashMap<>();
            dataPoint2.put("cusdeviceNo", device2Id);
            dataPoint2.put("dataPointId", dataPoint2Id);
            dataPoints.add(dataPoint2);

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

            // 解析响应数据
            JSONArray deviceDataList = responseJson.getJSONObject("data").getJSONArray("list");

            // 构建返回结果
            Map<String, Object> result = new HashMap<>();
            List<String> categories = new ArrayList<>();
            List<Map<String, Object>> series = new ArrayList<>();

            // 处理设备1数据
            Map<String, Object> series1 = new HashMap<>();
            series1.put("name", device1Name);

            // 处理设备2数据
            Map<String, Object> series2 = new HashMap<>();
            series2.put("name", device2Name);

            // 用于存储每个设备的数据，按4小时间隔分组
            Map<String, Map<Integer, List<Double>>> deviceDataMap = new HashMap<>();
            deviceDataMap.put(device1Id + "_" + dataPoint1Id, new HashMap<>());
            deviceDataMap.put(device2Id + "_" + dataPoint2Id, new HashMap<>());

            // 处理每个设备的数据
            for (int i = 0; i < deviceDataList.size(); i++) {
                JSONObject deviceData = deviceDataList.getJSONObject(i);
                String cusdeviceNo = deviceData.getStr("cusdeviceNo");
                Long dataPointId = deviceData.getLong("dataPointId");
                JSONArray dataPointList = deviceData.getJSONArray("list");

                String deviceKey = cusdeviceNo + "_" + dataPointId;

                for (int j = 0; j < dataPointList.size(); j++) {
                    JSONObject dataPoint = dataPointList.getJSONObject(j);
                    long time = dataPoint.getLong("time");
                    Object value = dataPoint.get("value");

                    // 计算4小时间隔的索引 (0-5，对应0:00, 4:00, 8:00, 12:00, 16:00, 20:00)
                    int timeSlot = getTimeSlot(time);

                    // 将数值转换为Double类型
                    Double doubleValue = convertToDouble(value);
                    if (doubleValue != null) {
                        deviceDataMap.get(deviceKey).computeIfAbsent(timeSlot, k -> new ArrayList<>()).add(doubleValue);
                    }
                }
            }

            // 生成4小时间隔的时间点标签
            categories = generateTimeCategories();

            // 计算每个时间间隔的平均值
            String device1Key = device1Id + "_" + dataPoint1Id;
            String device2Key = device2Id + "_" + dataPoint2Id;

            List<Double> device1Averages = calculateAverages(deviceDataMap.get(device1Key));
            List<Double> device2Averages = calculateAverages(deviceDataMap.get(device2Key));

            series1.put("data", device1Averages);
            series2.put("data", device2Averages);

            series.add(series1);
            series.add(series2);

            result.put("categories", categories);
            result.put("series", series);

            log.info("成功获取两个设备的历史数据用于图表显示，时间点数量: {}, 设备1数据点: {}, 设备2数据点: {}", categories.size(), device1Averages.size(), device2Averages.size());

            return result;

        } catch (Exception e) {
            log.error("获取两个设备的历史数据用于图表显示过程中发生异常，租户ID: {}, 设备1: {}, 设备2: {}", tenApi.getCurrentTenId(), device1Id, device2Id, e);
            throw new CommonException("获取设备历史数据用于图表显示失败: " + e.getMessage());
        }
    }

    @Override
    public List<Map> getAllDevicesById(String projectId) {
        log.info("开始获取ID设备列表，租户ID: {}, 项目ID: {}", tenApi.getCurrentTenId(), projectId);

        String cacheKey = CACHE_ALL_DEVICES_KEY + tenApi.getCurrentTenId() + ":project:" + projectId;

        // 先尝试从缓存获取
        if (commonCacheOperator.hasKey(cacheKey)) {
            try {
                @SuppressWarnings("unchecked") List<Map> cachedResult = (List<Map>) commonCacheOperator.get(cacheKey);
                log.info("从缓存获取项目设备列表成功，租户ID: {}, 项目ID: {}, 数据条数: {}", tenApi.getCurrentTenId(), projectId, cachedResult.size());
                return cachedResult;
            } catch (Exception e) {
                log.warn("从缓存获取项目设备列表失败，将重新请求，租户ID: {}, 项目ID: {}", tenApi.getCurrentTenId(), projectId, e);
            }
        }

        try {
            Map<String, Object> requestBody = new HashMap<>();
            // 设置较大的页面大小以获取所有设备
            requestBody.put("projectId", projectId);
            requestBody.put("pageNo", 1);
            requestBody.put("pageSize", 1000);

            String response = buildAuthenticatedRequest(DEVICE_PAGE_URL).body(JSONUtil.toJsonStr(requestBody)).execute().body();

            JSONObject responseJson = JSONUtil.parseObj(response);

            if (!ObjectUtil.equal(responseJson.get("status"), 0)) {
                String errorMsg = String.format("获取设备列表失败，响应状态: %s, 错误信息: %s", responseJson.get("status"), responseJson.get("message"));
                log.error(errorMsg);
                throw new CommonException(errorMsg);
            }

            // 解析设备数据
            JSONObject data = responseJson.getJSONObject("data");
            JSONArray deviceList = data.getJSONArray("cusdeviceResponseDTO");
            List<Map> devices = JSONUtil.toList(deviceList, Map.class);

            // 将结果存入缓存
            commonCacheOperator.put(cacheKey, devices, DATA_CACHE_EXPIRE_TIME);
            log.info("项目设备列表已存入缓存，租户ID: {}, 项目ID: {}, 数据条数: {}", tenApi.getCurrentTenId(), projectId, devices.size());

            return devices;

        } catch (Exception e) {
            log.error("获取项目设备列表过程中发生异常，租户ID: {}, 项目ID: {}, 返回默认数据", tenApi.getCurrentTenId(), projectId, e);
            // 返回默认数据
            List<Map> defaultResult = getDefaultDeviceList();
            log.warn("API调用失败，返回默认项目设备数据，租户ID: {}, 项目ID: {}, 数据条数: {}", tenApi.getCurrentTenId(), projectId, defaultResult.size());
            return defaultResult;
        }
    }

    /**
     * 格式化时间戳为图表显示格式
     *
     * @param timestamp 时间戳
     * @return 格式化后的时间字符串
     */
    private String formatTimeForChart(long timestamp) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(timestamp);

        int hour = calendar.get(Calendar.HOUR_OF_DAY);
        int minute = calendar.get(Calendar.MINUTE);

        return String.format("%d：%02d", hour, minute);
    }

    /**
     * 根据时间戳计算4小时间隔的索引
     *
     * @param timestamp 时间戳
     * @return 时间间隔索引 (0-5，对应0:00, 4:00, 8:00, 12:00, 16:00, 20:00)
     */
    private int getTimeSlot(long timestamp) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(timestamp);
        int hour = calendar.get(Calendar.HOUR_OF_DAY);
        return hour / 4;
    }

    /**
     * 生成4小时间隔的时间点标签
     *
     * @return 时间点标签列表
     */
    private List<String> generateTimeCategories() {
        List<String> categories = new ArrayList<>();
        for (int i = 0; i < 7; i++) {
            int hour = i * 4;
            categories.add(String.format("%d:00", hour));
        }
        return categories;
    }

    /**
     * 计算每个4小时间隔的平均值
     *
     * @param timeSlotData 按时间间隔分组的数据
     * @return 平均值列表
     */
    private List<Double> calculateAverages(Map<Integer, List<Double>> timeSlotData) {
        List<Double> averages = new ArrayList<>();

        // 遍历7个时间间隔 (0-6)
        for (int i = 0; i < 7; i++) {
            List<Double> dataPoints = timeSlotData.get(i);
            if (dataPoints != null && !dataPoints.isEmpty()) {
                // 计算平均值
                double sum = dataPoints.stream().mapToDouble(Double::doubleValue).sum();
                double average = sum / dataPoints.size();
                averages.add(Math.round(average * 100.0) / 100.0); // 保留两位小数
            } else {
                // 如果没有数据，设置为0
                averages.add(0.0);
            }
        }

        return averages;
    }

    /**
     * 将对象转换为Double类型
     *
     * @param value 要转换的值
     * @return Double值，如果转换失败返回null
     */
    private Double convertToDouble(Object value) {
        if (value == null) {
            return null;
        }

        try {
            if (value instanceof Number) {
                return ((Number) value).doubleValue();
            } else if (value instanceof String) {
                return Double.parseDouble((String) value);
            }
        } catch (NumberFormatException e) {
            log.warn("无法将值转换为Double: {}", value);
        }

        return null;
    }

    /**
     * 安全地获取整数值
     *
     * @param value        要转换的值
     * @param defaultValue 默认值
     * @return 整数值，如果转换失败返回默认值
     */
    private Integer getIntegerValue(Object value, Integer defaultValue) {
        if (value == null) {
            return defaultValue;
        }

        try {
            if (value instanceof Number) {
                return ((Number) value).intValue();
            } else if (value instanceof String) {
                return Integer.parseInt((String) value);
            }
        } catch (NumberFormatException e) {
            log.warn("无法将值转换为Integer: {}", value);
        }

        return defaultValue;
    }

    @Override
    public List<Map<String, String>> getDeviceListForDisplay(String projectId) {
        log.info("开始获取大屏展示设备列表，组织ID: {}", projectId);

        String cacheKey = CACHE_DEVICE_DISPLAY_KEY + tenApi.getCurrentTenId() + ":" + projectId;

        // 先尝试从缓存获取
        if (commonCacheOperator.hasKey(cacheKey)) {
            try {
                @SuppressWarnings("unchecked") List<Map<String, String>> cachedResult = (List<Map<String, String>>) commonCacheOperator.get(cacheKey);
                log.info("从缓存获取大屏展示设备列表成功，组织ID: {}, 数据条数: {}", projectId, cachedResult.size());
                return cachedResult;
            } catch (Exception e) {
                log.warn("从缓存获取大屏展示设备列表失败，将重新请求，组织ID: {}", projectId, e);
            }
        }

        try {
            // 调用现有的getAllDevicesById方法获取指定组织的设备列表
            List<Map> devices = getAllDevicesById(projectId);

            List<Map<String, String>> result = new ArrayList<>();

            if (devices != null && !devices.isEmpty()) {
                for (Map device : devices) {
                    Map<String, String> displayItem = new HashMap<>();

                    // 获取设备状态
                    Object cusdeviceStatus = device.get("cusdeviceStatus");
                    String status = "离线";
                    if (cusdeviceStatus != null) {
                        if (cusdeviceStatus instanceof JSONObject) {
                            JSONObject statusObj = (JSONObject) cusdeviceStatus;
                            // 根据新的状态字段进行判断
                            Integer configStatus = statusObj.getInt("cusdeviceConfigStatus", 0);
                            Integer onlineStatus = statusObj.getInt("onlineOffline", 0);
                            Integer alarmStatus = statusObj.getInt("scadaAlarm", 0);

                            log.debug("设备状态解析 - 配置状态: {}, 在线状态: {}, 报警状态: {}", configStatus, onlineStatus, alarmStatus);

                            // 优先级：报警 > 配置状态 > 在线状态
                            if (alarmStatus == 1) {
                                status = "变量报警";
                            } else if (configStatus == 0) {
                                status = "未配置";
                            } else if (onlineStatus == 1) {
                                status = "在线";
                            } else {
                                status = "离线";
                            }
                        } else if (cusdeviceStatus instanceof Map) {
                            Map statusMap = (Map) cusdeviceStatus;
                            Integer configStatus = getIntegerValue(statusMap.get("cusdeviceConfigStatus"), 0);
                            Integer onlineStatus = getIntegerValue(statusMap.get("onlineOffline"), 0);
                            Integer alarmStatus = getIntegerValue(statusMap.get("scadaAlarm"), 0);

                            log.debug("设备状态解析 - 配置状态: {}, 在线状态: {}, 报警状态: {}", configStatus, onlineStatus, alarmStatus);

                            // 优先级：报警 > 配置状态 > 在线状态
                            if (alarmStatus == 1) {
                                status = "变量报警";
                            } else if (configStatus == 0) {
                                status = "未配置";
                            } else if (onlineStatus == 1) {
                                status = "在线";
                            } else {
                                status = "离线";
                            }
                        }
                    }
                    displayItem.put("设备状态", status);

                    // 获取设备名称
                    Object cusdeviceName = device.get("cusdeviceName");
                    String deviceName = cusdeviceName != null ? String.valueOf(cusdeviceName) : "未知设备";
                    displayItem.put("设备名称", deviceName);

                    // 获取设备编号
                    Object cusdeviceNo = device.get("cusdeviceNo");
                    String deviceNo = cusdeviceNo != null ? String.valueOf(cusdeviceNo) : "未知编号";
                    displayItem.put("设备编号", deviceNo);


                    // 获取网关名称
                    Object gateway = device.get("deviceName");
                    String gatewayInfo = gateway != null ? String.valueOf(gateway) : "未知网关";
                    displayItem.put("网关", gatewayInfo);

                    // 获取网关编号
                    Object gatewayNo = device.get("deviceNo");
                    String gatewayNoInfo = gatewayNo != null ? String.valueOf(gatewayNo) : "未知网关";
                    displayItem.put("网关编号", gatewayNoInfo);

                    // 获取设备模版
                    Object deviceTemplate = device.get("templateId");
                    String template = deviceTemplate != null ? String.valueOf(deviceTemplate) : "未知模版";
                    displayItem.put("设备模版", template);


                    result.add(displayItem);
                }
            }

            // 将结果存入缓存
            commonCacheOperator.put(cacheKey, result, DATA_CACHE_EXPIRE_TIME);
            log.info("大屏展示设备列表已存入缓存，组织ID: {}, 设备数量: {}", projectId, result.size());

            return result;

        } catch (Exception e) {
            log.error("获取大屏展示设备列表过程中发生异常，组织ID: {}, 返回默认数据", projectId, e);
            // 返回默认数据
            List<Map<String, String>> defaultResult = getDefaultDeviceListForDisplay();
            log.warn("API调用失败，返回默认大屏展示设备数据，组织ID: {}, 数据条数: {}", projectId, defaultResult.size());
            return defaultResult;
        }
    }
}
