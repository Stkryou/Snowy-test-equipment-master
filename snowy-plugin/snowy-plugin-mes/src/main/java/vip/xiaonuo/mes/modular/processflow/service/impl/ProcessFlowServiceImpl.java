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
package vip.xiaonuo.mes.modular.processflow.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.mes.modular.autoins.service.MesAutoinsService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.mes.modular.processflow.entity.ProcessFlow;
import vip.xiaonuo.mes.modular.processflow.mapper.ProcessFlowMapper;
import vip.xiaonuo.mes.modular.processflow.param.ProcessFlowAddParam;
import vip.xiaonuo.mes.modular.processflow.param.ProcessFlowEditParam;
import vip.xiaonuo.mes.modular.processflow.param.ProcessFlowIdParam;
import vip.xiaonuo.mes.modular.processflow.param.ProcessFlowPageParam;
import vip.xiaonuo.mes.modular.processflow.service.ProcessFlowService;

import java.util.Arrays;
import java.util.List;

/**
 * 工艺流程表Service接口实现类
 *
 * @author wsx
 * @date  2025/03/05 14:15
 **/
@Service
public class ProcessFlowServiceImpl extends ServiceImpl<ProcessFlowMapper, ProcessFlow> implements ProcessFlowService {

    @Resource
    private MesAutoinsService mesAutoinsService;

    @Override
    public Page<ProcessFlow> page(ProcessFlowPageParam processFlowPageParam) {
        QueryWrapper<ProcessFlow> queryWrapper = new QueryWrapper<ProcessFlow>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(processFlowPageParam.getSortField(), processFlowPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(processFlowPageParam.getSortOrder());
            queryWrapper.orderBy(true, processFlowPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(processFlowPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ProcessFlow::getId);
        }
        if (ObjectUtil.isNotEmpty(processFlowPageParam.getFlowName())){
            queryWrapper.lambda().like(ProcessFlow::getFlowName, processFlowPageParam.getFlowName());
        }
        if (ObjectUtil.isNotEmpty(processFlowPageParam.getFlowCode())){
            queryWrapper.lambda().like(ProcessFlow::getFlowCode, processFlowPageParam.getFlowCode());
        }
        if (ObjectUtil.isNotEmpty(processFlowPageParam.getEnabled())){
            queryWrapper.lambda().eq(ProcessFlow::getEnabled, processFlowPageParam.getEnabled());
        }
        if (ObjectUtil.isNotEmpty(processFlowPageParam.getProduceCategory())){
            queryWrapper.lambda().eq(ProcessFlow::getProduceCategory, processFlowPageParam.getProduceCategory());
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ProcessFlowAddParam processFlowAddParam) {
        ProcessFlow processFlow = BeanUtil.toBean(processFlowAddParam, ProcessFlow.class);
//        processFlow.setFlowCode(mesAutoinsService.getAutoIns("PF"));
        //编码前缀
        String prefix = processFlowAddParam.getCompany() + "-" + processFlowAddParam.getDivision() + "-SOP-" + processFlowAddParam.getOperation();
        LambdaQueryWrapper<ProcessFlow> queryWrapper = new LambdaQueryWrapper<ProcessFlow>()
                .likeRight(ProcessFlow::getFlowCode, prefix);
        //流水号
        long num = this.count(queryWrapper) + 1;
        if (num > 999) {
            throw new CommonException("记录数超过 999，无法格式化为 3 位数");
        }
        String formattedNum = String.format("%03d", num);
        processFlow.setFlowCode(prefix + formattedNum);
        this.save(processFlow);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ProcessFlowEditParam processFlowEditParam) {
        ProcessFlow processFlow = this.queryEntity(processFlowEditParam.getId());
        BeanUtil.copyProperties(processFlowEditParam, processFlow);
        //编码前缀
        String prefix = processFlowEditParam.getCompany() + "-" + processFlowEditParam.getDivision() + "-SOP-" + processFlowEditParam.getOperation();
        String flowCode = processFlow.getFlowCode();
        String[] parts = flowCode.split("-"); // ["YG", "ES", "SOP", "01004"]
        String result = "";
        if (parts.length >= 4) {
            // 1. 取前3部分并重新拼接为 "YG-ES-SOP-"
            String oldPrefix = String.join("-", Arrays.copyOfRange(parts, 0, 3)) + "-";
            // 2. 取第4部分的前2位 "01"
            String temp = parts[3];
            String suffix = parts[3].substring(0, temp.length() - 3);
            // 3. 组合成最终结果 "YG-ES-SOP-01"
            result = oldPrefix + suffix;
            System.out.println(result); // 输出: "YG-ES-SOP-01"
        }
        //更换了公司或部门或工序
        if (ObjectUtil.isNotEmpty(result) && !result.equals(prefix)){
            LambdaQueryWrapper<ProcessFlow> queryWrapper = new LambdaQueryWrapper<ProcessFlow>()
                    .likeRight(ProcessFlow::getFlowCode, prefix);
            //流水号
            long num = this.count(queryWrapper) + 1;
            if (num > 999) {
                throw new CommonException("记录数超过 999，无法格式化为 3 位数");
            }
            String formattedNum = String.format("%03d", num);
            processFlow.setFlowCode(prefix + formattedNum);
        }
        this.updateById(processFlow);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ProcessFlowIdParam> processFlowIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(processFlowIdParamList, ProcessFlowIdParam::getId));
    }

    @Override
    public ProcessFlow detail(ProcessFlowIdParam processFlowIdParam) {
        return this.queryEntity(processFlowIdParam.getId());
    }

    @Override
    public ProcessFlow queryEntity(String id) {
        ProcessFlow processFlow = this.getById(id);
        if(ObjectUtil.isEmpty(processFlow)) {
            throw new CommonException("工艺流程表不存在，id值为：{}", id);
        }
        return processFlow;
    }

    public List<ProcessFlow> list(ProcessFlowPageParam processFlowPageParam){
        QueryWrapper<ProcessFlow> queryWrapper = new QueryWrapper<ProcessFlow>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(processFlowPageParam.getSortField(), processFlowPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(processFlowPageParam.getSortOrder());
            queryWrapper.orderBy(true, processFlowPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(processFlowPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ProcessFlow::getId);
        }
        if (ObjectUtil.isNotEmpty(processFlowPageParam.getFlowName())){
            queryWrapper.lambda().like(ProcessFlow::getFlowName, processFlowPageParam.getFlowName());
        }
        if (ObjectUtil.isNotEmpty(processFlowPageParam.getFlowCode())){
            queryWrapper.lambda().like(ProcessFlow::getFlowCode, processFlowPageParam.getFlowCode());
        }

        if (ObjectUtil.isNotEmpty(processFlowPageParam.getMaterialId())){
            queryWrapper.lambda().like(ProcessFlow::getMaterialId, processFlowPageParam.getMaterialId());
        }

        if (ObjectUtil.isNotEmpty(processFlowPageParam.getEnabled())){
            queryWrapper.lambda().eq(ProcessFlow::getEnabled, processFlowPageParam.getEnabled());
        }
        if (ObjectUtil.isNotEmpty(processFlowPageParam.getProduceCategory())){
            queryWrapper.lambda().eq(ProcessFlow::getProduceCategory, processFlowPageParam.getProduceCategory());
        }
        return this.list(queryWrapper);
    }
}
