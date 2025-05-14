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
package vip.xiaonuo.flw.modular.task.provider;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import jakarta.annotation.Resource;
import org.camunda.bpm.engine.ExternalTaskService;
import org.camunda.bpm.engine.HistoryService;
import org.camunda.bpm.engine.RepositoryService;
import org.camunda.bpm.engine.TaskService;
import org.camunda.bpm.engine.history.HistoricProcessInstance;
import org.camunda.bpm.engine.history.HistoricTaskInstance;
import org.camunda.bpm.engine.repository.ProcessDefinition;
import org.camunda.bpm.engine.task.Task;
import org.springframework.stereotype.Service;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.flw.api.FlwTaskApi;
import vip.xiaonuo.flw.core.util.NodeTenantUtil;
import vip.xiaonuo.flw.modular.model.service.FlwModelService;
import vip.xiaonuo.flw.modular.process.param.FlwProcessIdParam;
import vip.xiaonuo.flw.modular.task.param.FlwTaskIdParam;
import vip.xiaonuo.flw.modular.task.result.FlwTaskDetailResult;
import vip.xiaonuo.flw.modular.task.service.FlwTaskService;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 任务API接口实现类
 *
 * @author xuyuxiang
 * @date 2022/9/2 16:05
 */
@Service
public class FlwTaskApiProvider implements FlwTaskApi {

    @Resource
    private FlwModelService flwModelService;

    @Resource
    private RepositoryService repositoryService;

    @Resource
    private TaskService taskService;

    @Resource
    private HistoryService historyService;

    @Resource
    private ExternalTaskService externalTaskService;

    @Resource
    private FlwTaskService flwTaskService;

    @Override
    public List<JSONObject> getTodoProcessInstanceIdListByCurrentLoginUser(String modelId, String nodeId) {
        if(ObjectUtil.isEmpty(nodeId)) {
            throw new CommonException("节点id不能为空");
        }
        String loginIdAsString = StpUtil.getLoginIdAsString();
        String processDefinitionKey = getProcessDefinitionKey(modelId);
        NodeTenantUtil.handleTenAuth();
        List<Task> list = taskService.createTaskQuery().active().taskAssignee(loginIdAsString).taskDefinitionKey(nodeId)
                .processDefinitionKey(processDefinitionKey).list();
        return list.stream().map(task -> {
            JSONObject jsonObject = JSONUtil.createObj();
            jsonObject.set("taskId", task.getId());
            jsonObject.set("processInstanceId", task.getProcessInstanceId());
            return jsonObject;
        }).collect(Collectors.toList());
    }

    @Override
    public List<JSONObject> getDoneProcessInstanceIdListByCurrentLoginUser(String modelId, String nodeId) {
        if(ObjectUtil.isEmpty(nodeId)) {
            throw new CommonException("节点id不能为空");
        }
        String loginIdAsString = StpUtil.getLoginIdAsString();
        String processDefinitionKey = getProcessDefinitionKey(modelId);
        NodeTenantUtil.handleTenAuth();
        List<HistoricTaskInstance> list = historyService.createHistoricTaskInstanceQuery().finished().taskAssignee(loginIdAsString)
                .processDefinitionKey(processDefinitionKey).list();
        return list.stream().map(historicTaskInstance -> {
            JSONObject jsonObject = JSONUtil.createObj();
            jsonObject.set("taskId", historicTaskInstance.getId());
            jsonObject.set("processInstanceId", historicTaskInstance.getProcessInstanceId());
            return jsonObject;
        }).collect(Collectors.toList());
    }

    @Override
    public List<String> getMyProcessInstanceIdListByCurrentLoginUser(String modelId, String nodeId) {
        if(ObjectUtil.isEmpty(nodeId)) {
            throw new CommonException("节点id不能为空");
        }
        String loginIdAsString = StpUtil.getLoginIdAsString();
        String processDefinitionKey = getProcessDefinitionKey(modelId);
        NodeTenantUtil.handleTenAuth();
        return CollectionUtil.newArrayList(historyService.createHistoricProcessInstanceQuery().startedBy(loginIdAsString)
                .processDefinitionId(processDefinitionKey).list().stream().map(HistoricProcessInstance::getId).collect(Collectors.toSet()));
    }

    @Override
    public void completeExternalTaskByTaskId(String externalTaskId) {
        externalTaskService.createExternalTaskQuery().externalTaskId(externalTaskId).list().forEach(externalTask -> {
            externalTaskService.lock(externalTask.getId(), "", 60L * 1000L);
            externalTaskService.complete(externalTask.getId(), "");
        });
    }

    @Override
    public void completeExternalTaskByTaskIdList(List<String> externalTaskIdList) {
        externalTaskService.createExternalTaskQuery().externalTaskIdIn(CollectionUtil.newHashSet(externalTaskIdList)).list().forEach(externalTask -> {
            externalTaskService.lock(externalTask.getId(), "", 60L * 1000L);
            externalTaskService.complete(externalTask.getId(), "");
        });
    }

    @Override
    public void completeExternalTaskByTaskActivityId(String externalTaskActivityId) {
        externalTaskService.createExternalTaskQuery().activityId(externalTaskActivityId).list().forEach(externalTask -> {
            externalTaskService.lock(externalTask.getId(), "", 60L * 1000L);
            externalTaskService.complete(externalTask.getId(), "");
        });
    }

    @Override
    public void completeExternalTaskByProcessInstanceId(String processInstanceId) {
        externalTaskService.createExternalTaskQuery().processInstanceId(processInstanceId).list().forEach(externalTask -> {
            externalTaskService.lock(externalTask.getId(), "", 60L * 1000L);
            externalTaskService.complete(externalTask.getId(), "");
        });
    }

    /**
     * 根据模型id获取流程定key
     *
     * @author xuyuxiang
     * @date 2024/10/15 16:59
     **/
    private String getProcessDefinitionKey(String modelId) {
        if(ObjectUtil.isEmpty(modelId)) {
            throw new CommonException("模型id不能为空");
        }
        String definitionId = flwModelService.queryEntity(modelId).getDefinitionId();
        ProcessDefinition processDefinition = repositoryService.createProcessDefinitionQuery().processDefinitionId(definitionId).singleResult();
        if(ObjectUtil.isEmpty(definitionId)) {
            throw new CommonException("流程定义不存在，id值为：{}", definitionId);
        }
        return processDefinition.getKey();
    }

    @Override
    public JSONObject getFlwInstanceDetail(String id){
        FlwTaskIdParam flwTaskIdParam = new FlwTaskIdParam();
        flwTaskIdParam.setId(id);
        return JSONUtil.parseObj(flwTaskService.detail(flwTaskIdParam));
    }
}
