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
package vip.xiaonuo.mes.modular.report.service.impl;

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
import vip.xiaonuo.mes.modular.report.entity.BizReport;
import vip.xiaonuo.mes.modular.report.mapper.BizReportMapper;
import vip.xiaonuo.mes.modular.report.param.BizReportAddParam;
import vip.xiaonuo.mes.modular.report.param.BizReportEditParam;
import vip.xiaonuo.mes.modular.report.param.BizReportIdParam;
import vip.xiaonuo.mes.modular.report.param.BizReportPageParam;
import vip.xiaonuo.mes.modular.report.service.BizReportService;

import java.util.List;

/**
 * 报表Service接口实现类
 *
 * @author qf
 * @date  2025/03/06 21:53
 **/
@Service
public class BizReportServiceImpl extends ServiceImpl<BizReportMapper, BizReport> implements BizReportService {


    @Override
    public Page<BizReport> page(BizReportPageParam bizReportPageParam) {
        QueryWrapper<BizReport> queryWrapper = new QueryWrapper<BizReport>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizReportPageParam.getCategoryId())) {
            queryWrapper.lambda().like(BizReport::getCategoryId, bizReportPageParam.getCategoryId());
        }
        if(ObjectUtil.isNotEmpty(bizReportPageParam.getReportName())) {
            queryWrapper.lambda().like(BizReport::getReportName, bizReportPageParam.getReportName());
        }
        if(ObjectUtil.isNotEmpty(bizReportPageParam.getReportCycle())) {
            queryWrapper.lambda().like(BizReport::getReportCycle, bizReportPageParam.getReportCycle());
        }
        if(ObjectUtil.isAllNotEmpty(bizReportPageParam.getSortField(), bizReportPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizReportPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizReportPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizReportPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizReport::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizReportAddParam bizReportAddParam) {
        BizReport bizReport = BeanUtil.toBean(bizReportAddParam, BizReport.class);
        this.save(bizReport);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizReportEditParam bizReportEditParam) {
        BizReport bizReport = this.queryEntity(bizReportEditParam.getId());
        BeanUtil.copyProperties(bizReportEditParam, bizReport);
        this.updateById(bizReport);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizReportIdParam> bizReportIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizReportIdParamList, BizReportIdParam::getId));
    }

    @Override
    public BizReport detail(BizReportIdParam bizReportIdParam) {
        return this.queryEntity(bizReportIdParam.getId());
    }

    @Override
    public BizReport queryEntity(String id) {
        BizReport bizReport = this.getById(id);
        if(ObjectUtil.isEmpty(bizReport)) {
            throw new CommonException("报表不存在，id值为：{}", id);
        }
        return bizReport;
    }

}
