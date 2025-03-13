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
package vip.xiaonuo.mes.modular.reportrecord.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.data.redis.core.RedisHash;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.mes.modular.reportparm.entity.MesReportParm;
import vip.xiaonuo.mes.modular.reportparm.service.MesReportParmService;
import vip.xiaonuo.mes.modular.reportrecord.entity.BizReportRecord;
import vip.xiaonuo.mes.modular.reportrecord.mapper.BizReportRecordMapper;
import vip.xiaonuo.mes.modular.reportrecord.param.*;
import vip.xiaonuo.mes.modular.reportrecord.service.BizReportRecordService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 报表记录Service接口实现类
 *
 * @author yong
 * @date  2025/03/12 09:47
 **/
@Service
public class BizReportRecordServiceImpl extends ServiceImpl<BizReportRecordMapper, BizReportRecord> implements BizReportRecordService {

    @Resource
    MesReportParmService mesReportParmService;

    @Override
    public Page<BizReportRecord> page(BizReportRecordPageParam bizReportRecordPageParam) {
        QueryWrapper<BizReportRecord> queryWrapper = new QueryWrapper<BizReportRecord>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizReportRecordPageParam.getSortField(), bizReportRecordPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizReportRecordPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizReportRecordPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizReportRecordPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizReportRecord::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizReportRecordAddParam bizReportRecordAddParam) {
        BizReportRecord bizReportRecord = BeanUtil.toBean(bizReportRecordAddParam, BizReportRecord.class);
        this.save(bizReportRecord);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizReportRecordEditParam bizReportRecordEditParam) {
        BizReportRecord bizReportRecord = this.queryEntity(bizReportRecordEditParam.getId());
        BeanUtil.copyProperties(bizReportRecordEditParam, bizReportRecord);
        this.updateById(bizReportRecord);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizReportRecordIdParam> bizReportRecordIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizReportRecordIdParamList, BizReportRecordIdParam::getId));
    }

    @Override
    public BizReportRecord detail(BizReportRecordIdParam bizReportRecordIdParam) {
        return this.queryEntity(bizReportRecordIdParam.getId());
    }

    @Override
    public BizReportRecord queryEntity(String id) {
        BizReportRecord bizReportRecord = this.getById(id);
        if(ObjectUtil.isEmpty(bizReportRecord)) {
            throw new CommonException("报表记录不存在，id值为：{}", id);
        }
        return bizReportRecord;
    }

    @Override
    public List<Map<String, Object>> getRecordByDate(BizReportRecordDetailParam bizReportRecordDetailParam) {
        List<BizReportRecord> listRecord = this.list(new QueryWrapper<BizReportRecord>().lambda()
                .eq(BizReportRecord::getReportId, bizReportRecordDetailParam.getReportId()).eq(BizReportRecord::getRecodrDate, bizReportRecordDetailParam.getReportDate()));
        if(CollUtil.isEmpty(listRecord)) {
            List<MesReportParm> list = mesReportParmService.list(new QueryWrapper<MesReportParm>().lambda().in(MesReportParm::getReportId, bizReportRecordDetailParam.getReportId()));

            return list.stream().map(x-> BeanUtil.beanToMap(x,"parmCode","parmValue")).collect(Collectors.toList());
        }
        return listRecord.stream().map(x-> BeanUtil.beanToMap(x,"parmCode","parmValue")).collect(Collectors.toList());
    }

    @Override
    public void addOrUpdate(BizReportRecordAddOrUpdateParam bizReportRecordAddOrUpdateParam) {
        this.remove(new QueryWrapper<BizReportRecord>().lambda().eq(BizReportRecord::getReportId, bizReportRecordAddOrUpdateParam.getReportId()).eq(BizReportRecord::getRecodrDate, bizReportRecordAddOrUpdateParam.getRecodrDate()));
        bizReportRecordAddOrUpdateParam.getDetails().stream().forEach(x->{
            x.setReportId(bizReportRecordAddOrUpdateParam.getReportId());
            x.setRecodrDate(bizReportRecordAddOrUpdateParam.getRecodrDate());
        });
        this.saveBatch(BeanUtil.copyToList(bizReportRecordAddOrUpdateParam.getDetails(),BizReportRecord.class));
    }
}
