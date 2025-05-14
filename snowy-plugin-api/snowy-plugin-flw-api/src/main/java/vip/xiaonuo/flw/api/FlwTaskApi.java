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
package vip.xiaonuo.flw.api;

import cn.hutool.json.JSONObject;

import java.util.List;

/**
 * 任务API
 *
 * @author xuyuxiang
 * @date 2022/9/2 15:59
 */
public interface FlwTaskApi {

    /**
     * 获取当前用户待办的流程实例id以及对应的任务id集合
     *
     * @author xuyuxiang
     * @date 2024/10/15 16:46
     **/
    List<JSONObject> getTodoProcessInstanceIdListByCurrentLoginUser(String modelId, String nodeId);

    /**
     * 获取当前用户已办的流程实例id以及对应的任务id集合
     *
     * @author xuyuxiang
     * @date 2024/10/15 16:46
     **/
    List<JSONObject> getDoneProcessInstanceIdListByCurrentLoginUser(String modelId, String nodeId);

    /**
     * 获取当前用户已发的流程实例id集合
     *
     * @author xuyuxiang
     * @date 2024/10/15 16:46
     **/
    List<String> getMyProcessInstanceIdListByCurrentLoginUser(String modelId, String nodeId);

    /**
     * 完成外部任务，根据任务id
     *
     * @author xuyuxiang
     * @date 2024/10/23 13:33
     **/
    void completeExternalTaskByTaskId(String externalTaskId);

    /**
     * 完成外部任务，根据任务id集合
     *
     * @author xuyuxiang
     * @date 2024/10/23 13:33
     **/
    void completeExternalTaskByTaskIdList(List<String> externalTaskIdList);

    /**
     * 完成外部任务，根据节点id
     *
     * @author xuyuxiang
     * @date 2024/10/23 13:33
     **/
    void completeExternalTaskByTaskActivityId(String externalTaskActivityId);

    /**
     * 完成外部任务，根据流程实例id
     *
     * @author xuyuxiang
     * @date 2024/10/23 13:33
     **/
    void completeExternalTaskByProcessInstanceId(String processInstanceId);

    /**
     * 根据流程id获取任务进度
     */
    JSONObject getFlwInstanceDetail(String instanceId);
}
