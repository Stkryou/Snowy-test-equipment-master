package vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.task;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;
import vip.xiaonuo.common.timer.CommonTimerTaskRunner;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.entity.QmsQualityManagmentInspectionProductOrder;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.service.impl.QmsQmsQualityManagmentInspectionProductOrderServiceImpl;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.service.impl.QmsQualityManagementInspectionDefModelServiceImpl;
import vip.xiaonuo.ten.api.TenApi;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@Slf4j
@Component
public class QmsQualityManagmentInspectionTimerTaskRunner implements CommonTimerTaskRunner {

    private static final int BATCH_SIZE = 100;
    private static final int MAX_DATA_SIZE = 1000;
    private static final int TIMEOUT_MINUTES = 5;
    private static final int HTTP_CONNECT_TIMEOUT = 5000;
    private static final int HTTP_READ_TIMEOUT = 5000;
    private static final double MEMORY_THRESHOLD = 0.8;
    
    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private QmsQmsQualityManagmentInspectionProductOrderServiceImpl qmsProductService;

    @Autowired
    private QmsQualityManagementInspectionDefModelServiceImpl qmsModelService;

    @Autowired
    private TenApi tenApi;

    @Override
    @Async
    @Retryable(maxAttempts = 3, backoff = @Backoff(delay = 1000))
    public void action(String extJson) {
        log.info("开始执行质检计划导入任务");
        
        // 检查内存使用情况
        if (isMemoryUsageHigh()) {
            log.warn("内存使用率过高，暂停处理");
            return;
        }
        
        String tenantId = "1947615799204323329";
        String url = "http://4458cysj5577.vicp.fun:43997/MESAPI/Task/GetTaskByTime";
        
        try {
            CompletableFuture.supplyAsync(() -> {
                Map<String, Object> requestBody = new HashMap<>();
                LocalDateTime now = LocalDateTime.now();
                LocalDateTime timeTo = now;
                LocalDateTime timeFrom = now.minusHours(24);

                // 定义格式化器
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

                // 格式化时间
                String formattedTimeFrom = timeFrom.format(formatter);
                String formattedTimeTo = timeTo.format(formatter);
                
                requestBody.put("timeFrom", formattedTimeFrom);
                requestBody.put("timeTo", formattedTimeTo);

                        // 发送 Post 请求并接收 JSON 响应
                        ResponseEntity<JSONObject> response =
                                restTemplate.postForEntity(url, requestBody, JSONObject.class);
                return response.getBody();
            }).orTimeout(TIMEOUT_MINUTES, TimeUnit.MINUTES)
              .thenAccept(jsonObject -> {
                if (jsonObject.getString("msg").equals("success")) {
                    processData(jsonObject, tenantId);
                } else {
                    throw new RuntimeException("质检管理-拉取生成任务失败");
                }
            }).exceptionally(throwable -> {
                log.error("任务执行异常: {}", throwable.getMessage());
                throw new RuntimeException("任务执行失败", throwable);
            });
            
        } catch (Exception e) {
            log.error("请求外部接口失败: {}", e.getMessage());
            throw new RuntimeException("任务执行失败", e);
        }
    }

    private boolean isMemoryUsageHigh() {
        Runtime runtime = Runtime.getRuntime();
        long usedMemory = runtime.totalMemory() - runtime.freeMemory();
        return usedMemory > runtime.maxMemory() * MEMORY_THRESHOLD;
    }

    private void processData(JSONObject jsonObject, String tenantId) {
        JSONArray productArr = jsonObject.getJSONArray("data");
        if (productArr == null || productArr.isEmpty()) {
            log.info("没有需要处理的数据");
            return;
        }
        // 限制数据量
        if (productArr.size() > MAX_DATA_SIZE) {
            log.warn("数据量超过限制，本次只处理{}条", MAX_DATA_SIZE);
            productArr = new JSONArray(productArr.subList(0, MAX_DATA_SIZE));
        }

        List<LinkedHashMap<String, Object>> targetList = productArr.stream()
                .map(item -> (LinkedHashMap<String, Object>) item)
                .collect(Collectors.toList());

        // 批量处理数据
        List<QmsQualityManagmentInspectionProductOrder> batchList = new ArrayList<>();
        
        for (LinkedHashMap<String, Object> item : targetList) {
            // 检查内存使用情况
            if (isMemoryUsageHigh()) {
                log.warn("内存使用率过高，暂停处理");
                break;
            }
            
            QmsQualityManagmentInspectionProductOrder productOrder = processItem(item, tenantId);
            if (productOrder != null) {
                batchList.add(productOrder);
                
                if (batchList.size() >= BATCH_SIZE) {
                    saveBatch(batchList, tenantId);
                    batchList.clear();
                }
            }
        }
        
        // 处理剩余数据
        if (!batchList.isEmpty()) {
            saveBatch(batchList, tenantId);
        }
    }

