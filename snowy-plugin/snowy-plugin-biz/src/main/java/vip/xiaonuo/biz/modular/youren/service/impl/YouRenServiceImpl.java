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
@Service
public class YouRenServiceImpl implements YouRenService {

    @Resource
    private CommonCacheOperator commonCacheOperator;

    @Resource
    private TenApi tenApi;


    private static final String AppKey = "Toqh0Nja";
    private static final String AppSecret = "a6bx9p9y4i468511b7wxpfwniks5843z";
    private static final String  token_base_key= "YouRen:token:";
    private static final  String token_url= "https://openapi.mp.usr.cn/usrCloud/V6/user/getAuthToken";

    private static final String  org_list_url= "https://openapi.mp.usr.cn/usrCloud/V6/organization/queryOrganizationList";

    private static final String  device_page_url= "https://openapi.mp.usr.cn/usrCloud/V6/cusdevice/getCusdevices";



    private String getToken(){
        if (commonCacheOperator.hasKey(token_base_key+tenApi.getCurrentTenId())) {
            return commonCacheOperator.get(token_base_key+tenApi.getCurrentTenId()).toString();
        }
        HashMap<String, String> body = new HashMap<>();
        body.put("appKey", AppKey);
        body.put("appSecret", AppSecret);
        String result = HttpUtil.createPost(token_url)
                        .header("Content-Type", "application/json")
                        .body(JSONUtil.toJsonStr( body))
                .execute().body();
        JSONObject bean = JSONUtil.toBean(result, JSONObject.class);
        if (!ObjectUtil.equal(bean.get("status"),0)) {
            throw new CommonException("获取token失败");
        }
        //获取X-Access-Token
        String token = (String) bean.getJSONObject("data").get("X-Access-Token");
        if (ObjectUtil.isNotEmpty( token)){
            commonCacheOperator.put(token_base_key+tenApi.getCurrentTenId(),token,60*59*2);
        }
        return token;
    }


    @Override
    public List<Map> orgPage() {
        HashMap<String, Object> body = new HashMap<>();
        body.put("isTree", 0);
        String orgListUrl = HttpUtil.createPost(org_list_url)
                .header("X-Access-Token", getToken())
                .header("Content-Type", "application/json")
                .body(JSONUtil.toJsonStr(body))
                .execute().body();
        JSONObject jsonObject = JSONUtil.parseObj(orgListUrl);
        if (!ObjectUtil.equal(jsonObject.get("status"),0)) {
            throw new CommonException("获取组织表失败");
        }
        JSONArray jsonArray = jsonObject.getJSONObject("data").getJSONArray("list");
        return JSONUtil.toList(jsonArray, Map.class);
    }

    @Override
    public Page<Map> devicePage(DeviceQueryParam deviceQueryParam) {
        HashMap<String, Object> body = new HashMap<>();
        if (ObjectUtil.isNotEmpty(deviceQueryParam.getProjectId())){
            body.put("projectId", deviceQueryParam.getProjectId());
        }
        if (ObjectUtil.isNotEmpty(deviceQueryParam.getAllCusdeviceStatus())){
            body.put("allCusdeviceStatus", deviceQueryParam.getAllCusdeviceStatus());
        }
        if (ObjectUtil.isNotEmpty(deviceQueryParam.getCusdeviceName())){
            body.put("cusdeviceName", deviceQueryParam.getCusdeviceName());
        }
        body.put("pageNo", deviceQueryParam.getCurrent());
        body.put("pageSize", deviceQueryParam.getSize());
        String orgListUrl = HttpUtil.createPost(device_page_url)
                .header("X-Access-Token", getToken())
                .header("Content-Type", "application/json")
                .body(JSONUtil.toJsonStr(body))
                .execute().body();
        JSONObject jsonObject = JSONUtil.parseObj(orgListUrl);
        if (!ObjectUtil.equal(jsonObject.get("status"),0)) {
            throw new CommonException("获取组织表失败");
        }
        return null;
    }

    @Override
    public String pushCheck(String verify) {
        return verify;
    }
}
