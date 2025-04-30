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
package vip.xiaonuo.erp.modular.erpfinanceinvoice.service.impl;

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
import vip.xiaonuo.erp.modular.erpfinanceinvoice.entity.ErpFinanceInvoice;
import vip.xiaonuo.erp.modular.erpfinanceinvoice.mapper.ErpFinanceInvoiceMapper;
import vip.xiaonuo.erp.modular.erpfinanceinvoice.param.ErpFinanceInvoiceAddParam;
import vip.xiaonuo.erp.modular.erpfinanceinvoice.param.ErpFinanceInvoiceEditParam;
import vip.xiaonuo.erp.modular.erpfinanceinvoice.param.ErpFinanceInvoiceIdParam;
import vip.xiaonuo.erp.modular.erpfinanceinvoice.param.ErpFinanceInvoicePageParam;
import vip.xiaonuo.erp.modular.erpfinanceinvoice.service.ErpFinanceInvoiceService;

import java.util.List;

/**
 * ERP财务发票表Service接口实现类
 *
 * @author zhangp
 * @date  2025/04/28 17:21
 **/
@Service
public class ErpFinanceInvoiceServiceImpl extends ServiceImpl<ErpFinanceInvoiceMapper, ErpFinanceInvoice> implements ErpFinanceInvoiceService {


    @Override
    public Page<ErpFinanceInvoice> page(ErpFinanceInvoicePageParam erpFinanceInvoicePageParam) {
        QueryWrapper<ErpFinanceInvoice> queryWrapper = new QueryWrapper<ErpFinanceInvoice>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(erpFinanceInvoicePageParam.getPaymentId())) {
            queryWrapper.lambda().eq(ErpFinanceInvoice::getPaymentId, erpFinanceInvoicePageParam.getPaymentId());
        }
        if(ObjectUtil.isNotEmpty(erpFinanceInvoicePageParam.getType())) {
            queryWrapper.lambda().eq(ErpFinanceInvoice::getType, erpFinanceInvoicePageParam.getType());
        }
        if(ObjectUtil.isAllNotEmpty(erpFinanceInvoicePageParam.getSortField(), erpFinanceInvoicePageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(erpFinanceInvoicePageParam.getSortOrder());
            queryWrapper.orderBy(true, erpFinanceInvoicePageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(erpFinanceInvoicePageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ErpFinanceInvoice::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ErpFinanceInvoiceAddParam erpFinanceInvoiceAddParam) {
        ErpFinanceInvoice erpFinanceInvoice = BeanUtil.toBean(erpFinanceInvoiceAddParam, ErpFinanceInvoice.class);
        this.save(erpFinanceInvoice);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ErpFinanceInvoiceEditParam erpFinanceInvoiceEditParam) {
        ErpFinanceInvoice erpFinanceInvoice = this.queryEntity(erpFinanceInvoiceEditParam.getId());
        BeanUtil.copyProperties(erpFinanceInvoiceEditParam, erpFinanceInvoice);
        this.updateById(erpFinanceInvoice);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ErpFinanceInvoiceIdParam> erpFinanceInvoiceIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(erpFinanceInvoiceIdParamList, ErpFinanceInvoiceIdParam::getId));
    }

    @Override
    public ErpFinanceInvoice detail(ErpFinanceInvoiceIdParam erpFinanceInvoiceIdParam) {
        return this.queryEntity(erpFinanceInvoiceIdParam.getId());
    }

    @Override
    public ErpFinanceInvoice queryEntity(String id) {
        ErpFinanceInvoice erpFinanceInvoice = this.getById(id);
        if(ObjectUtil.isEmpty(erpFinanceInvoice)) {
            throw new CommonException("ERP财务发票表不存在，id值为：{}", id);
        }
        return erpFinanceInvoice;
    }

}
