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
package vip.xiaonuo.erp.modular.erpfinancereceipt.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.erp.modular.erpfinancereceipt.entity.ErpFinanceReceipt;
import vip.xiaonuo.erp.modular.erpfinancereceipt.mapper.ErpFinanceReceiptMapper;
import vip.xiaonuo.erp.modular.erpfinancereceipt.param.ErpFinanceReceiptAddParam;
import vip.xiaonuo.erp.modular.erpfinancereceipt.param.ErpFinanceReceiptEditParam;
import vip.xiaonuo.erp.modular.erpfinancereceipt.param.ErpFinanceReceiptIdParam;
import vip.xiaonuo.erp.modular.erpfinancereceipt.param.ErpFinanceReceiptPageParam;
import vip.xiaonuo.erp.modular.erpfinancereceipt.service.ErpFinanceReceiptService;
import vip.xiaonuo.erp.modular.erpfinancereconcilication.entity.ErpFinanceReconcilication;
import vip.xiaonuo.erp.modular.erpfinancereconcilication.service.ErpFinanceReconcilicationService;

import java.util.List;

/**
 * ERP财务应收账款表Service接口实现类
 *
 * @author zhangp
 * @date  2025/04/28 17:28
 **/
@Service
public class ErpFinanceReceiptServiceImpl extends ServiceImpl<ErpFinanceReceiptMapper, ErpFinanceReceipt> implements ErpFinanceReceiptService {

    @Autowired
    private ErpFinanceReconcilicationService reconcilicationService;

    @Override
    public Page<ErpFinanceReceipt> page(ErpFinanceReceiptPageParam erpFinanceReceiptPageParam) {
        QueryWrapper<ErpFinanceReceipt> queryWrapper = new QueryWrapper<ErpFinanceReceipt>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(erpFinanceReceiptPageParam.getType())) {
            queryWrapper.lambda().eq(ErpFinanceReceipt::getType, erpFinanceReceiptPageParam.getType());
        }
        if(ObjectUtil.isNotEmpty(erpFinanceReceiptPageParam.getProductId())) {
            queryWrapper.lambda().eq(ErpFinanceReceipt::getProductId, erpFinanceReceiptPageParam.getProductId());
        }
        if(ObjectUtil.isNotEmpty(erpFinanceReceiptPageParam.getReceiptStatus())) {
            queryWrapper.lambda().eq(ErpFinanceReceipt::getReceiptStatus, erpFinanceReceiptPageParam.getReceiptStatus());
        }
        if(ObjectUtil.isAllNotEmpty(erpFinanceReceiptPageParam.getSortField(), erpFinanceReceiptPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(erpFinanceReceiptPageParam.getSortOrder());
            queryWrapper.orderBy(true, erpFinanceReceiptPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(erpFinanceReceiptPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ErpFinanceReceipt::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ErpFinanceReceiptAddParam erpFinanceReceiptAddParam) {
        ErpFinanceReceipt erpFinanceReceipt = BeanUtil.toBean(erpFinanceReceiptAddParam, ErpFinanceReceipt.class);
        this.save(erpFinanceReceipt);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ErpFinanceReceiptEditParam erpFinanceReceiptEditParam) {
        ErpFinanceReceipt erpFinanceReceipt = this.queryEntity(erpFinanceReceiptEditParam.getId());
        BeanUtil.copyProperties(erpFinanceReceiptEditParam, erpFinanceReceipt);
        this.updateById(erpFinanceReceipt);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ErpFinanceReceiptIdParam> erpFinanceReceiptIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(erpFinanceReceiptIdParamList, ErpFinanceReceiptIdParam::getId));
    }

    @Override
    public ErpFinanceReceipt detail(ErpFinanceReceiptIdParam erpFinanceReceiptIdParam) {
        return this.queryEntity(erpFinanceReceiptIdParam.getId());
    }

    @Override
    public ErpFinanceReceipt queryEntity(String id) {
        ErpFinanceReceipt erpFinanceReceipt = this.getById(id);
        if(ObjectUtil.isEmpty(erpFinanceReceipt)) {
            throw new CommonException("ERP财务应收账款表不存在，id值为：{}", id);
        }
        return erpFinanceReceipt;
    }

    @Override
    public JSONObject checkReceipt(ErpFinanceReceipt receipt){
        if(existReconcilication(receipt.getId())){
            throw new CommonException("该单据已对账，请勿重复对账");
        }
        return JSONUtil.createObj().set("sucess", "对账完成，对账单已生成");
    }

    public Boolean existReconcilication(String number){
        QueryWrapper<ErpFinanceReconcilication> queryWrapper = new QueryWrapper<ErpFinanceReconcilication>()
                .checkSqlInjection()
                .eq("PAYMENT_ID", number);

        if(reconcilicationService.exists(queryWrapper)){
            return true;
        }

        return false;
    }

}
