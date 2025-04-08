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
package vip.xiaonuo.mes.modular.warehousereceipt.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.api.BizAutoinsApi;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.mes.modular.financepaying.entity.FinancePaying;
import vip.xiaonuo.mes.modular.financepaying.service.FinancePayingService;
import vip.xiaonuo.mes.modular.stockremain.entity.StockRemain;
import vip.xiaonuo.mes.modular.stockremain.service.StockRemainService;
import vip.xiaonuo.mes.modular.warehousereceipt.entity.WmsWarehouseReceipt;
import vip.xiaonuo.mes.modular.warehousereceipt.mapper.WmsWarehouseReceiptMapper;
import vip.xiaonuo.mes.modular.warehousereceipt.param.WmsWarehouseReceiptAddParam;
import vip.xiaonuo.mes.modular.warehousereceipt.param.WmsWarehouseReceiptEditParam;
import vip.xiaonuo.mes.modular.warehousereceipt.param.WmsWarehouseReceiptIdParam;
import vip.xiaonuo.mes.modular.warehousereceipt.param.WmsWarehouseReceiptPageParam;
import vip.xiaonuo.mes.modular.warehousereceipt.service.WmsWarehouseReceiptService;
import vip.xiaonuo.mes.modular.warehousereceiptdetail.entity.WarehouseReceiptDetail;
import vip.xiaonuo.mes.modular.warehousereceiptdetail.service.WarehouseReceiptDetailService;
import vip.xiaonuo.mes.modular.wmspchorderdetail.entity.WmsPchOrderDetail;
import vip.xiaonuo.mes.modular.wmspchorderdetail.service.WmsPchOrderDetailService;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 仓库管理-入库单Service接口实现类
 *
 * @author qf
 * @date  2025/02/22 09:33
 **/
@Service
public class WmsWarehouseReceiptServiceImpl extends ServiceImpl<WmsWarehouseReceiptMapper, WmsWarehouseReceipt> implements WmsWarehouseReceiptService {

    @Resource
    WarehouseReceiptDetailService warehouseReceiptDetailService;

    @Resource
    BizAutoinsApi bizAutoinsApi;

    @Resource
    StockRemainService stockRemainService;

    @Resource
    FinancePayingService financePayingService;

    @Resource
    WmsPchOrderDetailService wmsPchOrderDetailService;

    @Override
    public Page<WmsWarehouseReceipt> page(WmsWarehouseReceiptPageParam wmsWarehouseReceiptPageParam) {
        QueryWrapper<WmsWarehouseReceipt> queryWrapper = new QueryWrapper<WmsWarehouseReceipt>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(wmsWarehouseReceiptPageParam.getBillId())) {
            queryWrapper.lambda().like(WmsWarehouseReceipt::getBillId, wmsWarehouseReceiptPageParam.getBillId());
        }
        if(ObjectUtil.isNotEmpty(wmsWarehouseReceiptPageParam.getStartBillDate()) && ObjectUtil.isNotEmpty(wmsWarehouseReceiptPageParam.getEndBillDate())) {
            queryWrapper.lambda().between(WmsWarehouseReceipt::getBillDate, wmsWarehouseReceiptPageParam.getStartBillDate(), wmsWarehouseReceiptPageParam.getEndBillDate());
        }
        if(ObjectUtil.isNotEmpty(wmsWarehouseReceiptPageParam.getSupplierId())) {
            queryWrapper.lambda().eq(WmsWarehouseReceipt::getSupplierId, wmsWarehouseReceiptPageParam.getSupplierId());
        }
        if(ObjectUtil.isNotEmpty(wmsWarehouseReceiptPageParam.getBillType())) {
            queryWrapper.lambda().eq(WmsWarehouseReceipt::getBillType, wmsWarehouseReceiptPageParam.getBillType());
        }

        if(ObjectUtil.isNotEmpty(wmsWarehouseReceiptPageParam.getIfAudit())) {
            queryWrapper.lambda().eq(WmsWarehouseReceipt::getIfAudit, wmsWarehouseReceiptPageParam.getIfAudit());
        }

