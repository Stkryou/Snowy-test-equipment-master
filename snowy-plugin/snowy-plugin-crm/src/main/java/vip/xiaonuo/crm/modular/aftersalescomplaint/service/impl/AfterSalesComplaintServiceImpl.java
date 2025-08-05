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
package vip.xiaonuo.crm.modular.aftersalescomplaint.service.impl;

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
import vip.xiaonuo.crm.modular.aftersalescomplaint.entity.AfterSalesComplaint;
import vip.xiaonuo.crm.modular.aftersalescomplaint.mapper.AfterSalesComplaintMapper;
import vip.xiaonuo.crm.modular.aftersalescomplaint.param.AfterSalesComplaintAddParam;
import vip.xiaonuo.crm.modular.aftersalescomplaint.param.AfterSalesComplaintEditParam;
import vip.xiaonuo.crm.modular.aftersalescomplaint.param.AfterSalesComplaintIdParam;
import vip.xiaonuo.crm.modular.aftersalescomplaint.param.AfterSalesComplaintPageParam;
import vip.xiaonuo.crm.modular.aftersalescomplaint.service.AfterSalesComplaintService;

import java.util.List;

/**
 * 客户投诉Service接口实现类
 *
 * @author yong
 * @date  2025/07/24 15:15
 **/
@Service
public class AfterSalesComplaintServiceImpl extends ServiceImpl<AfterSalesComplaintMapper, AfterSalesComplaint> implements AfterSalesComplaintService {


    @Override
    public Page<AfterSalesComplaint> page(AfterSalesComplaintPageParam afterSalesComplaintPageParam) {
        QueryWrapper<AfterSalesComplaint> queryWrapper = new QueryWrapper<AfterSalesComplaint>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(afterSalesComplaintPageParam.getProductLine())) {
            queryWrapper.lambda().like(AfterSalesComplaint::getProductLine, afterSalesComplaintPageParam.getProductLine());
        }
        if(ObjectUtil.isNotEmpty(afterSalesComplaintPageParam.getRegion())) {
            queryWrapper.lambda().like(AfterSalesComplaint::getRegion, afterSalesComplaintPageParam.getRegion());
        }
        if(ObjectUtil.isNotEmpty(afterSalesComplaintPageParam.getProductInfo())) {
            queryWrapper.lambda().like(AfterSalesComplaint::getProductInfo, afterSalesComplaintPageParam.getProductInfo());
        }
        if(ObjectUtil.isNotEmpty(afterSalesComplaintPageParam.getSuperintendent())) {
            queryWrapper.lambda().like(AfterSalesComplaint::getSuperintendent, afterSalesComplaintPageParam.getSuperintendent());
        }
        if(ObjectUtil.isNotEmpty(afterSalesComplaintPageParam.getStatus())) {
            queryWrapper.lambda().eq(AfterSalesComplaint::getStatus, afterSalesComplaintPageParam.getStatus());
        }
        if(ObjectUtil.isNotEmpty(afterSalesComplaintPageParam.getStartClosedDate()) && ObjectUtil.isNotEmpty(afterSalesComplaintPageParam.getEndClosedDate())) {
            queryWrapper.lambda().between(AfterSalesComplaint::getClosedDate, afterSalesComplaintPageParam.getStartClosedDate(), afterSalesComplaintPageParam.getEndClosedDate());
        }
        if(ObjectUtil.isAllNotEmpty(afterSalesComplaintPageParam.getSortField(), afterSalesComplaintPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(afterSalesComplaintPageParam.getSortOrder());
            queryWrapper.orderBy(true, afterSalesComplaintPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(afterSalesComplaintPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(AfterSalesComplaint::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(AfterSalesComplaintAddParam afterSalesComplaintAddParam) {
        AfterSalesComplaint afterSalesComplaint = BeanUtil.toBean(afterSalesComplaintAddParam, AfterSalesComplaint.class);
        this.save(afterSalesComplaint);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(AfterSalesComplaintEditParam afterSalesComplaintEditParam) {
        AfterSalesComplaint afterSalesComplaint = this.queryEntity(afterSalesComplaintEditParam.getId());
        BeanUtil.copyProperties(afterSalesComplaintEditParam, afterSalesComplaint);
        this.updateById(afterSalesComplaint);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<AfterSalesComplaintIdParam> afterSalesComplaintIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(afterSalesComplaintIdParamList, AfterSalesComplaintIdParam::getId));
    }

    @Override
    public AfterSalesComplaint detail(AfterSalesComplaintIdParam afterSalesComplaintIdParam) {
        return this.queryEntity(afterSalesComplaintIdParam.getId());
    }

    @Override
    public AfterSalesComplaint queryEntity(String id) {
        AfterSalesComplaint afterSalesComplaint = this.getById(id);
        if(ObjectUtil.isEmpty(afterSalesComplaint)) {
            throw new CommonException("客户投诉不存在，id值为：{}", id);
        }
        return afterSalesComplaint;
    }

}
