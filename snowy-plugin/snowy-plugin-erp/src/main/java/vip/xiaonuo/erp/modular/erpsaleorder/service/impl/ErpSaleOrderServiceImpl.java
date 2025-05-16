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
package vip.xiaonuo.erp.modular.erpsaleorder.service.impl;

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
import vip.xiaonuo.erp.modular.erpbasicprojectdesign.entity.ErpBasicProjectDesign;
import vip.xiaonuo.erp.modular.erpbasicprojectdesign.service.ErpBasicProjectDesignService;
import vip.xiaonuo.erp.modular.erpfinancereceipt.entity.ErpFinanceReceipt;
import vip.xiaonuo.erp.modular.erpfinancereceipt.service.ErpFinanceReceiptService;
import vip.xiaonuo.erp.modular.erpproductproductplan.entity.ErpProductProductPlan;
import vip.xiaonuo.erp.modular.erpproductproductplan.service.ErpProductProductPlanService;
import vip.xiaonuo.erp.modular.erpsaleorder.entity.ErpSaleOrder;
import vip.xiaonuo.erp.modular.erpsaleorder.mapper.ErpSaleOrderMapper;
import vip.xiaonuo.erp.modular.erpsaleorder.param.ErpSaleOrderAddParam;
import vip.xiaonuo.erp.modular.erpsaleorder.param.ErpSaleOrderEditParam;
import vip.xiaonuo.erp.modular.erpsaleorder.param.ErpSaleOrderIdParam;
import vip.xiaonuo.erp.modular.erpsaleorder.param.ErpSaleOrderPageParam;
import vip.xiaonuo.erp.modular.erpsaleorder.service.ErpSaleOrderService;
import vip.xiaonuo.erp.modular.erpstock.entity.ErpStock;
import vip.xiaonuo.erp.modular.erpstock.service.ErpStockService;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/**
 * ERP销售订单表Service接口实现类
 *
 * @author zhangp
 * @date  2025/04/28 17:46
 **/
@Service
public class ErpSaleOrderServiceImpl extends ServiceImpl<ErpSaleOrderMapper, ErpSaleOrder> implements ErpSaleOrderService {


    @Autowired
    private ErpProductProductPlanService planService;

    @Autowired
    private ErpBasicProjectDesignService designService;

    @Autowired
    private ErpStockService stockService;

    @Autowired
    private ErpFinanceReceiptService erpFinanceReceiptService;

    @Override
    public Page<ErpSaleOrder> page(ErpSaleOrderPageParam erpSaleOrderPageParam) {
        QueryWrapper<ErpSaleOrder> queryWrapper = new QueryWrapper<ErpSaleOrder>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(erpSaleOrderPageParam.getNumber())) {
            queryWrapper.lambda().eq(ErpSaleOrder::getNumber, erpSaleOrderPageParam.getNumber());
        }
        if(ObjectUtil.isNotEmpty(erpSaleOrderPageParam.getName())) {
            queryWrapper.lambda().like(ErpSaleOrder::getName, erpSaleOrderPageParam.getName());
        }
        if(ObjectUtil.isAllNotEmpty(erpSaleOrderPageParam.getSortField(), erpSaleOrderPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(erpSaleOrderPageParam.getSortOrder());
            queryWrapper.orderBy(true, erpSaleOrderPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(erpSaleOrderPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ErpSaleOrder::getId);
        }
        Page<ErpSaleOrder> page =  this.page(CommonPageRequest.defaultPage(), queryWrapper);

        //方案设计名称
        List<ErpBasicProjectDesign> designList = designService.list(new QueryWrapper<ErpBasicProjectDesign>().lambda().isNotNull(ErpBasicProjectDesign::getId));

        //仓库名称
        List<ErpStock> stockList = stockService.list(new QueryWrapper<ErpStock>().lambda().isNotNull(ErpStock::getId));

        HashMap<String, String> hashDesign = new HashMap<>();
        HashMap<String, String> hashStock = new HashMap<>();

        designList.stream().forEach(design ->{
            if(!hashDesign.containsKey(design.getId())){
                hashDesign.put(design.getId(), design.getName());
            }
        });

        stockList.stream().forEach(stock ->{
            if(!hashStock.containsKey(stock.getId())){
                hashStock.put(stock.getId(), stock.getWarehousrName());
            }
        });

        page.getRecords().stream().forEach(saleOrder ->{
            if(hashDesign.containsKey(saleOrder.getDesignId())){
                saleOrder.setDesignName(hashDesign.get(saleOrder.getDesignId()));
            }
            if(hashStock.containsKey(saleOrder.getOutboundWarehouse())){
                saleOrder.setOutboundWarehouseName(hashStock.get(saleOrder.getOutboundWarehouse()));
            }
        });

        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ErpSaleOrderAddParam erpSaleOrderAddParam) {
        ErpSaleOrder erpSaleOrder = BeanUtil.toBean(erpSaleOrderAddParam, ErpSaleOrder.class);
        this.save(erpSaleOrder);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ErpSaleOrderEditParam erpSaleOrderEditParam) {
        ErpSaleOrder erpSaleOrder = this.queryEntity(erpSaleOrderEditParam.getId());
        BeanUtil.copyProperties(erpSaleOrderEditParam, erpSaleOrder);
        this.updateById(erpSaleOrder);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ErpSaleOrderIdParam> erpSaleOrderIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(erpSaleOrderIdParamList, ErpSaleOrderIdParam::getId));
    }

