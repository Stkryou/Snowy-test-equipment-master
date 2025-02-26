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
package vip.xiaonuo.biz.modular.salary.service.impl;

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
import vip.xiaonuo.biz.modular.user.entity.BizUser;
import vip.xiaonuo.biz.modular.user.service.BizUserService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.salary.entity.BizSalary;
import vip.xiaonuo.biz.modular.salary.mapper.BizSalaryMapper;
import vip.xiaonuo.biz.modular.salary.param.BizSalaryAddParam;
import vip.xiaonuo.biz.modular.salary.param.BizSalaryEditParam;
import vip.xiaonuo.biz.modular.salary.param.BizSalaryIdParam;
import vip.xiaonuo.biz.modular.salary.param.BizSalaryPageParam;
import vip.xiaonuo.biz.modular.salary.service.BizSalaryService;

import java.util.List;

/**
 * 工资表Service接口实现类
 *
 * @author wsx
 * @date  2025/02/26 15:21
 **/
@Service
public class BizSalaryServiceImpl extends ServiceImpl<BizSalaryMapper, BizSalary> implements BizSalaryService {

    @Resource
    private BizUserService bizUserService;

    @Override
    public Page<BizSalary> page(BizSalaryPageParam bizSalaryPageParam) {
        QueryWrapper<BizSalary> queryWrapper = new QueryWrapper<BizSalary>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizSalaryPageParam.getUserId())) {
            queryWrapper.lambda().eq(BizSalary::getUserId, bizSalaryPageParam.getUserId());
        }
        if(ObjectUtil.isAllNotEmpty(bizSalaryPageParam.getSortField(), bizSalaryPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizSalaryPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizSalaryPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizSalaryPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizSalary::getId);
        }
        if (ObjectUtil.isNotEmpty(bizSalaryPageParam.getStartTime()) && ObjectUtil.isNotEmpty(bizSalaryPageParam.getEndTime())){
            queryWrapper.lambda().between(BizSalary::getPaymentDate, bizSalaryPageParam.getStartTime(), bizSalaryPageParam.getEndTime());
        }
        if (ObjectUtil.isNotEmpty(bizSalaryPageParam.getUserName())){
            List<BizUser> userList = bizUserService.list(new QueryWrapper<BizUser>().lambda().like(BizUser::getName, bizSalaryPageParam.getUserName()));
            if (CollUtil.isNotEmpty(userList)){
                queryWrapper.lambda().in(BizSalary::getUserId, CollUtil.getFieldValues(userList, "id", String.class));
            }else {
                return new Page<>();
            }
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizSalaryAddParam bizSalaryAddParam) {
        BizSalary bizSalary = BeanUtil.toBean(bizSalaryAddParam, BizSalary.class);
        this.save(bizSalary);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizSalaryEditParam bizSalaryEditParam) {
        BizSalary bizSalary = this.queryEntity(bizSalaryEditParam.getId());
        BeanUtil.copyProperties(bizSalaryEditParam, bizSalary);
        this.updateById(bizSalary);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizSalaryIdParam> bizSalaryIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizSalaryIdParamList, BizSalaryIdParam::getId));
    }

    @Override
    public BizSalary detail(BizSalaryIdParam bizSalaryIdParam) {
        return this.queryEntity(bizSalaryIdParam.getId());
    }

    @Override
    public BizSalary queryEntity(String id) {
        BizSalary bizSalary = this.getById(id);
        if(ObjectUtil.isEmpty(bizSalary)) {
            throw new CommonException("工资表不存在，id值为：{}", id);
        }
        return bizSalary;
    }

}
