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
package vip.xiaonuo.erp.modular.erpbasicprojectdesign.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.erp.modular.erpbasicprojectdesign.entity.ErpBasicProjectDesign;
import vip.xiaonuo.erp.modular.erpbasicprojectdesign.mapper.ErpBasicProjectDesignMapper;
import vip.xiaonuo.erp.modular.erpbasicprojectdesign.param.ErpBasicProjectDesignAddParam;
import vip.xiaonuo.erp.modular.erpbasicprojectdesign.param.ErpBasicProjectDesignEditParam;
import vip.xiaonuo.erp.modular.erpbasicprojectdesign.param.ErpBasicProjectDesignIdParam;
import vip.xiaonuo.erp.modular.erpbasicprojectdesign.param.ErpBasicProjectDesignPageParam;
import vip.xiaonuo.erp.modular.erpbasicprojectdesign.service.ErpBasicProjectDesignService;
import vip.xiaonuo.erp.modular.erpfinancequotation.entity.ErpFinanceQuotation;
import vip.xiaonuo.erp.modular.erpfinancequotation.service.ErpFinanceQuotationService;

import java.util.List;

/**
 * ERP基础数据方案设计表Service接口实现类
 *
 * @author zhangp
 * @date  2025/04/28 17:18
 **/
@Service
public class ErpBasicProjectDesignServiceImpl extends ServiceImpl<ErpBasicProjectDesignMapper, ErpBasicProjectDesign> implements ErpBasicProjectDesignService {

    @Autowired
    private ErpFinanceQuotationService financeQuotationService;

    @Override
    public Page<ErpBasicProjectDesign> page(ErpBasicProjectDesignPageParam erpBasicProjectDesignPageParam) {
        QueryWrapper<ErpBasicProjectDesign> queryWrapper = new QueryWrapper<ErpBasicProjectDesign>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(erpBasicProjectDesignPageParam.getName())) {
            queryWrapper.lambda().like(ErpBasicProjectDesign::getName, erpBasicProjectDesignPageParam.getName());
        }
        if(ObjectUtil.isAllNotEmpty(erpBasicProjectDesignPageParam.getSortField(), erpBasicProjectDesignPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(erpBasicProjectDesignPageParam.getSortOrder());
            queryWrapper.orderBy(true, erpBasicProjectDesignPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(erpBasicProjectDesignPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ErpBasicProjectDesign::getId);
        }
        Page<ErpBasicProjectDesign> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);
        //获取报价单信息
        page.getRecords().stream().forEach(item ->{
            if(ObjectUtil.isNotEmpty(erpBasicProjectDesignPageParam.getQuotationId())){
                item.setQuotation(financeQuotationService.getById(item.getQuotationId()));
            }

        });

        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ErpBasicProjectDesignAddParam erpBasicProjectDesignAddParam) {
        ErpBasicProjectDesign erpBasicProjectDesign = BeanUtil.toBean(erpBasicProjectDesignAddParam, ErpBasicProjectDesign.class);
        this.save(erpBasicProjectDesign);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ErpBasicProjectDesignEditParam erpBasicProjectDesignEditParam) {
        ErpBasicProjectDesign erpBasicProjectDesign = this.queryEntity(erpBasicProjectDesignEditParam.getId());
        BeanUtil.copyProperties(erpBasicProjectDesignEditParam, erpBasicProjectDesign);
        this.updateById(erpBasicProjectDesign);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ErpBasicProjectDesignIdParam> erpBasicProjectDesignIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(erpBasicProjectDesignIdParamList, ErpBasicProjectDesignIdParam::getId));
    }

    @Override
    public ErpBasicProjectDesign detail(ErpBasicProjectDesignIdParam erpBasicProjectDesignIdParam) {
        return this.queryEntity(erpBasicProjectDesignIdParam.getId());
    }

    @Override
    public ErpBasicProjectDesign queryEntity(String id) {
        ErpBasicProjectDesign erpBasicProjectDesign = this.getById(id);
        if(ObjectUtil.isEmpty(erpBasicProjectDesign)) {
            throw new CommonException("ERP基础数据方案设计表不存在，id值为：{}", id);
        }
        return erpBasicProjectDesign;
    }

}
