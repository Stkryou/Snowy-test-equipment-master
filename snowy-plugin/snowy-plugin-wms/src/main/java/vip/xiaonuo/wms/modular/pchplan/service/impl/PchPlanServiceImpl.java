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
package vip.xiaonuo.wms.modular.pchplan.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.api.BizAutoinsApi;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.wms.modular.pchplan.entity.PchPlan;
import vip.xiaonuo.wms.modular.pchplan.mapper.PchPlanMapper;
import vip.xiaonuo.wms.modular.pchplan.param.PchPlanAddParam;
import vip.xiaonuo.wms.modular.pchplan.param.PchPlanEditParam;
import vip.xiaonuo.wms.modular.pchplan.param.PchPlanIdParam;
import vip.xiaonuo.wms.modular.pchplan.param.PchPlanPageParam;
import vip.xiaonuo.wms.modular.pchplan.service.PchPlanService;
import vip.xiaonuo.wms.modular.pchplandetail.entity.PchPlanDetail;
import vip.xiaonuo.wms.modular.pchplandetail.service.PchPlanDetailService;

import java.util.List;

/**
 * 采购申请Service接口实现类
 *
 * @author yong
 * @date  2025/02/25 14:34
 **/
@Service
public class PchPlanServiceImpl extends ServiceImpl<PchPlanMapper, PchPlan> implements PchPlanService {

    @Resource
    PchPlanDetailService pchPlanDetailService;

    @Resource
    BizAutoinsApi bizAutoinsApi;

    @Override
    public Page<PchPlan> page(PchPlanPageParam pchPlanPageParam) {
        QueryWrapper<PchPlan> queryWrapper = new QueryWrapper<PchPlan>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(pchPlanPageParam.getBillId())) {
            queryWrapper.lambda().like(PchPlan::getBillId, pchPlanPageParam.getBillId());
        }
        if(ObjectUtil.isNotEmpty(pchPlanPageParam.getStartApplyDate()) && ObjectUtil.isNotEmpty(pchPlanPageParam.getEndApplyDate())) {
            queryWrapper.lambda().between(PchPlan::getApplyDate, pchPlanPageParam.getStartApplyDate(), pchPlanPageParam.getEndApplyDate());
        }
        if(ObjectUtil.isNotEmpty(pchPlanPageParam.getPlanType())) {
            queryWrapper.lambda().like(PchPlan::getPlanType, pchPlanPageParam.getPlanType());
        }
        if(ObjectUtil.isNotEmpty(pchPlanPageParam.getIfAudit())) {
            queryWrapper.lambda().like(PchPlan::getIfAudit, pchPlanPageParam.getIfAudit());
        }
        if(ObjectUtil.isNotEmpty(pchPlanPageParam.getStoreId())) {
            queryWrapper.lambda().like(PchPlan::getStoreId, pchPlanPageParam.getStoreId());
        }
        if(ObjectUtil.isAllNotEmpty(pchPlanPageParam.getSortField(), pchPlanPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(pchPlanPageParam.getSortOrder());
            queryWrapper.orderBy(true, pchPlanPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(pchPlanPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(PchPlan::getId);
        }

        Page<PchPlan> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);
        page.getRecords().stream().forEach(x->{
            List<PchPlanDetail> detailByBillId = pchPlanDetailService.getDetailByBillId(x.getId());
            x.setDetail(detailByBillId);
        });
        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(PchPlanAddParam pchPlanAddParam) {
        if(pchPlanAddParam.getDetail().stream().filter(x->ObjectUtil.isNotNull(x.getMaterialId())).count() == 0)  throw new CommonException("无有效的明细数据!");
        String idStr = IdWorker.getIdStr();
        PchPlan pchPlan = BeanUtil.toBean(pchPlanAddParam, PchPlan.class);
        pchPlan.setId(idStr);
        pchPlan.setBillId(bizAutoinsApi.getAutoIns("PC",true));
        this.save(pchPlan);
        List<PchPlanDetail> pchPlanDetails = BeanUtil.copyToList(pchPlanAddParam.getDetail(), PchPlanDetail.class);
        pchPlanDetails.stream().forEach(x->x.setPlanId(idStr));
        pchPlanDetailService.saveBatch(pchPlanDetails);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(PchPlanEditParam pchPlanEditParam) {
        if(pchPlanEditParam.getDetail().stream().filter(x->ObjectUtil.isNotNull(x.getMaterialId())).count() == 0)  throw new CommonException("无有效的明细数据!");
        PchPlan pchPlan = this.queryEntity(pchPlanEditParam.getId());
        BeanUtil.copyProperties(pchPlanEditParam, pchPlan);
        this.updateById(pchPlan);
        pchPlanDetailService.remove(new QueryWrapper<PchPlanDetail>().lambda().in(PchPlanDetail::getPlanId,pchPlanEditParam.getId()));
        List<PchPlanDetail> pchPlanDetails = BeanUtil.copyToList(pchPlanEditParam.getDetail(), PchPlanDetail.class);
        pchPlanDetails.stream().forEach(x->x.setPlanId(pchPlanEditParam.getId()));
        pchPlanDetailService.saveBatch(pchPlanDetails);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<PchPlanIdParam> pchPlanIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(pchPlanIdParamList, PchPlanIdParam::getId));
        pchPlanDetailService.remove(new QueryWrapper<PchPlanDetail>().lambda().in(PchPlanDetail::getPlanId,CollStreamUtil.toList(pchPlanIdParamList, PchPlanIdParam::getId)));
    }

    @Override
    public PchPlan detail(PchPlanIdParam pchPlanIdParam) {
        return this.queryEntity(pchPlanIdParam.getId());
    }

    @Override
    public PchPlan queryEntity(String id) {
        PchPlan pchPlan = this.getById(id);
        if(ObjectUtil.isEmpty(pchPlan)) {
            throw new CommonException("采购申请不存在，id值为：{}", id);
        }
        return pchPlan;
    }

    @Override
    public void billAduit(String id) {
        PchPlan pchPlan = this.queryEntity(id);
        if(pchPlan.getIfAudit()) throw new CommonException("该采购计划单据已审核,不允许重复审核!");
        pchPlan.setIfAudit(true);
        this.update(pchPlan,null);
    }
}
