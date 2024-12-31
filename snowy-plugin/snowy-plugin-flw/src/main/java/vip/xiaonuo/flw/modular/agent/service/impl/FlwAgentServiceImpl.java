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
package vip.xiaonuo.flw.modular.agent.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.tree.Tree;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.flw.modular.agent.entity.FlwAgent;
import vip.xiaonuo.flw.modular.agent.enums.FlwAgentStatusEnum;
import vip.xiaonuo.flw.modular.agent.mapper.FlwAgentMapper;
import vip.xiaonuo.flw.modular.agent.param.*;
import vip.xiaonuo.flw.modular.agent.result.FlwAgentUserResult;
import vip.xiaonuo.flw.modular.agent.service.FlwAgentService;
import vip.xiaonuo.flw.modular.model.entity.FlwModel;
import vip.xiaonuo.flw.modular.model.service.FlwModelService;
import vip.xiaonuo.sys.api.SysOrgApi;
import vip.xiaonuo.sys.api.SysUserApi;

import java.util.Date;
import java.util.List;

/**
 * 流程委托Service接口实现类
 *
 * @author yubaoshan
 * @date  2024/07/26 22:26
 **/
@Service
public class FlwAgentServiceImpl extends ServiceImpl<FlwAgentMapper, FlwAgent> implements FlwAgentService {

    @Resource
    private SysOrgApi sysOrgApi;

    @Resource
    private SysUserApi sysUserApi;

    @Resource
    private FlwModelService flwModelService;

