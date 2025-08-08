package vip.xiaonuo.qms.modular.kingdee.timer;

import cn.hutool.core.codec.Base64;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smecloud.apigw.client.ApigwClient;
import com.smecloud.apigw.constant.HttpMethod;
import com.smecloud.apigw.model.ApiRequest;
import com.smecloud.apigw.model.ApiResult;
import com.smecloud.apigw.model.ApigwConfig;
import jakarta.annotation.Resource;
import okhttp3.*;
import org.springframework.stereotype.Component;
import vip.xiaonuo.common.cache.CommonCacheOperator;
import vip.xiaonuo.common.timer.CommonTimerTaskRunner;
import vip.xiaonuo.qms.modular.meserpinspectionsheet.entity.BizMesErpInspectionSheet;
import vip.xiaonuo.qms.modular.meserpinspectionsheet.service.BizMesErpInspectionSheetService;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.entity.QmsQualityManagmentInspectionProductOrder;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.service.QmsQualityManagmentInspectionProductOrderService;
import vip.xiaonuo.ten.api.TenApi;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.ZoneId;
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
    public void action(String extJson)  {
        HashMap<String,String> bean = (HashMap<String, String>) JSONUtil.toBean(extJson, Map.class);
        String clientId = bean.get("clientId");
        String clientSecret = bean.get("clientSecret");
        String outerInstanceId = bean.get("outerInstanceId");
        String flag = bean.get("flag");
        String version = bean.get("version");
        String xkTokenUrl = bean.get("xktoken");
        String userName = bean.get("username");
        String acgwToken = bean.get("acgw");
        String accountId = bean.get("accountId");
        String nonce = bean.get("nonce");
        String taskUrl = bean.get("taskUrl");
        if (ObjectUtil.equal("云星辰",version)) {
            ApigwConfig config = new ApigwConfig();
            //设置client_id
            config.setClientID(clientId);
            //设置client_secret
            config.setClientSecret(clientSecret);
            ApigwClient apigwClient = ApigwClient.getInstance();
            //初始化API网关客户端
            apigwClient.init(config);
            Map<String, String> infoMap = getDomain(clientId, outerInstanceId);
            HashMap<String, String> tokenMap = this.getXCToken(infoMap);
            infoMap.put("token", tokenMap.get("appToken"));
            infoMap.put("accessToken", tokenMap.get("accessToken"));
            commonCacheOperator.put("kingdee_Info" + tenApi.getCurrentTenId(), infoMap);
            Map<String, Object> headers = new HashMap<>();
            headers.put("app-token", infoMap.get("token"));
            headers.put("X-GW-Router-Addr", "https://tf.jdy.com");
            syncTaskBillBySale(headers, infoMap);
            if (ObjectUtil.equal("2",flag)){
                syncQmsBille(headers, infoMap);
            }
        }else if (ObjectUtil.equal("云星空",version)){
            HashMap<String,String> xkInfo = new HashMap<>();
            xkInfo.put("clientId",clientId);
            xkInfo.put("clientSecret",clientSecret);
            xkInfo.put("xktoken",xkTokenUrl);
            xkInfo.put("username",userName);
            xkInfo.put("accountId",accountId);
            xkInfo.put("nonce",nonce);
            xkInfo.put("acgw",acgwToken);
            xkInfo.put("taskUrl",taskUrl);
            xkInfo.put("accessToken", getXkToken(xkInfo));
            syncTaskBillByTask(xkInfo);
        }
    }
    public HashMap<String,String> getXCToken(Map<String,String> info) {
        ApiResult result = getApiResult(jdy_token_url, HttpMethod.GET,null,null,info);
        JSONObject jsonObject = JSONObject.parseObject(result.getBody());
        String appToken = JSONObject.parseObject(jsonObject.getString("data")).getString("app-token");
        String accessToken = JSONObject.parseObject(jsonObject.getString("data")).getString("access_token");
        HashMap<String,String> tokenMap = new HashMap<>();
        tokenMap.put("appToken", appToken);
        tokenMap.put("accessToken", accessToken);
        return tokenMap;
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

    public String getXkToken(Map<String,String> xkInfo){
        HashMap<String, String> body = new HashMap<>();
        body.put("client_id",xkInfo.get("clientId"));
        body.put("client_secret",xkInfo.get("clientSecret"));
        body.put("username",xkInfo.get("username"));
        body.put("accountId",xkInfo.get("accountId"));
        body.put("nonce", IdUtil.getSnowflakeNextIdStr());
        body.put("timestamp", DateUtil.now());
        body.put("language","zh_CN");
        HttpResponse execute = HttpUtil.createPost(xkInfo.get("xktoken"))
                .header("Content-Type", "application/json")
                .body(JSONUtil.toJsonStr(body))
                .execute();
        //获取响应值
        String bodyStr = execute.body();
        JSONObject jsonObject = JSONObject.parseObject(bodyStr);
        String string = jsonObject.getJSONObject("data").getString("access_token");
        commonCacheOperator.put("kingdee_xk_Info" + tenApi.getCurrentTenId(), xkInfo);
        return string;
    }

    public void syncTaskBillByTask(HashMap<String,String> xkInfo){
        Map<String,Object> params = new HashMap<>();
        params.put("pageSize",100);
        params.put("pageNum",1);
        HttpResponse execute = HttpUtil.createGet(xkInfo.get("taskUrl"))
                .header("x-acgw-identity",xkInfo.get("acgw"))
                .header("accessToken",xkInfo.get("accessToken"))
                .header("Content-Type","application/json")
                .form(params)
                .execute();
        //获取响应值
        String bodyStr = execute.body();
        JSONObject jsonObject = JSONObject.parseObject(bodyStr);
        JSONObject data = jsonObject.getJSONObject("data");
        JSONArray jsonArray = data.getJSONArray("rows");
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
            JSONArray treeentryentity = item.getJSONArray("treeentryentity");
            JSONObject production = treeentryentity.getJSONObject(0);
            QmsQualityManagmentInspectionProductOrder productionOrder = new QmsQualityManagmentInspectionProductOrder();
            productionOrder.setId(item.getString("id"));
            productionOrder.setTaskCode(item.getString("billno"));
//            productionOrder.setOrderNo(item.getString("bill_no"));
            productionOrder.setProductNumber(production.getString("producedept_number"));
            productionOrder.setProductName(production.getString("bomid_material_name"));
            productionOrder.setProductSpecification(production.getString("materielmasterid_modelnum"));
            productionOrder.setProductLine(production.getString("prodline_name"));
            productionOrder.setWorkshop(production.getString("producedept_name"));
//            productionOrder.setProcessId(((JSONObject)materialEntity.get(0)).getString("process_id"));
            productionOrder.setProcessName(production.getString("processroute_name"));
//            productionOrder.setProductTaskName(((JSONObject)materialEntity.get(0)).getString("task_name"));
            productionOrder.setTaskState(production.getString("taskstatus"));
            productionOrder.setPlanProductionTime(production.getDate("planbegintime"));
            productionOrder.setPlanCompleteTime(production.getDate("planendtime"));
            productionOrder.setPlannedQuantity(production.getDouble("qty"));
            productionOrder.setFinalNum(production.getInteger("quainwaqty"));
            productionOrder.setCreateTime(item.getDate("billdate") != null ?
                    LocalDateTime.ofInstant(item.getDate("billdate").toInstant(), ZoneId.systemDefault()) : null);
            productionOrder.setTenantId(tenApi.getCurrentTenId());
            addList.add(productionOrder);
        });
        if(!addList.isEmpty()) productionOrderService.saveBatch(addList);

    }
    public void syncTaskBillBySale(Map<String,Object> headers,Map<String,String> info){
        Map<String,Object> params = new HashMap<>();
        params.put("bill_status","C");
        params.put("bill_close_state","C");
        params.put("page_size",200);
        params.put("page_num",1);
        ApiResult apiResult = getApiResult(jdy_sale_order_url, HttpMethod.GET, params,headers,info);
        JSONObject jsonObject = JSONObject.parseObject(apiResult.getBody());
        JSONObject data = jsonObject.getJSONObject("data");
        //转为JSONArray
        JSONArray jsonArray = data.getJSONArray("rows");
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
            productionOrder.setProductNumber(item.getString("customer_number"));
            productionOrder.setProductName(item.getString("customer_name"));
            productionOrder.setCreateTime(item.getDate("create_time") != null ?
                    LocalDateTime.ofInstant(item.getDate("create_time").toInstant(), ZoneId.systemDefault()) : null);
//            productionOrder.setProductSpecification(item.getString("material_model"));
//            productionOrder.setProductLine(NumberUtil.parseDouble(((JSONObject)materialEntity.get(0)).getString("line")));
//            productionOrder.setWorkshop(((JSONObject)materialEntity.get(0)).getString("workshop"));
//            productionOrder.setProcessId(((JSONObject)materialEntity.get(0)).getString("process_id"));
//            productionOrder.setProcessName(((JSONObject)materialEntity.get(0)).getString("process_name"));
            //获取20到50随机数
            productionOrder.setPlannedQuantity(Math.random() * 30 + 20);
            productionOrder.setProductTaskName(item.getString("io_status"));
            productionOrder.setTaskState(item.getString("bill_status"));
            productionOrder.setTenantId(tenApi.getCurrentTenId());
            addList.add(productionOrder);
        });
        if (ObjectUtil.isNotEmpty(addList)){
            productionOrderService.saveOrUpdateBatch(addList);
        }
    }


    public void syncQmsBille(Map<String,Object> headers,Map<String,String> info) {
        String url = "https://api.kingdee.com/mxocminimes/mxoc_qm/inspect_query?access_token=" + info.get("accessToken");

        JSONObject requestBody = new JSONObject();
        requestBody.put("unpage", 1);
        requestBody.put("pageSize", 10);
        requestBody.put("pageIndex", 1);
        requestBody.put("search", "");
        requestBody.put("dateSearch", "B");
        requestBody.put("billstatus", "all");
        requestBody.put("mxoc_inspecttype", "all");
        requestBody.put("oldnew", "new");

        HttpRequest httpRequest = HttpRequest.post(url)
                .header("groupName", info.get("groupName"))
                .header("accountid", info.get("accountid"))
                .header("X-GW-Router-Addr", info.get("domain"))
                .header("Content-Type", "application/json")
                .body(requestBody.toString());
        HttpResponse response = httpRequest.execute();
        JSONObject jsonObject = JSONUtil.toBean(response.body(), JSONObject.class);
//        JSONObject jsonObject = JSONObject.parseObject(response.body());
        JSONArray data = jsonObject.getJSONArray("data");
        if (data.size() == 0){
            return;
        }
        List<JSONObject> billList = data.stream()
                .map(obj -> JSONObject.parseObject(obj.toString())).toList();
        List<BizMesErpInspectionSheet> BizMesErpInspectionSheetList = billList.stream()
                .map(item -> {
                    BizMesErpInspectionSheet bill = new BizMesErpInspectionSheet();
                    JSONObject detailJsonObject = bizMesErpInspectionSheetService.getErpInspectionSheetDetail(item.getString("id"));
                    if (ObjectUtil.isNotEmpty(detailJsonObject)){

                        JSONArray mxocInspectentry = detailJsonObject.getJSONObject("data").getJSONArray("mxoc_inspectentry");
                        JSONObject jsonObject1 = mxocInspectentry.getJSONObject(0);
                        bill.setErpinfoProjectName(jsonObject1.getString("mxoc_materielnumber_name"));
                        bill.setErpinfoProductionSpecifications(jsonObject1.getString("mxoc_materielnumber_model"));
                        bill.setUnQualifiedNum(jsonObject1.getBigDecimal("mxoc_unqualifiedsnum"));
                        bill.setSubmissionNum(jsonObject1.getBigDecimal("mxco_inspectamount"));
                        bill.setQualifiedNum(jsonObject1.getBigDecimal("mxoc_qualifieds"));
                        String checkState = jsonObject1.getString("mxoc_enrtycheckstate");
                        bill.setErpinfoSubmissionNumber(jsonObject1.getString("mxoc_qualityscheme_number"));
                        if (ObjectUtil.isNotEmpty(checkState)){
                            if (ObjectUtil.equal(1, checkState)){
                                bill.setTestinfoTestingResult(true);
                            }else {
                                bill.setTestinfoTestingResult(false);
                            }
                        }
                    }
                    bill.setId(item.getString("id"));
                    bill.setErpinfoReceiptNumber(item.getString("billno"));
                    bill.setErpinfoProductionTime(detailJsonObject.getDate("createtime"));
                    bill.setAuditStatus(item.getString("billstatus"));
                    bill.setCreateTime(item.getDate("createtime"));
                    bill.setErpinfoSubmissionTime(item.getDate("billdate"));
                    bill.setTestinfoInspectionPersonnel(item.getString("mxoc_user.name"));
//                    bill.getErpinfoProductionSpecifications() ;
//                    bill.setTaskCode(item.getString("bill_no"));
//                    bill.setProductNumber(item.getString("customer_number"));
//                    bill.setProductName(item.getString("customer_name"));
                    bill.setTenantId(tenApi.getCurrentTenId());
                    return bill;
                }).collect(Collectors.toList());

        List<BizMesErpInspectionSheet> bizMesErpInspectionSheets = bizMesErpInspectionSheetService.listByIds(CollStreamUtil.toList(BizMesErpInspectionSheetList, BizMesErpInspectionSheet::getId));
        HashSet<String> bizMesErpInspectionSheetIds = new HashSet<>();
        if (ObjectUtil.isNotEmpty(bizMesErpInspectionSheets)){
            bizMesErpInspectionSheetIds.addAll(bizMesErpInspectionSheets.stream().map(BizMesErpInspectionSheet::getId).toList());
        }
//        if (CollUtil.isNotEmpty(bizMesErpInspectionSheetIds)) {
            List<BizMesErpInspectionSheet> addList = BizMesErpInspectionSheetList.stream()
                    .filter(item -> !bizMesErpInspectionSheetIds.contains(item.getId()))
                    .collect(Collectors.toList());
            if (CollUtil.isNotEmpty(addList)){
                bizMesErpInspectionSheetService.saveOrUpdateBatch(addList);
            }
//        }
    }

    public  Map<String, String> getDomain(String clientId,String outerInstanceId){
        HashMap<String, Object> heads = new HashMap<>();
        heads.put("Content-Type", "application/json");
//        heads.put("X-Api-ClientID", clientId);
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
        resultMap.put("accountid", dataObject.getString("accountId"));
        resultMap.put("groupName", dataObject.getString("groupName"));
        return resultMap;
    }
}
