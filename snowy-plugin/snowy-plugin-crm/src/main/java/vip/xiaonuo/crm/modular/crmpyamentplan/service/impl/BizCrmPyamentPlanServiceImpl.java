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
package vip.xiaonuo.crm.modular.crmpyamentplan.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.crm.modular.crmcontract.entity.CrmContract;
import vip.xiaonuo.crm.modular.crmcontract.service.CrmContractService;
import vip.xiaonuo.crm.modular.crmpyamentplan.entity.BizCrmPyamentPlan;
import vip.xiaonuo.crm.modular.crmpyamentplan.mapper.BizCrmPyamentPlanMapper;
import vip.xiaonuo.crm.modular.crmpyamentplan.param.BizCrmPyamentPlanAddParam;
import vip.xiaonuo.crm.modular.crmpyamentplan.param.BizCrmPyamentPlanEditParam;
import vip.xiaonuo.crm.modular.crmpyamentplan.param.BizCrmPyamentPlanIdParam;
import vip.xiaonuo.crm.modular.crmpyamentplan.param.BizCrmPyamentPlanPageParam;
import vip.xiaonuo.crm.modular.crmpyamentplan.service.BizCrmPyamentPlanService;
import vip.xiaonuo.crm.modular.oafile.entity.BizOAFile;
import vip.xiaonuo.crm.modular.oafile.service.CrmOAFileService;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 收款计划Service接口实现类
 *
 * @author yjy
 * @date  2025/02/26 11:09
 **/
@Service
public class BizCrmPyamentPlanServiceImpl extends ServiceImpl<BizCrmPyamentPlanMapper, BizCrmPyamentPlan> implements BizCrmPyamentPlanService {

    @Resource
    private CrmContractService crmContractService;

    @Resource
    private CrmOAFileService crmOAFileService;

    @Override
    public Page<BizCrmPyamentPlan> page(BizCrmPyamentPlanPageParam bizCrmPyamentPlanPageParam) {
        QueryWrapper<BizCrmPyamentPlan> queryWrapper = new QueryWrapper<BizCrmPyamentPlan>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizCrmPyamentPlanPageParam.getContractId())) {
            queryWrapper.lambda().like(BizCrmPyamentPlan::getContractId, bizCrmPyamentPlanPageParam.getContractId());
        }
        if (ObjectUtil.isNotEmpty(bizCrmPyamentPlanPageParam.getPaymentMethod())){
            queryWrapper.lambda().eq(BizCrmPyamentPlan::getPaymentMethod, bizCrmPyamentPlanPageParam.getPaymentMethod());
        }
        if (ObjectUtil.isNotEmpty(bizCrmPyamentPlanPageParam.getPaymentStatus())){
            queryWrapper.lambda().eq(BizCrmPyamentPlan::getPaymentStatus, bizCrmPyamentPlanPageParam.getPaymentStatus());
        }
        if(ObjectUtil.isAllNotEmpty(bizCrmPyamentPlanPageParam.getSortField(), bizCrmPyamentPlanPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizCrmPyamentPlanPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizCrmPyamentPlanPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizCrmPyamentPlanPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizCrmPyamentPlan::getId);
        }
        if (ObjectUtil.isNotEmpty(bizCrmPyamentPlanPageParam.getContractName())){
            QueryWrapper<CrmContract> bizUserQueryWrapper = new QueryWrapper<>();
            bizUserQueryWrapper.lambda().like(CrmContract::getContractName, bizCrmPyamentPlanPageParam.getContractName());
            List<CrmContract> contractList = crmContractService.list(bizUserQueryWrapper);
            if (CollUtil.isNotEmpty(contractList)){
                queryWrapper.lambda().in(BizCrmPyamentPlan::getContractId, CollUtil.getFieldValues(contractList, "id", String.class));
            }else {
                return new Page<>();
            }
        }
        Page<BizCrmPyamentPlan> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);
        page.getRecords().forEach(item->{
            List<BizOAFile> bizOAFiles = crmOAFileService.listByParentId(item.getId());
            if (CollUtil.isNotEmpty(bizOAFiles)){
                item.setAttachment(bizOAFiles);
            }
        });
        fillContractFields(page.getRecords());
        return page;
    }

    /**
     * 批量填充合同信息（解决N+1问题）
     */
    private void fillContractFields(List<BizCrmPyamentPlan> plans) {
        // 1. 提取所有合同ID（去重）
        Set<String> contractIds = plans.stream()
                .map(BizCrmPyamentPlan::getContractId)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

        if (CollUtil.isEmpty(contractIds)) {
            return;
        }

        // 2. 批量查询合同信息（单次查询）
        Map<String, CrmContract> contractMap = crmContractService.listByIds(contractIds)
                .stream()
                .collect(Collectors.toMap(CrmContract::getId, Function.identity()));

        // 3. 直接赋值（无需反射）
        plans.forEach(plan -> {
            CrmContract contract = contractMap.get(plan.getContractId());
            if (contract != null) {
                plan.setContractName(contract.getContractName()); // 直接调用Setter
                plan.setContractNumber(contract.getContractNumber());
            }
        });
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizCrmPyamentPlanAddParam bizCrmPyamentPlanAddParam) {
        BizCrmPyamentPlan bizCrmPyamentPlan = BeanUtil.toBean(bizCrmPyamentPlanAddParam, BizCrmPyamentPlan.class);
        this.save(bizCrmPyamentPlan);
        if (CollUtil.isNotEmpty(bizCrmPyamentPlanAddParam.getAttachment())){
            for (BizOAFile bizOAFile : bizCrmPyamentPlanAddParam.getAttachment()) {
                bizOAFile.setParentId(bizCrmPyamentPlan.getId());
                bizOAFile.setId(null);
            }
            crmOAFileService.saveBatch(bizCrmPyamentPlanAddParam.getAttachment());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizCrmPyamentPlanEditParam bizCrmPyamentPlanEditParam) {
        BizCrmPyamentPlan bizCrmPyamentPlan = this.queryEntity(bizCrmPyamentPlanEditParam.getId());
        BeanUtil.copyProperties(bizCrmPyamentPlanEditParam, bizCrmPyamentPlan);
        this.updateById(bizCrmPyamentPlan);
        if (CollUtil.isNotEmpty(bizCrmPyamentPlanEditParam.getAttachment())){
            crmOAFileService.removeByParentId(bizCrmPyamentPlan.getId());
            for (BizOAFile bizOAFile : bizCrmPyamentPlanEditParam.getAttachment()) {
                bizOAFile.setParentId(bizCrmPyamentPlan.getId());
                bizOAFile.setId(null);
            }
            crmOAFileService.saveBatch(bizCrmPyamentPlanEditParam.getAttachment());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizCrmPyamentPlanIdParam> bizCrmPyamentPlanIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizCrmPyamentPlanIdParamList, BizCrmPyamentPlanIdParam::getId));
    }

    @Override
    public BizCrmPyamentPlan detail(BizCrmPyamentPlanIdParam bizCrmPyamentPlanIdParam) {
        return this.queryEntity(bizCrmPyamentPlanIdParam.getId());
    }

    @Override
    public BizCrmPyamentPlan queryEntity(String id) {
        BizCrmPyamentPlan bizCrmPyamentPlan = this.getById(id);
        if(ObjectUtil.isEmpty(bizCrmPyamentPlan)) {
            throw new CommonException("收款计划不存在，id值为：{}", id);
        }
        return bizCrmPyamentPlan;
    }

}
