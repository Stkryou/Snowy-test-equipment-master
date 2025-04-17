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
package vip.xiaonuo.mes.modular.financepaying.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.mes.modular.financepaying.entity.FinancePaying;
import vip.xiaonuo.mes.modular.financepaying.mapper.FinancePayingMapper;
import vip.xiaonuo.mes.modular.financepaying.param.FinancePayingAddParam;
import vip.xiaonuo.mes.modular.financepaying.param.FinancePayingEditParam;
import vip.xiaonuo.mes.modular.financepaying.param.FinancePayingIdParam;
import vip.xiaonuo.mes.modular.financepaying.param.FinancePayingPageParam;
import vip.xiaonuo.mes.modular.financepaying.service.FinancePayingService;
import vip.xiaonuo.mes.modular.smaterial.entity.WmsMaterial;
import vip.xiaonuo.mes.modular.smaterial.service.WmsMaterialService;

import java.util.List;

/**
 * 采购应付款Service接口实现类
 *
 * @author yong
 * @date  2025/04/07 19:46
 **/
@Service
public class FinancePayingServiceImpl extends ServiceImpl<FinancePayingMapper, FinancePaying> implements FinancePayingService {


    @Resource
    private WmsMaterialService materialService;


    @Override
    public Page<FinancePaying> page(FinancePayingPageParam financePayingPageParam) {
        QueryWrapper<FinancePaying> queryWrapper = new QueryWrapper<FinancePaying>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(financePayingPageParam.getOrderId())) {
            queryWrapper.lambda().like(FinancePaying::getOrderId, financePayingPageParam.getOrderId());
        }
        if(ObjectUtil.isNotEmpty(financePayingPageParam.getOrderDetailId())) {
            queryWrapper.lambda().like(FinancePaying::getOrderDetailId, financePayingPageParam.getOrderDetailId());
        }
        if(ObjectUtil.isNotEmpty(financePayingPageParam.getMaterialId())) {
            queryWrapper.lambda().like(FinancePaying::getMaterialId, financePayingPageParam.getMaterialId());
        }
        if(ObjectUtil.isAllNotEmpty(financePayingPageParam.getSortField(), financePayingPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(financePayingPageParam.getSortOrder());
            queryWrapper.orderBy(true, financePayingPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(financePayingPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(FinancePaying::getId);
        }
        if (ObjectUtil.isNotEmpty(financePayingPageParam.getOrderName())){
            queryWrapper.and(i -> i.apply("EXISTS (SELECT 1 FROM BIZ_WMS_PCH_ORDER E WHERE E.ID = BIZ_FINANCE_PAYING.ORDER_ID AND E.DELETE_FLAG = 'NOT_DELETE' AND E.ORDER_NAME LIKE "+"'%"+financePayingPageParam.getOrderName().trim()+"%')"));
        }
        if (ObjectUtil.isNotEmpty(financePayingPageParam.getMaterialName())){
            List<WmsMaterial> list = materialService.list(new QueryWrapper<WmsMaterial>().lambda().like(WmsMaterial::getMaterialName, financePayingPageParam.getMaterialName()));
            if (CollUtil.isNotEmpty(list)){
                queryWrapper.lambda().in(FinancePaying::getMaterialId, CollStreamUtil.toList(list, WmsMaterial::getId));
            }else {
                return new Page<>();
            }
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(FinancePayingAddParam financePayingAddParam) {
        FinancePaying financePaying = BeanUtil.toBean(financePayingAddParam, FinancePaying.class);
        this.save(financePaying);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(FinancePayingEditParam financePayingEditParam) {
        FinancePaying financePaying = this.queryEntity(financePayingEditParam.getId());
        BeanUtil.copyProperties(financePayingEditParam, financePaying);
        this.updateById(financePaying);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<FinancePayingIdParam> financePayingIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(financePayingIdParamList, FinancePayingIdParam::getId));
    }

    @Override
    public FinancePaying detail(FinancePayingIdParam financePayingIdParam) {
        return this.queryEntity(financePayingIdParam.getId());
    }

    @Override
    public FinancePaying queryEntity(String id) {
        FinancePaying financePaying = this.getById(id);
        if(ObjectUtil.isEmpty(financePaying)) {
            throw new CommonException("采购应付款不存在，id值为：{}", id);
        }
        return financePaying;
    }

}
