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
package vip.xiaonuo.mes.modular.projectorder.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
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
import vip.xiaonuo.mes.modular.financecollection.entity.BizFinanceCollection;
import vip.xiaonuo.mes.modular.financecollection.service.BizFinanceCollectionService;
import vip.xiaonuo.mes.modular.outwardreceipt.entity.WmsOutwardReceipt;
import vip.xiaonuo.mes.modular.outwardreceipt.service.WmsOutwardReceiptService;
import vip.xiaonuo.mes.modular.outwardreceiptdetail.entity.OutwardReceiptDetail;
import vip.xiaonuo.mes.modular.outwardreceiptdetail.service.OutwardReceiptDetailService;
import vip.xiaonuo.mes.modular.projectorder.entity.BizProjectOrder;
import vip.xiaonuo.mes.modular.projectorder.mapper.BizProjectOrderMapper;
import vip.xiaonuo.mes.modular.projectorder.param.*;
import vip.xiaonuo.mes.modular.projectorder.service.BizProjectOrderService;
import vip.xiaonuo.mes.modular.projectorderproduct.entity.BizProjectOrderProduct;
import vip.xiaonuo.mes.modular.projectorderproduct.service.BizProjectOrderProductService;

import java.math.RoundingMode;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 销售订单Service接口实现类
 *
 * @author wsx
 * @date  2025/04/07 18:36
 **/
@Service
public class BizProjectOrderServiceImpl extends ServiceImpl<BizProjectOrderMapper, BizProjectOrder> implements BizProjectOrderService {

    @Resource
    private BizProjectOrderProductService bizProjectOrderProductService;

    @Resource
    private BizFinanceCollectionService bizFinanceCollectionService;

    @Resource
    private BizAutoinsApi bizAutoinsApi;

    @Resource
    private OutwardReceiptDetailService outwardReceiptDetailService;

    @Resource
    private WmsOutwardReceiptService wmsOutwardReceiptService;

