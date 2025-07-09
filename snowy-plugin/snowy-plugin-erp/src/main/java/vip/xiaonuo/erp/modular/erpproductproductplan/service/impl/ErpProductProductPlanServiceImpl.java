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
package vip.xiaonuo.erp.modular.erpproductproductplan.service.impl;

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
import vip.xiaonuo.erp.modular.erpproductproductorder.contanst.ErpProductProductOrderContanst;
import vip.xiaonuo.erp.modular.erpproductproductorder.entity.ErpProductProductOrder;
import vip.xiaonuo.erp.modular.erpproductproductorder.service.ErpProductProductOrderService;
import vip.xiaonuo.erp.modular.erpproductproductplan.entity.ErpProductProductPlan;
import vip.xiaonuo.erp.modular.erpproductproductplan.mapper.ErpProductProductPlanMapper;
import vip.xiaonuo.erp.modular.erpproductproductplan.param.ErpProductProductPlanAddParam;
import vip.xiaonuo.erp.modular.erpproductproductplan.param.ErpProductProductPlanEditParam;
import vip.xiaonuo.erp.modular.erpproductproductplan.param.ErpProductProductPlanIdParam;
import vip.xiaonuo.erp.modular.erpproductproductplan.param.ErpProductProductPlanPageParam;
import vip.xiaonuo.erp.modular.erpproductproductplan.service.ErpProductProductPlanService;
import vip.xiaonuo.erp.modular.erpstock.entity.ErpStock;
import vip.xiaonuo.erp.modular.erpstock.service.ErpStockService;

import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

/**
 * ERP生产管理成产计划表Service接口实现类
 *
 * @author zhangp
 * @date  2025/04/28 17:38
 **/
@Service
public class ErpProductProductPlanServiceImpl extends ServiceImpl<ErpProductProductPlanMapper, ErpProductProductPlan> implements ErpProductProductPlanService {

    @Autowired
    private ErpProductProductOrderService productOrderService;

    @Autowired
    private ErpStockService stockService;

    @Override
    public Page<ErpProductProductPlan> page(ErpProductProductPlanPageParam erpProductProductPlanPageParam) {
        QueryWrapper<ErpProductProductPlan> queryWrapper = new QueryWrapper<ErpProductProductPlan>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(erpProductProductPlanPageParam.getNumber())) {
            queryWrapper.lambda().eq(ErpProductProductPlan::getNumber, erpProductProductPlanPageParam.getNumber());
        }
        if(ObjectUtil.isAllNotEmpty(erpProductProductPlanPageParam.getSortField(), erpProductProductPlanPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(erpProductProductPlanPageParam.getSortOrder());
            queryWrapper.orderBy(true, erpProductProductPlanPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(erpProductProductPlanPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ErpProductProductPlan::getId);
        }
        Page<ErpProductProductPlan> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);

        List<ErpStock> stockList = stockService.list(new QueryWrapper<ErpStock>().lambda().isNotNull(ErpStock::getId));

        HashMap<String, String> hash = new HashMap<>();

        stockList.stream().forEach(item ->{
            if(!hash.containsKey(item.getId())){
                hash.put(item.getId(), item.getWarehousrName());
            }
        });

        page.getRecords().stream().forEach(item ->{
            if(hash.containsKey(item.getStockId())){
                item.setStockName(hash.get(item.getStockId()));
            }
            item.setExistProductOrder(existProductOrder(item.getId()));
        });

        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ErpProductProductPlanAddParam erpProductProductPlanAddParam) {
        ErpProductProductPlan erpProductProductPlan = BeanUtil.toBean(erpProductProductPlanAddParam, ErpProductProductPlan.class);
        this.save(erpProductProductPlan);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ErpProductProductPlanEditParam erpProductProductPlanEditParam) {
        ErpProductProductPlan erpProductProductPlan = this.queryEntity(erpProductProductPlanEditParam.getId());
        BeanUtil.copyProperties(erpProductProductPlanEditParam, erpProductProductPlan);
        this.updateById(erpProductProductPlan);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ErpProductProductPlanIdParam> erpProductProductPlanIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(erpProductProductPlanIdParamList, ErpProductProductPlanIdParam::getId));
    }

    @Override
    public ErpProductProductPlan detail(ErpProductProductPlanIdParam erpProductProductPlanIdParam) {
        return this.queryEntity(erpProductProductPlanIdParam.getId());
    }

    @Override
    public ErpProductProductPlan queryEntity(String id) {
        ErpProductProductPlan erpProductProductPlan = this.getById(id);
        if(ObjectUtil.isEmpty(erpProductProductPlan)) {
            throw new CommonException("ERP生产管理成产计划表不存在，id值为：{}", id);
        }
        return erpProductProductPlan;
    }

    @Override
    public JSONObject action(ErpProductProductPlan productPlan){
        ErpProductProductOrder productOrder = new ErpProductProductOrder();

        List<ErpProductProductOrder> orderList = productOrderService.list(new QueryWrapper<ErpProductProductOrder>().lambda().isNotNull(ErpProductProductOrder::getNumber));
        List<String> numberList = new ArrayList<>();

        //检查是否已经生成
        boolean isExists[] = {false};
        orderList.stream().forEach(order ->{
            numberList.add(order.getNumber());
            if(order.getProductionPlanId().equals(productPlan.getId())){
                isExists[0] = true;
            }
        });

        if(isExists[0]){
            return JSONUtil.createObj().set("warning", "该生产计划已生成了工单，不要重复生成");
        }

        //生产工单编码
        String number = "SCGD" + String.valueOf(ThreadLocalRandom.current().nextInt(10000000, 99999999 + 1));
        while(numberList.size() != 0 && numberList.contains(number)){
            number = "SCGD" + String.valueOf(ThreadLocalRandom.current().nextInt(10000000, 99999999 + 1));
        }
        productOrder.setNumber(number);
        //生产计划ID
        productOrder.setProductionPlanId(productPlan.getId());
        //生产工单名称
        productOrder.setName(number);
        //工单开始日期
        productOrder.setStartDate(new Date());
        //工单状态
        productOrder.setState(ErpProductProductOrderContanst.PENDING_ENABLE);

        try{
            productOrderService.save(productOrder);
        }catch (Exception e){
            e.printStackTrace();
            return JSONUtil.createObj().set("error", "生成失败");
        }


        return JSONUtil.createObj().set("sucess", "执行完成");
    }

    @Override
    public Boolean existProductOrder(String id){
       ErpProductProductOrder order = productOrderService.getOne(new QueryWrapper<ErpProductProductOrder>().lambda().eq(ErpProductProductOrder::getProductionPlanId, id).last("limit 1"));
       if(order != null){
           return true;
       }
       return false;
    }

}
