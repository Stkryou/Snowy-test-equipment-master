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
package vip.xiaonuo.erp.modular.erpbasicproductbom.service.impl;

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
import vip.xiaonuo.erp.modular.erpbasicproductbom.entity.ErpBasicProductBom;
import vip.xiaonuo.erp.modular.erpbasicproductbom.mapper.ErpBasicProductBomMapper;
import vip.xiaonuo.erp.modular.erpbasicproductbom.param.ErpBasicProductBomAddParam;
import vip.xiaonuo.erp.modular.erpbasicproductbom.param.ErpBasicProductBomEditParam;
import vip.xiaonuo.erp.modular.erpbasicproductbom.param.ErpBasicProductBomIdParam;
import vip.xiaonuo.erp.modular.erpbasicproductbom.param.ErpBasicProductBomPageParam;
import vip.xiaonuo.erp.modular.erpbasicproductbom.service.ErpBasicProductBomService;

import java.util.List;

/**
 * ERP基础数据产品BOM表Service接口实现类
 *
 * @author zhangp
 * @date  2025/04/28 17:16
 **/
@Service
public class ErpBasicProductBomServiceImpl extends ServiceImpl<ErpBasicProductBomMapper, ErpBasicProductBom> implements ErpBasicProductBomService {


    @Override
    public Page<ErpBasicProductBom> page(ErpBasicProductBomPageParam erpBasicProductBomPageParam) {
        QueryWrapper<ErpBasicProductBom> queryWrapper = new QueryWrapper<ErpBasicProductBom>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(erpBasicProductBomPageParam.getNumber())) {
            queryWrapper.lambda().eq(ErpBasicProductBom::getNumber, erpBasicProductBomPageParam.getNumber());
        }
        if(ObjectUtil.isAllNotEmpty(erpBasicProductBomPageParam.getSortField(), erpBasicProductBomPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(erpBasicProductBomPageParam.getSortOrder());
            queryWrapper.orderBy(true, erpBasicProductBomPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(erpBasicProductBomPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ErpBasicProductBom::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ErpBasicProductBomAddParam erpBasicProductBomAddParam) {
        ErpBasicProductBom erpBasicProductBom = BeanUtil.toBean(erpBasicProductBomAddParam, ErpBasicProductBom.class);
        this.save(erpBasicProductBom);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ErpBasicProductBomEditParam erpBasicProductBomEditParam) {
        ErpBasicProductBom erpBasicProductBom = this.queryEntity(erpBasicProductBomEditParam.getId());
        BeanUtil.copyProperties(erpBasicProductBomEditParam, erpBasicProductBom);
        this.updateById(erpBasicProductBom);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ErpBasicProductBomIdParam> erpBasicProductBomIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(erpBasicProductBomIdParamList, ErpBasicProductBomIdParam::getId));
    }

    @Override
    public ErpBasicProductBom detail(ErpBasicProductBomIdParam erpBasicProductBomIdParam) {
        return this.queryEntity(erpBasicProductBomIdParam.getId());
    }

    @Override
    public ErpBasicProductBom queryEntity(String id) {
        ErpBasicProductBom erpBasicProductBom = this.getById(id);
        if(ObjectUtil.isEmpty(erpBasicProductBom)) {
            throw new CommonException("ERP基础数据产品BOM表不存在，id值为：{}", id);
        }
        return erpBasicProductBom;
    }

}
