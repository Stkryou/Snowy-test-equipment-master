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
package vip.xiaonuo.mes.modular.supplier.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.api.BizAutoinsApi;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.mes.modular.supplier.entity.WmsSupplier;
import vip.xiaonuo.mes.modular.supplier.mapper.WmsSupplierMapper;
import vip.xiaonuo.mes.modular.supplier.param.WmsSupplierAddParam;
import vip.xiaonuo.mes.modular.supplier.param.WmsSupplierEditParam;
import vip.xiaonuo.mes.modular.supplier.param.WmsSupplierIdParam;
import vip.xiaonuo.mes.modular.supplier.param.WmsSupplierPageParam;
import vip.xiaonuo.mes.modular.supplier.service.WmsSupplierService;

import java.util.List;

/**
 * 仓库管理-供应商Service接口实现类
 *
 * @author yong
 * @date  2025/02/21 13:59
 **/
@Service
public class WmsSupplierServiceImpl extends ServiceImpl<WmsSupplierMapper, WmsSupplier> implements WmsSupplierService {
    @Resource
    BizAutoinsApi bizAutoinsApi;

    @Override
    public Page<WmsSupplier> page(WmsSupplierPageParam wmsSupplierPageParam) {
        QueryWrapper<WmsSupplier> queryWrapper = new QueryWrapper<WmsSupplier>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(wmsSupplierPageParam.getSupplierCode())) {
            queryWrapper.lambda().like(WmsSupplier::getSupplierCode, wmsSupplierPageParam.getSupplierCode());
        }
        if(ObjectUtil.isNotEmpty(wmsSupplierPageParam.getSupplierName())) {
            queryWrapper.lambda().like(WmsSupplier::getSupplierName, wmsSupplierPageParam.getSupplierName());
        }
        if(ObjectUtil.isNotEmpty(wmsSupplierPageParam.getSupplierSmartphone())) {
            queryWrapper.lambda().like(WmsSupplier::getSupplierSmartphone, wmsSupplierPageParam.getSupplierSmartphone());
        }
        if(ObjectUtil.isNotEmpty(wmsSupplierPageParam.getEnabled())) {
            queryWrapper.lambda().eq(WmsSupplier::getEnabled, wmsSupplierPageParam.getEnabled());
        }
        if(ObjectUtil.isAllNotEmpty(wmsSupplierPageParam.getSortField(), wmsSupplierPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(wmsSupplierPageParam.getSortOrder());
            queryWrapper.orderBy(true, wmsSupplierPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(wmsSupplierPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(WmsSupplier::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(WmsSupplierAddParam wmsSupplierAddParam) {
        WmsSupplier wmsSupplier = BeanUtil.toBean(wmsSupplierAddParam, WmsSupplier.class);
        wmsSupplier.setSupplierCode(bizAutoinsApi.getAutoIns("SU", false));
        this.save(wmsSupplier);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(WmsSupplierEditParam wmsSupplierEditParam) {
        WmsSupplier wmsSupplier = this.queryEntity(wmsSupplierEditParam.getId());
        BeanUtil.copyProperties(wmsSupplierEditParam, wmsSupplier);
        this.updateById(wmsSupplier);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<WmsSupplierIdParam> wmsSupplierIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(wmsSupplierIdParamList, WmsSupplierIdParam::getId));
    }

    @Override
    public WmsSupplier detail(WmsSupplierIdParam wmsSupplierIdParam) {
        return this.queryEntity(wmsSupplierIdParam.getId());
    }

    @Override
    public WmsSupplier queryEntity(String id) {
        WmsSupplier wmsSupplier = this.getById(id);
        if(ObjectUtil.isEmpty(wmsSupplier)) {
            throw new CommonException("仓库管理-供应商不存在，id值为：{}", id);
        }
        return wmsSupplier;
    }

    @Override
    public List<WmsSupplier> list(){
        return this.list(new QueryWrapper<>(WmsSupplier.class).lambda().eq(WmsSupplier::getEnabled, true));
    }
}
