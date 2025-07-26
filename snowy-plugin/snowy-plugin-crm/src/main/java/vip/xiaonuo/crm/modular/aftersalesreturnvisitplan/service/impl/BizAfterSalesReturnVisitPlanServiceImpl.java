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
package vip.xiaonuo.crm.modular.aftersalesreturnvisitplan.service.impl;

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
import vip.xiaonuo.crm.modular.aftersalesreturnvisitplan.entity.BizAfterSalesReturnVisitPlan;
import vip.xiaonuo.crm.modular.aftersalesreturnvisitplan.mapper.BizAfterSalesReturnVisitPlanMapper;
import vip.xiaonuo.crm.modular.aftersalesreturnvisitplan.param.BizAfterSalesReturnVisitPlanAddParam;
import vip.xiaonuo.crm.modular.aftersalesreturnvisitplan.param.BizAfterSalesReturnVisitPlanEditParam;
import vip.xiaonuo.crm.modular.aftersalesreturnvisitplan.param.BizAfterSalesReturnVisitPlanIdParam;
import vip.xiaonuo.crm.modular.aftersalesreturnvisitplan.param.BizAfterSalesReturnVisitPlanPageParam;
import vip.xiaonuo.crm.modular.aftersalesreturnvisitplan.service.BizAfterSalesReturnVisitPlanService;

import java.util.List;

/**
 * 售后管理-回访计划Service接口实现类
 *
 * @author wsx
 * @date  2025/07/24 16:24
 **/
@Service
public class BizAfterSalesReturnVisitPlanServiceImpl extends ServiceImpl<BizAfterSalesReturnVisitPlanMapper, BizAfterSalesReturnVisitPlan> implements BizAfterSalesReturnVisitPlanService {


    @Override
    public Page<BizAfterSalesReturnVisitPlan> page(BizAfterSalesReturnVisitPlanPageParam bizAfterSalesReturnVisitPlanPageParam) {
        QueryWrapper<BizAfterSalesReturnVisitPlan> queryWrapper = new QueryWrapper<BizAfterSalesReturnVisitPlan>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizAfterSalesReturnVisitPlanPageParam.getSortField(), bizAfterSalesReturnVisitPlanPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizAfterSalesReturnVisitPlanPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizAfterSalesReturnVisitPlanPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizAfterSalesReturnVisitPlanPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizAfterSalesReturnVisitPlan::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizAfterSalesReturnVisitPlanAddParam bizAfterSalesReturnVisitPlanAddParam) {
        BizAfterSalesReturnVisitPlan bizAfterSalesReturnVisitPlan = BeanUtil.toBean(bizAfterSalesReturnVisitPlanAddParam, BizAfterSalesReturnVisitPlan.class);
        this.save(bizAfterSalesReturnVisitPlan);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizAfterSalesReturnVisitPlanEditParam bizAfterSalesReturnVisitPlanEditParam) {
        BizAfterSalesReturnVisitPlan bizAfterSalesReturnVisitPlan = this.queryEntity(bizAfterSalesReturnVisitPlanEditParam.getId());
        BeanUtil.copyProperties(bizAfterSalesReturnVisitPlanEditParam, bizAfterSalesReturnVisitPlan);
        this.updateById(bizAfterSalesReturnVisitPlan);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizAfterSalesReturnVisitPlanIdParam> bizAfterSalesReturnVisitPlanIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizAfterSalesReturnVisitPlanIdParamList, BizAfterSalesReturnVisitPlanIdParam::getId));
    }

    @Override
    public BizAfterSalesReturnVisitPlan detail(BizAfterSalesReturnVisitPlanIdParam bizAfterSalesReturnVisitPlanIdParam) {
        return this.queryEntity(bizAfterSalesReturnVisitPlanIdParam.getId());
    }

    @Override
    public BizAfterSalesReturnVisitPlan queryEntity(String id) {
        BizAfterSalesReturnVisitPlan bizAfterSalesReturnVisitPlan = this.getById(id);
        if(ObjectUtil.isEmpty(bizAfterSalesReturnVisitPlan)) {
            throw new CommonException("售后管理-回访计划不存在，id值为：{}", id);
        }
        return bizAfterSalesReturnVisitPlan;
    }

}
