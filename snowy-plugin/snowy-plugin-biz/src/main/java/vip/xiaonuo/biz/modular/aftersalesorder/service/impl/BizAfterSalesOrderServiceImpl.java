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
package vip.xiaonuo.biz.modular.aftersalesorder.service.impl;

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
import vip.xiaonuo.biz.modular.aftersalesorder.param.*;
import vip.xiaonuo.biz.modular.car.entity.BizCar;
import vip.xiaonuo.biz.modular.oafile.entity.BizOAFile;
import vip.xiaonuo.biz.modular.oafile.service.BizOAFileService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.aftersalesorder.entity.BizAfterSalesOrder;
import vip.xiaonuo.biz.modular.aftersalesorder.mapper.BizAfterSalesOrderMapper;
import vip.xiaonuo.biz.modular.aftersalesorder.service.BizAfterSalesOrderService;

import java.util.List;

/**
 * 售后管理-合同订单Service接口实现类
 *
 * @author yjy
 * @date  2025/02/20 18:37
 **/
@Service
public class BizAfterSalesOrderServiceImpl extends ServiceImpl<BizAfterSalesOrderMapper, BizAfterSalesOrder> implements BizAfterSalesOrderService {

    @Resource
    private BizOAFileService bizOAFileService;

    @Override
    public Page<BizAfterSalesOrder> page(BizAfterSalesOrderPageParam bizAfterSalesOrderPageParam) {
        QueryWrapper<BizAfterSalesOrder> queryWrapper = new QueryWrapper<BizAfterSalesOrder>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizAfterSalesOrderPageParam.getContractTitle())) {
            queryWrapper.lambda().like(BizAfterSalesOrder::getContractTitle, bizAfterSalesOrderPageParam.getContractTitle());
        }

        if(ObjectUtil.isNotEmpty(bizAfterSalesOrderPageParam.getCustomerName())) {
            queryWrapper.and(i -> i.apply("EXISTS (SELECT 1 FROM BIZ_AFTER_SALES_CUSTOMERS C WHERE C.ID = BIZ_AFTER_SALES_ORDER.CUSTOMER_ID AND C.CUSTOMER_NAME LIKE '%" + bizAfterSalesOrderPageParam.getCustomerName() + "%')"));
        }


        if(ObjectUtil.isAllNotEmpty(bizAfterSalesOrderPageParam.getSortField(), bizAfterSalesOrderPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizAfterSalesOrderPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizAfterSalesOrderPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizAfterSalesOrderPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizAfterSalesOrder::getId);
        }
        Page<BizAfterSalesOrder> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);
        page.getRecords().forEach(salesOrder -> {
            List<BizOAFile> fileList = bizOAFileService.listByParentId(salesOrder.getId());
            if (CollUtil.isNotEmpty(fileList)){
                salesOrder.setSalesOrderFiles(fileList);
            }
        });
        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizAfterSalesOrderAddParam bizAfterSalesOrderAddParam) {
        BizAfterSalesOrder bizAfterSalesOrder = BeanUtil.toBean(bizAfterSalesOrderAddParam, BizAfterSalesOrder.class);
        this.save(bizAfterSalesOrder);
        if (ObjectUtil.isNotEmpty(bizAfterSalesOrderAddParam.getSalesOrderFiles())){
            for (BizOAFile oaFile : bizAfterSalesOrderAddParam.getSalesOrderFiles()) {
                oaFile.setParentId(bizAfterSalesOrder.getId());
            }
            bizOAFileService.saveBatch(bizAfterSalesOrderAddParam.getSalesOrderFiles());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizAfterSalesOrderEditParam bizAfterSalesOrderEditParam) {
        BizAfterSalesOrder bizAfterSalesOrder = this.queryEntity(bizAfterSalesOrderEditParam.getId());
        BeanUtil.copyProperties(bizAfterSalesOrderEditParam, bizAfterSalesOrder);
        this.updateById(bizAfterSalesOrder);
        bizOAFileService.removeByParentId(bizAfterSalesOrder.getId());
        if (ObjectUtil.isNotEmpty(bizAfterSalesOrderEditParam.getSalesOrderFiles())){
            for (BizOAFile oaFile : bizAfterSalesOrderEditParam.getSalesOrderFiles()) {
                oaFile.setParentId(bizAfterSalesOrder.getId());
                oaFile.setId(null);
            }
            bizOAFileService.saveBatch(bizAfterSalesOrderEditParam.getSalesOrderFiles());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizAfterSalesOrderIdParam> bizAfterSalesOrderIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizAfterSalesOrderIdParamList, BizAfterSalesOrderIdParam::getId));
    }

    @Override
    public BizAfterSalesOrder detail(BizAfterSalesOrderIdParam bizAfterSalesOrderIdParam) {
        return this.queryEntity(bizAfterSalesOrderIdParam.getId());
    }

    @Override
    public BizAfterSalesOrder queryEntity(String id) {
        BizAfterSalesOrder bizAfterSalesOrder = this.getById(id);
        if(ObjectUtil.isEmpty(bizAfterSalesOrder)) {
            throw new CommonException("售后管理-合同订单不存在，id值为：{}", id);
        }
        return bizAfterSalesOrder;
    }

    @Override
    public List<BizAfterSalesOrder> list(BizAfterSalesOrderListParam bizAfterSalesOrderListParam) {
        QueryWrapper<BizAfterSalesOrder> queryWrapper = new QueryWrapper<BizAfterSalesOrder>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizAfterSalesOrderListParam.getContractTitle())) {
            queryWrapper.lambda().like(BizAfterSalesOrder::getContractTitle, bizAfterSalesOrderListParam.getContractTitle());
        }
        return this.list(CommonPageRequest.defaultPage(), queryWrapper);
    }
}
