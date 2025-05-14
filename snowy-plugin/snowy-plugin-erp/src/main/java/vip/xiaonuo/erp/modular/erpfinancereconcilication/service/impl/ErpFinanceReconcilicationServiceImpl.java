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
package vip.xiaonuo.erp.modular.erpfinancereconcilication.service.impl;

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
import vip.xiaonuo.erp.modular.erpfinancepayment.entity.ErpFinancePayment;
import vip.xiaonuo.erp.modular.erpfinancereconcilication.entity.ErpFinanceReconcilication;
import vip.xiaonuo.erp.modular.erpfinancereconcilication.mapper.ErpFinanceReconcilicationMapper;
import vip.xiaonuo.erp.modular.erpfinancereconcilication.param.ErpFinanceReconcilicationAddParam;
import vip.xiaonuo.erp.modular.erpfinancereconcilication.param.ErpFinanceReconcilicationEditParam;
import vip.xiaonuo.erp.modular.erpfinancereconcilication.param.ErpFinanceReconcilicationIdParam;
import vip.xiaonuo.erp.modular.erpfinancereconcilication.param.ErpFinanceReconcilicationPageParam;
import vip.xiaonuo.erp.modular.erpfinancereconcilication.service.ErpFinanceReconcilicationService;

import java.util.List;

/**
 * ERP财务对账表Service接口实现类
 *
 * @author zhangp
 * @date  2025/04/28 17:30
 **/
@Service
public class ErpFinanceReconcilicationServiceImpl extends ServiceImpl<ErpFinanceReconcilicationMapper, ErpFinanceReconcilication> implements ErpFinanceReconcilicationService {


    @Override
    public Page<ErpFinanceReconcilication> page(ErpFinanceReconcilicationPageParam erpFinanceReconcilicationPageParam) {
        QueryWrapper<ErpFinanceReconcilication> queryWrapper = new QueryWrapper<ErpFinanceReconcilication>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(erpFinanceReconcilicationPageParam.getType())) {
            queryWrapper.lambda().eq(ErpFinanceReconcilication::getType, erpFinanceReconcilicationPageParam.getType());
        }
        if(ObjectUtil.isNotEmpty(erpFinanceReconcilicationPageParam.getReconcilicationConfirmation())) {
            queryWrapper.lambda().eq(ErpFinanceReconcilication::getReconcilicationConfirmation, erpFinanceReconcilicationPageParam.getReconcilicationConfirmation());
        }
        if(ObjectUtil.isAllNotEmpty(erpFinanceReconcilicationPageParam.getSortField(), erpFinanceReconcilicationPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(erpFinanceReconcilicationPageParam.getSortOrder());
            queryWrapper.orderBy(true, erpFinanceReconcilicationPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(erpFinanceReconcilicationPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ErpFinanceReconcilication::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ErpFinanceReconcilicationAddParam erpFinanceReconcilicationAddParam) {
        ErpFinanceReconcilication erpFinanceReconcilication = BeanUtil.toBean(erpFinanceReconcilicationAddParam, ErpFinanceReconcilication.class);
        this.save(erpFinanceReconcilication);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ErpFinanceReconcilicationEditParam erpFinanceReconcilicationEditParam) {
        ErpFinanceReconcilication erpFinanceReconcilication = this.queryEntity(erpFinanceReconcilicationEditParam.getId());
        BeanUtil.copyProperties(erpFinanceReconcilicationEditParam, erpFinanceReconcilication);
        this.updateById(erpFinanceReconcilication);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ErpFinanceReconcilicationIdParam> erpFinanceReconcilicationIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(erpFinanceReconcilicationIdParamList, ErpFinanceReconcilicationIdParam::getId));
    }

    @Override
    public ErpFinanceReconcilication detail(ErpFinanceReconcilicationIdParam erpFinanceReconcilicationIdParam) {
        return this.queryEntity(erpFinanceReconcilicationIdParam.getId());
    }

    @Override
    public ErpFinanceReconcilication queryEntity(String id) {
        ErpFinanceReconcilication erpFinanceReconcilication = this.getById(id);
        if(ObjectUtil.isEmpty(erpFinanceReconcilication)) {
            throw new CommonException("ERP财务对账表不存在，id值为：{}", id);
        }
        return erpFinanceReconcilication;
    }

    @Override
    public Boolean existByFinanceId(ErpFinancePayment payment){
        List<ErpFinanceReconcilication> reconcilications = this.list(new QueryWrapper<ErpFinanceReconcilication>()
                .checkSqlInjection()
                .lambda()
                .eq(ErpFinanceReconcilication::getPaymentId, payment.getId()));

        return true;
    }


}
