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
package vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.entity.QmsQualityManagmentInspectionTask;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.mapper.QmsQualityManagmentInspectionTaskMapper;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.param.QmsQualityManagmentInspectionTaskAddParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.param.QmsQualityManagmentInspectionTaskEditParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.param.QmsQualityManagmentInspectionTaskIdParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.param.QmsQualityManagmentInspectionTaskPageParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.service.QmsQualityManagmentInspectionTaskService;

import java.util.List;

/**
 * 质量管理_任务执行_模块管理Service接口实现类
 *
 * @author zhangp
 * @date  2025/03/26 14:51
 **/
@Service
public class QmsQualityManagmentInspectionTaskServiceImpl extends ServiceImpl<QmsQualityManagmentInspectionTaskMapper, QmsQualityManagmentInspectionTask> implements QmsQualityManagmentInspectionTaskService {


    @Override
    public Page<QmsQualityManagmentInspectionTask> page(QmsQualityManagmentInspectionTaskPageParam qmsQualityManagmentInspectionTaskPageParam) {
        QueryWrapper<QmsQualityManagmentInspectionTask> queryWrapper = new QueryWrapper<QmsQualityManagmentInspectionTask>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(qmsQualityManagmentInspectionTaskPageParam.getProcessOrderId())) {
            queryWrapper.lambda().eq(QmsQualityManagmentInspectionTask::getProcessOrderId, qmsQualityManagmentInspectionTaskPageParam.getProcessOrderId());
        }
        if(ObjectUtil.isNotEmpty(qmsQualityManagmentInspectionTaskPageParam.getProductName())) {
            queryWrapper.lambda().like(QmsQualityManagmentInspectionTask::getProductName, qmsQualityManagmentInspectionTaskPageParam.getProductName());
        }
        if(ObjectUtil.isNotEmpty(qmsQualityManagmentInspectionTaskPageParam.getModelId())) {
            queryWrapper.lambda().eq(QmsQualityManagmentInspectionTask::getModelId, qmsQualityManagmentInspectionTaskPageParam.getModelId());
        }
        if(ObjectUtil.isAllNotEmpty(qmsQualityManagmentInspectionTaskPageParam.getSortField(), qmsQualityManagmentInspectionTaskPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(qmsQualityManagmentInspectionTaskPageParam.getSortOrder());
            queryWrapper.orderBy(true, qmsQualityManagmentInspectionTaskPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(qmsQualityManagmentInspectionTaskPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(QmsQualityManagmentInspectionTask::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(QmsQualityManagmentInspectionTaskAddParam qmsQualityManagmentInspectionTaskAddParam) {
        QmsQualityManagmentInspectionTask qmsQualityManagmentInspectionTask = BeanUtil.toBean(qmsQualityManagmentInspectionTaskAddParam, QmsQualityManagmentInspectionTask.class);
        this.save(qmsQualityManagmentInspectionTask);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(QmsQualityManagmentInspectionTaskEditParam qmsQualityManagmentInspectionTaskEditParam) {
        QmsQualityManagmentInspectionTask qmsQualityManagmentInspectionTask = this.queryEntity(qmsQualityManagmentInspectionTaskEditParam.getId());
        BeanUtil.copyProperties(qmsQualityManagmentInspectionTaskEditParam, qmsQualityManagmentInspectionTask);
        this.updateById(qmsQualityManagmentInspectionTask);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<QmsQualityManagmentInspectionTaskIdParam> qmsQualityManagmentInspectionTaskIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(qmsQualityManagmentInspectionTaskIdParamList, QmsQualityManagmentInspectionTaskIdParam::getId));
    }

    @Override
    public QmsQualityManagmentInspectionTask detail(QmsQualityManagmentInspectionTaskIdParam qmsQualityManagmentInspectionTaskIdParam) {
        return this.queryEntity(qmsQualityManagmentInspectionTaskIdParam.getId());
    }

    @Override
    public QmsQualityManagmentInspectionTask queryEntity(String id) {
        QmsQualityManagmentInspectionTask qmsQualityManagmentInspectionTask = this.getById(id);
        if(ObjectUtil.isEmpty(qmsQualityManagmentInspectionTask)) {
            throw new CommonException("质量管理_任务执行_模块管理不存在，id值为：{}", id);
        }
        return qmsQualityManagmentInspectionTask;
    }

    @Override
    public void generateTask() {
        return;
    }
}
