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
 * 流程API
 *
 * @author xuyuxiang
 * @date 2022/9/2 15:59
 */
public interface FlwProcessApi {

    /**
     * 发起流程
     *
     * @author yubaoshan
     * @date 2024/11/14 02:54
     * @param dataJson 必须为表单数据的json转为String的格式
     * @param initiatorSelectData 如果流程开启了发起人自选审批人功能，那么数据格式必须为：[{id: '', type: '', value: []}]，
     *                            id为assignee_+节点id（assignee_xn2323w），type为：USER、ORG、ROLE、POSITION，value则是id数组
     **/
    String start(String modelId, String dataJson, String initiatorSelectData, String initiator, String initiatorName,
                 String initiatorOrgId, String initiatorOrgName, String initiatorPositionId, String initiatorPositionName);

    /**
     * 执行拷贝
     *
     * @author xuyuxiang
     * @date 2024/9/19 17:49
     **/
    void doCopy(String processInstanceId, List<String> participateUserIdList);

    /**
     * 删除草稿
     *
     * @author yubaoshan
     * @date 2024/10/15 01:49
     **/
    void deleteDraft(List<String> draftIdList);

    /**
     * 撤回
     *
     * @author yubaoshan
     * @date 2024/10/15 01:49
     **/
    void revokeProcess(List<String> instanceIdList);

    /**
     * 终止
     *
     * @author yubaoshan
     * @date 2024/10/15 01:49
     **/
    void endProcess(List<String> instanceIdList);

    /**
     * 终止
     *
     * @author yubaoshan
     * @date 2024/10/15 01:49
     **/
    void deleteProcess(List<String> instanceIdList);

    /**
     * 根据流程实例id或者业务id获取审批记录
     *
     * @author xuyuxiang
     * @date 2024/11/25 11:01
     **/
    List<JSONObject> getCommentListByProcessInstanceIdOrBusinessId(String processInstanceIdOrBusinessId);
}
