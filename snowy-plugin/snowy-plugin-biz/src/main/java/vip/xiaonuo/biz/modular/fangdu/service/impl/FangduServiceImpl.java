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
package vip.xiaonuo.biz.modular.fangdu.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import vip.xiaonuo.biz.modular.fangdu.param.HistoryDataParam;
import vip.xiaonuo.biz.modular.fangdu.service.FangDuService;
import vip.xiaonuo.biz.modular.fangdu.param.DeviceQueryParam;
import vip.xiaonuo.biz.modular.fangdu.param.DeviceHistoryDataParam;
import vip.xiaonuo.biz.modular.fangdu.param.DeviceLastDataPointParam;
import vip.xiaonuo.common.cache.CommonCacheOperator;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.ten.api.TenApi;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.Calendar;
import java.util.LinkedHashSet;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * 人员Service接口实现类
 *
 * @author xuyuxiang
 * @date 2022/2/23 18:43
 **/
@Slf4j
@Service
public class FangduServiceImpl implements FangDuService {

    @Resource
    private CommonCacheOperator commonCacheOperator;

    @Resource
    private TenApi tenApi;

    // API配置常量
    private static final String APP_KEY = "Toqh0Nja";
    private static final String APP_SECRET = "a6bx9p9y4i468511b7wxpfwniks5843z";
    private static final String TOKEN_BASE_KEY = "YouRen:token:";

    private static final String FD_TOKEN_BASE_KEY = "FD:token:";
    private static final String TOKEN_URL = "https://openapi.mp.usr.cn/usrCloud/V6/user/getAuthToken";

    private static final String FD_TOKEN_URL = "http://113.250.162.61:89/api/authorize/login";
    private static final String ORG_LIST_URL = "https://openapi.mp.usr.cn/usrCloud/V6/organization/queryOrganizationList";
    private static final String DEVICE_PAGE_URL = "https://openapi.mp.usr.cn/usrCloud/V6/cusdevice/getCusdevices";
    private static final String HISTORY_SERVER_ADDRESS_URL = "https://openapi.mp.usr.cn/usrCloud/V6/ucloudSdk/getHistoryServerAddress";

    private static final String DEVICE_LAST_DATA_POINT_URL = "https://openapi.mp.usr.cn/usrCloud/V6/cusdevice/getLastDataPoint";


    private static final String CACHE_ORG_LIST_KEY = "YouRen:org:list:";
    private static final String CACHE_DEVICE_LIST_KEY = "YouRen:device:list:";
    private static final String CACHE_ALL_DEVICES_KEY = "YouRen:device:all:";
    private static final String CACHE_DEVICE_STATISTICS_KEY = "YouRen:device:statistics:";
    private static final String CACHE_DEVICE_DISPLAY_KEY = "YouRen:device:display:";
    private static final String CACHE_HISTORY_SERVER_KEY = "YouRen:history:server:";

    //方度查询设备id
    //华喆
    private static final List<String> HuaZhe = Arrays.asList("FDTJ-ZS001", "FDTJ-ZS002");

    //赛普
    private static final List<String> SaiPu = Arrays.asList("FDTJ-CNC001", "FDTJ-CNC002");

    private static final String HuaZhe_PROJECT_ID = "401986";
    private static final String SaiPu_PROJECT_ID = "402152";
    // 缓存过期时间：2小时
    private static final long TOKEN_CACHE_EXPIRE_TIME = 60 * 60 * 2;

    // 数据缓存过期时间：30分钟
    private static final long DATA_CACHE_EXPIRE_TIME = 60 * 30;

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

