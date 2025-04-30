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
package vip.xiaonuo.erp.modular.erppurchasereturn.service.impl;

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
import vip.xiaonuo.erp.modular.erppurchasereturn.entity.ErpPurchaseReturn;
import vip.xiaonuo.erp.modular.erppurchasereturn.mapper.ErpPurchaseReturnMapper;
import vip.xiaonuo.erp.modular.erppurchasereturn.param.ErpPurchaseReturnAddParam;
import vip.xiaonuo.erp.modular.erppurchasereturn.param.ErpPurchaseReturnEditParam;
import vip.xiaonuo.erp.modular.erppurchasereturn.param.ErpPurchaseReturnIdParam;
import vip.xiaonuo.erp.modular.erppurchasereturn.param.ErpPurchaseReturnPageParam;
import vip.xiaonuo.erp.modular.erppurchasereturn.service.ErpPurchaseReturnService;

import java.util.List;

/**
 * ERP采购退货表Service接口实现类
 *
 * @author zhangp
 * @date  2025/04/28 17:45
 **/
@Service
public class ErpPurchaseReturnServiceImpl extends ServiceImpl<ErpPurchaseReturnMapper, ErpPurchaseReturn> implements ErpPurchaseReturnService {


    @Override
    public Page<ErpPurchaseReturn> page(ErpPurchaseReturnPageParam erpPurchaseReturnPageParam) {
        QueryWrapper<ErpPurchaseReturn> queryWrapper = new QueryWrapper<ErpPurchaseReturn>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(erpPurchaseReturnPageParam.getSupplieroId())) {
            queryWrapper.lambda().eq(ErpPurchaseReturn::getSupplieroId, erpPurchaseReturnPageParam.getSupplieroId());
        }
        if(ObjectUtil.isNotEmpty(erpPurchaseReturnPageParam.getNubmer())) {
            queryWrapper.lambda().eq(ErpPurchaseReturn::getNubmer, erpPurchaseReturnPageParam.getNubmer());
        }
        if(ObjectUtil.isAllNotEmpty(erpPurchaseReturnPageParam.getSortField(), erpPurchaseReturnPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(erpPurchaseReturnPageParam.getSortOrder());
            queryWrapper.orderBy(true, erpPurchaseReturnPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(erpPurchaseReturnPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ErpPurchaseReturn::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ErpPurchaseReturnAddParam erpPurchaseReturnAddParam) {
        ErpPurchaseReturn erpPurchaseReturn = BeanUtil.toBean(erpPurchaseReturnAddParam, ErpPurchaseReturn.class);
        this.save(erpPurchaseReturn);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ErpPurchaseReturnEditParam erpPurchaseReturnEditParam) {
        ErpPurchaseReturn erpPurchaseReturn = this.queryEntity(erpPurchaseReturnEditParam.getId());
        BeanUtil.copyProperties(erpPurchaseReturnEditParam, erpPurchaseReturn);
        this.updateById(erpPurchaseReturn);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ErpPurchaseReturnIdParam> erpPurchaseReturnIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(erpPurchaseReturnIdParamList, ErpPurchaseReturnIdParam::getId));
    }

    @Override
    public ErpPurchaseReturn detail(ErpPurchaseReturnIdParam erpPurchaseReturnIdParam) {
        return this.queryEntity(erpPurchaseReturnIdParam.getId());
    }

    @Override
    public ErpPurchaseReturn queryEntity(String id) {
        ErpPurchaseReturn erpPurchaseReturn = this.getById(id);
        if(ObjectUtil.isEmpty(erpPurchaseReturn)) {
            throw new CommonException("ERP采购退货表不存在，id值为：{}", id);
        }
        return erpPurchaseReturn;
    }

}
