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
package vip.xiaonuo.flw.modular.index.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import jakarta.annotation.Resource;
import org.camunda.bpm.engine.HistoryService;
import org.camunda.bpm.engine.TaskService;
import org.springframework.stereotype.Service;
import vip.xiaonuo.flw.modular.index.result.FlwIndexResult;
import vip.xiaonuo.flw.modular.index.service.FlwIndexService;
import vip.xiaonuo.flw.modular.relation.entity.FlwRelation;
import vip.xiaonuo.flw.modular.relation.enums.FlwRelationCategoryEnum;
import vip.xiaonuo.flw.modular.relation.service.FlwRelationService;

/**
 * 首页Service接口实现类
 *
 * @author xuyuxiang
 * @date 2024/7/19 9:22
 **/
@Service
public class FlwIndexServiceImpl implements FlwIndexService {

    @Resource
    private FlwRelationService flwRelationService;

    @Resource
    private HistoryService historyService;

    @Resource
    private TaskService taskService;

    @Override
    public FlwIndexResult getIndicator() {
        String loginUserId = StpUtil.getLoginIdAsString();
        long draftNum = flwRelationService.count(new LambdaQueryWrapper<FlwRelation>().eq(FlwRelation::getObjectId, loginUserId)
                .eq(FlwRelation::getCategory, FlwRelationCategoryEnum.FLW_USER_TO_DRAFT.getValue()));
        long applyNum = historyService.createHistoricProcessInstanceQuery().startedBy(loginUserId).count();
        long todoNum = taskService.createTaskQuery().active().taskAssignee(StpUtil.getLoginIdAsString()).count();
        long doneNum = historyService.createHistoricTaskInstanceQuery().finished().taskAssignee(StpUtil.getLoginIdAsString()).count();
        long copyNum = flwRelationService.count(new LambdaQueryWrapper<FlwRelation>().eq(FlwRelation::getTargetId, loginUserId)
                .eq(FlwRelation::getCategory, FlwRelationCategoryEnum.FLW_COPY_PROCESS_TO_USER));
        FlwIndexResult flwIndexResult = new FlwIndexResult();
        flwIndexResult.setDraftNum(draftNum);
        flwIndexResult.setApplyNum(applyNum);
        flwIndexResult.setTodoNum(todoNum);
        flwIndexResult.setDoneNum(doneNum);
        flwIndexResult.setCopyNum(copyNum);
        return flwIndexResult;
    }
}
