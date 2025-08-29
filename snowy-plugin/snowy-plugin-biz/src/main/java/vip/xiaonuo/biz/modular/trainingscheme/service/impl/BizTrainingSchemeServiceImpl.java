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
package vip.xiaonuo.biz.modular.trainingscheme.service.impl;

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
import vip.xiaonuo.biz.modular.trainingscheme.entity.BizTrainingScheme;
import vip.xiaonuo.biz.modular.trainingscheme.mapper.BizTrainingSchemeMapper;
import vip.xiaonuo.biz.modular.trainingscheme.param.BizTrainingSchemeAddParam;
import vip.xiaonuo.biz.modular.trainingscheme.param.BizTrainingSchemeEditParam;
import vip.xiaonuo.biz.modular.trainingscheme.param.BizTrainingSchemeIdParam;
import vip.xiaonuo.biz.modular.trainingscheme.param.BizTrainingSchemePageParam;
import vip.xiaonuo.biz.modular.trainingscheme.service.BizTrainingSchemeService;

import java.util.List;

/**
 * 培训计划Service接口实现类
 *
 * @author wsx
 * @date  2025/08/28 17:44
 **/
@Service
public class BizTrainingSchemeServiceImpl extends ServiceImpl<BizTrainingSchemeMapper, BizTrainingScheme> implements BizTrainingSchemeService {


    @Override
    public Page<BizTrainingScheme> page(BizTrainingSchemePageParam bizTrainingSchemePageParam) {
        QueryWrapper<BizTrainingScheme> queryWrapper = new QueryWrapper<BizTrainingScheme>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizTrainingSchemePageParam.getStartStartTime()) && ObjectUtil.isNotEmpty(bizTrainingSchemePageParam.getEndStartTime())) {
            queryWrapper.lambda().between(BizTrainingScheme::getStartTime, bizTrainingSchemePageParam.getStartStartTime(), bizTrainingSchemePageParam.getEndStartTime());
        }
        if(ObjectUtil.isNotEmpty(bizTrainingSchemePageParam.getStartEndTime()) && ObjectUtil.isNotEmpty(bizTrainingSchemePageParam.getEndEndTime())) {
            queryWrapper.lambda().between(BizTrainingScheme::getEndTime, bizTrainingSchemePageParam.getStartEndTime(), bizTrainingSchemePageParam.getEndEndTime());
        }
        if(ObjectUtil.isNotEmpty(bizTrainingSchemePageParam.getSchemeName())) {
            queryWrapper.lambda().like(BizTrainingScheme::getSchemeName, bizTrainingSchemePageParam.getSchemeName());
        }
        if(ObjectUtil.isNotEmpty(bizTrainingSchemePageParam.getTeacherId())) {
            queryWrapper.lambda().eq(BizTrainingScheme::getTeacherId, bizTrainingSchemePageParam.getTeacherId());
        }
        if(ObjectUtil.isAllNotEmpty(bizTrainingSchemePageParam.getSortField(), bizTrainingSchemePageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizTrainingSchemePageParam.getSortOrder());
            queryWrapper.orderBy(true, bizTrainingSchemePageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizTrainingSchemePageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizTrainingScheme::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizTrainingSchemeAddParam bizTrainingSchemeAddParam) {
        BizTrainingScheme bizTrainingScheme = BeanUtil.toBean(bizTrainingSchemeAddParam, BizTrainingScheme.class);
        this.save(bizTrainingScheme);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizTrainingSchemeEditParam bizTrainingSchemeEditParam) {
        BizTrainingScheme bizTrainingScheme = this.queryEntity(bizTrainingSchemeEditParam.getId());
        BeanUtil.copyProperties(bizTrainingSchemeEditParam, bizTrainingScheme);
        this.updateById(bizTrainingScheme);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizTrainingSchemeIdParam> bizTrainingSchemeIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizTrainingSchemeIdParamList, BizTrainingSchemeIdParam::getId));
    }

    @Override
    public BizTrainingScheme detail(BizTrainingSchemeIdParam bizTrainingSchemeIdParam) {
        return this.queryEntity(bizTrainingSchemeIdParam.getId());
    }

    @Override
    public BizTrainingScheme queryEntity(String id) {
        BizTrainingScheme bizTrainingScheme = this.getById(id);
        if(ObjectUtil.isEmpty(bizTrainingScheme)) {
            throw new CommonException("培训计划不存在，id值为：{}", id);
        }
        return bizTrainingScheme;
    }

}
