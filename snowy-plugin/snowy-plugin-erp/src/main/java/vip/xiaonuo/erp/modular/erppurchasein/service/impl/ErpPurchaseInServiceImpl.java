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
package vip.xiaonuo.erp.modular.erppurchasein.service.impl;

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
import vip.xiaonuo.erp.modular.erppurchasein.entity.ErpPurchaseIn;
import vip.xiaonuo.erp.modular.erppurchasein.mapper.ErpPurchaseInMapper;
import vip.xiaonuo.erp.modular.erppurchasein.param.ErpPurchaseInAddParam;
import vip.xiaonuo.erp.modular.erppurchasein.param.ErpPurchaseInEditParam;
import vip.xiaonuo.erp.modular.erppurchasein.param.ErpPurchaseInIdParam;
import vip.xiaonuo.erp.modular.erppurchasein.param.ErpPurchaseInPageParam;
import vip.xiaonuo.erp.modular.erppurchasein.service.ErpPurchaseInService;

import java.util.List;

/**
 * ERP采购入库表Service接口实现类
 *
 * @author zhangp
 * @date  2025/04/28 17:41
 **/
@Service
public class ErpPurchaseInServiceImpl extends ServiceImpl<ErpPurchaseInMapper, ErpPurchaseIn> implements ErpPurchaseInService {


    @Override
    public Page<ErpPurchaseIn> page(ErpPurchaseInPageParam erpPurchaseInPageParam) {
        QueryWrapper<ErpPurchaseIn> queryWrapper = new QueryWrapper<ErpPurchaseIn>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(erpPurchaseInPageParam.getNumber())) {
            queryWrapper.lambda().eq(ErpPurchaseIn::getNumber, erpPurchaseInPageParam.getNumber());
        }
        if(ObjectUtil.isAllNotEmpty(erpPurchaseInPageParam.getSortField(), erpPurchaseInPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(erpPurchaseInPageParam.getSortOrder());
            queryWrapper.orderBy(true, erpPurchaseInPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(erpPurchaseInPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ErpPurchaseIn::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ErpPurchaseInAddParam erpPurchaseInAddParam) {
        ErpPurchaseIn erpPurchaseIn = BeanUtil.toBean(erpPurchaseInAddParam, ErpPurchaseIn.class);
        this.save(erpPurchaseIn);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ErpPurchaseInEditParam erpPurchaseInEditParam) {
        ErpPurchaseIn erpPurchaseIn = this.queryEntity(erpPurchaseInEditParam.getId());
        BeanUtil.copyProperties(erpPurchaseInEditParam, erpPurchaseIn);
        this.updateById(erpPurchaseIn);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ErpPurchaseInIdParam> erpPurchaseInIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(erpPurchaseInIdParamList, ErpPurchaseInIdParam::getId));
    }

    @Override
    public ErpPurchaseIn detail(ErpPurchaseInIdParam erpPurchaseInIdParam) {
        return this.queryEntity(erpPurchaseInIdParam.getId());
    }

    @Override
    public ErpPurchaseIn queryEntity(String id) {
        ErpPurchaseIn erpPurchaseIn = this.getById(id);
        if(ObjectUtil.isEmpty(erpPurchaseIn)) {
            throw new CommonException("ERP采购入库表不存在，id值为：{}", id);
        }
        return erpPurchaseIn;
    }

}
