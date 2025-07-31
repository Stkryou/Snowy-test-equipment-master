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
package vip.xiaonuo.crm.modular.aftersalescustomerrecord.service.impl;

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
import vip.xiaonuo.crm.modular.aftersalescustomerrecord.entity.BizAfterSalesCustomerRecord;
import vip.xiaonuo.crm.modular.aftersalescustomerrecord.mapper.BizAfterSalesCustomerRecordMapper;
import vip.xiaonuo.crm.modular.aftersalescustomerrecord.param.BizAfterSalesCustomerRecordAddParam;
import vip.xiaonuo.crm.modular.aftersalescustomerrecord.param.BizAfterSalesCustomerRecordEditParam;
import vip.xiaonuo.crm.modular.aftersalescustomerrecord.param.BizAfterSalesCustomerRecordIdParam;
import vip.xiaonuo.crm.modular.aftersalescustomerrecord.param.BizAfterSalesCustomerRecordPageParam;
import vip.xiaonuo.crm.modular.aftersalescustomerrecord.service.BizAfterSalesCustomerRecordService;
import vip.xiaonuo.crm.modular.aftersalescustomerrecorddetail.entity.BizAfterSalesCustomerRecordDetail;
import vip.xiaonuo.crm.modular.aftersalescustomerrecorddetail.service.BizAfterSalesCustomerRecordDetailService;

import java.util.List;

/**
 * 售后客户满意度调查表Service接口实现类
 *
 * @author wsx
 * @date  2025/07/25 14:15
 **/
@Service
public class BizAfterSalesCustomerRecordServiceImpl extends ServiceImpl<BizAfterSalesCustomerRecordMapper, BizAfterSalesCustomerRecord> implements BizAfterSalesCustomerRecordService {

    @Resource
    private BizAfterSalesCustomerRecordDetailService bizAfterSalesCustomerRecordDetailService;

    @Override
    public Page<BizAfterSalesCustomerRecord> page(BizAfterSalesCustomerRecordPageParam bizAfterSalesCustomerRecordPageParam) {
        QueryWrapper<BizAfterSalesCustomerRecord> queryWrapper = new QueryWrapper<BizAfterSalesCustomerRecord>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizAfterSalesCustomerRecordPageParam.getSortField(), bizAfterSalesCustomerRecordPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizAfterSalesCustomerRecordPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizAfterSalesCustomerRecordPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizAfterSalesCustomerRecordPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizAfterSalesCustomerRecord::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizAfterSalesCustomerRecordAddParam bizAfterSalesCustomerRecordAddParam) {
        QueryWrapper<BizAfterSalesCustomerRecord> bizAfterSalesCustomerRecordQueryWrapper = new QueryWrapper<>();
        bizAfterSalesCustomerRecordQueryWrapper.lambda().eq(BizAfterSalesCustomerRecord::getVisitRecordId, bizAfterSalesCustomerRecordAddParam.getVisitRecordId());
        if (this.count(bizAfterSalesCustomerRecordQueryWrapper) > 0) {
            throw new CommonException("售后客户满意度调查表已存在");
        }
        BizAfterSalesCustomerRecord bizAfterSalesCustomerRecord = BeanUtil.toBean(bizAfterSalesCustomerRecordAddParam, BizAfterSalesCustomerRecord.class);
        this.save(bizAfterSalesCustomerRecord);
        if (CollUtil.isNotEmpty(bizAfterSalesCustomerRecordAddParam.getBizAfterSalesCustomerRecordDetailList())) {
            bizAfterSalesCustomerRecordAddParam.getBizAfterSalesCustomerRecordDetailList().forEach(bizAfterSalesCustomerRecordDetail -> {
                bizAfterSalesCustomerRecordDetail.setRecordId(bizAfterSalesCustomerRecord.getId());
            });
            bizAfterSalesCustomerRecordDetailService.saveBatch(bizAfterSalesCustomerRecordAddParam.getBizAfterSalesCustomerRecordDetailList());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizAfterSalesCustomerRecordEditParam bizAfterSalesCustomerRecordEditParam) {
        BizAfterSalesCustomerRecord bizAfterSalesCustomerRecord = this.queryEntity(bizAfterSalesCustomerRecordEditParam.getId());
        BeanUtil.copyProperties(bizAfterSalesCustomerRecordEditParam, bizAfterSalesCustomerRecord);
        this.updateById(bizAfterSalesCustomerRecord);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizAfterSalesCustomerRecordIdParam> bizAfterSalesCustomerRecordIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizAfterSalesCustomerRecordIdParamList, BizAfterSalesCustomerRecordIdParam::getId));
    }

    @Override
    public BizAfterSalesCustomerRecord detail(BizAfterSalesCustomerRecordIdParam bizAfterSalesCustomerRecordIdParam) {
//        BizAfterSalesCustomerRecord bizAfterSalesCustomerRecord = this.queryEntity(bizAfterSalesCustomerRecordIdParam.getId());
        QueryWrapper<BizAfterSalesCustomerRecord> bizAfterSalesCustomerRecordQueryWrapper = new QueryWrapper<>();
        bizAfterSalesCustomerRecordQueryWrapper.lambda().eq(BizAfterSalesCustomerRecord::getVisitRecordId, bizAfterSalesCustomerRecordIdParam.getVisitId());
        BizAfterSalesCustomerRecord  record = this.getOne(bizAfterSalesCustomerRecordQueryWrapper);
        if (ObjectUtil.isEmpty(record)){
            throw new CommonException("售后客户满意度调查表未填写");
        }
        QueryWrapper<BizAfterSalesCustomerRecordDetail> bizAfterSalesCustomerRecordDetailQueryWrapper = new QueryWrapper<>();
        bizAfterSalesCustomerRecordDetailQueryWrapper.lambda().eq(BizAfterSalesCustomerRecordDetail::getRecordId, record.getId());
        bizAfterSalesCustomerRecordDetailQueryWrapper.lambda().orderByAsc(BizAfterSalesCustomerRecordDetail::getSort);
        List<BizAfterSalesCustomerRecordDetail> list = bizAfterSalesCustomerRecordDetailService.list(bizAfterSalesCustomerRecordDetailQueryWrapper);
        if (CollUtil.isNotEmpty(list)){
            record.setBizAfterSalesCustomerRecordDetailList(list);
        }
        return record;
    }

    @Override
    public BizAfterSalesCustomerRecord queryEntity(String id) {
        BizAfterSalesCustomerRecord bizAfterSalesCustomerRecord = this.getById(id);
        if(ObjectUtil.isEmpty(bizAfterSalesCustomerRecord)) {
            throw new CommonException("售后客户满意度调查表不存在，id值为：{}", id);
        }
        return bizAfterSalesCustomerRecord;
    }

}