    @Override
    public ErpSaleOrder detail(ErpSaleOrderIdParam erpSaleOrderIdParam) {
        return this.queryEntity(erpSaleOrderIdParam.getId());
    }

    @Override
    public ErpSaleOrder queryEntity(String id) {
        ErpSaleOrder erpSaleOrder = this.getById(id);
        if(ObjectUtil.isEmpty(erpSaleOrder)) {
            throw new CommonException("ERP销售订单表不存在，id值为：{}", id);
        }
        return erpSaleOrder;
    }

    @Override
    public JSONObject generateProductPlan(ErpSaleOrder saleOrder){
        ErpProductProductPlan plan = new ErpProductProductPlan();

        List<ErpProductProductPlan> planList = planService.list(new QueryWrapper<ErpProductProductPlan>().lambda().isNotNull(ErpProductProductPlan::getNumber));
        List<String> numberList = new ArrayList<>();

        //检查是否已经生成
        boolean isExists[] = {false};
        planList.stream().forEach(productPlan ->{
            numberList.add(productPlan.getNumber());
            if(productPlan.getSaleOrderId().equals(saleOrder.getId())){
                isExists[0] = true;
            }
        });

        if(isExists[0]){
            return JSONUtil.createObj().set("error", "该销售订单已生成了生产计划，不要重复生成");
        }

        //生产计划编码
        String number = "SCJH" + String.valueOf(ThreadLocalRandom.current().nextInt(10000000, 99999999 + 1));
        while(numberList.size() != 0 && numberList.contains(number)){
            number = "SCJH" + String.valueOf(ThreadLocalRandom.current().nextInt(10000000, 99999999 + 1));
        }
        plan.setNumber(number);
        //销售订单id
        plan.setSaleOrderId(saleOrder.getId());
        //销售订单名称
        plan.setSaleOrderName(saleOrder.getName());
        //客户编码
        plan.setCustomNumber(saleOrder.getCustomNumber());
        //计划开始日期
        plan.setStartDate(new Date());
        //领料仓库
//        plan.setStockId(saleOrder.getOutboundWarehouse());//不确定是不是同一个仓库

        try{
            planService.save(plan);
        }catch (Exception e){
            e.printStackTrace();
            return JSONUtil.createObj().set("error", "生成失败");
        }


        return JSONUtil.createObj().set("sucess", "生成计划生成成功");
    }

    @Override
    public JSONObject saleOrderConform(ErpSaleOrder saleOrder){
        if(existReceipt(saleOrder.getId())){
            throw new CommonException("该销售订单已经生成了应收账款，不要重复生成");
//            return JSONUtil.createObj().set("error", "该销售订单已经生成了应收账款，能重复生成");
        }
        ErpFinanceReceipt receipt = new ErpFinanceReceipt();

        //类型（销售收款/退货收款）
        receipt.setType("销售收款");
        //销售订单ID
        receipt.setOutReturnId(saleOrder.getId());

        //生成收款账单
        erpFinanceReceiptService.save(receipt);

        return JSONUtil.createObj().set("sucess", "销售订单确认完成，应收账款已生成");
    }

    public Boolean existReceipt(String id){
        List<ErpFinanceReceipt> receipts = erpFinanceReceiptService.list(new QueryWrapper<ErpFinanceReceipt>()
                .checkSqlInjection()
                .lambda()
                .eq(ErpFinanceReceipt::getOutReturnId, id));

        if(receipts.isEmpty()){
            return false;
        }
        return true;
    }

}
