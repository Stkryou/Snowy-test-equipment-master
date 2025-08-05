package vip.xiaonuo.qms.modular.kingdee.timer;

import cn.hutool.core.codec.Base64;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smecloud.apigw.client.ApigwClient;
import com.smecloud.apigw.constant.HttpMethod;
import com.smecloud.apigw.model.ApiRequest;
import com.smecloud.apigw.model.ApiResult;
import com.smecloud.apigw.model.ApigwConfig;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import vip.xiaonuo.common.cache.CommonCacheOperator;
import vip.xiaonuo.common.timer.CommonTimerTaskRunner;
import vip.xiaonuo.qms.modular.meserpinspectionsheet.service.BizMesErpInspectionSheetService;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.entity.QmsQualityManagmentInspectionProductOrder;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.service.QmsQualityManagmentInspectionProductOrderService;
import vip.xiaonuo.ten.api.TenApi;

import java.util.*;
import java.util.stream.Collectors;

@Component
public class KingDeeTaskTimer implements CommonTimerTaskRunner {
    @Resource
    private CommonCacheOperator commonCacheOperator;

    @Resource
    private BizMesErpInspectionSheetService bizMesErpInspectionSheetService;

    @Resource
    private QmsQualityManagmentInspectionProductOrderService productionOrderService;

    @Resource
    private TenApi tenApi;

    private static final String jdy_token_url = "/jdyconnector/app_management/kingdee_auth_token";

    private static final String jdy_taskbill_url = "/jdy/v2/pm/mo_taskbill";
    private static final String jdy_sale_order_url = "/jdy/v2/scm/sal_order";
    @Override
    public void action(String extJson) {
        HashMap<String,String> bean = (HashMap<String, String>) JSONUtil.toBean(extJson, Map.class);
        String clientId = bean.get("clientId");
        String clientSecret = bean.get("clientSecret");
        String outerInstanceId = bean.get("outerInstanceId");
        String flag = bean.get("flag");
        String version = bean.get("version");
        ApigwConfig config = new ApigwConfig();
        //设置client_id
        config.setClientID(clientId);
        //设置client_secret
        config.setClientSecret(clientSecret);
        ApigwClient apigwClient = ApigwClient.getInstance();
        //初始化API网关客户端
        apigwClient.init(config);
        Map<String, String> infoMap = getDomain(clientId,outerInstanceId);
        String token = null;
        if(ObjectUtil.isNull(token)) {
            token = this.getToken(infoMap);
            infoMap.put("token",token);
            commonCacheOperator.put("kingdee_Info"+tenApi.getCurrentTenId(),infoMap);
        }
        Map<String,Object> headers = new HashMap<>();
        headers.put("app-token",token);
        headers.put("X-GW-Router-Addr","https://tf.jdy.com");
        if (ObjectUtil.equal("云星辰",version)){
            syncTaskBillBySale(headers,infoMap);
        }else {
            syncTaskBillByTask(headers,infoMap);
        }
    }
    public String getToken(Map<String,String> info) {
        ApiResult result = getApiResult(jdy_token_url, HttpMethod.GET,null,null,info);
        JSONObject jsonObject = JSONObject.parseObject(result.getBody());
        return JSONObject.parseObject(jsonObject.getString("data")).getString("app-token");
    }
    public ApiResult getApiResult(String url, HttpMethod method, Map<String, Object> params, Map<String, Object> headers, Map<String,String> info) {
        ApiRequest request = new ApiRequest(method, "api.kingdee.com", url);

        if(ObjectUtil.isNotNull(headers)){
            headers.forEach((key, value) -> request.addHeader(key, value.toString()));
        }
        Map<String, String> map = new HashMap<>();
        if(ObjectUtil.isNotNull(params)){
            params.forEach((key, value) -> map.put(key, value.toString()));
        }
        String appKey = info.get("appKey");
        String appSecret = info.get("appSecret");
        map.put("app_key", appKey);
        String app_signature = Base64.encode(SecureUtil.hmacSha256(appSecret).digestHex(appKey));
        map.put("app_signature", app_signature);
        request.setQuerys(map);
        return ApigwClient.getInstance().send(request);
    }

