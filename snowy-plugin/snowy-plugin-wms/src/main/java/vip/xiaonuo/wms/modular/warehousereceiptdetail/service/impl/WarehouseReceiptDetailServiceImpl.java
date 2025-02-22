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
package vip.xiaonuo.wms.modular.warehousereceiptdetail.service.impl;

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
import vip.xiaonuo.wms.modular.warehousereceiptdetail.entity.WarehouseReceiptDetail;
import vip.xiaonuo.wms.modular.warehousereceiptdetail.mapper.WarehouseReceiptDetailMapper;
import vip.xiaonuo.wms.modular.warehousereceiptdetail.param.WarehouseReceiptDetailAddParam;
import vip.xiaonuo.wms.modular.warehousereceiptdetail.param.WarehouseReceiptDetailEditParam;
import vip.xiaonuo.wms.modular.warehousereceiptdetail.param.WarehouseReceiptDetailIdParam;
import vip.xiaonuo.wms.modular.warehousereceiptdetail.param.WarehouseReceiptDetailPageParam;
import vip.xiaonuo.wms.modular.warehousereceiptdetail.service.WarehouseReceiptDetailService;

import java.util.List;

/**
 * 入库单明细表Service接口实现类
 *
 * @author yong
 * @date  2025/02/22 13:36
 **/
@Service
public class WarehouseReceiptDetailServiceImpl extends ServiceImpl<WarehouseReceiptDetailMapper, WarehouseReceiptDetail> implements WarehouseReceiptDetailService {


    @Override
    public Page<WarehouseReceiptDetail> page(WarehouseReceiptDetailPageParam warehouseReceiptDetailPageParam) {
        QueryWrapper<WarehouseReceiptDetail> queryWrapper = new QueryWrapper<WarehouseReceiptDetail>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(warehouseReceiptDetailPageParam.getBillId())) {
            queryWrapper.lambda().like(WarehouseReceiptDetail::getBillId, warehouseReceiptDetailPageParam.getBillId());
        }
        if(ObjectUtil.isAllNotEmpty(warehouseReceiptDetailPageParam.getSortField(), warehouseReceiptDetailPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(warehouseReceiptDetailPageParam.getSortOrder());
            queryWrapper.orderBy(true, warehouseReceiptDetailPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(warehouseReceiptDetailPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(WarehouseReceiptDetail::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(WarehouseReceiptDetailAddParam warehouseReceiptDetailAddParam) {
        WarehouseReceiptDetail warehouseReceiptDetail = BeanUtil.toBean(warehouseReceiptDetailAddParam, WarehouseReceiptDetail.class);
        this.save(warehouseReceiptDetail);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(WarehouseReceiptDetailEditParam warehouseReceiptDetailEditParam) {
        WarehouseReceiptDetail warehouseReceiptDetail = this.queryEntity(warehouseReceiptDetailEditParam.getId());
        BeanUtil.copyProperties(warehouseReceiptDetailEditParam, warehouseReceiptDetail);
        this.updateById(warehouseReceiptDetail);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<WarehouseReceiptDetailIdParam> warehouseReceiptDetailIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(warehouseReceiptDetailIdParamList, WarehouseReceiptDetailIdParam::getId));
    }

    @Override
    public WarehouseReceiptDetail detail(WarehouseReceiptDetailIdParam warehouseReceiptDetailIdParam) {
        return this.queryEntity(warehouseReceiptDetailIdParam.getId());
    }

    @Override
    public WarehouseReceiptDetail queryEntity(String id) {
        WarehouseReceiptDetail warehouseReceiptDetail = this.getById(id);
        if(ObjectUtil.isEmpty(warehouseReceiptDetail)) {
            throw new CommonException("入库单明细表不存在，id值为：{}", id);
        }
        return warehouseReceiptDetail;
    }

    @Override
    public List<WarehouseReceiptDetail> getListByBillId(String billid) {
        return this.list(new QueryWrapper<WarehouseReceiptDetail>().lambda().eq(WarehouseReceiptDetail::getBillId, billid));
    }
}
