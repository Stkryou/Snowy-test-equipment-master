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
package vip.xiaonuo.erp.modular.erpstockmove.service.impl;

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
import vip.xiaonuo.erp.modular.erpstockmove.entity.ErpStockMove;
import vip.xiaonuo.erp.modular.erpstockmove.mapper.ErpStockMoveMapper;
import vip.xiaonuo.erp.modular.erpstockmove.param.ErpStockMoveAddParam;
import vip.xiaonuo.erp.modular.erpstockmove.param.ErpStockMoveEditParam;
import vip.xiaonuo.erp.modular.erpstockmove.param.ErpStockMoveIdParam;
import vip.xiaonuo.erp.modular.erpstockmove.param.ErpStockMovePageParam;
import vip.xiaonuo.erp.modular.erpstockmove.service.ErpStockMoveService;

import java.util.List;

/**
 * ERP库存调拨单表Service接口实现类
 *
 * @author zhangp
 * @date  2025/04/28 17:52
 **/
@Service
public class ErpStockMoveServiceImpl extends ServiceImpl<ErpStockMoveMapper, ErpStockMove> implements ErpStockMoveService {


    @Override
    public Page<ErpStockMove> page(ErpStockMovePageParam erpStockMovePageParam) {
        QueryWrapper<ErpStockMove> queryWrapper = new QueryWrapper<ErpStockMove>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(erpStockMovePageParam.getNumber())) {
            queryWrapper.lambda().eq(ErpStockMove::getNumber, erpStockMovePageParam.getNumber());
        }
        if(ObjectUtil.isNotEmpty(erpStockMovePageParam.getStockMoveType())) {
            queryWrapper.lambda().eq(ErpStockMove::getStockMoveType, erpStockMovePageParam.getStockMoveType());
        }
        if(ObjectUtil.isAllNotEmpty(erpStockMovePageParam.getSortField(), erpStockMovePageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(erpStockMovePageParam.getSortOrder());
            queryWrapper.orderBy(true, erpStockMovePageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(erpStockMovePageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ErpStockMove::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ErpStockMoveAddParam erpStockMoveAddParam) {
        ErpStockMove erpStockMove = BeanUtil.toBean(erpStockMoveAddParam, ErpStockMove.class);
        this.save(erpStockMove);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ErpStockMoveEditParam erpStockMoveEditParam) {
        ErpStockMove erpStockMove = this.queryEntity(erpStockMoveEditParam.getId());
        BeanUtil.copyProperties(erpStockMoveEditParam, erpStockMove);
        this.updateById(erpStockMove);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ErpStockMoveIdParam> erpStockMoveIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(erpStockMoveIdParamList, ErpStockMoveIdParam::getId));
    }

    @Override
    public ErpStockMove detail(ErpStockMoveIdParam erpStockMoveIdParam) {
        return this.queryEntity(erpStockMoveIdParam.getId());
    }

    @Override
    public ErpStockMove queryEntity(String id) {
        ErpStockMove erpStockMove = this.getById(id);
        if(ObjectUtil.isEmpty(erpStockMove)) {
            throw new CommonException("ERP库存调拨单表不存在，id值为：{}", id);
        }
        return erpStockMove;
    }

}