    private QmsQualityManagmentInspectionProductOrder processItem(LinkedHashMap<String, Object> item, String tenantId) {
        try {
            tenApi.put(tenantId);
            String taskCode = item.get("taskscode").toString();
            if(taskCode.equals("WH_20250522009")){
                System.out.println(taskCode);
            }
            QmsQualityManagmentInspectionProductOrder productOrder = qmsProductService.getOne(
                new QueryWrapper<QmsQualityManagmentInspectionProductOrder>()
                    .lambda()
                    .eq(QmsQualityManagmentInspectionProductOrder::getTaskCode, taskCode)
                    .eq(QmsQualityManagmentInspectionProductOrder::getTenantId, tenantId)
            );

            if (ObjectUtil.isEmpty(productOrder)) {
                productOrder = new QmsQualityManagmentInspectionProductOrder();
                // 设置基本信息
                productOrder.setTaskCode(taskCode);
            }
            
            // 设置产品信息
            setProductInfo(productOrder, item);
            
            // 设置任务状态
            setTaskState(productOrder, item);
            
            // 设置时间信息
            setTimeInfo(productOrder, item);
            
            // 设置创建人信息
            setCreatorInfo(productOrder, item);
            
            // 设置工艺信息
            setProcessInfo(productOrder, item);
            
            // 设置模板ID
            String modelId = qmsModelService.getBaseMapper().getIdByProductNumber(productOrder.getProductNumber());
            productOrder.setModelId(modelId);
            
            productOrder.setTenantId(tenantId);
            
            return productOrder;
        } catch (Exception e) {
            log.error("处理数据项异常: {}", e.getMessage());
            return null;
        }finally {
            tenApi.remove();
        }
    }

    private void setProductInfo(QmsQualityManagmentInspectionProductOrder productOrder, LinkedHashMap<String, Object> item) {
        if (item.containsKey("prO_CODE") && ObjectUtil.isNotEmpty(item.get("prO_CODE"))) {
            productOrder.setProductNumber(item.get("prO_CODE").toString());
        }
        if (item.containsKey("producT_NAME") && ObjectUtil.isNotEmpty(item.get("producT_NAME"))) {
            productOrder.setProductName(item.get("producT_NAME").toString());
        }
        if (item.containsKey("prO_MODEL") && ObjectUtil.isNotEmpty(item.get("prO_MODEL"))) {
            productOrder.setProductSpecification(item.get("prO_MODEL").toString());
        }
        if (item.containsKey("manufactory") && ObjectUtil.isNotEmpty(item.get("manufactory"))) {
            productOrder.setWorkshop(item.get("manufactory").toString());
        }
        if (item.containsKey("tasksquantity") && ObjectUtil.isNotEmpty(item.get("tasksquantity"))) {
            productOrder.setProductLine(item.get("tasksquantity").toString());
            productOrder.setPlannedQuantity((Double) item.get("tasksquantity"));
        }
    }

    private void setTaskState(QmsQualityManagmentInspectionProductOrder productOrder, LinkedHashMap<String, Object> item) {
        if (item.containsKey("taskstate") && ObjectUtil.isNotEmpty(item.get("taskstate"))) {
            productOrder.setTaskState(item.get("taskstate").toString());
        }
        if (item.containsKey("catcode") && ObjectUtil.isNotEmpty(item.get("catcode"))) {
            if (item.get("catcode").toString().equals("02")) {
                productOrder.setTaskState("02");
            }
        }
    }

    private void setTimeInfo(QmsQualityManagmentInspectionProductOrder productOrder, LinkedHashMap<String, Object> item) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
        if (item.containsKey("createtime") && ObjectUtil.isNotEmpty(item.get("createtime"))) {
            productOrder.setCreateTime(LocalDateTime.parse(item.get("createtime").toString(), formatter));
        }
    }

    private void setCreatorInfo(QmsQualityManagmentInspectionProductOrder productOrder, LinkedHashMap<String, Object> item) {
        if (item.containsKey("creatoR_ID") && ObjectUtil.isNotEmpty(item.get("creatoR_ID"))) {
            productOrder.setCreateUser(item.get("creatoR_ID").toString());
        }
        if (item.containsKey("creatoR_NAME") && ObjectUtil.isNotEmpty(item.get("creatoR_NAME"))) {
            productOrder.setCreateUserName(item.get("creatoR_NAME").toString());
        }
    }

    private void setProcessInfo(QmsQualityManagmentInspectionProductOrder productOrder, LinkedHashMap<String, Object> item) {
        if (item.containsKey("gyid") && ObjectUtil.isNotEmpty(item.get("gyid"))) {
            productOrder.setProcessId(item.get("gyid").toString());
        }
    }

    @Transactional(timeout = 30)
    protected void saveBatch(List<QmsQualityManagmentInspectionProductOrder> batchList, String tenantId) {
        try {
            tenApi.put(tenantId);
            qmsProductService.saveOrUpdateBatch(batchList);
            log.info("成功保存{}条数据", batchList.size());
        } catch (Exception e) {
            log.error("批量保存数据失败: {}", e.getMessage());
            throw e; // 抛出异常以触发事务回滚
        }finally {
            tenApi.remove();
        }
    }
}
