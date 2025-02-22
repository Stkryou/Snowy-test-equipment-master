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
package vip.xiaonuo.biz.modular.crmcustomer.service.impl;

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
import vip.xiaonuo.biz.modular.crmcustomer.entity.BizCrmCustomer;
import vip.xiaonuo.biz.modular.crmcustomer.mapper.BizCrmCustomerMapper;
import vip.xiaonuo.biz.modular.crmcustomer.param.BizCrmCustomerAddParam;
import vip.xiaonuo.biz.modular.crmcustomer.param.BizCrmCustomerEditParam;
import vip.xiaonuo.biz.modular.crmcustomer.param.BizCrmCustomerIdParam;
import vip.xiaonuo.biz.modular.crmcustomer.param.BizCrmCustomerPageParam;
import vip.xiaonuo.biz.modular.crmcustomer.service.BizCrmCustomerService;

import java.util.List;

/**
 * 客户档案Service接口实现类
 *
 * @author yjy
 * @date  2025/02/21 17:14
 **/
@Service
public class BizCrmCustomerServiceImpl extends ServiceImpl<BizCrmCustomerMapper, BizCrmCustomer> implements BizCrmCustomerService {


    @Override
    public Page<BizCrmCustomer> page(BizCrmCustomerPageParam bizCrmCustomerPageParam) {
        QueryWrapper<BizCrmCustomer> queryWrapper = new QueryWrapper<BizCrmCustomer>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizCrmCustomerPageParam.getCustomerType())) {
            queryWrapper.lambda().like(BizCrmCustomer::getCustomerType, bizCrmCustomerPageParam.getCustomerType());
        }
        if(ObjectUtil.isNotEmpty(bizCrmCustomerPageParam.getCustomerName())) {
            queryWrapper.lambda().like(BizCrmCustomer::getCustomerName, bizCrmCustomerPageParam.getCustomerName());
        }
        if(ObjectUtil.isNotEmpty(bizCrmCustomerPageParam.getCustomerCode())) {
            queryWrapper.lambda().like(BizCrmCustomer::getCustomerCode, bizCrmCustomerPageParam.getCustomerCode());
        }
        if(ObjectUtil.isAllNotEmpty(bizCrmCustomerPageParam.getSortField(), bizCrmCustomerPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizCrmCustomerPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizCrmCustomerPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizCrmCustomerPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizCrmCustomer::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizCrmCustomerAddParam bizCrmCustomerAddParam) {
        BizCrmCustomer bizCrmCustomer = BeanUtil.toBean(bizCrmCustomerAddParam, BizCrmCustomer.class);
        this.save(bizCrmCustomer);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizCrmCustomerEditParam bizCrmCustomerEditParam) {
        BizCrmCustomer bizCrmCustomer = this.queryEntity(bizCrmCustomerEditParam.getId());
        BeanUtil.copyProperties(bizCrmCustomerEditParam, bizCrmCustomer);
        this.updateById(bizCrmCustomer);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizCrmCustomerIdParam> bizCrmCustomerIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizCrmCustomerIdParamList, BizCrmCustomerIdParam::getId));
    }

    @Override
    public BizCrmCustomer detail(BizCrmCustomerIdParam bizCrmCustomerIdParam) {
        return this.queryEntity(bizCrmCustomerIdParam.getId());
    }

    @Override
    public BizCrmCustomer queryEntity(String id) {
        BizCrmCustomer bizCrmCustomer = this.getById(id);
        if(ObjectUtil.isEmpty(bizCrmCustomer)) {
            throw new CommonException("客户档案不存在，id值为：{}", id);
        }
        return bizCrmCustomer;
    }

}
