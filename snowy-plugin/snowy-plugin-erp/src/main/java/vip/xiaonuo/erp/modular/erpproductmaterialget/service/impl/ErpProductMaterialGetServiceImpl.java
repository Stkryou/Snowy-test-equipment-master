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
package vip.xiaonuo.erp.modular.erpproductmaterialget.service.impl;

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
import vip.xiaonuo.erp.modular.erpproductmaterialget.entity.ErpProductMaterialGet;
import vip.xiaonuo.erp.modular.erpproductmaterialget.mapper.ErpProductMaterialGetMapper;
import vip.xiaonuo.erp.modular.erpproductmaterialget.param.ErpProductMaterialGetAddParam;
import vip.xiaonuo.erp.modular.erpproductmaterialget.param.ErpProductMaterialGetEditParam;
import vip.xiaonuo.erp.modular.erpproductmaterialget.param.ErpProductMaterialGetIdParam;
import vip.xiaonuo.erp.modular.erpproductmaterialget.param.ErpProductMaterialGetPageParam;
import vip.xiaonuo.erp.modular.erpproductmaterialget.service.ErpProductMaterialGetService;

import java.util.List;

/**
 * ERP生产管理生产领料表Service接口实现类
 *
 * @author zhangp
 * @date  2025/04/29 16:54
 **/
@Service
public class ErpProductMaterialGetServiceImpl extends ServiceImpl<ErpProductMaterialGetMapper, ErpProductMaterialGet> implements ErpProductMaterialGetService {


    @Override
    public Page<ErpProductMaterialGet> page(ErpProductMaterialGetPageParam erpProductMaterialGetPageParam) {
        QueryWrapper<ErpProductMaterialGet> queryWrapper = new QueryWrapper<ErpProductMaterialGet>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(erpProductMaterialGetPageParam.getStockOutId())) {
            queryWrapper.lambda().eq(ErpProductMaterialGet::getStockOutId, erpProductMaterialGetPageParam.getStockOutId());
        }
        if(ObjectUtil.isAllNotEmpty(erpProductMaterialGetPageParam.getSortField(), erpProductMaterialGetPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(erpProductMaterialGetPageParam.getSortOrder());
            queryWrapper.orderBy(true, erpProductMaterialGetPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(erpProductMaterialGetPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ErpProductMaterialGet::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ErpProductMaterialGetAddParam erpProductMaterialGetAddParam) {
        ErpProductMaterialGet erpProductMaterialGet = BeanUtil.toBean(erpProductMaterialGetAddParam, ErpProductMaterialGet.class);
        this.save(erpProductMaterialGet);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ErpProductMaterialGetEditParam erpProductMaterialGetEditParam) {
        ErpProductMaterialGet erpProductMaterialGet = this.queryEntity(erpProductMaterialGetEditParam.getId());
        BeanUtil.copyProperties(erpProductMaterialGetEditParam, erpProductMaterialGet);
        this.updateById(erpProductMaterialGet);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ErpProductMaterialGetIdParam> erpProductMaterialGetIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(erpProductMaterialGetIdParamList, ErpProductMaterialGetIdParam::getId));
    }

    @Override
    public ErpProductMaterialGet detail(ErpProductMaterialGetIdParam erpProductMaterialGetIdParam) {
        return this.queryEntity(erpProductMaterialGetIdParam.getId());
    }

    @Override
    public ErpProductMaterialGet queryEntity(String id) {
        ErpProductMaterialGet erpProductMaterialGet = this.getById(id);
        if(ObjectUtil.isEmpty(erpProductMaterialGet)) {
            throw new CommonException("ERP生产管理生产领料表不存在，id值为：{}", id);
        }
        return erpProductMaterialGet;
    }

}
