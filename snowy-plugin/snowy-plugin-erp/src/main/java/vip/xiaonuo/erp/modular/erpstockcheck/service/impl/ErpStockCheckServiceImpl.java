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
package vip.xiaonuo.erp.modular.erpstockcheck.service.impl;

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
import vip.xiaonuo.erp.modular.erpstockcheck.entity.ErpStockCheck;
import vip.xiaonuo.erp.modular.erpstockcheck.mapper.ErpStockCheckMapper;
import vip.xiaonuo.erp.modular.erpstockcheck.param.ErpStockCheckAddParam;
import vip.xiaonuo.erp.modular.erpstockcheck.param.ErpStockCheckEditParam;
import vip.xiaonuo.erp.modular.erpstockcheck.param.ErpStockCheckIdParam;
import vip.xiaonuo.erp.modular.erpstockcheck.param.ErpStockCheckPageParam;
import vip.xiaonuo.erp.modular.erpstockcheck.service.ErpStockCheckService;

import java.util.List;

/**
 * ERP库存盘点表Service接口实现类
 *
 * @author zhangp
 * @date  2025/04/28 17:49
 **/
@Service
public class ErpStockCheckServiceImpl extends ServiceImpl<ErpStockCheckMapper, ErpStockCheck> implements ErpStockCheckService {


    @Override
    public Page<ErpStockCheck> page(ErpStockCheckPageParam erpStockCheckPageParam) {
        QueryWrapper<ErpStockCheck> queryWrapper = new QueryWrapper<ErpStockCheck>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(erpStockCheckPageParam.getNumber())) {
            queryWrapper.lambda().eq(ErpStockCheck::getNumber, erpStockCheckPageParam.getNumber());
        }
        if(ObjectUtil.isNotEmpty(erpStockCheckPageParam.getStockCheckType())) {
            queryWrapper.lambda().eq(ErpStockCheck::getStockCheckType, erpStockCheckPageParam.getStockCheckType());
        }
        if(ObjectUtil.isAllNotEmpty(erpStockCheckPageParam.getSortField(), erpStockCheckPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(erpStockCheckPageParam.getSortOrder());
            queryWrapper.orderBy(true, erpStockCheckPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(erpStockCheckPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ErpStockCheck::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ErpStockCheckAddParam erpStockCheckAddParam) {
        ErpStockCheck erpStockCheck = BeanUtil.toBean(erpStockCheckAddParam, ErpStockCheck.class);
        this.save(erpStockCheck);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ErpStockCheckEditParam erpStockCheckEditParam) {
        ErpStockCheck erpStockCheck = this.queryEntity(erpStockCheckEditParam.getId());
        BeanUtil.copyProperties(erpStockCheckEditParam, erpStockCheck);
        this.updateById(erpStockCheck);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ErpStockCheckIdParam> erpStockCheckIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(erpStockCheckIdParamList, ErpStockCheckIdParam::getId));
    }

    @Override
    public ErpStockCheck detail(ErpStockCheckIdParam erpStockCheckIdParam) {
        return this.queryEntity(erpStockCheckIdParam.getId());
    }

    @Override
    public ErpStockCheck queryEntity(String id) {
        ErpStockCheck erpStockCheck = this.getById(id);
        if(ObjectUtil.isEmpty(erpStockCheck)) {
            throw new CommonException("ERP库存盘点表不存在，id值为：{}", id);
        }
        return erpStockCheck;
    }

}
