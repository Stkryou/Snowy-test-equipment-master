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
package vip.xiaonuo.erp.modular.erpcustom.service.impl;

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
import vip.xiaonuo.erp.modular.erpcustom.entity.ErpCustom;
import vip.xiaonuo.erp.modular.erpcustom.mapper.ErpCustomMapper;
import vip.xiaonuo.erp.modular.erpcustom.param.ErpCustomAddParam;
import vip.xiaonuo.erp.modular.erpcustom.param.ErpCustomEditParam;
import vip.xiaonuo.erp.modular.erpcustom.param.ErpCustomIdParam;
import vip.xiaonuo.erp.modular.erpcustom.param.ErpCustomPageParam;
import vip.xiaonuo.erp.modular.erpcustom.service.ErpCustomService;

import java.util.List;

/**
 * ERP客户表Service接口实现类
 *
 * @author zhangp
 * @date  2025/04/28 17:19
 **/
@Service
public class ErpCustomServiceImpl extends ServiceImpl<ErpCustomMapper, ErpCustom> implements ErpCustomService {


    @Override
    public Page<ErpCustom> page(ErpCustomPageParam erpCustomPageParam) {
        QueryWrapper<ErpCustom> queryWrapper = new QueryWrapper<ErpCustom>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(erpCustomPageParam.getCustomName())) {
            queryWrapper.lambda().like(ErpCustom::getCustomName, erpCustomPageParam.getCustomName());
        }
        if(ObjectUtil.isNotEmpty(erpCustomPageParam.getType())) {
            queryWrapper.lambda().eq(ErpCustom::getType, erpCustomPageParam.getType());
        }
        if(ObjectUtil.isNotEmpty(erpCustomPageParam.getCustomResource())) {
            queryWrapper.lambda().eq(ErpCustom::getCustomResource, erpCustomPageParam.getCustomResource());
        }
        if(ObjectUtil.isAllNotEmpty(erpCustomPageParam.getSortField(), erpCustomPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(erpCustomPageParam.getSortOrder());
            queryWrapper.orderBy(true, erpCustomPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(erpCustomPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ErpCustom::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ErpCustomAddParam erpCustomAddParam) {
        ErpCustom erpCustom = BeanUtil.toBean(erpCustomAddParam, ErpCustom.class);
        this.save(erpCustom);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ErpCustomEditParam erpCustomEditParam) {
        ErpCustom erpCustom = this.queryEntity(erpCustomEditParam.getId());
        BeanUtil.copyProperties(erpCustomEditParam, erpCustom);
        this.updateById(erpCustom);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ErpCustomIdParam> erpCustomIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(erpCustomIdParamList, ErpCustomIdParam::getId));
    }

    @Override
    public ErpCustom detail(ErpCustomIdParam erpCustomIdParam) {
        return this.queryEntity(erpCustomIdParam.getId());
    }

    @Override
    public ErpCustom queryEntity(String id) {
        ErpCustom erpCustom = this.getById(id);
        if(ObjectUtil.isEmpty(erpCustom)) {
            throw new CommonException("ERP客户表不存在，id值为：{}", id);
        }
        return erpCustom;
    }

}
