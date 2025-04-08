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
package vip.xiaonuo.mes.modular.wmspchorderdetail.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.mes.modular.wmspchorderdetail.entity.WmsPchOrderDetail;
import vip.xiaonuo.mes.modular.wmspchorderdetail.mapper.WmsPchOrderDetailMapper;
import vip.xiaonuo.mes.modular.wmspchorderdetail.param.WmsPchOrderDetailAddParam;
import vip.xiaonuo.mes.modular.wmspchorderdetail.param.WmsPchOrderDetailEditParam;
import vip.xiaonuo.mes.modular.wmspchorderdetail.param.WmsPchOrderDetailIdParam;
import vip.xiaonuo.mes.modular.wmspchorderdetail.param.WmsPchOrderDetailPageParam;
import vip.xiaonuo.mes.modular.wmspchorderdetail.service.WmsPchOrderDetailService;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 采购订单明细Service接口实现类
 *
 * @author yong
 * @date  2025/04/07 18:39
 **/
@Service
public class WmsPchOrderDetailServiceImpl extends ServiceImpl<WmsPchOrderDetailMapper, WmsPchOrderDetail> implements WmsPchOrderDetailService {


    @Override
    public Page<WmsPchOrderDetail> page(WmsPchOrderDetailPageParam wmsPchOrderDetailPageParam) {
        QueryWrapper<WmsPchOrderDetail> queryWrapper = new QueryWrapper<WmsPchOrderDetail>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(wmsPchOrderDetailPageParam.getOrderId())) {
            queryWrapper.lambda().like(WmsPchOrderDetail::getOrderId, wmsPchOrderDetailPageParam.getOrderId());
        }
        if(ObjectUtil.isNotEmpty(wmsPchOrderDetailPageParam.getMaterialId())) {
            queryWrapper.lambda().like(WmsPchOrderDetail::getMaterialId, wmsPchOrderDetailPageParam.getMaterialId());
        }
        if(ObjectUtil.isAllNotEmpty(wmsPchOrderDetailPageParam.getSortField(), wmsPchOrderDetailPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(wmsPchOrderDetailPageParam.getSortOrder());
            queryWrapper.orderBy(true, wmsPchOrderDetailPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(wmsPchOrderDetailPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(WmsPchOrderDetail::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(WmsPchOrderDetailAddParam wmsPchOrderDetailAddParam) {
        WmsPchOrderDetail wmsPchOrderDetail = BeanUtil.toBean(wmsPchOrderDetailAddParam, WmsPchOrderDetail.class);
        this.save(wmsPchOrderDetail);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(WmsPchOrderDetailEditParam wmsPchOrderDetailEditParam) {
        WmsPchOrderDetail wmsPchOrderDetail = this.queryEntity(wmsPchOrderDetailEditParam.getId());
        BeanUtil.copyProperties(wmsPchOrderDetailEditParam, wmsPchOrderDetail);
        this.updateById(wmsPchOrderDetail);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<WmsPchOrderDetailIdParam> wmsPchOrderDetailIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(wmsPchOrderDetailIdParamList, WmsPchOrderDetailIdParam::getId));
    }

    @Override
    public WmsPchOrderDetail detail(WmsPchOrderDetailIdParam wmsPchOrderDetailIdParam) {
        return this.queryEntity(wmsPchOrderDetailIdParam.getId());
    }

    @Override
    public WmsPchOrderDetail queryEntity(String id) {
        WmsPchOrderDetail wmsPchOrderDetail = this.getById(id);
        if(ObjectUtil.isEmpty(wmsPchOrderDetail)) {
            throw new CommonException("采购订单明细不存在，id值为：{}", id);
        }
        return wmsPchOrderDetail;
    }

    @Override
    public List<WmsPchOrderDetail> getDetailByOrderId(String orderId) {
        LambdaQueryWrapper<WmsPchOrderDetail> queryWrapper = new QueryWrapper<WmsPchOrderDetail>().lambda().eq(WmsPchOrderDetail::getOrderId, orderId);
        return this.list(queryWrapper).stream().filter(x-> NumberUtil.compare(x.getQty(),x.getReceivedQty()) > 0).collect(Collectors.toList());
    }
}
