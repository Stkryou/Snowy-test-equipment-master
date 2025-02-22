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
package vip.xiaonuo.wms.modular.outwardreceipt.service.impl;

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
import vip.xiaonuo.wms.modular.outwardreceipt.entity.WmsOutwardReceipt;
import vip.xiaonuo.wms.modular.outwardreceipt.mapper.WmsOutwardReceiptMapper;
import vip.xiaonuo.wms.modular.outwardreceipt.param.WmsOutwardReceiptAddParam;
import vip.xiaonuo.wms.modular.outwardreceipt.param.WmsOutwardReceiptEditParam;
import vip.xiaonuo.wms.modular.outwardreceipt.param.WmsOutwardReceiptIdParam;
import vip.xiaonuo.wms.modular.outwardreceipt.param.WmsOutwardReceiptPageParam;
import vip.xiaonuo.wms.modular.outwardreceipt.service.WmsOutwardReceiptService;

import java.util.List;

/**
 * 仓库管理-出库单Service接口实现类
 *
 * @author qf
 * @date  2025/02/22 09:35
 **/
@Service
public class WmsOutwardReceiptServiceImpl extends ServiceImpl<WmsOutwardReceiptMapper, WmsOutwardReceipt> implements WmsOutwardReceiptService {


    @Override
    public Page<WmsOutwardReceipt> page(WmsOutwardReceiptPageParam wmsOutwardReceiptPageParam) {
        QueryWrapper<WmsOutwardReceipt> queryWrapper = new QueryWrapper<WmsOutwardReceipt>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(wmsOutwardReceiptPageParam.getBillId())) {
            queryWrapper.lambda().like(WmsOutwardReceipt::getBillId, wmsOutwardReceiptPageParam.getBillId());
        }
        if(ObjectUtil.isNotEmpty(wmsOutwardReceiptPageParam.getCustomerId())) {
            queryWrapper.lambda().eq(WmsOutwardReceipt::getCustomerId, wmsOutwardReceiptPageParam.getCustomerId());
        }
        if(ObjectUtil.isNotEmpty(wmsOutwardReceiptPageParam.getBillType())) {
            queryWrapper.lambda().eq(WmsOutwardReceipt::getBillType, wmsOutwardReceiptPageParam.getBillType());
        }
        if(ObjectUtil.isNotEmpty(wmsOutwardReceiptPageParam.getStartBillDate()) && ObjectUtil.isNotEmpty(wmsOutwardReceiptPageParam.getEndBillDate())) {
            queryWrapper.lambda().between(WmsOutwardReceipt::getBillDate, wmsOutwardReceiptPageParam.getStartBillDate(), wmsOutwardReceiptPageParam.getEndBillDate());
        }
        if(ObjectUtil.isAllNotEmpty(wmsOutwardReceiptPageParam.getSortField(), wmsOutwardReceiptPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(wmsOutwardReceiptPageParam.getSortOrder());
            queryWrapper.orderBy(true, wmsOutwardReceiptPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(wmsOutwardReceiptPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(WmsOutwardReceipt::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(WmsOutwardReceiptAddParam wmsOutwardReceiptAddParam) {
        WmsOutwardReceipt wmsOutwardReceipt = BeanUtil.toBean(wmsOutwardReceiptAddParam, WmsOutwardReceipt.class);
        this.save(wmsOutwardReceipt);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(WmsOutwardReceiptEditParam wmsOutwardReceiptEditParam) {
        WmsOutwardReceipt wmsOutwardReceipt = this.queryEntity(wmsOutwardReceiptEditParam.getId());
        BeanUtil.copyProperties(wmsOutwardReceiptEditParam, wmsOutwardReceipt);
        this.updateById(wmsOutwardReceipt);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<WmsOutwardReceiptIdParam> wmsOutwardReceiptIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(wmsOutwardReceiptIdParamList, WmsOutwardReceiptIdParam::getId));
    }

    @Override
    public WmsOutwardReceipt detail(WmsOutwardReceiptIdParam wmsOutwardReceiptIdParam) {
        return this.queryEntity(wmsOutwardReceiptIdParam.getId());
    }

    @Override
    public WmsOutwardReceipt queryEntity(String id) {
        WmsOutwardReceipt wmsOutwardReceipt = this.getById(id);
        if(ObjectUtil.isEmpty(wmsOutwardReceipt)) {
            throw new CommonException("仓库管理-出库单不存在，id值为：{}", id);
        }
        return wmsOutwardReceipt;
    }

}
