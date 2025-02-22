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
package vip.xiaonuo.crm.modular.cluerecord.service.impl;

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
import vip.xiaonuo.crm.modular.cluerecord.entity.BizCrmClueRecord;
import vip.xiaonuo.crm.modular.cluerecord.mapper.BizCrmClueRecordMapper;
import vip.xiaonuo.crm.modular.cluerecord.param.BizCrmClueRecordAddParam;
import vip.xiaonuo.crm.modular.cluerecord.param.BizCrmClueRecordEditParam;
import vip.xiaonuo.crm.modular.cluerecord.param.BizCrmClueRecordIdParam;
import vip.xiaonuo.crm.modular.cluerecord.param.BizCrmClueRecordPageParam;
import vip.xiaonuo.crm.modular.cluerecord.service.BizCrmClueRecordService;

import java.util.List;

/**
 * 线索跟进记录Service接口实现类
 *
 * @author wsx
 * @date  2025/02/22 16:10
 **/
@Service
public class BizCrmClueRecordServiceImpl extends ServiceImpl<BizCrmClueRecordMapper, BizCrmClueRecord> implements BizCrmClueRecordService {


    @Override
    public Page<BizCrmClueRecord> page(BizCrmClueRecordPageParam bizCrmClueRecordPageParam) {
        QueryWrapper<BizCrmClueRecord> queryWrapper = new QueryWrapper<BizCrmClueRecord>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizCrmClueRecordPageParam.getClueId())) {
            queryWrapper.lambda().eq(BizCrmClueRecord::getClueId, bizCrmClueRecordPageParam.getClueId());
        }
        if(ObjectUtil.isAllNotEmpty(bizCrmClueRecordPageParam.getSortField(), bizCrmClueRecordPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizCrmClueRecordPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizCrmClueRecordPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizCrmClueRecordPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizCrmClueRecord::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizCrmClueRecordAddParam bizCrmClueRecordAddParam) {
        BizCrmClueRecord bizCrmClueRecord = BeanUtil.toBean(bizCrmClueRecordAddParam, BizCrmClueRecord.class);
        this.save(bizCrmClueRecord);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizCrmClueRecordEditParam bizCrmClueRecordEditParam) {
        BizCrmClueRecord bizCrmClueRecord = this.queryEntity(bizCrmClueRecordEditParam.getId());
        BeanUtil.copyProperties(bizCrmClueRecordEditParam, bizCrmClueRecord);
        this.updateById(bizCrmClueRecord);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizCrmClueRecordIdParam> bizCrmClueRecordIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizCrmClueRecordIdParamList, BizCrmClueRecordIdParam::getId));
    }

    @Override
    public BizCrmClueRecord detail(BizCrmClueRecordIdParam bizCrmClueRecordIdParam) {
        return this.queryEntity(bizCrmClueRecordIdParam.getId());
    }

    @Override
    public BizCrmClueRecord queryEntity(String id) {
        BizCrmClueRecord bizCrmClueRecord = this.getById(id);
        if(ObjectUtil.isEmpty(bizCrmClueRecord)) {
            throw new CommonException("线索跟进记录不存在，id值为：{}", id);
        }
        return bizCrmClueRecord;
    }

    @Override
    public List<BizCrmClueRecord> getListByClueId(String clueId) {
        if (ObjectUtil.isEmpty(clueId)){
            throw new CommonException("线索Id不能为空");
        }
        QueryWrapper<BizCrmClueRecord> queryWrapper = new QueryWrapper<BizCrmClueRecord>().checkSqlInjection();
        queryWrapper.lambda().eq(BizCrmClueRecord::getClueId, clueId);
        return this.list(queryWrapper);
    }

}