        if(ObjectUtil.isAllNotEmpty(wmsWarehouseReceiptPageParam.getSortField(), wmsWarehouseReceiptPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(wmsWarehouseReceiptPageParam.getSortOrder());
            queryWrapper.orderBy(true, wmsWarehouseReceiptPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(wmsWarehouseReceiptPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(WmsWarehouseReceipt::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(WmsWarehouseReceiptAddParam wmsWarehouseReceiptAddParam) {
        if(wmsWarehouseReceiptAddParam.getDetails().stream().filter(x->ObjectUtil.isNotNull(x.getMaterialId())).collect(Collectors.toList()).size() == 0) throw new CommonException("无有效的明细数据!");
        WmsWarehouseReceipt wmsWarehouseReceipt = BeanUtil.toBean(wmsWarehouseReceiptAddParam, WmsWarehouseReceipt.class);
        String billId = bizAutoinsApi.getAutoIns("RK");
        wmsWarehouseReceipt.setBillId(billId);
        this.save(wmsWarehouseReceipt);
        List<WarehouseReceiptDetail> warehouseReceiptDetails = BeanUtil.copyToList(wmsWarehouseReceiptAddParam.getDetails(), WarehouseReceiptDetail.class);
        warehouseReceiptDetails.stream().forEach(x->{
            x.setBillId(wmsWarehouseReceipt.getId());
        });
        warehouseReceiptDetailService.saveBatch(warehouseReceiptDetails);
        warehouseReceiptDetails.forEach(x->{
            if(ObjectUtil.isNotNull(x.getOrderDetailId())){
                wmsPchOrderDetailService.update(
                        new UpdateWrapper<WmsPchOrderDetail>()
                                .lambda()
                                .setSql("RECEIVED_QTY = IFNULL(RECEIVED_QTY,0) + " + x.getQty())
                                .eq(WmsPchOrderDetail::getId, x.getOrderDetailId())
                );
            }
        });
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(WmsWarehouseReceiptEditParam wmsWarehouseReceiptEditParam) {
        if(wmsWarehouseReceiptEditParam.getDetails().stream().filter(x->ObjectUtil.isNotNull(x.getMaterialId())).collect(Collectors.toList()).size() == 0) throw new CommonException("无有效的明细数据!");
        WmsWarehouseReceipt wmsWarehouseReceipt = this.queryEntity(wmsWarehouseReceiptEditParam.getId());
        BeanUtil.copyProperties(wmsWarehouseReceiptEditParam, wmsWarehouseReceipt);
        this.updateById(wmsWarehouseReceipt);
        warehouseReceiptDetailService.remove(new QueryWrapper<WarehouseReceiptDetail>().lambda().eq(WarehouseReceiptDetail::getBillId, wmsWarehouseReceiptEditParam.getId()));
        List<WarehouseReceiptDetail> warehouseReceiptDetails = BeanUtil.copyToList(wmsWarehouseReceiptEditParam.getDetails(), WarehouseReceiptDetail.class);
        warehouseReceiptDetails.stream().forEach(x-> x.setBillId(wmsWarehouseReceipt.getId()));
        warehouseReceiptDetailService.saveBatch(warehouseReceiptDetails);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<WmsWarehouseReceiptIdParam> wmsWarehouseReceiptIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(wmsWarehouseReceiptIdParamList, WmsWarehouseReceiptIdParam::getId));
        warehouseReceiptDetailService.remove(new QueryWrapper<WarehouseReceiptDetail>().lambda().in(WarehouseReceiptDetail::getBillId,CollStreamUtil.toList(wmsWarehouseReceiptIdParamList, WmsWarehouseReceiptIdParam::getId)));
    }

    @Override
    public WmsWarehouseReceipt detail(WmsWarehouseReceiptIdParam wmsWarehouseReceiptIdParam) {
        return this.queryEntity(wmsWarehouseReceiptIdParam.getId());
    }

    @Override
    public WmsWarehouseReceipt queryEntity(String id) {
        WmsWarehouseReceipt wmsWarehouseReceipt = this.getById(id);
        if(ObjectUtil.isEmpty(wmsWarehouseReceipt)) {
            throw new CommonException("仓库管理-入库单不存在，id值为：{}", id);
        }
        return wmsWarehouseReceipt;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void audit(List<String> ids) {
        ids.forEach(x->{
            WmsWarehouseReceipt wmsWarehouseReceipt = this.queryEntity(x);
            List<WarehouseReceiptDetail> details = warehouseReceiptDetailService.getListByBillId(x);
            List<StockRemain>  stockRemainList = new ArrayList<>();
            List<FinancePaying> financePayingList = new ArrayList<>();
            for(WarehouseReceiptDetail detail:details){
                StockRemain stockRemain = new StockRemain();
                stockRemain.setBillId(detail.getBillId());
                stockRemain.setPrice(detail.getPrice());
                stockRemain.setQty(detail.getQty());
                stockRemain.setStrInDate(detail.getCreateTime());
                stockRemain.setMaterialId(detail.getMaterialId());
                stockRemain.setSupplierId(wmsWarehouseReceipt.getSupplierId());
                stockRemainList.add(stockRemain);
                FinancePaying financePaying = new FinancePaying();
                financePaying.setOrderId(wmsWarehouseReceipt.getOrderId());
                financePaying.setOrderDetailId(detail.getId());
                financePaying.setMaterialId(detail.getMaterialId());
                financePaying.setQty(detail.getQty());
                financePaying.setPrice(detail.getPrice());
                financePaying.setSupplierId(wmsWarehouseReceipt.getSupplierId());
                financePayingList.add(financePaying);
            }
            stockRemainService.saveBatch(stockRemainList);
            financePayingService.saveBatch(financePayingList);
            wmsWarehouseReceipt.setIfAudit(true);
            this.updateById(wmsWarehouseReceipt);
        });
    }
}
