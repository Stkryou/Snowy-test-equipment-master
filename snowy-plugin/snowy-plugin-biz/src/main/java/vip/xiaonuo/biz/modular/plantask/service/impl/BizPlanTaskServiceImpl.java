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
package vip.xiaonuo.biz.modular.plantask.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.plantask.entity.BizPlanTask;
import vip.xiaonuo.biz.modular.plantask.mapper.BizPlanTaskMapper;
import vip.xiaonuo.biz.modular.plantask.param.BizPlanTaskAddParam;
import vip.xiaonuo.biz.modular.plantask.param.BizPlanTaskEditParam;
import vip.xiaonuo.biz.modular.plantask.param.BizPlanTaskIdParam;
import vip.xiaonuo.biz.modular.plantask.param.BizPlanTaskPageParam;
import vip.xiaonuo.biz.modular.plantask.service.BizPlanTaskService;

import java.util.List;

/**
 * 计划任务Service接口实现类
 *
 * @author wsx
 * @date  2025/02/12 16:45
 **/
@Service
public class BizPlanTaskServiceImpl extends ServiceImpl<BizPlanTaskMapper, BizPlanTask> implements BizPlanTaskService {


    @Override
    public Page<BizPlanTask> page(BizPlanTaskPageParam bizPlanTaskPageParam) {
        QueryWrapper<BizPlanTask> queryWrapper = new QueryWrapper<BizPlanTask>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizPlanTaskPageParam.getSortField(), bizPlanTaskPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizPlanTaskPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizPlanTaskPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizPlanTaskPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizPlanTask::getId);
        }
        if (ObjectUtil.isNotEmpty(bizPlanTaskPageParam.getPlanType())){
            queryWrapper.lambda().eq(BizPlanTask::getPlanType, bizPlanTaskPageParam.getPlanType());
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizPlanTaskAddParam bizPlanTaskAddParam) {
        BizPlanTask bizPlanTask = BeanUtil.toBean(bizPlanTaskAddParam, BizPlanTask.class);
        this.save(bizPlanTask);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizPlanTaskEditParam bizPlanTaskEditParam) {
        BizPlanTask bizPlanTask = this.queryEntity(bizPlanTaskEditParam.getId());
        BeanUtil.copyProperties(bizPlanTaskEditParam, bizPlanTask);
        this.updateById(bizPlanTask);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizPlanTaskIdParam> bizPlanTaskIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizPlanTaskIdParamList, BizPlanTaskIdParam::getId));
    }

    @Override
    public BizPlanTask detail(BizPlanTaskIdParam bizPlanTaskIdParam) {
        return this.queryEntity(bizPlanTaskIdParam.getId());
    }

    @Override
    public BizPlanTask queryEntity(String id) {
        BizPlanTask bizPlanTask = this.getById(id);
        if(ObjectUtil.isEmpty(bizPlanTask)) {
            throw new CommonException("计划任务不存在，id值为：{}", id);
        }
        return bizPlanTask;
    }

    @Override
    public Page<BizPlanTask> currentUserPage(BizPlanTaskPageParam bizPlanTaskPageParam) {
        QueryWrapper<BizPlanTask> queryWrapper = new QueryWrapper<BizPlanTask>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizPlanTaskPageParam.getSortField(), bizPlanTaskPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizPlanTaskPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizPlanTaskPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizPlanTaskPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizPlanTask::getId);
        }
        String account = StpLoginUserUtil.getLoginUser().getAccount();
        queryWrapper.lambda().eq(BizPlanTask::getCreateUser, account);
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

}
