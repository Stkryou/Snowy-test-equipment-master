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
package vip.xiaonuo.flw.modular.process.provider;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSON;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import vip.xiaonuo.flw.api.FlwProcessApi;
import vip.xiaonuo.flw.modular.process.param.FlwProcessDraftIdParam;
import vip.xiaonuo.flw.modular.process.param.FlwProcessIdParam;
import vip.xiaonuo.flw.modular.process.param.FlwProcessStartParam;
import vip.xiaonuo.flw.modular.process.result.FlwProcessDetailResult;
import vip.xiaonuo.flw.modular.process.service.FlwProcessService;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 流程API接口实现类
 *
 * @author xuyuxiang
 * @date 2022/9/2 16:05
 */
@Service
public class FlwProcessApiProvider implements FlwProcessApi {

    @Resource
    private FlwProcessService flwProcessService;

    @Override
    public String start(String modelId, String dataJson, String initiatorSelectData, String initiator, String initiatorName,
                        String initiatorOrgId, String initiatorOrgName, String initiatorPositionId, String initiatorPositionName) {
        FlwProcessStartParam flwProcessStartParam = new FlwProcessStartParam();
        flwProcessStartParam.setModelId(modelId);
        flwProcessStartParam.setDataJson(dataJson);
        flwProcessStartParam.setInitiatorSelectData(initiatorSelectData);
        flwProcessStartParam.setInitiator(initiator);
        flwProcessStartParam.setInitiatorName(initiatorName);
        flwProcessStartParam.setInitiatorOrgId(initiatorOrgId);
        flwProcessStartParam.setInitiatorOrgName(initiatorOrgName);
        flwProcessStartParam.setInitiatorPositionId(initiatorPositionId);
        flwProcessStartParam.setInitiatorPositionName(initiatorPositionName);
        return flwProcessService.start(flwProcessStartParam);
    }

    @Override
    public void doCopy(String processInstanceId, List<String> participateUserIdList) {
        flwProcessService.doCopy(processInstanceId, participateUserIdList);
    }

    @Override
    public void deleteDraft(List<String> draftIdList) {
        if (ObjectUtil.isNotEmpty(draftIdList)) {
            List<FlwProcessDraftIdParam> flwProcessDraftIdParamList = draftIdList.stream().map(draftId -> {
                FlwProcessDraftIdParam flwProcessDraftIdParam = new FlwProcessDraftIdParam();
                flwProcessDraftIdParam.setId(draftId);
                return flwProcessDraftIdParam;
            }).collect(Collectors.toList());
            flwProcessService.deleteDraft(flwProcessDraftIdParamList);
        }
    }

    @Override
    public void revokeProcess(List<String> instanceIdList) {
        if (ObjectUtil.isNotEmpty(instanceIdList)) {
            List<FlwProcessIdParam> flwProcessIdParamList = instanceIdList.stream().map(instanceId -> {
                FlwProcessIdParam flwProcessIdParam = new FlwProcessIdParam();
                flwProcessIdParam.setId(instanceId);
                return flwProcessIdParam;
            }).collect(Collectors.toList());
            flwProcessService.revoke(flwProcessIdParamList);
        }
    }

    @Override
    public void endProcess(List<String> instanceIdList) {
        if (ObjectUtil.isNotEmpty(instanceIdList)) {
            List<FlwProcessIdParam> flwProcessIdParamList = instanceIdList.stream().map(instanceId -> {
                FlwProcessIdParam flwProcessIdParam = new FlwProcessIdParam();
                flwProcessIdParam.setId(instanceId);
                return flwProcessIdParam;
            }).collect(Collectors.toList());
            flwProcessService.revoke(flwProcessIdParamList);
        }
    }

    @Override
    public void deleteProcess(List<String> instanceIdList) {
        if (ObjectUtil.isNotEmpty(instanceIdList)) {
            List<FlwProcessIdParam> flwProcessIdParamList = instanceIdList.stream().map(instanceId -> {
                FlwProcessIdParam flwProcessIdParam = new FlwProcessIdParam();
                flwProcessIdParam.setId(instanceId);
                return flwProcessIdParam;
            }).collect(Collectors.toList());
            flwProcessService.delete(flwProcessIdParamList);
        }
    }

    @Override
    public List<JSONObject> getCommentListByProcessInstanceIdOrBusinessId(String processInstanceIdOrBusinessId) {
        return flwProcessService.getCommentList(processInstanceIdOrBusinessId).stream()
                .map(JSONUtil::parseObj).collect(Collectors.toList());
    }
}
