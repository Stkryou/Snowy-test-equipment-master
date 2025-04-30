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
package vip.xiaonuo.erp.modular.erpsalereturn.service.impl;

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
import vip.xiaonuo.erp.modular.erpsalereturn.entity.ErpSaleReturn;
import vip.xiaonuo.erp.modular.erpsalereturn.mapper.ErpSaleReturnMapper;
import vip.xiaonuo.erp.modular.erpsalereturn.param.ErpSaleReturnAddParam;
import vip.xiaonuo.erp.modular.erpsalereturn.param.ErpSaleReturnEditParam;
import vip.xiaonuo.erp.modular.erpsalereturn.param.ErpSaleReturnIdParam;
import vip.xiaonuo.erp.modular.erpsalereturn.param.ErpSaleReturnPageParam;
import vip.xiaonuo.erp.modular.erpsalereturn.service.ErpSaleReturnService;

import java.util.List;

/**
 * ERP销售退货表Service接口实现类
 *
 * @author zhangp
 * @date  2025/04/28 17:48
 **/
@Service
public class ErpSaleReturnServiceImpl extends ServiceImpl<ErpSaleReturnMapper, ErpSaleReturn> implements ErpSaleReturnService {


    @Override
    public Page<ErpSaleReturn> page(ErpSaleReturnPageParam erpSaleReturnPageParam) {
        QueryWrapper<ErpSaleReturn> queryWrapper = new QueryWrapper<ErpSaleReturn>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(erpSaleReturnPageParam.getNumber())) {
            queryWrapper.lambda().eq(ErpSaleReturn::getNumber, erpSaleReturnPageParam.getNumber());
        }
        if(ObjectUtil.isAllNotEmpty(erpSaleReturnPageParam.getSortField(), erpSaleReturnPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(erpSaleReturnPageParam.getSortOrder());
            queryWrapper.orderBy(true, erpSaleReturnPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(erpSaleReturnPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ErpSaleReturn::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ErpSaleReturnAddParam erpSaleReturnAddParam) {
        ErpSaleReturn erpSaleReturn = BeanUtil.toBean(erpSaleReturnAddParam, ErpSaleReturn.class);
        this.save(erpSaleReturn);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ErpSaleReturnEditParam erpSaleReturnEditParam) {
        ErpSaleReturn erpSaleReturn = this.queryEntity(erpSaleReturnEditParam.getId());
        BeanUtil.copyProperties(erpSaleReturnEditParam, erpSaleReturn);
        this.updateById(erpSaleReturn);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ErpSaleReturnIdParam> erpSaleReturnIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(erpSaleReturnIdParamList, ErpSaleReturnIdParam::getId));
    }

    @Override
    public ErpSaleReturn detail(ErpSaleReturnIdParam erpSaleReturnIdParam) {
        return this.queryEntity(erpSaleReturnIdParam.getId());
    }

    @Override
    public ErpSaleReturn queryEntity(String id) {
        ErpSaleReturn erpSaleReturn = this.getById(id);
        if(ObjectUtil.isEmpty(erpSaleReturn)) {
            throw new CommonException("ERP销售退货表不存在，id值为：{}", id);
        }
        return erpSaleReturn;
    }

}
