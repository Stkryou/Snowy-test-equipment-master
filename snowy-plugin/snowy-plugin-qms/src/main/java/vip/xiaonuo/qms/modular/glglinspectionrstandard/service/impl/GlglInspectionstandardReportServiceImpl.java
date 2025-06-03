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
package vip.xiaonuo.qms.modular.glglinspectionrstandard.service.impl;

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
import vip.xiaonuo.qms.modular.glglinspectionrstandard.entity.GlglInspectionstandardReport;
import vip.xiaonuo.qms.modular.glglinspectionrstandard.mapper.GlglInspectionstandardReportMapper;
import vip.xiaonuo.qms.modular.glglinspectionrstandard.param.GlglInspectionstandardReportAddParam;
import vip.xiaonuo.qms.modular.glglinspectionrstandard.param.GlglInspectionstandardReportEditParam;
import vip.xiaonuo.qms.modular.glglinspectionrstandard.param.GlglInspectionstandardReportIdParam;
import vip.xiaonuo.qms.modular.glglinspectionrstandard.param.GlglInspectionstandardReportPageParam;
import vip.xiaonuo.qms.modular.glglinspectionrstandard.service.GlglInspectionstandardReportService;

import java.util.List;

/**
 * 质量管理-检测报告Service接口实现类
 *
 * @author zhangp
 * @date  2025/05/29 15:35
 **/
@Service
public class GlglInspectionstandardReportServiceImpl extends ServiceImpl<GlglInspectionstandardReportMapper, GlglInspectionstandardReport> implements GlglInspectionstandardReportService {


    @Override
    public Page<GlglInspectionstandardReport> page(GlglInspectionstandardReportPageParam glglInspectionstandardReportPageParam) {
        QueryWrapper<GlglInspectionstandardReport> queryWrapper = new QueryWrapper<GlglInspectionstandardReport>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(glglInspectionstandardReportPageParam.getBatch())) {
            queryWrapper.lambda().like(GlglInspectionstandardReport::getBatch, glglInspectionstandardReportPageParam.getBatch());
        }
        if(ObjectUtil.isNotEmpty(glglInspectionstandardReportPageParam.getName())) {
            queryWrapper.lambda().like(GlglInspectionstandardReport::getName, glglInspectionstandardReportPageParam.getName());
        }
        if(ObjectUtil.isNotEmpty(glglInspectionstandardReportPageParam.getStartDate()) && ObjectUtil.isNotEmpty(glglInspectionstandardReportPageParam.getEndDate())) {
            queryWrapper.lambda().between(GlglInspectionstandardReport::getDate, glglInspectionstandardReportPageParam.getStartDate(), glglInspectionstandardReportPageParam.getEndDate());
        }
        if(ObjectUtil.isAllNotEmpty(glglInspectionstandardReportPageParam.getSortField(), glglInspectionstandardReportPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(glglInspectionstandardReportPageParam.getSortOrder());
            queryWrapper.orderBy(true, glglInspectionstandardReportPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(glglInspectionstandardReportPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(GlglInspectionstandardReport::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(GlglInspectionstandardReportAddParam glglInspectionstandardReportAddParam) {
        GlglInspectionstandardReport glglInspectionstandardReport = BeanUtil.toBean(glglInspectionstandardReportAddParam, GlglInspectionstandardReport.class);
        this.save(glglInspectionstandardReport);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(GlglInspectionstandardReportEditParam glglInspectionstandardReportEditParam) {
        GlglInspectionstandardReport glglInspectionstandardReport = this.queryEntity(glglInspectionstandardReportEditParam.getId());
        BeanUtil.copyProperties(glglInspectionstandardReportEditParam, glglInspectionstandardReport);
        this.updateById(glglInspectionstandardReport);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<GlglInspectionstandardReportIdParam> glglInspectionstandardReportIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(glglInspectionstandardReportIdParamList, GlglInspectionstandardReportIdParam::getId));
    }

    @Override
    public GlglInspectionstandardReport detail(GlglInspectionstandardReportIdParam glglInspectionstandardReportIdParam) {
        return this.queryEntity(glglInspectionstandardReportIdParam.getId());
    }

    @Override
    public GlglInspectionstandardReport queryEntity(String id) {
        GlglInspectionstandardReport glglInspectionstandardReport = this.getById(id);
        if(ObjectUtil.isEmpty(glglInspectionstandardReport)) {
            throw new CommonException("质量管理-检测报告不存在，id值为：{}", id);
        }
        return glglInspectionstandardReport;
    }

}
