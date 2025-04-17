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
package vip.xiaonuo. mes.modular.wmspchorder.service.impl;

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
import vip.xiaonuo.biz.api.BizAutoinsApi;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.mes.modular.supplier.entity.WmsSupplier;
import vip.xiaonuo.mes.modular.supplier.service.WmsSupplierService;
import vip.xiaonuo. mes.modular.wmspchorder.entity.WmsPchOrder;
import vip.xiaonuo. mes.modular.wmspchorder.mapper.WmsPchOrderMapper;
import vip.xiaonuo. mes.modular.wmspchorder.param.WmsPchOrderAddParam;
import vip.xiaonuo. mes.modular.wmspchorder.param.WmsPchOrderEditParam;
import vip.xiaonuo. mes.modular.wmspchorder.param.WmsPchOrderIdParam;
import vip.xiaonuo. mes.modular.wmspchorder.param.WmsPchOrderPageParam;
import vip.xiaonuo. mes.modular.wmspchorder.service.WmsPchOrderService;
import vip.xiaonuo.mes.modular.wmspchorderdetail.entity.WmsPchOrderDetail;
import vip.xiaonuo.mes.modular.wmspchorderdetail.service.WmsPchOrderDetailService;

import java.util.List;

/**
 * 采购订单Service接口实现类
 *
 * @author yong
 * @date  2025/04/07 18:39
 **/
@Service
public class WmsPchOrderServiceImpl extends ServiceImpl<WmsPchOrderMapper, WmsPchOrder> implements WmsPchOrderService {

    @Resource
    BizAutoinsApi bizAutoinsApi;

    @Resource
    WmsPchOrderDetailService wmsPchOrderDetailService;

    @Resource
    private WmsSupplierService wmsSupplierService;