    @Override
    public Page<BizProjectOrder> page(BizProjectOrderPageParam bizProjectOrderPageParam) {
        QueryWrapper<BizProjectOrder> queryWrapper = new QueryWrapper<BizProjectOrder>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizProjectOrderPageParam.getContractCode())) {
            queryWrapper.lambda().like(BizProjectOrder::getContractCode, bizProjectOrderPageParam.getContractCode());
        }
        if (ObjectUtil.isNotEmpty(bizProjectOrderPageParam.getOrderAudit())){
            queryWrapper.lambda().eq(BizProjectOrder::getOrderAudit, bizProjectOrderPageParam.getOrderAudit());
        }
        if(ObjectUtil.isNotEmpty(bizProjectOrderPageParam.getOrderName())) {
            queryWrapper.lambda().like(BizProjectOrder::getOrderName, bizProjectOrderPageParam.getOrderName());
        }
        if(ObjectUtil.isNotEmpty(bizProjectOrderPageParam.getStartRequestDate()) && ObjectUtil.isNotEmpty(bizProjectOrderPageParam.getEndRequestDate())) {
            queryWrapper.lambda().between(BizProjectOrder::getRequestDate, bizProjectOrderPageParam.getStartRequestDate(), bizProjectOrderPageParam.getEndRequestDate());
        }
        if(ObjectUtil.isNotEmpty(bizProjectOrderPageParam.getStartConclusionDate()) && ObjectUtil.isNotEmpty(bizProjectOrderPageParam.getEndConclusionDate())) {
            queryWrapper.lambda().between(BizProjectOrder::getConclusionDate, bizProjectOrderPageParam.getStartConclusionDate(), bizProjectOrderPageParam.getEndConclusionDate());
        }
        if(ObjectUtil.isAllNotEmpty(bizProjectOrderPageParam.getSortField(), bizProjectOrderPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizProjectOrderPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizProjectOrderPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizProjectOrderPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizProjectOrder::getSortCode);
        }
        Page<BizProjectOrder> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);
        page.getRecords().forEach(bizProjectOrder -> {
            bizProjectOrder.setActualAmount(bizProjectOrder.getAmount().subtract(bizProjectOrder.getDiscountAmount()));
            List<BizProjectOrderProduct> bizProjectOrderProductList = bizProjectOrderProductService.list(new QueryWrapper<BizProjectOrderProduct>().lambda().eq(BizProjectOrderProduct::getProjectOrderId, bizProjectOrder.getId()));
            if (CollUtil.isNotEmpty(bizProjectOrderProductList)){
                bizProjectOrder.setBizProjectOrderProductList(bizProjectOrderProductList);
            }
        });
        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizProjectOrderAddParam bizProjectOrderAddParam) {
        BizProjectOrder bizProjectOrder = BeanUtil.toBean(bizProjectOrderAddParam, BizProjectOrder.class);
        bizProjectOrder.setContractCode(bizAutoinsApi.getAutoIns("HT",true));
        bizProjectOrder.setOrderAudit(0);
        this.save(bizProjectOrder);
        if (CollUtil.isNotEmpty(bizProjectOrderAddParam.getProductList())){
            bizProjectOrderAddParam.getProductList().forEach(product -> {
                product.setProjectOrderId(bizProjectOrder.getId());
            });
            bizProjectOrderProductService.saveBatch(bizProjectOrderAddParam.getProductList());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizProjectOrderEditParam bizProjectOrderEditParam) {
        BizProjectOrder bizProjectOrder = this.queryEntity(bizProjectOrderEditParam.getId());
        if (bizProjectOrder.getOrderAudit() >0){
            throw new CommonException("订单进入审核，不能修改");
        }
        BeanUtil.copyProperties(bizProjectOrderEditParam, bizProjectOrder);
        this.updateById(bizProjectOrder);
        if (CollUtil.isNotEmpty(bizProjectOrderEditParam.getProductList())){
            bizProjectOrderProductService.remove(new QueryWrapper<BizProjectOrderProduct>().lambda().eq(BizProjectOrderProduct::getProjectOrderId, bizProjectOrderEditParam.getId()));
            bizProjectOrderEditParam.getProductList().forEach(product -> {
                product.setProjectOrderId(bizProjectOrder.getId());
            });
            bizProjectOrderProductService.saveBatch(bizProjectOrderEditParam.getProductList());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizProjectOrderIdParam> bizProjectOrderIdParamList) {
        List<BizProjectOrder> bizProjectOrders = this.listByIds(CollStreamUtil.toList(bizProjectOrderIdParamList, BizProjectOrderIdParam::getId));
        if (CollUtil.isNotEmpty(bizProjectOrders)){
            bizProjectOrders.forEach(order -> {
                if (order.getOrderAudit() >0){
                    throw new CommonException("订单进入审核，不能删除");
                }
            });
        }
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizProjectOrderIdParamList, BizProjectOrderIdParam::getId));
    }

    @Override
    public BizProjectOrder detail(BizProjectOrderIdParam bizProjectOrderIdParam) {
        return this.queryEntity(bizProjectOrderIdParam.getId());
    }

    @Override
    public BizProjectOrder queryEntity(String id) {
        BizProjectOrder bizProjectOrder = this.getById(id);
        if(ObjectUtil.isEmpty(bizProjectOrder)) {
            throw new CommonException("销售订单不存在，id值为：{}", id);
        }
        return bizProjectOrder;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void audit(BizProjectOrderAuditParam bizProjectOrderAuditParam) {
        List<BizProjectOrder> bizProjectOrders = this.listByIds(bizProjectOrderAuditParam.getBizProjectOrderIdList());
        switch (bizProjectOrderAuditParam.getAuditStatus()){
            case 0 -> {
                throw new CommonException("审核状态不能设置为初始状态");
            }
            case 1 -> {
                for (BizProjectOrder bizProjectOrder : bizProjectOrders) {
                    if (bizProjectOrder.getOrderAudit() >0){
                        throw new CommonException("存在订单进入审核，不能修改");
                    }
                }
            }
            case 2 -> {
                for (BizProjectOrder bizProjectOrder : bizProjectOrders) {
                    if (bizProjectOrder.getOrderAudit() != 1){
                        throw new CommonException("存在订单未进入审核，不能修改");
                    }
                }
            }
            case 3 -> {
                for (BizProjectOrder bizProjectOrder : bizProjectOrders) {
                    if (bizProjectOrder.getOrderAudit() != 2){
                        throw new CommonException("存在订单未进入审核，不能修改");
                    }
                }
            }
        }
        bizProjectOrders.forEach(order -> {
            order.setOrderAudit(bizProjectOrderAuditParam.getAuditStatus());
            order.setAuditTime(new Date());
            order.setAuditUser(StpUtil.getLoginIdAsString());
            order.setResult(bizProjectOrderAuditParam.getAuditOpinion());
        });
        this.updateBatchById(bizProjectOrders);
        //审核通过后，生成出库单

        List<WmsOutwardReceipt> wmsOutwardReceiptList = bizProjectOrders.stream().map(order -> {
            WmsOutwardReceipt wmsOutwardReceipt = new WmsOutwardReceipt();
            wmsOutwardReceipt.setId(IdUtil.getSnowflakeNextIdStr());
            wmsOutwardReceipt.setBillType("销售订单");
            wmsOutwardReceipt.setBillDate(new Date());
            wmsOutwardReceipt.setCustomerId(order.getCustomerId());
            wmsOutwardReceipt.setBillId(bizAutoinsApi.getAutoIns("CK"));
            wmsOutwardReceipt.setOrderId(order.getId());
            wmsOutwardReceipt.setReceivAmount(order.getAmount().subtract(order.getDiscountAmount()));
            wmsOutwardReceipt.setRate(order.getDiscountAmount().divide(order.getAmount(), RoundingMode.CEILING));
            wmsOutwardReceipt.setIfAudit(false);
            return wmsOutwardReceipt;
        }).collect(Collectors.toList());
        wmsOutwardReceiptService.saveBatch(wmsOutwardReceiptList);

        List<BizProjectOrderProduct> list = bizProjectOrderProductService.list(new QueryWrapper<BizProjectOrderProduct>().lambda().in(BizProjectOrderProduct::getProjectOrderId, bizProjectOrderAuditParam.getBizProjectOrderIdList()));
        if (CollUtil.isNotEmpty(list)){
            Map<String, List<BizProjectOrderProduct>> collect = 
                    list.stream().collect(Collectors.groupingBy(BizProjectOrderProduct::getProjectOrderId));
            for (WmsOutwardReceipt wmsOutwardReceipt : wmsOutwardReceiptList) {
                if (collect.containsKey(wmsOutwardReceipt.getBillId())) {
                    List<BizProjectOrderProduct> bizProjectOrderProducts = collect.get(wmsOutwardReceipt.getBillId());
                    List<OutwardReceiptDetail> outwardReceiptDetails = bizProjectOrderProducts.stream().map(product -> {
                        OutwardReceiptDetail outwardReceiptDetail = new OutwardReceiptDetail();
                        outwardReceiptDetail.setBillId(wmsOutwardReceipt.getId());
                        outwardReceiptDetail.setMaterialId(product.getProductId());
                        outwardReceiptDetail.setQty(Math.toIntExact(product.getNum()));
                        outwardReceiptDetail.setPrice(product.getUnitPrice());
                        return outwardReceiptDetail;
                    }).toList();
                    outwardReceiptDetailService.saveBatch(outwardReceiptDetails);
                }
            }
        }

//        if (bizProjectOrderAuditParam.getAuditStatus() == 2){
//            List<BizFinanceCollection> collect = bizProjectOrders.stream().map(order -> {
//                BizFinanceCollection bizFinanceCollection = new BizFinanceCollection();
//                bizFinanceCollection.setOrderId(order.getId());
//                bizFinanceCollection.setStatus(false);
//                return bizFinanceCollection;
//            }).collect(Collectors.toList());
//            bizFinanceCollectionService.saveBatch(collect);
//        }
    }

}
