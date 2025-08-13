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
import vip.xiaonuo.biz.modular.youren.service.YouRenService;
import vip.xiaonuo.common.cache.CommonCacheOperator;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.ten.api.TenApi;

import java.util.*;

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
}
