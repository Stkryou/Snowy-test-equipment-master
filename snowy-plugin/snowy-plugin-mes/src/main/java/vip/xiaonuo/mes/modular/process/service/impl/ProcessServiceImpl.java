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
package vip.xiaonuo.mes.modular.process.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.mes.modular.process.param.*;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.mes.modular.autoins.service.MesAutoinsService;
import vip.xiaonuo.mes.modular.process.entity.Process;
import vip.xiaonuo.mes.modular.process.mapper.ProcessMapper;
import vip.xiaonuo.mes.modular.process.service.ProcessService;

import java.util.List;

/**
 * 工序表Service接口实现类
 *
 * @author yong
 * @date  2025/02/12 17:00
 **/
@Service
public class ProcessServiceImpl extends ServiceImpl<ProcessMapper, Process> implements ProcessService {

    @Resource
    private MesAutoinsService mesAutoinsService;

    @Override
    public Page<Process> page(ProcessPageParam processPageParam) {
        QueryWrapper<Process> queryWrapper = new QueryWrapper<Process>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(processPageParam.getProcessCode())) {
            queryWrapper.lambda().eq(Process::getProcessCode, processPageParam.getProcessCode());
        }
        if(ObjectUtil.isNotEmpty(processPageParam.getProcessName())) {
            queryWrapper.lambda().like(Process::getProcessName, processPageParam.getProcessName());
        }
        if(ObjectUtil.isNotEmpty(processPageParam.getEnabled())) {
            queryWrapper.lambda().eq(Process::getEnabled, processPageParam.getEnabled());
        }
        if(ObjectUtil.isAllNotEmpty(processPageParam.getSortField(), processPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(processPageParam.getSortOrder());
            queryWrapper.orderBy(true, processPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(processPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(Process::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ProcessAddParam processAddParam) {
        Process process = BeanUtil.toBean(processAddParam, Process.class);
        process.setProcessCode(mesAutoinsService.getAutoIns("PR",false));
        this.save(process);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ProcessEditParam processEditParam) {
        Process process = this.queryEntity(processEditParam.getId());
        BeanUtil.copyProperties(processEditParam, process);
        this.updateById(process);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ProcessIdParam> processIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(processIdParamList, ProcessIdParam::getId));
    }

    @Override
    public Process detail(ProcessIdParam processIdParam) {
        return this.queryEntity(processIdParam.getId());
    }

    @Override
    public Process queryEntity(String id) {
        Process process = this.getById(id);
        if(ObjectUtil.isEmpty(process)) {
            throw new CommonException("工序表不存在，id值为：{}", id);
        }
        return process;
    }

    @Override
    public List<Process> list(){
        QueryWrapper<Process> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Process::getEnabled, true);
        return this.list(queryWrapper);
    }
}
