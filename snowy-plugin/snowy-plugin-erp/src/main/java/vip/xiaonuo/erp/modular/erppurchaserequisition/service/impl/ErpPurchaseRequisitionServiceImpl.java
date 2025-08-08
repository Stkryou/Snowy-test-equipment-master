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
package vip.xiaonuo.erp.modular.erppurchaserequisition.service.impl;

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
import vip.xiaonuo.erp.modular.erppurchaserequisition.entity.ErpPurchaseRequisition;
import vip.xiaonuo.erp.modular.erppurchaserequisition.mapper.ErpPurchaseRequisitionMapper;
import vip.xiaonuo.erp.modular.erppurchaserequisition.param.ErpPurchaseRequisitionAddParam;
import vip.xiaonuo.erp.modular.erppurchaserequisition.param.ErpPurchaseRequisitionEditParam;
import vip.xiaonuo.erp.modular.erppurchaserequisition.param.ErpPurchaseRequisitionIdParam;
import vip.xiaonuo.erp.modular.erppurchaserequisition.param.ErpPurchaseRequisitionPageParam;
import vip.xiaonuo.erp.modular.erppurchaserequisition.service.ErpPurchaseRequisitionService;

import java.util.List;

/**
 * ERP采购申请表Service接口实现类
 *
 * @author zhangp
 * @date  2025/04/28 17:43
 **/
@Service
public class ErpPurchaseRequisitionServiceImpl extends ServiceImpl<ErpPurchaseRequisitionMapper, ErpPurchaseRequisition> implements ErpPurchaseRequisitionService {


    @Override
    public Page<ErpPurchaseRequisition> page(ErpPurchaseRequisitionPageParam erpPurchaseRequisitionPageParam) {
        QueryWrapper<ErpPurchaseRequisition> queryWrapper = new QueryWrapper<ErpPurchaseRequisition>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(erpPurchaseRequisitionPageParam.getNumber())) {
            queryWrapper.lambda().eq(ErpPurchaseRequisition::getNumber, erpPurchaseRequisitionPageParam.getNumber());
        }
        if(ObjectUtil.isNotEmpty(erpPurchaseRequisitionPageParam.getRequiredSource())) {
            queryWrapper.lambda().eq(ErpPurchaseRequisition::getRequiredSource, erpPurchaseRequisitionPageParam.getRequiredSource());
        }
        if(ObjectUtil.isAllNotEmpty(erpPurchaseRequisitionPageParam.getSortField(), erpPurchaseRequisitionPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(erpPurchaseRequisitionPageParam.getSortOrder());
            queryWrapper.orderBy(true, erpPurchaseRequisitionPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(erpPurchaseRequisitionPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ErpPurchaseRequisition::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ErpPurchaseRequisitionAddParam erpPurchaseRequisitionAddParam) {
        ErpPurchaseRequisition erpPurchaseRequisition = BeanUtil.toBean(erpPurchaseRequisitionAddParam, ErpPurchaseRequisition.class);
        this.save(erpPurchaseRequisition);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ErpPurchaseRequisitionEditParam erpPurchaseRequisitionEditParam) {
        ErpPurchaseRequisition erpPurchaseRequisition = this.queryEntity(erpPurchaseRequisitionEditParam.getId());
        BeanUtil.copyProperties(erpPurchaseRequisitionEditParam, erpPurchaseRequisition);
        this.updateById(erpPurchaseRequisition);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ErpPurchaseRequisitionIdParam> erpPurchaseRequisitionIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(erpPurchaseRequisitionIdParamList, ErpPurchaseRequisitionIdParam::getId));
    }

    @Override
    public void review(ErpPurchaseRequisition erpPurchaseRequisitionIdParamreview) {
        if(erpPurchaseRequisitionIdParamreview.getReview()==0)
            erpPurchaseRequisitionIdParamreview.setReview(1);
        else
            erpPurchaseRequisitionIdParamreview.setReview(0);
        this.updateById(erpPurchaseRequisitionIdParamreview);
    }

    @Override
    public ErpPurchaseRequisition detail(ErpPurchaseRequisitionIdParam erpPurchaseRequisitionIdParam) {
        return this.queryEntity(erpPurchaseRequisitionIdParam.getId());
    }

    @Override
    public ErpPurchaseRequisition queryEntity(String id) {
        ErpPurchaseRequisition erpPurchaseRequisition = this.getById(id);
        if(ObjectUtil.isEmpty(erpPurchaseRequisition)) {
            throw new CommonException("ERP采购申请表不存在，id值为：{}", id);
        }
        return erpPurchaseRequisition;
    }

}
