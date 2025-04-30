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
package vip.xiaonuo.erp.modular.erpproductproductorder.service.impl;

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
import vip.xiaonuo.erp.modular.erpproductproductorder.entity.ErpProductProductOrder;
import vip.xiaonuo.erp.modular.erpproductproductorder.mapper.ErpProductProductOrderMapper;
import vip.xiaonuo.erp.modular.erpproductproductorder.param.ErpProductProductOrderAddParam;
import vip.xiaonuo.erp.modular.erpproductproductorder.param.ErpProductProductOrderEditParam;
import vip.xiaonuo.erp.modular.erpproductproductorder.param.ErpProductProductOrderIdParam;
import vip.xiaonuo.erp.modular.erpproductproductorder.param.ErpProductProductOrderPageParam;
import vip.xiaonuo.erp.modular.erpproductproductorder.service.ErpProductProductOrderService;

import java.util.List;

/**
 * EPR生产管理生产工单表Service接口实现类
 *
 * @author zhangp
 * @date  2025/04/28 17:37
 **/
@Service
public class ErpProductProductOrderServiceImpl extends ServiceImpl<ErpProductProductOrderMapper, ErpProductProductOrder> implements ErpProductProductOrderService {


    @Override
    public Page<ErpProductProductOrder> page(ErpProductProductOrderPageParam erpProductProductOrderPageParam) {
        QueryWrapper<ErpProductProductOrder> queryWrapper = new QueryWrapper<ErpProductProductOrder>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(erpProductProductOrderPageParam.getWorkOrderNumber())) {
            queryWrapper.lambda().eq(ErpProductProductOrder::getWorkOrderNumber, erpProductProductOrderPageParam.getWorkOrderNumber());
        }
        if(ObjectUtil.isNotEmpty(erpProductProductOrderPageParam.getWorkOrderName())) {
            queryWrapper.lambda().like(ErpProductProductOrder::getWorkOrderName, erpProductProductOrderPageParam.getWorkOrderName());
        }
        if(ObjectUtil.isNotEmpty(erpProductProductOrderPageParam.getState())) {
            queryWrapper.lambda().eq(ErpProductProductOrder::getState, erpProductProductOrderPageParam.getState());
        }
        if(ObjectUtil.isAllNotEmpty(erpProductProductOrderPageParam.getSortField(), erpProductProductOrderPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(erpProductProductOrderPageParam.getSortOrder());
            queryWrapper.orderBy(true, erpProductProductOrderPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(erpProductProductOrderPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ErpProductProductOrder::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ErpProductProductOrderAddParam erpProductProductOrderAddParam) {
        ErpProductProductOrder erpProductProductOrder = BeanUtil.toBean(erpProductProductOrderAddParam, ErpProductProductOrder.class);
        this.save(erpProductProductOrder);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ErpProductProductOrderEditParam erpProductProductOrderEditParam) {
        ErpProductProductOrder erpProductProductOrder = this.queryEntity(erpProductProductOrderEditParam.getId());
        BeanUtil.copyProperties(erpProductProductOrderEditParam, erpProductProductOrder);
        this.updateById(erpProductProductOrder);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ErpProductProductOrderIdParam> erpProductProductOrderIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(erpProductProductOrderIdParamList, ErpProductProductOrderIdParam::getId));
    }

    @Override
    public ErpProductProductOrder detail(ErpProductProductOrderIdParam erpProductProductOrderIdParam) {
        return this.queryEntity(erpProductProductOrderIdParam.getId());
    }

    @Override
    public ErpProductProductOrder queryEntity(String id) {
        ErpProductProductOrder erpProductProductOrder = this.getById(id);
        if(ObjectUtil.isEmpty(erpProductProductOrder)) {
            throw new CommonException("EPR生产管理生产工单表不存在，id值为：{}", id);
        }
        return erpProductProductOrder;
    }

}