    @Override
    public Page<WmsPchOrder> page(WmsPchOrderPageParam wmsPchOrderPageParam) {
        QueryWrapper<WmsPchOrder> queryWrapper = new QueryWrapper<WmsPchOrder>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(wmsPchOrderPageParam.getBillId())) {
            queryWrapper.lambda().like(WmsPchOrder::getBillId, wmsPchOrderPageParam.getBillId());
        }
        if(ObjectUtil.isNotEmpty(wmsPchOrderPageParam.getSupplierId())) {
            queryWrapper.lambda().like(WmsPchOrder::getSupplierId, wmsPchOrderPageParam.getSupplierId());
        }
        if(ObjectUtil.isNotEmpty(wmsPchOrderPageParam.getConcartId())) {
            queryWrapper.lambda().like(WmsPchOrder::getConcartId, wmsPchOrderPageParam.getConcartId());
        }
        if(ObjectUtil.isNotEmpty(wmsPchOrderPageParam.getOrderName())) {
            queryWrapper.lambda().like(WmsPchOrder::getOrderName, wmsPchOrderPageParam.getOrderName());
        }
        if(ObjectUtil.isNotEmpty(wmsPchOrderPageParam.getStartSignDate()) && ObjectUtil.isNotEmpty(wmsPchOrderPageParam.getEndSignDate())) {
            queryWrapper.lambda().between(WmsPchOrder::getSignDate, wmsPchOrderPageParam.getStartSignDate(), wmsPchOrderPageParam.getEndSignDate());
        }
        if(ObjectUtil.isNotEmpty(wmsPchOrderPageParam.getStartDeliveryDate()) && ObjectUtil.isNotEmpty(wmsPchOrderPageParam.getEndDeliveryDate())) {
            queryWrapper.lambda().between(WmsPchOrder::getDeliveryDate, wmsPchOrderPageParam.getStartDeliveryDate(), wmsPchOrderPageParam.getEndDeliveryDate());
        }
        if(ObjectUtil.isNotEmpty(wmsPchOrderPageParam.getStatus())) {
            queryWrapper.lambda().eq(WmsPchOrder::getStatus, wmsPchOrderPageParam.getStatus());
        }
        if(ObjectUtil.isAllNotEmpty(wmsPchOrderPageParam.getSortField(), wmsPchOrderPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(wmsPchOrderPageParam.getSortOrder());
            queryWrapper.orderBy(true, wmsPchOrderPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(wmsPchOrderPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(WmsPchOrder::getId);
        }

        if(ObjectUtil.equal(wmsPchOrderPageParam.getFilter(),true)){
            queryWrapper.and(i -> i.apply("EXISTS (SELECT 1 FROM BIZ_WMS_PCH_ORDER_DETAIL D WHERE D.ORDER_ID = BIZ_WMS_PCH_ORDER.ID AND D.QTY - IFNULL(D.RECEIVED_QTY,0) > 0 AND D.DELETE_FLAG = 'NOT_DELETE')"));
        }
        if (ObjectUtil.isNotEmpty(wmsPchOrderPageParam.getSupplierName())){
            queryWrapper.and(i -> i.apply("EXISTS (SELECT 1 FROM BIZ_SRM_SUPPLIER E WHERE E.ID = BIZ_WMS_PCH_ORDER.SUPPLIER_ID AND E.DELETE_FLAG = 'NOT_DELETE' AND E.SUPPLIER_NAME LIKE "+"'%"+wmsPchOrderPageParam.getSupplierName().trim()+"%')"));
        }

        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(WmsPchOrderAddParam wmsPchOrderAddParam) {
        String billId = bizAutoinsApi.getAutoIns("PO", true);
        WmsPchOrder wmsPchOrder = BeanUtil.toBean(wmsPchOrderAddParam, WmsPchOrder.class);
        wmsPchOrder.setBillId(billId);
        this.save(wmsPchOrder);
        if(CollUtil.isNotEmpty(wmsPchOrderAddParam.getDetails())){
            List<WmsPchOrderDetail> wmsPchOrderDetails = BeanUtil.copyToList(wmsPchOrderAddParam.getDetails(), WmsPchOrderDetail.class);
            wmsPchOrderDetails.stream().forEach(x->x.setOrderId(wmsPchOrder.getId()));
            wmsPchOrderDetailService.saveBatch(wmsPchOrderDetails);
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(WmsPchOrderEditParam wmsPchOrderEditParam) {
        WmsPchOrder wmsPchOrder = this.queryEntity(wmsPchOrderEditParam.getId());
        BeanUtil.copyProperties(wmsPchOrderEditParam, wmsPchOrder);
        this.updateById(wmsPchOrder);
        if(CollUtil.isNotEmpty(wmsPchOrderEditParam.getDetails())){
            wmsPchOrderDetailService.remove(new QueryWrapper<WmsPchOrderDetail>().lambda().eq(WmsPchOrderDetail::getOrderId, wmsPchOrder.getId()));
            List<WmsPchOrderDetail> wmsPchOrderDetails = BeanUtil.copyToList(wmsPchOrderEditParam.getDetails(), WmsPchOrderDetail.class);
            wmsPchOrderDetails.stream().forEach(x->x.setOrderId(wmsPchOrder.getId()));
            wmsPchOrderDetailService.saveBatch(wmsPchOrderDetails);
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<WmsPchOrderIdParam> wmsPchOrderIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(wmsPchOrderIdParamList, WmsPchOrderIdParam::getId));
    }

    @Override
    public WmsPchOrder detail(WmsPchOrderIdParam wmsPchOrderIdParam) {
        return this.queryEntity(wmsPchOrderIdParam.getId());
    }

    @Override
    public WmsPchOrder queryEntity(String id) {
        WmsPchOrder wmsPchOrder = this.getById(id);
        if(ObjectUtil.isEmpty(wmsPchOrder)) {
            throw new CommonException("采购订单不存在，id值为：{}", id);
        }
        return wmsPchOrder;
    }


    @Override
    public List<WmsPchOrder> list(WmsPchOrderPageParam wmsPchOrderPageParam) {
        QueryWrapper<WmsPchOrder> queryWrapper = new QueryWrapper<WmsPchOrder>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(wmsPchOrderPageParam.getBillId())) {
            queryWrapper.lambda().like(WmsPchOrder::getBillId, wmsPchOrderPageParam.getBillId());
        }
        if(ObjectUtil.isNotEmpty(wmsPchOrderPageParam.getSupplierId())) {
            queryWrapper.lambda().like(WmsPchOrder::getSupplierId, wmsPchOrderPageParam.getSupplierId());
        }
        if(ObjectUtil.isNotEmpty(wmsPchOrderPageParam.getConcartId())) {
            queryWrapper.lambda().like(WmsPchOrder::getConcartId, wmsPchOrderPageParam.getConcartId());
        }
        if(ObjectUtil.isNotEmpty(wmsPchOrderPageParam.getOrderName())) {
            queryWrapper.lambda().like(WmsPchOrder::getOrderName, wmsPchOrderPageParam.getOrderName());
        }
        if(ObjectUtil.isNotEmpty(wmsPchOrderPageParam.getStartSignDate()) && ObjectUtil.isNotEmpty(wmsPchOrderPageParam.getEndSignDate())) {
            queryWrapper.lambda().between(WmsPchOrder::getSignDate, wmsPchOrderPageParam.getStartSignDate(), wmsPchOrderPageParam.getEndSignDate());
        }
        if(ObjectUtil.isNotEmpty(wmsPchOrderPageParam.getStartDeliveryDate()) && ObjectUtil.isNotEmpty(wmsPchOrderPageParam.getEndDeliveryDate())) {
            queryWrapper.lambda().between(WmsPchOrder::getDeliveryDate, wmsPchOrderPageParam.getStartDeliveryDate(), wmsPchOrderPageParam.getEndDeliveryDate());
        }
        if(ObjectUtil.isNotEmpty(wmsPchOrderPageParam.getStatus())) {
            queryWrapper.lambda().eq(WmsPchOrder::getStatus, wmsPchOrderPageParam.getStatus());
        }
        if(ObjectUtil.isAllNotEmpty(wmsPchOrderPageParam.getSortField(), wmsPchOrderPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(wmsPchOrderPageParam.getSortOrder());
            queryWrapper.orderBy(true, wmsPchOrderPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(wmsPchOrderPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(WmsPchOrder::getId);
        }
        return this.list(queryWrapper);
    }
}
