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
package vip.xiaonuo.erp.modular.erpsupplier.service.impl;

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
import vip.xiaonuo.erp.modular.erpsupplier.entity.ErpSupplier;
import vip.xiaonuo.erp.modular.erpsupplier.mapper.ErpSupplierMapper;
import vip.xiaonuo.erp.modular.erpsupplier.param.ErpSupplierAddParam;
import vip.xiaonuo.erp.modular.erpsupplier.param.ErpSupplierEditParam;
import vip.xiaonuo.erp.modular.erpsupplier.param.ErpSupplierIdParam;
import vip.xiaonuo.erp.modular.erpsupplier.param.ErpSupplierPageParam;
import vip.xiaonuo.erp.modular.erpsupplier.service.ErpSupplierService;

import java.util.List;

/**
 * EPR供应商管理表Service接口实现类
 *
 * @author zhangp
 * @date  2025/04/28 17:53
 **/
@Service
public class ErpSupplierServiceImpl extends ServiceImpl<ErpSupplierMapper, ErpSupplier> implements ErpSupplierService {


    @Override
    public Page<ErpSupplier> page(ErpSupplierPageParam erpSupplierPageParam) {
        QueryWrapper<ErpSupplier> queryWrapper = new QueryWrapper<ErpSupplier>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(erpSupplierPageParam.getSupplierName())) {
            queryWrapper.lambda().like(ErpSupplier::getSupplierName, erpSupplierPageParam.getSupplierName());
        }
        if(ObjectUtil.isNotEmpty(erpSupplierPageParam.getCategory())) {
            queryWrapper.lambda().eq(ErpSupplier::getCategory, erpSupplierPageParam.getCategory());
        }
        if(ObjectUtil.isAllNotEmpty(erpSupplierPageParam.getSortField(), erpSupplierPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(erpSupplierPageParam.getSortOrder());
            queryWrapper.orderBy(true, erpSupplierPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(erpSupplierPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ErpSupplier::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ErpSupplierAddParam erpSupplierAddParam) {
        ErpSupplier erpSupplier = BeanUtil.toBean(erpSupplierAddParam, ErpSupplier.class);
        this.save(erpSupplier);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ErpSupplierEditParam erpSupplierEditParam) {
        ErpSupplier erpSupplier = this.queryEntity(erpSupplierEditParam.getId());
        BeanUtil.copyProperties(erpSupplierEditParam, erpSupplier);
        this.updateById(erpSupplier);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ErpSupplierIdParam> erpSupplierIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(erpSupplierIdParamList, ErpSupplierIdParam::getId));
    }

    @Override
    public ErpSupplier detail(ErpSupplierIdParam erpSupplierIdParam) {
        return this.queryEntity(erpSupplierIdParam.getId());
    }

    @Override
    public ErpSupplier queryEntity(String id) {
        ErpSupplier erpSupplier = this.getById(id);
        if(ObjectUtil.isEmpty(erpSupplier)) {
            throw new CommonException("EPR供应商管理表不存在，id值为：{}", id);
        }
        return erpSupplier;
    }

}
