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
package vip.xiaonuo.wms.modular.outwardreceiptdetail.service.impl;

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
import vip.xiaonuo.wms.modular.outwardreceiptdetail.entity.OutwardReceiptDetail;
import vip.xiaonuo.wms.modular.outwardreceiptdetail.mapper.OutwardReceiptDetailMapper;
import vip.xiaonuo.wms.modular.outwardreceiptdetail.param.OutwardReceiptDetailAddParam;
import vip.xiaonuo.wms.modular.outwardreceiptdetail.param.OutwardReceiptDetailEditParam;
import vip.xiaonuo.wms.modular.outwardreceiptdetail.param.OutwardReceiptDetailIdParam;
import vip.xiaonuo.wms.modular.outwardreceiptdetail.param.OutwardReceiptDetailPageParam;
import vip.xiaonuo.wms.modular.outwardreceiptdetail.service.OutwardReceiptDetailService;
import vip.xiaonuo.wms.modular.warehousereceiptdetail.entity.WarehouseReceiptDetail;

import java.util.List;

/**
 * 出库单明细Service接口实现类
 *
 * @author yong
 * @date  2025/02/22 16:01
 **/
@Service
public class OutwardReceiptDetailServiceImpl extends ServiceImpl<OutwardReceiptDetailMapper, OutwardReceiptDetail> implements OutwardReceiptDetailService {


    @Override
    public Page<OutwardReceiptDetail> page(OutwardReceiptDetailPageParam outwardReceiptDetailPageParam) {
        QueryWrapper<OutwardReceiptDetail> queryWrapper = new QueryWrapper<OutwardReceiptDetail>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(outwardReceiptDetailPageParam.getBillId())) {
            queryWrapper.lambda().like(OutwardReceiptDetail::getBillId, outwardReceiptDetailPageParam.getBillId());
        }
        if(ObjectUtil.isAllNotEmpty(outwardReceiptDetailPageParam.getSortField(), outwardReceiptDetailPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(outwardReceiptDetailPageParam.getSortOrder());
            queryWrapper.orderBy(true, outwardReceiptDetailPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(outwardReceiptDetailPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(OutwardReceiptDetail::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(OutwardReceiptDetailAddParam outwardReceiptDetailAddParam) {
        OutwardReceiptDetail outwardReceiptDetail = BeanUtil.toBean(outwardReceiptDetailAddParam, OutwardReceiptDetail.class);
        this.save(outwardReceiptDetail);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(OutwardReceiptDetailEditParam outwardReceiptDetailEditParam) {
        OutwardReceiptDetail outwardReceiptDetail = this.queryEntity(outwardReceiptDetailEditParam.getId());
        BeanUtil.copyProperties(outwardReceiptDetailEditParam, outwardReceiptDetail);
        this.updateById(outwardReceiptDetail);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<OutwardReceiptDetailIdParam> outwardReceiptDetailIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(outwardReceiptDetailIdParamList, OutwardReceiptDetailIdParam::getId));

    }

    @Override
    public OutwardReceiptDetail detail(OutwardReceiptDetailIdParam outwardReceiptDetailIdParam) {
        return this.queryEntity(outwardReceiptDetailIdParam.getId());
    }

    @Override
    public OutwardReceiptDetail queryEntity(String id) {
        OutwardReceiptDetail outwardReceiptDetail = this.getById(id);
        if(ObjectUtil.isEmpty(outwardReceiptDetail)) {
            throw new CommonException("出库单明细不存在，id值为：{}", id);
        }
        return outwardReceiptDetail;
    }

    @Override
    public List<OutwardReceiptDetail> getListByBillId(String billId) {
        return this.list(new QueryWrapper<OutwardReceiptDetail>().lambda().eq(OutwardReceiptDetail::getBillId, billId));
    }
}
