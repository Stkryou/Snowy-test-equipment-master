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
package vip.xiaonuo.wms.modular.customer.service.impl;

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
import vip.xiaonuo.wms.modular.customer.entity.WmsCustomer;
import vip.xiaonuo.wms.modular.customer.mapper.WmsCustomerMapper;
import vip.xiaonuo.wms.modular.customer.param.WmsCustomerAddParam;
import vip.xiaonuo.wms.modular.customer.param.WmsCustomerEditParam;
import vip.xiaonuo.wms.modular.customer.param.WmsCustomerIdParam;
import vip.xiaonuo.wms.modular.customer.param.WmsCustomerPageParam;
import vip.xiaonuo.wms.modular.customer.service.WmsCustomerService;

import java.util.List;

/**
 * 仓库管理-客户Service接口实现类
 *
 * @author yong
 * @date  2025/02/21 14:01
 **/
@Service
public class WmsCustomerServiceImpl extends ServiceImpl<WmsCustomerMapper, WmsCustomer> implements WmsCustomerService {


    @Override
    public Page<WmsCustomer> page(WmsCustomerPageParam wmsCustomerPageParam) {
        QueryWrapper<WmsCustomer> queryWrapper = new QueryWrapper<WmsCustomer>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(wmsCustomerPageParam.getCustomerCode())) {
            queryWrapper.lambda().eq(WmsCustomer::getCustomerCode, wmsCustomerPageParam.getCustomerCode());
        }
        if(ObjectUtil.isNotEmpty(wmsCustomerPageParam.getCustomerName())) {
            queryWrapper.lambda().like(WmsCustomer::getCustomerName, wmsCustomerPageParam.getCustomerName());
        }
        if(ObjectUtil.isNotEmpty(wmsCustomerPageParam.getCustomerContact())) {
            queryWrapper.lambda().like(WmsCustomer::getCustomerContact, wmsCustomerPageParam.getCustomerContact());
        }
        if(ObjectUtil.isNotEmpty(wmsCustomerPageParam.getEnabled())) {
            queryWrapper.lambda().eq(WmsCustomer::getEnabled, wmsCustomerPageParam.getEnabled());
        }
        if(ObjectUtil.isAllNotEmpty(wmsCustomerPageParam.getSortField(), wmsCustomerPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(wmsCustomerPageParam.getSortOrder());
            queryWrapper.orderBy(true, wmsCustomerPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(wmsCustomerPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(WmsCustomer::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(WmsCustomerAddParam wmsCustomerAddParam) {
        WmsCustomer wmsCustomer = BeanUtil.toBean(wmsCustomerAddParam, WmsCustomer.class);
        this.save(wmsCustomer);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(WmsCustomerEditParam wmsCustomerEditParam) {
        WmsCustomer wmsCustomer = this.queryEntity(wmsCustomerEditParam.getId());
        BeanUtil.copyProperties(wmsCustomerEditParam, wmsCustomer);
        this.updateById(wmsCustomer);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<WmsCustomerIdParam> wmsCustomerIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(wmsCustomerIdParamList, WmsCustomerIdParam::getId));
    }

    @Override
    public WmsCustomer detail(WmsCustomerIdParam wmsCustomerIdParam) {
        return this.queryEntity(wmsCustomerIdParam.getId());
    }

    @Override
    public WmsCustomer queryEntity(String id) {
        WmsCustomer wmsCustomer = this.getById(id);
        if(ObjectUtil.isEmpty(wmsCustomer)) {
            throw new CommonException("仓库管理-客户不存在，id值为：{}", id);
        }
        return wmsCustomer;
    }

}