    @Override
    public Page<FlwAgent> page(FlwAgentPageParam flwAgentPageParam) {
        QueryWrapper<FlwAgent> queryWrapper = new QueryWrapper<FlwAgent>().checkSqlInjection();
        // 关键词搜索
        if(ObjectUtil.isNotEmpty(flwAgentPageParam.getSearchKey())) {
            queryWrapper.lambda().like(FlwAgent::getCause, flwAgentPageParam.getSearchKey());
        }
        // 查询委托人是自己的
        queryWrapper.lambda().eq(FlwAgent::getPrincipalUser, StpUtil.getLoginIdAsString());
        // 通过创建时间排序
        queryWrapper.lambda().orderByAsc(FlwAgent::getCreateTime);
        Page<FlwAgent> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);
        page.getRecords().forEach(flwAgent -> {
            DateTime now = DateTime.now();
            Date endTime = flwAgent.getEndTime();
            if(DateUtil.compare(now, endTime) > 0) {
                flwAgent.setStatus(FlwAgentStatusEnum.END.getValue());
            } else {
                flwAgent.setStatus(FlwAgentStatusEnum.RUNNING.getValue());
            }
        });
        return page;
    }

    @Override
    public Page<FlwAgent> agentPage(FlwAgentPageParam flwAgentPageParam) {
        QueryWrapper<FlwAgent> queryWrapper = new QueryWrapper<FlwAgent>().checkSqlInjection();
        // 关键词搜索
        if(ObjectUtil.isNotEmpty(flwAgentPageParam.getSearchKey())) {
            queryWrapper.lambda().like(FlwAgent::getCause, flwAgentPageParam.getSearchKey());
        }
        // 查询委托给自己的
        queryWrapper.lambda().eq(FlwAgent::getAgentUser, StpUtil.getLoginIdAsString());
        // 通过创建时间排序
        queryWrapper.lambda().orderByAsc(FlwAgent::getCreateTime);
        Page<FlwAgent> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);
        page.getRecords().forEach(flwAgent -> {
            DateTime now = DateTime.now();
            Date endTime = flwAgent.getEndTime();
            if(DateUtil.compare(now, endTime) > 0) {
                flwAgent.setStatus(FlwAgentStatusEnum.END.getValue());
            } else {
                flwAgent.setStatus(FlwAgentStatusEnum.RUNNING.getValue());
            }
        });
        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(FlwAgentAddParam flwAgentAddParam) {
        checkParam(flwAgentAddParam);
        FlwAgent flwAgent = BeanUtil.toBean(flwAgentAddParam, FlwAgent.class);
        flwAgent.setPrincipalUser(StpUtil.getLoginIdAsString());
        this.save(flwAgent);
    }

    private void checkParam(FlwAgentAddParam flwAgentAddParam) {
        DateTime startTime = DateUtil.parseDateTime(flwAgentAddParam.getStartTime());
        DateTime endTime = DateUtil.parseDateTime(flwAgentAddParam.getEndTime());
        boolean hasRepeatTimeAgent =  this.count(new LambdaQueryWrapper<FlwAgent>().ge(FlwAgent::getStartTime, startTime)
                .le(FlwAgent::getEndTime, startTime).or(q -> q.ge(FlwAgent::getStartTime, endTime).le(FlwAgent::getEndTime, endTime))) > 0;
        if (hasRepeatTimeAgent) {
            throw new CommonException("在此时间范围内已存在委托，请选择其他时间范围");
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(FlwAgentEditParam flwAgentEditParam) {
        FlwAgent flwAgent = this.queryEntity(flwAgentEditParam.getId());
        checkParam(flwAgentEditParam);
        BeanUtil.copyProperties(flwAgentEditParam, flwAgent);
        this.updateById(flwAgent);
    }

    private void checkParam(FlwAgentEditParam flwAgentEditParam) {
        DateTime startTime = DateUtil.parseDateTime(flwAgentEditParam.getStartTime());
        DateTime endTime = DateUtil.parseDateTime(flwAgentEditParam.getEndTime());
        boolean hasRepeatTimeAgent =  this.count(new LambdaQueryWrapper<FlwAgent>().ne(FlwAgent::getId, flwAgentEditParam.getId())
                .and(q1 -> q1.ge(FlwAgent::getStartTime, startTime).le(FlwAgent::getEndTime, startTime)
                        .or(q2 -> q2.ge(FlwAgent::getStartTime, endTime).le(FlwAgent::getEndTime, endTime)))) > 0;
        if (hasRepeatTimeAgent) {
            throw new CommonException("在此时间范围内已存在委托，请选择其他时间范围");
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void endAgent(FlwAgentIdParam flwAgentIdParam) {
        this.update(new LambdaUpdateWrapper<FlwAgent>().eq(FlwAgent::getId,
                flwAgentIdParam.getId()).set(FlwAgent::getEndTime, DateUtil.now()));
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<FlwAgentIdParam> flwAgentIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(flwAgentIdParamList, FlwAgentIdParam::getId));
    }

    @Override
    public FlwAgent detail(FlwAgentIdParam flwAgentIdParam) {
        return this.queryEntity(flwAgentIdParam.getId());
    }

    @Override
    public FlwAgent queryEntity(String id) {
        FlwAgent flwAgent = this.getById(id);
        if(ObjectUtil.isEmpty(flwAgent)) {
            throw new CommonException("流程委托不存在，id值为：{}", id);
        }
        return flwAgent;
    }

    @Override
    public List<Tree<String>> orgTree() {
        return sysOrgApi.orgTreeSelector();
    }

    @SuppressWarnings("ALL")
    @Override
    public Page<FlwAgentUserResult> userSelector(FlwAgentUserSelectorParam flwAgentUserSelectorParam) {
        return BeanUtil.toBean(sysUserApi.userSelector(flwAgentUserSelectorParam.getOrgId(), flwAgentUserSelectorParam.getSearchKey()), Page.class);
    }

    public Page<FlwModel> userModelSelector(FlwAgentModelSelectorParam flwAgentModelSelectorParam) {
        return flwModelService.userModelSelector(flwAgentModelSelectorParam.getCategory(), flwAgentModelSelectorParam.getSearchKey());
    }

    @Override
    public String getAgentUserByPrincipalUserWithProcessAndCurrentDate(String principalUser, String processDefinitionId) {
        FlwModel flwModel = flwModelService.queryEntityByDefinitionId(processDefinitionId);
        DateTime now = DateTime.now();
        LambdaQueryWrapper<FlwAgent> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(FlwAgent::getPrincipalUser, principalUser)
                .like(FlwAgent::getProcess, flwModel.getId())
                .le(FlwAgent::getStartTime, now).ge(FlwAgent::getEndTime, now);
        FlwAgent flwAgent = this.getOne(lambdaQueryWrapper);
        if(ObjectUtil.isEmpty(flwAgent)) {
            return null;
        } else {
            return flwAgent.getAgentUser();
        }
    }
}