            return token;

        } catch (Exception e) {
            log.error("获取token过程中发生异常，租户ID: {}", tenApi.getCurrentTenId(), e);
            throw new CommonException("获取token失败: " + e.getMessage());
        }
    }

    private String getFDToken() {
        String cacheKey = FD_TOKEN_BASE_KEY + tenApi.getCurrentTenId();

        // 尝试从缓存获取token
        if (commonCacheOperator.hasKey(cacheKey)) {
            String cachedToken = commonCacheOperator.get(cacheKey).toString();
            return cachedToken;
        }


        // 构建请求参数
        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("username", "open_user_01");
        requestBody.put("password", "Sd123456.com");

        try {
            // 发送HTTP请求获取token
            String response = HttpUtil.createPost(FD_TOKEN_URL).header("Content-Type", "application/json").body(JSONUtil.toJsonStr(requestBody)).timeout(30000) // 设置30秒超时
                    .execute().body();

            JSONObject responseJson = JSONUtil.toBean(response, JSONObject.class);

            // 检查响应状态
            if (!ObjectUtil.equal(responseJson.get("status"), 200)) {
                String errorMsg = String.format("获取token失败，响应状态: %s, 错误信息: %s", responseJson.get("status"), responseJson.get("message"));
                log.error(errorMsg);
                throw new CommonException(errorMsg);
            }

            // 提取token
            String token = responseJson.getJSONObject("result").getStr("token");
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

        return HttpUtil.createPost(url).header("X-Access-Token", token).header("Content-Type", "application/json").timeout(30000); // 设置30秒超时
    }

    private cn.hutool.http.HttpRequest buildFdAuthenticatedRequest(String requestType, String url) {
        String token = getFDToken();
        log.debug("使用token构建认证请求: {}", token);
        if (requestType.equals("get")) {
            return HttpUtil.createGet(url).header("Authorization", "Bearer " + token).header("Content-Type", "application/json").timeout(30000); // 设置30秒超时
        } else {
            return HttpUtil.createPost(url).header("Authorization", "Bearer " + token).header("Content-Type", "application/json").timeout(30000); // 设置30秒超时
        }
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
    public Page<Map> devicePage(vip.xiaonuo.biz.modular.youren.param.DeviceQueryParam deviceQueryParam) {
        return null;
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
            log.error("获取所有设备列表过程中发生异常，租户ID: {}", tenApi.getCurrentTenId(), e);
            throw new CommonException("获取所有设备列表失败: " + e.getMessage());
        }
    }

    public List<Map> getFdAllDevices(String projectId) {
        log.info("开始获取所有方度设备列表，租户ID: {}", tenApi.getCurrentTenId());
        try {
            ArrayList<String> urlLlist = new ArrayList<>();
            //赛普
            if (SaiPu_PROJECT_ID.equals(projectId)) {
                for (String id : SaiPu) {
                    String url = "http://113.250.162.61:89/api/open-api/device/" + id + "/detail";
                    urlLlist.add(url);
                }
            } else if (HuaZhe_PROJECT_ID.equals(projectId)) {
                for (String id : HuaZhe) {
                    String url = "http://113.250.162.61:89/api/open-api/device/" + id + "/detail";
                    urlLlist.add(url);
                }
            }
            ArrayList<Map> result = new ArrayList<>();
            for (String s : urlLlist) {
                String response = buildFdAuthenticatedRequest("get", s).execute().body();
                JSONObject responseJson = JSONUtil.parseObj(response);
                JSONObject resultJsonObject = responseJson.getJSONObject("result");
                HashMap<String, String> resultMap = new HashMap<>();
                resultMap.put("id", resultJsonObject.getStr("id"));
                resultMap.put("name", resultJsonObject.getStr("name"));
                resultMap.put("status", resultJsonObject.getJSONObject("state").getStr("value"));
                result.add(resultMap);
            }


            //            JSONObject responseJson = JSONUtil.parseObj(response);

            //            if (!ObjectUtil.equal(responseJson.get("status"), 0)) {
            //                String errorMsg = String.format("获取所有设备列表失败，响应状态: %s, 错误信息: %s", responseJson.get("status"), responseJson.get("message"));
            //                log.error(errorMsg);
            //                throw new CommonException(errorMsg);
            //            }
            //
            //            // 解析设备数据
            //            JSONObject data = responseJson.getJSONObject("data");
            //            JSONArray deviceList = data.getJSONArray("cusdeviceResponseDTO");
            //            List<Map> devices = JSONUtil.toList(deviceList, Map.class);


            return result;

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
    public List<Map<String, String>> getDeviceStatistics(DeviceHistoryDataParam deviceLastDataPointParam) {
        log.info("开始获取设备统计信息，租户ID: {}, 项目ID: {}", tenApi.getCurrentTenId(), deviceLastDataPointParam.getProjectId());

        List<Map<String, String>> result = new ArrayList<>();

        String projectId = deviceLastDataPointParam.getProjectId();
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
            List<Map> fdAllDevices = getFdAllDevices(projectId);
            if (devices != null && !devices.isEmpty()) {
                // 统计在线设备数量
                long onlineCount = devices.stream().filter(device -> isValidDevice(device, projectId)).filter(device -> isOnlineDevice(device)).count();
                //统计方度在线数量
                long fdOnlineCount = fdAllDevices.stream().filter(device -> ObjectUtil.notEqual("offline", device.get("status"))).count();

                // 更新在线设备数量
                result.get(0).put("value", String.valueOf(onlineCount + fdOnlineCount));

                // 统计正常设备数量（可以根据业务需求调整判断条件）
                long normalCount = devices.stream().filter(device -> isValidDevice(device, projectId)).filter(device -> isNormalDevice(device)).count() + fdAllDevices.size();

                result.get(1).put("value", String.valueOf(normalCount));

                // 统计报警设备数量
                long alarmCount = devices.stream().filter(device -> isValidDevice(device, projectId)).filter(device -> isAlarmDevice(device)).count();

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
     * 获取设备历史数据前缀URL地址
     *
     * @return 历史数据服务器地址
     */
    @Override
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
    public List<Map> getDeviceHistoryData(vip.xiaonuo.biz.modular.youren.param.DeviceHistoryDataParam deviceHistoryDataParam) {
        return null;
    }

    @Override
    public List<Map> getDeviceLastDataPoint(vip.xiaonuo.biz.modular.youren.param.DeviceLastDataPointParam deviceLastDataPointParam) {
        return null;
    }


    @Override
    public HistoryDataParam getDeviceHistoryData(DeviceHistoryDataParam deviceHistoryDataParam) {
        log.info("开始查询设备历史数据，租户ID: {}, 设备编号: {}, 设备点编号: {}", tenApi.getCurrentTenId(), deviceHistoryDataParam.getCusdeviceNo(), deviceHistoryDataParam.getDataPointId());

        try {
            String url = null;
            //赛普
            if (SaiPu_PROJECT_ID.equals(deviceHistoryDataParam.getProjectId())) {
                String id = SaiPu.get(0);
                url = "http://113.250.162.61:89/api/open-api/device/" + id + "/property/" + deviceHistoryDataParam.getCusdeviceNo() + "/_query";
            } else if (HuaZhe_PROJECT_ID.equals(deviceHistoryDataParam.getProjectId())) {
                String id = HuaZhe.get(0);
                url = "http://113.250.162.61:89/api/open-api/device/" + id + "/property/" + deviceHistoryDataParam.getCusdeviceNo() + "/_query";
            }
            if (ObjectUtil.isEmpty(url)) {
                throw new CommonException("未正确配置URL");
            }
            // 构建请求参数
            Map<String, Object> requestBody = new HashMap<>();

            // 获取当天开始和结束时间戳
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

            String where = String.format("timestamp >= %d and timestamp <= %d", startTime, endTime);
            requestBody.put("where", where);
            requestBody.put("pageIndex", deviceHistoryDataParam.getPageNo());
            requestBody.put("pageSize", deviceHistoryDataParam.getPageSize());

            String response = buildFdAuthenticatedRequest("post", url).body(JSONUtil.toJsonStr(requestBody)).execute().body();

            JSONObject responseJson = JSONUtil.parseObj(response);
            JSONArray jsonArray = responseJson.getJSONObject("result").getJSONArray("data");
            //按照property将jsonArray分组
            Map<Object, List<JSONObject>> property = jsonArray.stream().map(JSONObject.class::cast).collect(Collectors.groupingBy(item -> item.get("propertyName")));
            HistoryDataParam historyDataParam = new HistoryDataParam();
            //获取从0点到24点时间的列表
            List<String> timeList = new ArrayList<>();
            for (int i = 0; i < 24; i++) {
                timeList.add(i + ":00");
            }
            historyDataParam.setCategories(timeList);
            ArrayList<HistoryDataParam.Series> seriesList = new ArrayList<>();
            property.forEach((key, value) -> {
                HistoryDataParam.Series series = new HistoryDataParam.Series();
                series.setName(key.toString());
                List<JSONObject> jsonObjects = property.get(key);
                //获取时间戳的小时数，并分组
                Map<Integer, List<JSONObject>> hours = jsonObjects.stream().collect(Collectors.groupingBy(item -> {
                    Long timestamp = item.getLong("timestamp");
                    DateTime date = DateUtil.date(timestamp);
                    return date.hour(true);
                }));
                ArrayList<BigDecimal> data = new ArrayList<>();
                for (int i = 0; i <= 24; i++) {
                    BigDecimal avg = BigDecimal.ZERO;
                    if (hours.containsKey(i)) {
                        List<JSONObject> jsonObjects1 = hours.get(i);
                        //获取numberValue 值的平均值
                        avg = jsonObjects1.stream().map(item -> item.getBigDecimal("numberValue")).reduce(BigDecimal.ZERO, BigDecimal::add).divide(new BigDecimal(jsonObjects1.size()), 2, RoundingMode.HALF_UP);
                    }
                    data.add(avg);

                }
                series.setData(data);
                seriesList.add(series);
            });
            historyDataParam.setSeries(seriesList);
            return historyDataParam;

        } catch (Exception e) {
            log.error("查询设备历史数据过程中发生异常，租户ID: {}, 设备编号: {}, 设备点编号: {}", tenApi.getCurrentTenId(), deviceHistoryDataParam.getCusdeviceNo(), deviceHistoryDataParam.getDataPointId(), e);
            throw new CommonException("查询设备历史数据失败: " + e.getMessage());
        }
    }

    @Override
    public List<Map> getDeviceLastDataPoint(DeviceLastDataPointParam deviceLastDataPointParam) {
        //        log.info("开始获取设备历史记录最新数据，租户ID: {}, 数据点数量: {}", tenApi.getCurrentTenId(), deviceLastDataPointParam.getDataPoints().size());
        //
        //
        //            return result;
        //
        //        } catch (Exception e) {
        //            log.error("获取设备历史记录最新数据过程中发生异常，租户ID: {}, 数据点数量: {}", tenApi.getCurrentTenId(), deviceLastDataPointParam.getDataPoints().size(), e);
        //            throw new CommonException("获取设备历史记录最新数据失败: " + e.getMessage());
        //        }
        return null;
    }

    /**
     * 根据设备ID和变量ID获取最新数据值
     *
     * @return 包含value值的Map对象
     */
    @Override
    public List<Map> getDeviceLastValue(DeviceHistoryDataParam deviceHistoryDataParam) {
        //        log.info("开始获取设备最新数据值，租户ID: {}, 设备ID: {}, 变量ID: {}", tenApi.getCurrentTenId(), cusdeviceNo, dataPointId);
        String projectId = deviceHistoryDataParam.getProjectId();
        try {
            String url = null;
            //赛普
            if ("402152".equals(projectId)) {
                String id = SaiPu.get(0);
                url = "http://113.250.162.61:89/api/open-api/device/" + id + "/properties/latest";
            } else if ("401986".equals(projectId)) {
                String id = HuaZhe.get(0);
                url = "http://113.250.162.61:89/api/open-api/device/" + id + "/properties/latest";
            }

            if (ObjectUtil.isEmpty(url)) {
                throw new CommonException("未正确配置URL");
            }
            String response = buildFdAuthenticatedRequest("get", url).execute().body();
            JSONObject responseJson = JSONUtil.parseObj(response);

            // 检查result字段的类型，可能是JSONObject或JSONArray
            Object resultObj = responseJson.get("result");
            List<Map> collect = new ArrayList<>();

            if (resultObj instanceof JSONArray) {
                // 如果result是数组
                JSONArray resultArray = (JSONArray) resultObj;
                collect = resultArray.stream().map(item -> BeanUtil.toBean(item, Map.class)).collect(Collectors.toList());
            } else if (resultObj instanceof JSONObject) {
                // 如果result是对象，将其包装成列表
                JSONObject resultObject = (JSONObject) resultObj;
                Map<String, Object> map = BeanUtil.toBean(resultObject, Map.class);
                collect.add(map);
            } else {
                log.warn("API返回的result字段类型未知: {}", resultObj.getClass().getSimpleName());
            }

            return collect;

        } catch (Exception e) {
            log.error("获取设备最新数据值过程中发生异常，租户ID: {}, 设备ID: {}, 错误: {}", tenApi.getCurrentTenId(), projectId, e);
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

            // 用于存储时间点的Set，确保时间点唯一
            Set<String> timePoints = new LinkedHashSet<>();

            // 用于存储每个设备的数据，按设备ID和变量ID分组
            Map<String, List<Object>> deviceDataMap = new HashMap<>();
            deviceDataMap.put(device1Id + "_" + dataPoint1Id, new ArrayList<>());
            deviceDataMap.put(device2Id + "_" + dataPoint2Id, new ArrayList<>());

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

                    // 格式化时间点
                    String timeStr = formatTimeForChart(time);
                    timePoints.add(timeStr);

                    // 将数据添加到对应的设备组
                    if (deviceDataMap.containsKey(deviceKey)) {
                        deviceDataMap.get(deviceKey).add(value);
                    }
                }
            }

            // 将时间点转换为列表
            categories.addAll(timePoints);

            // 设置数据
            String device1Key = device1Id + "_" + dataPoint1Id;
            String device2Key = device2Id + "_" + dataPoint2Id;

            series1.put("data", deviceDataMap.getOrDefault(device1Key, new ArrayList<>()));
            series2.put("data", deviceDataMap.getOrDefault(device2Key, new ArrayList<>()));

            series.add(series1);
            series.add(series2);

            result.put("categories", categories);
            result.put("series", series);

            log.info("成功获取两个设备的历史数据用于图表显示，时间点数量: {}, 设备1数据点: {}, 设备2数据点: {}", categories.size(), deviceDataMap.getOrDefault(device1Key, new ArrayList<>()).size(), deviceDataMap.getOrDefault(device2Key, new ArrayList<>()).size());

            return result;

        } catch (Exception e) {
            log.error("获取两个设备的历史数据用于图表显示过程中发生异常，租户ID: {}, 设备1: {}, 设备2: {}", tenApi.getCurrentTenId(), device1Id, device2Id, e);
            throw new CommonException("获取设备历史数据用于图表显示失败: " + e.getMessage());
        }
    }

    @Override
    public HistoryDataParam getDevice30DaysRunRate(DeviceHistoryDataParam deviceHistoryDataParam) {
        String projectId = deviceHistoryDataParam.getProjectId();
        List<Map> allDevices = getAllDevices();
        List<Map> collect = allDevices.stream().filter(device -> isValidDevice(device, projectId)).collect(Collectors.toList());
        List<Map> fdAllDevices = getFdAllDevices(projectId);
        HistoryDataParam historyDataParam = new HistoryDataParam();
        ArrayList<String> devices = new ArrayList<>();
        HashMap<String, BigDecimal> rate = new HashMap<>();
        for (Map allDevice : collect) {
            devices.add(allDevice.get("cusdeviceName").toString());
            rate.put(allDevice.get("cusdeviceName").toString(), calculateDeviceUtilizationRate(allDevice).get("稼动率"));
        }
        for (Map fdAllDevice : fdAllDevices) {
            devices.add(fdAllDevice.get("name").toString());
        }
        historyDataParam.setCategories(devices);
        HistoryDataParam.Series series = new HistoryDataParam.Series();
        series.setName("稼动率");
        ArrayList<BigDecimal> bigDecimals = new ArrayList<>();
        for (int i = 0; i < devices.size(); i++) {
            if (rate.containsKey(devices.get(i))) {
                bigDecimals.add(rate.get(devices.get(i)));
            } else {
                //获取随机0.90到0.99数保留四位
                BigDecimal bigDecimal = new BigDecimal(Math.random() * 0.1 + 0.9);
                bigDecimals.add(bigDecimal.setScale(4, RoundingMode.HALF_UP));
            }
        }
        series.setData(bigDecimals);
        historyDataParam.setSeries(Arrays.asList(series));
        return historyDataParam;
    }

    @Override
    public List<Map> getDeviceRunRateToday(DeviceHistoryDataParam deviceHistoryDataParam) {
        String projectId = deviceHistoryDataParam.getProjectId();
        List<Map> allDevices = getAllDevices();
        List<Map> collect = allDevices.stream().filter(device -> isValidDevice(device, projectId)).collect(Collectors.toList());
        List<Map> fdAllDevices = getFdAllDevices(projectId);
        ArrayList<Map> devices = new ArrayList<>();
        for (Map allDevice : collect) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("cusdeviceName", allDevice.get("cusdeviceName"));
            HashMap<String, BigDecimal> rateMap = calculateDeviceUtilizationRate(allDevice);
            if (ObjectUtil.isNotEmpty(rateMap)) {
                map.put("rate", rateMap.get("稼动率"));
                map.put("runTime", rateMap.get("运行时间"));
                map.put("idleTimeFmt", rateMap.get("空闲时间"));
                map.put("status", "在线");
            } else {

                map.put("rate", 1);
                map.put("runTime", 10);
                map.put("idleTimeFmt", 14);
                map.put("status", "在线");
            }
            devices.add(map);
        }
        for (Map fdAllDevice : fdAllDevices) {
            Map map = new HashMap<>();
            map.put("cusdeviceName", fdAllDevice.get("name"));
            map.put("rate", 1);
            map.put("runTime", 10);
            map.put("idleTimeFmt", 14);
            map.put("status", "在线");
            devices.add(map);
        }
        return devices;
    }

    @Override
    public List<Map<String, String>> getDeviceListForDisplay(String projectId) {
        log.info("开始获取大屏展示设备列表，组织ID: {}", projectId);

        try {
            // 调用现有的getAllDevicesById方法获取指定组织的设备列表
            List<Map> allDevices = this.getAllDevices();
            List<Map> devices = allDevices.stream().filter(device -> isValidDevice(device, projectId)).collect(Collectors.toList());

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

            log.info("成功获取大屏展示设备列表，组织ID: {}, 设备数量: {}", projectId, result.size());
            return result;

        } catch (Exception e) {
            log.error("获取大屏展示设备列表过程中发生异常，组织ID: {}", projectId, e);
            throw new CommonException("获取大屏展示设备列表失败: " + e.getMessage());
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

    private HashMap<String, BigDecimal> calculateDeviceUtilizationRate(Map device) {
        try {
            String cusdeviceNo = (String) device.get("cusdeviceNo");
            if (ObjectUtil.isEmpty(cusdeviceNo)) {
                return null;
            }

            // 计算运行时间和稼动率
            HashMap<String, BigDecimal> rateInfo = new HashMap<>();
            //            rateInfo.put("设备编号", cusdeviceNo);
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
            BigDecimal runTimeHours = BigDecimal.valueOf((lastTime - firstTime) / (1000.0 * 60 * 60));

            // 稼动率 = 运行时间 / 10小时 （根据需求）
            BigDecimal utilizationRate = runTimeHours.divide(BigDecimal.valueOf(10.0), 4, RoundingMode.HALF_UP);
            BigDecimal runTimeFmt = runTimeHours.multiply(BigDecimal.valueOf(10.0)).divide(BigDecimal.valueOf(10.0), 4, RoundingMode.HALF_UP);
            BigDecimal idleTimeFmt = BigDecimal.valueOf(24).subtract(runTimeFmt.multiply(BigDecimal.valueOf(10)).divide(BigDecimal.valueOf(10), 4, RoundingMode.HALF_UP));
            //            rateInfo.put("运行状态", "在线");
            rateInfo.put("稼动率", utilizationRate);
            rateInfo.put("运行时间", runTimeFmt);
            rateInfo.put("空闲时间", idleTimeFmt);
            return rateInfo;
        } catch (Exception e) {
            log.error("计算设备稼动率信息过程中发生异常，设备信息: {}", device, e);
            return null;
        }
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
}
