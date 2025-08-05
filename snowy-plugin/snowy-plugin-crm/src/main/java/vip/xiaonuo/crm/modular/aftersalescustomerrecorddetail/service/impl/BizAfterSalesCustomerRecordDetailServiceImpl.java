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
package vip.xiaonuo.crm.modular.aftersalescustomerrecorddetail.service.impl;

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
import vip.xiaonuo.crm.modular.aftersalescustomerrecorddetail.entity.BizAfterSalesCustomerRecordDetail;
import vip.xiaonuo.crm.modular.aftersalescustomerrecorddetail.mapper.BizAfterSalesCustomerRecordDetailMapper;
import vip.xiaonuo.crm.modular.aftersalescustomerrecorddetail.param.BizAfterSalesCustomerRecordDetailAddParam;
import vip.xiaonuo.crm.modular.aftersalescustomerrecorddetail.param.BizAfterSalesCustomerRecordDetailEditParam;
import vip.xiaonuo.crm.modular.aftersalescustomerrecorddetail.param.BizAfterSalesCustomerRecordDetailIdParam;
import vip.xiaonuo.crm.modular.aftersalescustomerrecorddetail.param.BizAfterSalesCustomerRecordDetailPageParam;
import vip.xiaonuo.crm.modular.aftersalescustomerrecorddetail.service.BizAfterSalesCustomerRecordDetailService;

import java.util.List;

/**
 * 售后客户满意度调查详情Service接口实现类
 *
 * @author wsx
 * @date  2025/07/25 14:17
 **/
@Service
public class BizAfterSalesCustomerRecordDetailServiceImpl extends ServiceImpl<BizAfterSalesCustomerRecordDetailMapper, BizAfterSalesCustomerRecordDetail> implements BizAfterSalesCustomerRecordDetailService {


    @Override
    public Page<BizAfterSalesCustomerRecordDetail> page(BizAfterSalesCustomerRecordDetailPageParam bizAfterSalesCustomerRecordDetailPageParam) {
        QueryWrapper<BizAfterSalesCustomerRecordDetail> queryWrapper = new QueryWrapper<BizAfterSalesCustomerRecordDetail>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizAfterSalesCustomerRecordDetailPageParam.getSortField(), bizAfterSalesCustomerRecordDetailPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizAfterSalesCustomerRecordDetailPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizAfterSalesCustomerRecordDetailPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizAfterSalesCustomerRecordDetailPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizAfterSalesCustomerRecordDetail::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizAfterSalesCustomerRecordDetailAddParam bizAfterSalesCustomerRecordDetailAddParam) {
        BizAfterSalesCustomerRecordDetail bizAfterSalesCustomerRecordDetail = BeanUtil.toBean(bizAfterSalesCustomerRecordDetailAddParam, BizAfterSalesCustomerRecordDetail.class);
        this.save(bizAfterSalesCustomerRecordDetail);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizAfterSalesCustomerRecordDetailEditParam bizAfterSalesCustomerRecordDetailEditParam) {
        BizAfterSalesCustomerRecordDetail bizAfterSalesCustomerRecordDetail = this.queryEntity(bizAfterSalesCustomerRecordDetailEditParam.getId());
        BeanUtil.copyProperties(bizAfterSalesCustomerRecordDetailEditParam, bizAfterSalesCustomerRecordDetail);
        this.updateById(bizAfterSalesCustomerRecordDetail);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizAfterSalesCustomerRecordDetailIdParam> bizAfterSalesCustomerRecordDetailIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizAfterSalesCustomerRecordDetailIdParamList, BizAfterSalesCustomerRecordDetailIdParam::getId));
    }

    @Override
    public BizAfterSalesCustomerRecordDetail detail(BizAfterSalesCustomerRecordDetailIdParam bizAfterSalesCustomerRecordDetailIdParam) {
        return this.queryEntity(bizAfterSalesCustomerRecordDetailIdParam.getId());
    }

    @Override
    public BizAfterSalesCustomerRecordDetail queryEntity(String id) {
        BizAfterSalesCustomerRecordDetail bizAfterSalesCustomerRecordDetail = this.getById(id);
        if(ObjectUtil.isEmpty(bizAfterSalesCustomerRecordDetail)) {
            throw new CommonException("售后客户满意度调查详情不存在，id值为：{}", id);
        }
        return bizAfterSalesCustomerRecordDetail;
    }

}
