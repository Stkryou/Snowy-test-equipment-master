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
package vip.xiaonuo.erp.modular.erpfinancepaymentvoucher.service.impl;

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
import vip.xiaonuo.erp.modular.erpfinancepaymentvoucher.entity.ErpFinancePaymentVoucher;
import vip.xiaonuo.erp.modular.erpfinancepaymentvoucher.mapper.ErpFinancePaymentVoucherMapper;
import vip.xiaonuo.erp.modular.erpfinancepaymentvoucher.param.ErpFinancePaymentVoucherAddParam;
import vip.xiaonuo.erp.modular.erpfinancepaymentvoucher.param.ErpFinancePaymentVoucherEditParam;
import vip.xiaonuo.erp.modular.erpfinancepaymentvoucher.param.ErpFinancePaymentVoucherIdParam;
import vip.xiaonuo.erp.modular.erpfinancepaymentvoucher.param.ErpFinancePaymentVoucherPageParam;
import vip.xiaonuo.erp.modular.erpfinancepaymentvoucher.service.ErpFinancePaymentVoucherService;

import java.util.List;

/**
 * ERP财务付款单Service接口实现类
 *
 * @author zhangp
 * @date  2025/04/28 17:25
 **/
@Service
public class ErpFinancePaymentVoucherServiceImpl extends ServiceImpl<ErpFinancePaymentVoucherMapper, ErpFinancePaymentVoucher> implements ErpFinancePaymentVoucherService {


    @Override
    public Page<ErpFinancePaymentVoucher> page(ErpFinancePaymentVoucherPageParam erpFinancePaymentVoucherPageParam) {
        QueryWrapper<ErpFinancePaymentVoucher> queryWrapper = new QueryWrapper<ErpFinancePaymentVoucher>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(erpFinancePaymentVoucherPageParam.getSupplier())) {
            queryWrapper.lambda().eq(ErpFinancePaymentVoucher::getSupplier, erpFinancePaymentVoucherPageParam.getSupplier());
        }
        if(ObjectUtil.isAllNotEmpty(erpFinancePaymentVoucherPageParam.getSortField(), erpFinancePaymentVoucherPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(erpFinancePaymentVoucherPageParam.getSortOrder());
            queryWrapper.orderBy(true, erpFinancePaymentVoucherPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(erpFinancePaymentVoucherPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ErpFinancePaymentVoucher::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ErpFinancePaymentVoucherAddParam erpFinancePaymentVoucherAddParam) {
        ErpFinancePaymentVoucher erpFinancePaymentVoucher = BeanUtil.toBean(erpFinancePaymentVoucherAddParam, ErpFinancePaymentVoucher.class);
        this.save(erpFinancePaymentVoucher);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ErpFinancePaymentVoucherEditParam erpFinancePaymentVoucherEditParam) {
        ErpFinancePaymentVoucher erpFinancePaymentVoucher = this.queryEntity(erpFinancePaymentVoucherEditParam.getId());
        BeanUtil.copyProperties(erpFinancePaymentVoucherEditParam, erpFinancePaymentVoucher);
        this.updateById(erpFinancePaymentVoucher);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ErpFinancePaymentVoucherIdParam> erpFinancePaymentVoucherIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(erpFinancePaymentVoucherIdParamList, ErpFinancePaymentVoucherIdParam::getId));
    }

    @Override
    public ErpFinancePaymentVoucher detail(ErpFinancePaymentVoucherIdParam erpFinancePaymentVoucherIdParam) {
        return this.queryEntity(erpFinancePaymentVoucherIdParam.getId());
    }

    @Override
    public ErpFinancePaymentVoucher queryEntity(String id) {
        ErpFinancePaymentVoucher erpFinancePaymentVoucher = this.getById(id);
        if(ObjectUtil.isEmpty(erpFinancePaymentVoucher)) {
            throw new CommonException("ERP财务付款单不存在，id值为：{}", id);
        }
        return erpFinancePaymentVoucher;
    }

}