    public void syncTaskBillByTask(Map<String,Object> headers,Map<String,String> info){
        Map<String,Object> params = new HashMap<>();
        params.put("bill_status","C");
        params.put("bill_close_state","C");
        params.put("page_size",100);
        params.put("page_num",1);
        ApiResult apiResult = getApiResult(jdy_taskbill_url, HttpMethod.GET, null,headers,info);
        JSONObject jsonObject = JSONObject.parseObject(apiResult.getBody());
        JSONArray jsonArray = JSONObject.parseArray(JSONObject.parseObject(jsonObject.getString("data")).getString("rows"));
        if (jsonArray.isEmpty()){
            return;
        }

        // 提前解析为List<JSONObject>
        List<JSONObject> jsonObjects = jsonArray.stream()
                .map(obj -> JSONObject.parseObject(obj.toString()))
                .toList();

        Set<String> taskBillIds = jsonObjects.stream()
                .map(obj -> obj.getString("id"))
                .collect(Collectors.toSet());

        List<QmsQualityManagmentInspectionProductOrder> productionOrders = productionOrderService.listByIds(taskBillIds);

        HashSet<String> existTaskBillIds = new HashSet<>();
        if (ObjectUtil.isNotEmpty(productionOrders)){
            productionOrders.forEach(item -> {
                existTaskBillIds.add(item.getId());
            });
        }
        taskBillIds.removeAll(existTaskBillIds);
        if (taskBillIds.isEmpty()){
            return;
        }
        List<JSONObject> targetList = jsonObjects.stream()
                .filter(item -> taskBillIds.contains(item.getString("id")))
                .toList();

        if (targetList.isEmpty()){
            return;
        }
        List<QmsQualityManagmentInspectionProductOrder> addList = new ArrayList<>();
//        targetList.forEach(item -> {
//            QmsQualityManagmentInspectionProductOrder productionOrder = new QmsQualityManagmentInspectionProductOrder();
//            productionOrder.setId(item.getString("id"));
//            productionOrder.setTaskCode(item.getString("bill_no"));
////            productionOrder.setOrderNo(item.getString("bill_no"));
//            productionOrder.setProductNumber(((JSONObject)materialEntity.get(0)).getString("material_code"));
//            productionOrder.setProductName(((JSONObject)materialEntity.get(0)).getString("material_name"));
//            productionOrder.setProductSpecification(((JSONObject)materialEntity.get(0)).getString("specification"));
//            productionOrder.setProductLine(NumberUtil.parseDouble(((JSONObject)materialEntity.get(0)).getString("line")));
//            productionOrder.setWorkshop(((JSONObject)materialEntity.get(0)).getString("workshop"));
//            productionOrder.setProcessId(((JSONObject)materialEntity.get(0)).getString("process_id"));
//            productionOrder.setProcessName(((JSONObject)materialEntity.get(0)).getString("process_name"));
//            productionOrder.setProductTaskName(((JSONObject)materialEntity.get(0)).getString("task_name"));
//            productionOrder.setTaskState(item.getString("bill_status"));
//            addList.add(productionOrder);
//        });
        if(!addList.isEmpty()) productionOrderService.saveBatch(addList);

    }    public void syncTaskBillBySale(Map<String,Object> headers,Map<String,String> info){
        Map<String,Object> params = new HashMap<>();
        params.put("bill_status","C");
        params.put("bill_close_state","C");
        params.put("page_size",100);
        params.put("page_num",1);
        ApiResult apiResult = getApiResult(jdy_sale_order_url, HttpMethod.GET, null,headers,info);
        JSONObject jsonObject = JSONObject.parseObject(apiResult.getBody());
        JSONArray jsonArray = JSONObject.parseArray(JSONObject.parseObject(jsonObject.getString("data")).getString("rows"));
        if (jsonArray.isEmpty()){
            return;
        }

        // 提前解析为List<JSONObject>
        List<JSONObject> jsonObjects = jsonArray.stream()
                .map(obj -> JSONObject.parseObject(obj.toString()))
                .toList();

        Set<String> taskBillIds = jsonObjects.stream()
                .map(obj -> obj.getString("id"))
                .collect(Collectors.toSet());

        List<QmsQualityManagmentInspectionProductOrder> productionOrders = productionOrderService.listByIds(taskBillIds);

        HashSet<String> existTaskBillIds = new HashSet<>();
        if (ObjectUtil.isNotEmpty(productionOrders)){
            productionOrders.forEach(item -> {
                existTaskBillIds.add(item.getId());
            });
        }
        taskBillIds.removeAll(existTaskBillIds);
        if (taskBillIds.isEmpty()){
            return;
        }
        List<JSONObject> targetList = jsonObjects.stream()
                .filter(item -> taskBillIds.contains(item.getString("id")))
                .toList();

        if (targetList.isEmpty()){
            return;
        }
        List<QmsQualityManagmentInspectionProductOrder> addList = new ArrayList<>();
        targetList.forEach(item -> {
            QmsQualityManagmentInspectionProductOrder productionOrder = new QmsQualityManagmentInspectionProductOrder();
            productionOrder.setId(item.getString("id"));
            productionOrder.setTaskCode(item.getString("bill_no"));
            productionOrder.setProductNumber(item.getString("material_number"));
            productionOrder.setProductName(item.getString("material_name"));
            productionOrder.setProductSpecification(item.getString("material_model"));
//            productionOrder.setProductLine(NumberUtil.parseDouble(((JSONObject)materialEntity.get(0)).getString("line")));
//            productionOrder.setWorkshop(((JSONObject)materialEntity.get(0)).getString("workshop"));
//            productionOrder.setProcessId(((JSONObject)materialEntity.get(0)).getString("process_id"));
//            productionOrder.setProcessName(((JSONObject)materialEntity.get(0)).getString("process_name"));
            productionOrder.setProductTaskName(item.getString("io_status"));
            productionOrder.setTaskState(item.getString("bill_status"));
            addList.add(productionOrder);
        });
        if(!addList.isEmpty()) productionOrderService.saveBatch(addList);

    }

