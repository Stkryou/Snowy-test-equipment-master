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
package vip.xiaonuo.biz.modular.aftersalesworkorder.service.impl;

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
import vip.xiaonuo.biz.modular.aftersalesorder.entity.BizAfterSalesOrder;
import vip.xiaonuo.biz.modular.oafile.entity.BizOAFile;
import vip.xiaonuo.biz.modular.oafile.service.BizOAFileService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.aftersalesworkorder.entity.BizAfterSalesWorkOrder;
import vip.xiaonuo.biz.modular.aftersalesworkorder.mapper.BizAfterSalesWorkOrderMapper;
import vip.xiaonuo.biz.modular.aftersalesworkorder.param.BizAfterSalesWorkOrderAddParam;
import vip.xiaonuo.biz.modular.aftersalesworkorder.param.BizAfterSalesWorkOrderEditParam;
import vip.xiaonuo.biz.modular.aftersalesworkorder.param.BizAfterSalesWorkOrderIdParam;
import vip.xiaonuo.biz.modular.aftersalesworkorder.param.BizAfterSalesWorkOrderPageParam;
import vip.xiaonuo.biz.modular.aftersalesworkorder.service.BizAfterSalesWorkOrderService;
import vip.xiaonuo.biz.modular.aftersalesorder.service.BizAfterSalesOrderService;

import java.util.List;

/**
 * 售后管理-工单Service接口实现类
 *
 * @author yjy
 * @date  2025/02/20 18:46
 **/
@Service
public class BizAfterSalesWorkOrderServiceImpl extends ServiceImpl<BizAfterSalesWorkOrderMapper, BizAfterSalesWorkOrder> implements BizAfterSalesWorkOrderService {

    @Resource
    private BizOAFileService bizOAFileService;

    @Resource
    private BizAfterSalesOrderService bizAfterSalesOrderService;

    @Override
    public Page<BizAfterSalesWorkOrder> page(BizAfterSalesWorkOrderPageParam bizAfterSalesWorkOrderPageParam) {
        QueryWrapper<BizAfterSalesWorkOrder> queryWrapper = new QueryWrapper<BizAfterSalesWorkOrder>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizAfterSalesWorkOrderPageParam.getSearchKey())) {
            queryWrapper.and(i -> i.apply("EXISTS (SELECT 1 FROM BIZ_AFTER_SALES_ORDER O WHERE O.ID = BIZ_AFTER_SALES_WORK_ORDER.ORDER_ID AND (O.CONTRACT_TITLE LIKE '%"
                    + bizAfterSalesWorkOrderPageParam.getSearchKey() + "%' OR O.CONTRACT_CODE LIKE '%" + bizAfterSalesWorkOrderPageParam.getSearchKey() + "%'))"));
        }
        if(ObjectUtil.isAllNotEmpty(bizAfterSalesWorkOrderPageParam.getSortField(), bizAfterSalesWorkOrderPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizAfterSalesWorkOrderPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizAfterSalesWorkOrderPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizAfterSalesWorkOrderPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizAfterSalesWorkOrder::getId);
        }
        Page<BizAfterSalesWorkOrder> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);
        page.getRecords().forEach(salesWorkOrder -> {
            List<BizOAFile> fileList = bizOAFileService.listByParentId(salesWorkOrder.getId());
            if (CollUtil.isNotEmpty(fileList)){
                salesWorkOrder.setSalesWorkOrderFiles(fileList);
            }
            // 设置translateContractTitle
            String orderId = salesWorkOrder.getOrderId();
            String contractTitle = null;
            if (ObjectUtil.isNotEmpty(orderId)) {
                BizAfterSalesOrder order = bizAfterSalesOrderService.getById(orderId);
                if (order != null && ObjectUtil.isNotEmpty(order.getContractTitle())) {
                    contractTitle = order.getContractTitle();
                }
            }
            salesWorkOrder.setTranslateContractTitle(ObjectUtil.isNotEmpty(contractTitle) ? contractTitle : orderId);
        });
        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizAfterSalesWorkOrderAddParam bizAfterSalesWorkOrderAddParam) {
        BizAfterSalesWorkOrder bizAfterSalesWorkOrder = BeanUtil.toBean(bizAfterSalesWorkOrderAddParam, BizAfterSalesWorkOrder.class);
        this.save(bizAfterSalesWorkOrder);
        if (ObjectUtil.isNotEmpty(bizAfterSalesWorkOrderAddParam.getSalesWorkOrderFiles())){
            for (BizOAFile oaFile : bizAfterSalesWorkOrderAddParam.getSalesWorkOrderFiles()) {
                oaFile.setParentId(bizAfterSalesWorkOrder.getId());
            }
            bizOAFileService.saveBatch(bizAfterSalesWorkOrderAddParam.getSalesWorkOrderFiles());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizAfterSalesWorkOrderEditParam bizAfterSalesWorkOrderEditParam) {
        BizAfterSalesWorkOrder bizAfterSalesWorkOrder = this.queryEntity(bizAfterSalesWorkOrderEditParam.getId());
        BeanUtil.copyProperties(bizAfterSalesWorkOrderEditParam, bizAfterSalesWorkOrder);
        this.updateById(bizAfterSalesWorkOrder);
        bizOAFileService.removeByParentId(bizAfterSalesWorkOrder.getId());
        if (ObjectUtil.isNotEmpty(bizAfterSalesWorkOrderEditParam.getSalesWorkOrderFiles())){
            for (BizOAFile oaFile : bizAfterSalesWorkOrderEditParam.getSalesWorkOrderFiles()) {
                oaFile.setParentId(bizAfterSalesWorkOrder.getId());
                oaFile.setId(null);
            }
            bizOAFileService.saveBatch(bizAfterSalesWorkOrderEditParam.getSalesWorkOrderFiles());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizAfterSalesWorkOrderIdParam> bizAfterSalesWorkOrderIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizAfterSalesWorkOrderIdParamList, BizAfterSalesWorkOrderIdParam::getId));
    }

    @Override
    public BizAfterSalesWorkOrder detail(BizAfterSalesWorkOrderIdParam bizAfterSalesWorkOrderIdParam) {
        return this.queryEntity(bizAfterSalesWorkOrderIdParam.getId());
    }

    @Override
    public BizAfterSalesWorkOrder queryEntity(String id) {
        BizAfterSalesWorkOrder bizAfterSalesWorkOrder = this.getById(id);
        if(ObjectUtil.isEmpty(bizAfterSalesWorkOrder)) {
            throw new CommonException("售后管理-工单不存在，id值为：{}", id);
        }
        return bizAfterSalesWorkOrder;
    }

}
