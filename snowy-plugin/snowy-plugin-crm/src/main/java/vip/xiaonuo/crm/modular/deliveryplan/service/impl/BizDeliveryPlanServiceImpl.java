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
package vip.xiaonuo.crm.modular.deliveryplan.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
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
import vip.xiaonuo.crm.modular.deliveryplan.entity.BizDeliveryPlan;
import vip.xiaonuo.crm.modular.deliveryplan.mapper.BizDeliveryPlanMapper;
import vip.xiaonuo.crm.modular.deliveryplan.param.BizDeliveryPlanAddParam;
import vip.xiaonuo.crm.modular.deliveryplan.param.BizDeliveryPlanEditParam;
import vip.xiaonuo.crm.modular.deliveryplan.param.BizDeliveryPlanIdParam;
import vip.xiaonuo.crm.modular.deliveryplan.param.BizDeliveryPlanPageParam;
import vip.xiaonuo.crm.modular.deliveryplan.service.BizDeliveryPlanService;
import vip.xiaonuo.crm.modular.oafile.entity.BizOAFile;
import vip.xiaonuo.crm.modular.oafile.service.CrmOAFileService;

import java.util.List;

/**
 * 交货计划Service接口实现类
 *
 * @author yjy
 * @date  2025/02/26 11:10
 **/
@Service
public class BizDeliveryPlanServiceImpl extends ServiceImpl<BizDeliveryPlanMapper, BizDeliveryPlan> implements BizDeliveryPlanService {

    @Resource
    private CrmOAFileService crmOAFileService;

    @Resource
    private CrmContractService crmContractService;

    @Override
    public Page<BizDeliveryPlan> page(BizDeliveryPlanPageParam bizDeliveryPlanPageParam) {
        QueryWrapper<BizDeliveryPlan> queryWrapper = new QueryWrapper<BizDeliveryPlan>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizDeliveryPlanPageParam.getContractId())) {
            queryWrapper.lambda().like(BizDeliveryPlan::getContractId, bizDeliveryPlanPageParam.getContractId());
        }
        if(ObjectUtil.isAllNotEmpty(bizDeliveryPlanPageParam.getSortField(), bizDeliveryPlanPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizDeliveryPlanPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizDeliveryPlanPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizDeliveryPlanPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizDeliveryPlan::getId);
        }
        if (ObjectUtil.isNotEmpty(bizDeliveryPlanPageParam.getContractId())){
            queryWrapper.lambda().eq(BizDeliveryPlan::getContractId, bizDeliveryPlanPageParam.getContractId());
        }
        if (ObjectUtil.isNotEmpty(bizDeliveryPlanPageParam.getDeliveryParty())){
            queryWrapper.lambda().eq(BizDeliveryPlan::getDeliveryParty, bizDeliveryPlanPageParam.getDeliveryParty());
        }
        if (ObjectUtil.isNotEmpty(bizDeliveryPlanPageParam.getProductName())){
            queryWrapper.lambda().like(BizDeliveryPlan::getProductName, bizDeliveryPlanPageParam.getProductName());
        }
        if (ObjectUtil.isNotEmpty(bizDeliveryPlanPageParam.getDeliveryStatus())){
            queryWrapper.lambda().eq(BizDeliveryPlan::getDeliveryStatus, bizDeliveryPlanPageParam.getDeliveryStatus());
        }
        if (ObjectUtil.isNotEmpty(bizDeliveryPlanPageParam.getContractName())|| ObjectUtil.isNotEmpty(bizDeliveryPlanPageParam.getContractNumber())){
            QueryWrapper<CrmContract> crmContractQueryWrapper = new QueryWrapper<>();
            if (ObjectUtil.isNotEmpty(bizDeliveryPlanPageParam.getContractName())){
                crmContractQueryWrapper.lambda().like(CrmContract::getContractName, bizDeliveryPlanPageParam.getContractName());
            }
            if (ObjectUtil.isNotEmpty(bizDeliveryPlanPageParam.getContractNumber())){
                crmContractQueryWrapper.lambda().like(CrmContract::getContractNumber, bizDeliveryPlanPageParam.getContractNumber());
            }
            List<CrmContract> list = crmContractService.list(crmContractQueryWrapper);
            if (CollUtil.isNotEmpty(list)){
                queryWrapper.lambda().in(BizDeliveryPlan::getContractId, CollUtil.getFieldValues(list, "id", String.class));
            }else {
                return new Page<>();
            }
        }
        Page<BizDeliveryPlan> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);
        for (BizDeliveryPlan bizDeliveryPlan : page.getRecords()) {
            List<BizOAFile> attachment = crmOAFileService.listByParentId(bizDeliveryPlan.getId());
            if (CollUtil.isNotEmpty(attachment)){
                bizDeliveryPlan.setAttachment(attachment);
            }
        }
        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizDeliveryPlanAddParam bizDeliveryPlanAddParam) {
        BizDeliveryPlan bizDeliveryPlan = BeanUtil.toBean(bizDeliveryPlanAddParam, BizDeliveryPlan.class);
        this.save(bizDeliveryPlan);

        for (BizOAFile oaFile : bizDeliveryPlanAddParam.getAttachment()) {
            oaFile.setParentId(bizDeliveryPlan.getId());
        }
        crmOAFileService.saveBatch(bizDeliveryPlanAddParam.getAttachment());
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizDeliveryPlanEditParam bizDeliveryPlanEditParam) {
        BizDeliveryPlan bizDeliveryPlan = this.queryEntity(bizDeliveryPlanEditParam.getId());
        BeanUtil.copyProperties(bizDeliveryPlanEditParam, bizDeliveryPlan);
        this.updateById(bizDeliveryPlan);
        if (CollUtil.isNotEmpty(bizDeliveryPlanEditParam.getAttachment())){
            crmOAFileService.removeByParentId(bizDeliveryPlan.getId());
            for (BizOAFile oaFile : bizDeliveryPlanEditParam.getAttachment()) {
                oaFile.setParentId(bizDeliveryPlan.getId());
                oaFile.setId(null);
            }
            crmOAFileService.saveBatch(bizDeliveryPlanEditParam.getAttachment());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizDeliveryPlanIdParam> bizDeliveryPlanIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizDeliveryPlanIdParamList, BizDeliveryPlanIdParam::getId));
    }

    @Override
    public BizDeliveryPlan detail(BizDeliveryPlanIdParam bizDeliveryPlanIdParam) {
        return this.queryEntity(bizDeliveryPlanIdParam.getId());
    }

    @Override
    public BizDeliveryPlan queryEntity(String id) {
        BizDeliveryPlan bizDeliveryPlan = this.getById(id);
        if(ObjectUtil.isEmpty(bizDeliveryPlan)) {
            throw new CommonException("交货计划不存在，id值为：{}", id);
        }
        return bizDeliveryPlan;
    }

}
