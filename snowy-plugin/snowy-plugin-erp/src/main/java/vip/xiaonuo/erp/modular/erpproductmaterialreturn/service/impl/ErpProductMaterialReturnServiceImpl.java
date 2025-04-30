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
package vip.xiaonuo.erp.modular.erpproductmaterialreturn.service.impl;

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
import vip.xiaonuo.erp.modular.erpproductmaterialreturn.entity.ErpProductMaterialReturn;
import vip.xiaonuo.erp.modular.erpproductmaterialreturn.mapper.ErpProductMaterialReturnMapper;
import vip.xiaonuo.erp.modular.erpproductmaterialreturn.param.ErpProductMaterialReturnAddParam;
import vip.xiaonuo.erp.modular.erpproductmaterialreturn.param.ErpProductMaterialReturnEditParam;
import vip.xiaonuo.erp.modular.erpproductmaterialreturn.param.ErpProductMaterialReturnIdParam;
import vip.xiaonuo.erp.modular.erpproductmaterialreturn.param.ErpProductMaterialReturnPageParam;
import vip.xiaonuo.erp.modular.erpproductmaterialreturn.service.ErpProductMaterialReturnService;

import java.util.List;

/**
 * ERP生产管理生产退料表Service接口实现类
 *
 * @author zhangp
 * @date  2025/04/28 17:36
 **/
@Service
public class ErpProductMaterialReturnServiceImpl extends ServiceImpl<ErpProductMaterialReturnMapper, ErpProductMaterialReturn> implements ErpProductMaterialReturnService {


    @Override
    public Page<ErpProductMaterialReturn> page(ErpProductMaterialReturnPageParam erpProductMaterialReturnPageParam) {
        QueryWrapper<ErpProductMaterialReturn> queryWrapper = new QueryWrapper<ErpProductMaterialReturn>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(erpProductMaterialReturnPageParam.getMaterialReturnNumber())) {
            queryWrapper.lambda().eq(ErpProductMaterialReturn::getMaterialReturnNumber, erpProductMaterialReturnPageParam.getMaterialReturnNumber());
        }
        if(ObjectUtil.isAllNotEmpty(erpProductMaterialReturnPageParam.getSortField(), erpProductMaterialReturnPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(erpProductMaterialReturnPageParam.getSortOrder());
            queryWrapper.orderBy(true, erpProductMaterialReturnPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(erpProductMaterialReturnPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ErpProductMaterialReturn::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ErpProductMaterialReturnAddParam erpProductMaterialReturnAddParam) {
        ErpProductMaterialReturn erpProductMaterialReturn = BeanUtil.toBean(erpProductMaterialReturnAddParam, ErpProductMaterialReturn.class);
        this.save(erpProductMaterialReturn);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ErpProductMaterialReturnEditParam erpProductMaterialReturnEditParam) {
        ErpProductMaterialReturn erpProductMaterialReturn = this.queryEntity(erpProductMaterialReturnEditParam.getId());
        BeanUtil.copyProperties(erpProductMaterialReturnEditParam, erpProductMaterialReturn);
        this.updateById(erpProductMaterialReturn);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ErpProductMaterialReturnIdParam> erpProductMaterialReturnIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(erpProductMaterialReturnIdParamList, ErpProductMaterialReturnIdParam::getId));
    }

    @Override
    public ErpProductMaterialReturn detail(ErpProductMaterialReturnIdParam erpProductMaterialReturnIdParam) {
        return this.queryEntity(erpProductMaterialReturnIdParam.getId());
    }

    @Override
    public ErpProductMaterialReturn queryEntity(String id) {
        ErpProductMaterialReturn erpProductMaterialReturn = this.getById(id);
        if(ObjectUtil.isEmpty(erpProductMaterialReturn)) {
            throw new CommonException("ERP生产管理生产退料表不存在，id值为：{}", id);
        }
        return erpProductMaterialReturn;
    }

}
