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
package vip.xiaonuo.erp.modular.erpstock.service.impl;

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
import vip.xiaonuo.erp.modular.erpstock.entity.ErpStock;
import vip.xiaonuo.erp.modular.erpstock.mapper.ErpStockMapper;
import vip.xiaonuo.erp.modular.erpstock.param.ErpStockAddParam;
import vip.xiaonuo.erp.modular.erpstock.param.ErpStockEditParam;
import vip.xiaonuo.erp.modular.erpstock.param.ErpStockIdParam;
import vip.xiaonuo.erp.modular.erpstock.param.ErpStockPageParam;
import vip.xiaonuo.erp.modular.erpstock.service.ErpStockService;

import java.util.List;

/**
 * ERP产品库存表Service接口实现类
 *
 * @author zhangp
 * @date  2025/04/28 17:49
 **/
@Service
public class ErpStockServiceImpl extends ServiceImpl<ErpStockMapper, ErpStock> implements ErpStockService {


    @Override
    public Page<ErpStock> page(ErpStockPageParam erpStockPageParam) {
        QueryWrapper<ErpStock> queryWrapper = new QueryWrapper<ErpStock>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(erpStockPageParam.getNumber())) {
            queryWrapper.lambda().eq(ErpStock::getNumber, erpStockPageParam.getNumber());
        }
        if(ObjectUtil.isNotEmpty(erpStockPageParam.getWarehousrName())) {
            queryWrapper.lambda().like(ErpStock::getWarehousrName, erpStockPageParam.getWarehousrName());
        }
        if(ObjectUtil.isAllNotEmpty(erpStockPageParam.getSortField(), erpStockPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(erpStockPageParam.getSortOrder());
            queryWrapper.orderBy(true, erpStockPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(erpStockPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ErpStock::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ErpStockAddParam erpStockAddParam) {
        ErpStock erpStock = BeanUtil.toBean(erpStockAddParam, ErpStock.class);
        this.save(erpStock);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ErpStockEditParam erpStockEditParam) {
        ErpStock erpStock = this.queryEntity(erpStockEditParam.getId());
        BeanUtil.copyProperties(erpStockEditParam, erpStock);
        this.updateById(erpStock);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ErpStockIdParam> erpStockIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(erpStockIdParamList, ErpStockIdParam::getId));
    }

    @Override
    public ErpStock detail(ErpStockIdParam erpStockIdParam) {
        return this.queryEntity(erpStockIdParam.getId());
    }

    @Override
    public ErpStock queryEntity(String id) {
        ErpStock erpStock = this.getById(id);
        if(ObjectUtil.isEmpty(erpStock)) {
            throw new CommonException("ERP产品库存表不存在，id值为：{}", id);
        }
        return erpStock;
    }

}
