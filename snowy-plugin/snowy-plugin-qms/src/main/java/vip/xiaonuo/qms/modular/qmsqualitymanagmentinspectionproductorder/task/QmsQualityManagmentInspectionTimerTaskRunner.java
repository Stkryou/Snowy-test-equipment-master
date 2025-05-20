package vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.task;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import net.bytebuddy.asm.Advice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;
import vip.xiaonuo.common.timer.CommonTimerTaskRunner;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.entity.QmsQualityManagementInspectionDefModel;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.service.QmsQualityManagementInspectionDefModelService;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.service.impl.QmsQualityManagementInspectionDefModelServiceImpl;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.entity.QmsQualityManagmentInspectionProductOrder;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.service.QmsQualityManagmentInspectionProductOrderService;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.service.impl.QmsQmsQualityManagmentInspectionProductOrderServiceImpl;

import java.math.BigDecimal;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.WebSocket;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Slf4j
@Component
public class QmsQualityManagmentInspectionTimerTaskRunner implements CommonTimerTaskRunner{

    private int n = 1;
    // 使用 Spring 的 RestTemplate 发送 HTTP 请求
    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private QmsQmsQualityManagmentInspectionProductOrderServiceImpl qmsProductService;

    @Autowired
    private QmsQualityManagementInspectionDefModelServiceImpl qmsModelService;

    @Override
    public void action(String extJson) {
        log.info("质检计划导入执行第" + n + "次");

        //源国科技
        String tenantId = "1899294321018982401";

        //本地
//        String tenantId = "-1";

        // 目标 API 地址
//        String url = "http://47.94.74.147:8403/MESAPI/Task/GetTaskByTime";

        String url ="http://4458cysj5577.vicp.fun:43997/MESAPI/Task/GetTaskByTime";
        try {
            // 构造请求体（假设是 JSON 格式）
            Map<String, Object> requestBody = new HashMap<>();
            LocalDateTime now = LocalDateTime.now();
            // 向后推12小时（加12小时）
            LocalDateTime timeTo = now;
            // 向前推12小时（减12小时）
            LocalDateTime timeFrom = now.minusHours(24);
//            LocalDateTime timeFrom = LocalDateTime.of(2025, 4, 12, 0, 0, 0);
//            System.out.println(timeFrom);
            requestBody.put("timeFrom", timeFrom);
            requestBody.put("timeTo", timeTo);
            // 发送 Post 请求并接收 JSON 响应
            ResponseEntity<JSONObject> response =
                    restTemplate.postForEntity(url, requestBody, JSONObject.class);

            //获取质检系统中生产任务的ID列表
//            List<String> prodcutIdList = qmsProductService.getBaseMapper().getTaskCodeList();


            JSONObject jsonObject = response.getBody();
            if(jsonObject.getString("msg").equals("success")){
                //获取不存在质检系统中的生产任务
                List<LinkedHashMap<String, Object>> targetList = new ArrayList<>();
                JSONArray productArr = jsonObject.getJSONArray("data");
                if(productArr.size() > 0){
                    productArr.stream().forEach(item -> {
                        LinkedHashMap<String, Object> productItem =  (LinkedHashMap<String, Object>)item;
//                        if(!prodcutIdList.contains(productItem.get("taskscode"))){
                            targetList.add(productItem);
//                        }
                    });
                }

                add(targetList, tenantId);
            }else{
                throw new RuntimeException("质检管理-拉取生成任务失败");
            }
            n++;

        } catch (Exception e) {
            e.printStackTrace();
            log.error("请求外部接口失败: {}", e.getMessage());
        }
    }

    void add(List<LinkedHashMap<String, Object>> jsonObjects, String tenantId){
        jsonObjects.stream().forEach(item -> {
            QmsQualityManagmentInspectionProductOrder productOrder = qmsProductService.getOne(new QueryWrapper<QmsQualityManagmentInspectionProductOrder>()
                    .lambda()
                    .eq(QmsQualityManagmentInspectionProductOrder::getTaskCode, item.get("taskscode").toString())
                    .eq(QmsQualityManagmentInspectionProductOrder::getTenantId, tenantId));
            if(ObjectUtil.isEmpty(productOrder)){
                productOrder = new QmsQualityManagmentInspectionProductOrder();
            }

            //生产生任务编号
            productOrder.setTaskCode(item.get("taskscode").toString());
            //生产任务名称
//            productOrder.setProductTaskName(item.get("taskCode").toString() + "-任务");
            //产品编码
            if(item.containsKey("prO_CODE") && ObjectUtil.isNotEmpty(item.get("prO_CODE"))) {
                productOrder.setProductNumber(item.get("prO_CODE").toString());
            }
            //产品名称
            if(item.containsKey("producT_NAME") && ObjectUtil.isNotEmpty(item.get("producT_NAME"))) {
                productOrder.setProductName(item.get("producT_NAME").toString());
            }
            //规格型号
            if(item.containsKey("prO_MODEL") && ObjectUtil.isNotEmpty(item.get("prO_MODEL"))) {
                productOrder.setProductSpecification(item.get("prO_MODEL").toString());
            }
            //生产车间
            if(item.containsKey("manufactory") && ObjectUtil.isNotEmpty(item.get("manufactory"))){
                productOrder.setWorkshop(item.get("manufactory").toString());
            }

            //生产线
            if(item.containsKey("tasksquantity") && ObjectUtil.isNotEmpty(item.get("tasksquantity"))) {
                productOrder.setProductLine((Double) item.get("tasksquantity"));
            }
            //计划数
            if(item.containsKey("tasksquantity") && ObjectUtil.isNotEmpty(item.get("tasksquantity"))) {
                productOrder.setPlannedQuantity((Double) item.get("tasksquantity"));
            }
            //任务状态
            if(item.containsKey("taskstate") && ObjectUtil.isNotEmpty(item.get("taskstate"))) {
                productOrder.setTaskState(item.get("taskstate").toString());
            }
            if(item.containsKey("catcode") && ObjectUtil.isNotEmpty(item.get("catcode"))){
                if(item.get("catcode").toString().equals("02")) {
                    productOrder.setTaskState("02");
                }
            }
            //创建时间-模板解析
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");

            if(item.containsKey("createtime") && ObjectUtil.isNotEmpty(item.get("createtime"))) {
                productOrder.setCreateTime(LocalDateTime.parse(item.get("createtime").toString(), formatter));
            }
            //创建人
            if(item.containsKey("creatoR_ID") && ObjectUtil.isNotEmpty(item.get("creatoR_ID"))) {
                productOrder.setCreateUser(item.get("creatoR_ID").toString());
            }
            //创建人姓名
            if(item.containsKey("creatoR_NAME") && ObjectUtil.isNotEmpty(item.get("creatoR_NAME"))) {
                productOrder.setCreateUserName(item.get("creatoR_NAME").toString());
            }
            //工艺ID
            if(item.containsKey("gyid") && ObjectUtil.isNotEmpty(item.get("gyid"))) {
                productOrder.setProcessId(item.get("gyid").toString());
            }
            //工艺名称
//            productOrder.setProcessName(item.getString());
            //模板ID-通过产品编码即产品id获取，因为产品id和模板是一对一关系
            String modelId = qmsModelService.getBaseMapper().getIdByProductNumber(productOrder.getProductNumber());
            productOrder.setModelId(modelId);
            /**
             * 源国科技-租户id
             */
            productOrder.setTenantId(tenantId);
            qmsProductService.saveOrUpdate(productOrder);
        });
    }

}
