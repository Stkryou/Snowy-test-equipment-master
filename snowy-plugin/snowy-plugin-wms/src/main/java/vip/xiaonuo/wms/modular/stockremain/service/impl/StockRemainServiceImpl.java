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
package vip.xiaonuo.wms.modular.stockremain.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.apache.http.cookie.SM;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.wms.modular.smaterial.entity.WmsMaterial;
import vip.xiaonuo.wms.modular.stockremain.entity.StockRemain;
import vip.xiaonuo.wms.modular.stockremain.mapper.StockRemainMapper;
import vip.xiaonuo.wms.modular.stockremain.param.StockRemainAddParam;
import vip.xiaonuo.wms.modular.stockremain.param.StockRemainEditParam;
import vip.xiaonuo.wms.modular.stockremain.param.StockRemainIdParam;
import vip.xiaonuo.wms.modular.stockremain.param.StockRemainPageParam;
import vip.xiaonuo.wms.modular.stockremain.service.StockRemainService;

import java.util.List;

/**
 * 库存表Service接口实现类
 *
 * @author yong
 * @date  2025/02/22 20:20
 **/
@Service
public class StockRemainServiceImpl extends ServiceImpl<StockRemainMapper, StockRemain> implements StockRemainService {


    @Override
    public Page<StockRemain> page(StockRemainPageParam stockRemainPageParam) {
        QueryWrapper<StockRemain> queryWrapper = new QueryWrapper<StockRemain>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(stockRemainPageParam.getMaterialId())) {
            queryWrapper.lambda().like(StockRemain::getMaterialId, stockRemainPageParam.getMaterialId());
        }
        if(ObjectUtil.isNotEmpty(stockRemainPageParam.getBillId())) {
            queryWrapper.lambda().like(StockRemain::getBillId, stockRemainPageParam.getBillId());
        }
        if(ObjectUtil.isNotEmpty(stockRemainPageParam.getSupplierId())) {
            queryWrapper.lambda().like(StockRemain::getSupplierId, stockRemainPageParam.getSupplierId());
        }

        if(ObjectUtil.isNotEmpty(stockRemainPageParam.getMaterialName())) {
            queryWrapper.and(i -> i.apply("EXISTS (SELECT 1 FROM BIZ_WMS_MATERIAL M WHERE M.ID = BIZ_STOCK_REMAIN.MATERIAL_ID AND M.MATERIAL_NAME LIKE '%"
                    + stockRemainPageParam.getMaterialName().trim()+ "%' )"));
        }
        if(ObjectUtil.isAllNotEmpty(stockRemainPageParam.getSortField(), stockRemainPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(stockRemainPageParam.getSortOrder());
            queryWrapper.orderBy(true, stockRemainPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(stockRemainPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(StockRemain::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(StockRemainAddParam stockRemainAddParam) {
        StockRemain stockRemain = BeanUtil.toBean(stockRemainAddParam, StockRemain.class);
        this.save(stockRemain);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(StockRemainEditParam stockRemainEditParam) {
        StockRemain stockRemain = this.queryEntity(stockRemainEditParam.getId());
        BeanUtil.copyProperties(stockRemainEditParam, stockRemain);
        this.updateById(stockRemain);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<StockRemainIdParam> stockRemainIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(stockRemainIdParamList, StockRemainIdParam::getId));
    }

    @Override
    public StockRemain detail(StockRemainIdParam stockRemainIdParam) {
        return this.queryEntity(stockRemainIdParam.getId());
    }

    @Override
    public StockRemain queryEntity(String id) {
        StockRemain stockRemain = this.getById(id);
        if(ObjectUtil.isEmpty(stockRemain)) {
            throw new CommonException("库存表不存在，id值为：{}", id);
        }
        return stockRemain;
    }

    @Override
    public Boolean updateStockRemain(String materialId, Integer qty) {
        List<StockRemain> list = this.list(new QueryWrapper<StockRemain>().lambda().in(StockRemain::getMaterialId, materialId).orderByAsc(StockRemain::getCreateTime));
        if(CollUtil.isEmpty(list)) return false;
        int sum = list.stream().mapToInt(StockRemain::getQty).sum();
        if(sum < qty) return false;

        Integer temp = qty;
        for(StockRemain r : list) {
            if (temp <= 0 ) break;
            if(temp - r.getQty() >=0){
                temp -= r.getQty();
                r.setQty(0);
                this.removeById(r.getId());
            }else{
                r.setQty(r.getQty() - temp);
                temp = 0;
                this.updateById(r);
            }
        }
        return true;
    }

    @Override
    public Boolean updateStockRemainById(String stockRemainId, Integer qty) {
        StockRemain stockRemain = this.queryEntity(stockRemainId);
        if(stockRemain == null || stockRemain.getQty() < qty) return false;
        stockRemain.setQty(stockRemain.getQty() - qty);
        if(stockRemain.getQty() == 0){
            this.removeById(stockRemain.getId());
            return true;
        }
        this.updateById(stockRemain);
        return true;
    }
}
