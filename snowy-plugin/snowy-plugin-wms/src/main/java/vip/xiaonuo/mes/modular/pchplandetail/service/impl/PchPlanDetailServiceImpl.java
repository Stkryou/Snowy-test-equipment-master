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
package vip.xiaonuo.mes.modular.pchplandetail.service.impl;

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
import vip.xiaonuo.mes.modular.pchplandetail.entity.PchPlanDetail;
import vip.xiaonuo.mes.modular.pchplandetail.mapper.PchPlanDetailMapper;
import vip.xiaonuo.mes.modular.pchplandetail.param.PchPlanDetailAddParam;
import vip.xiaonuo.mes.modular.pchplandetail.param.PchPlanDetailEditParam;
import vip.xiaonuo.mes.modular.pchplandetail.param.PchPlanDetailIdParam;
import vip.xiaonuo.mes.modular.pchplandetail.param.PchPlanDetailPageParam;
import vip.xiaonuo.mes.modular.pchplandetail.service.PchPlanDetailService;

import java.util.List;

/**
 * 采购计划明细Service接口实现类
 *
 * @author yong
 * @date  2025/02/25 14:36
 **/
@Service
public class PchPlanDetailServiceImpl extends ServiceImpl<PchPlanDetailMapper, PchPlanDetail> implements PchPlanDetailService {


    @Override
    public Page<PchPlanDetail> page(PchPlanDetailPageParam pchPlanDetailPageParam) {
        QueryWrapper<PchPlanDetail> queryWrapper = new QueryWrapper<PchPlanDetail>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(pchPlanDetailPageParam.getPlanId())) {
            queryWrapper.lambda().like(PchPlanDetail::getPlanId, pchPlanDetailPageParam.getPlanId());
        }
        if(ObjectUtil.isNotEmpty(pchPlanDetailPageParam.getMaterialId())) {
            queryWrapper.lambda().like(PchPlanDetail::getMaterialId, pchPlanDetailPageParam.getMaterialId());
        }
        if(ObjectUtil.isAllNotEmpty(pchPlanDetailPageParam.getSortField(), pchPlanDetailPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(pchPlanDetailPageParam.getSortOrder());
            queryWrapper.orderBy(true, pchPlanDetailPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(pchPlanDetailPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(PchPlanDetail::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(PchPlanDetailAddParam pchPlanDetailAddParam) {
        PchPlanDetail pchPlanDetail = BeanUtil.toBean(pchPlanDetailAddParam, PchPlanDetail.class);
        this.save(pchPlanDetail);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(PchPlanDetailEditParam pchPlanDetailEditParam) {
        PchPlanDetail pchPlanDetail = this.queryEntity(pchPlanDetailEditParam.getId());
        BeanUtil.copyProperties(pchPlanDetailEditParam, pchPlanDetail);
        this.updateById(pchPlanDetail);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<PchPlanDetailIdParam> pchPlanDetailIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(pchPlanDetailIdParamList, PchPlanDetailIdParam::getId));
    }

    @Override
    public PchPlanDetail detail(PchPlanDetailIdParam pchPlanDetailIdParam) {
        return this.queryEntity(pchPlanDetailIdParam.getId());
    }

    @Override
    public PchPlanDetail queryEntity(String id) {
        PchPlanDetail pchPlanDetail = this.getById(id);
        if(ObjectUtil.isEmpty(pchPlanDetail)) {
            throw new CommonException("采购计划明细不存在，id值为：{}", id);
        }
        return pchPlanDetail;
    }

    @Override
    public List<PchPlanDetail> getDetailByBillId(String billId) {
        return this.list(new QueryWrapper<PchPlanDetail>().lambda().in(PchPlanDetail::getPlanId, billId));
    }
}