    public JSONObject syncQms(Map<String,Object> headers,String id,Map<String,String> info){
//        Map<String,Object> params = new HashMap<>();
//        params.put("id",id);
//        ApiResult apiResult = getApiResult(taskbillDetail_url, HttpMethod.GET, params,headers,info);
//        JSONObject jsonObject = JSONObject.parseObject(apiResult.getBody());
//        return JSONObject.parseObject(jsonObject.getString("data"));
        return null;
    }

    public  Map<String, String> getDomain(String clientId,String outerInstanceId){
        HashMap<String, Object> heads = new HashMap<>();
        heads.put("Content-Type", "application/json");
        heads.put("X-Api-ClientID", clientId);
        heads.put("X-Api-Auth-Version", 2.0);
        heads.put("X-Api-TimeStamp", System.currentTimeMillis());
        heads.put("X-Api-SignHeaders","X-Api-TimeStamp,X-Api-Nonce");
        heads.put("X-Api-Nonce", System.currentTimeMillis());
//        heads.put("X-Api-Signature", SecureUtil.hmacSha256(appSecret).digestHex(appKey));
        HashMap<String, String> PARAMS = new HashMap<>();
        PARAMS.put("outerInstanceId", outerInstanceId);

        ApiRequest request = new ApiRequest(HttpMethod.POST_FORM_DATA, "api.kingdee.com", "/jdyconnector/app_management/push_app_authorize");
        request.setQuerys(PARAMS);
        ApiResult result = ApigwClient.getInstance().send(request);
        JSONObject jsonObject = JSONObject.parseObject(result.getBody());
        JSONArray jsonArray = jsonObject.getJSONArray("data");
        JSONObject dataObject = jsonArray.getJSONObject(0);
        HashMap<String, String> resultMap = new HashMap<>();
        resultMap.put("appKey", dataObject.getString("appKey"));
        resultMap.put("appSecret", dataObject.getString("appSecret"));
        resultMap.put("domain", dataObject.getString("domain"));
        resultMap.put("clientId", dataObject.getString("clientId"));
        return resultMap;
    }
}
