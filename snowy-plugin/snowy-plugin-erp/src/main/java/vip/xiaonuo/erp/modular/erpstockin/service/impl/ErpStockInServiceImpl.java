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
package vip.xiaonuo.erp.modular.erpstockin.service.impl;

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
import vip.xiaonuo.erp.modular.erpstockin.entity.ErpStockIn;
import vip.xiaonuo.erp.modular.erpstockin.mapper.ErpStockInMapper;
import vip.xiaonuo.erp.modular.erpstockin.param.ErpStockInAddParam;
import vip.xiaonuo.erp.modular.erpstockin.param.ErpStockInEditParam;
import vip.xiaonuo.erp.modular.erpstockin.param.ErpStockInIdParam;
import vip.xiaonuo.erp.modular.erpstockin.param.ErpStockInPageParam;
import vip.xiaonuo.erp.modular.erpstockin.service.ErpStockInService;

import java.util.List;

/**
 * ERP其他入库单表Service接口实现类
 *
 * @author zhangp
 * @date  2025/04/28 17:51
 **/
@Service
public class ErpStockInServiceImpl extends ServiceImpl<ErpStockInMapper, ErpStockIn> implements ErpStockInService {


    @Override
    public Page<ErpStockIn> page(ErpStockInPageParam erpStockInPageParam) {
        QueryWrapper<ErpStockIn> queryWrapper = new QueryWrapper<ErpStockIn>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(erpStockInPageParam.getNumber())) {
            queryWrapper.lambda().eq(ErpStockIn::getNumber, erpStockInPageParam.getNumber());
        }
        if(ObjectUtil.isAllNotEmpty(erpStockInPageParam.getSortField(), erpStockInPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(erpStockInPageParam.getSortOrder());
            queryWrapper.orderBy(true, erpStockInPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(erpStockInPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ErpStockIn::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ErpStockInAddParam erpStockInAddParam) {
        ErpStockIn erpStockIn = BeanUtil.toBean(erpStockInAddParam, ErpStockIn.class);
        this.save(erpStockIn);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ErpStockInEditParam erpStockInEditParam) {
        ErpStockIn erpStockIn = this.queryEntity(erpStockInEditParam.getId());
        BeanUtil.copyProperties(erpStockInEditParam, erpStockIn);
        this.updateById(erpStockIn);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ErpStockInIdParam> erpStockInIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(erpStockInIdParamList, ErpStockInIdParam::getId));
    }

    @Override
    public ErpStockIn detail(ErpStockInIdParam erpStockInIdParam) {
        return this.queryEntity(erpStockInIdParam.getId());
    }

    @Override
    public ErpStockIn queryEntity(String id) {
        ErpStockIn erpStockIn = this.getById(id);
        if(ObjectUtil.isEmpty(erpStockIn)) {
            throw new CommonException("ERP其他入库单表不存在，id值为：{}", id);
        }
        return erpStockIn;
    }

}
