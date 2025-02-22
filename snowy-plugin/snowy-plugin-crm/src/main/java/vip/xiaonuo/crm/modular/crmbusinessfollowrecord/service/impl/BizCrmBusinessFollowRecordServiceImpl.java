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
package vip.xiaonuo.crm.modular.crmbusinessfollowrecord.service.impl;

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
import vip.xiaonuo.crm.modular.crmbusinessfollowrecord.entity.BizCrmBusinessFollowRecord;
import vip.xiaonuo.crm.modular.crmbusinessfollowrecord.mapper.BizCrmBusinessFollowRecordMapper;
import vip.xiaonuo.crm.modular.crmbusinessfollowrecord.param.BizCrmBusinessFollowRecordAddParam;
import vip.xiaonuo.crm.modular.crmbusinessfollowrecord.param.BizCrmBusinessFollowRecordEditParam;
import vip.xiaonuo.crm.modular.crmbusinessfollowrecord.param.BizCrmBusinessFollowRecordIdParam;
import vip.xiaonuo.crm.modular.crmbusinessfollowrecord.param.BizCrmBusinessFollowRecordPageParam;
import vip.xiaonuo.crm.modular.crmbusinessfollowrecord.service.BizCrmBusinessFollowRecordService;

import java.util.List;

/**
 * 商机跟进记录Service接口实现类
 *
 * @author wsx
 * @date  2025/02/22 19:23
 **/
@Service
public class BizCrmBusinessFollowRecordServiceImpl extends ServiceImpl<BizCrmBusinessFollowRecordMapper, BizCrmBusinessFollowRecord> implements BizCrmBusinessFollowRecordService {


    @Override
    public Page<BizCrmBusinessFollowRecord> page(BizCrmBusinessFollowRecordPageParam bizCrmBusinessFollowRecordPageParam) {
        QueryWrapper<BizCrmBusinessFollowRecord> queryWrapper = new QueryWrapper<BizCrmBusinessFollowRecord>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizCrmBusinessFollowRecordPageParam.getBusinessId())) {
            queryWrapper.lambda().eq(BizCrmBusinessFollowRecord::getBusinessId, bizCrmBusinessFollowRecordPageParam.getBusinessId());
        }
        if(ObjectUtil.isAllNotEmpty(bizCrmBusinessFollowRecordPageParam.getSortField(), bizCrmBusinessFollowRecordPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizCrmBusinessFollowRecordPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizCrmBusinessFollowRecordPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizCrmBusinessFollowRecordPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizCrmBusinessFollowRecord::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizCrmBusinessFollowRecordAddParam bizCrmBusinessFollowRecordAddParam) {
        BizCrmBusinessFollowRecord bizCrmBusinessFollowRecord = BeanUtil.toBean(bizCrmBusinessFollowRecordAddParam, BizCrmBusinessFollowRecord.class);
        this.save(bizCrmBusinessFollowRecord);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizCrmBusinessFollowRecordEditParam bizCrmBusinessFollowRecordEditParam) {
        BizCrmBusinessFollowRecord bizCrmBusinessFollowRecord = this.queryEntity(bizCrmBusinessFollowRecordEditParam.getId());
        BeanUtil.copyProperties(bizCrmBusinessFollowRecordEditParam, bizCrmBusinessFollowRecord);
        this.updateById(bizCrmBusinessFollowRecord);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizCrmBusinessFollowRecordIdParam> bizCrmBusinessFollowRecordIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizCrmBusinessFollowRecordIdParamList, BizCrmBusinessFollowRecordIdParam::getId));
    }

    @Override
    public BizCrmBusinessFollowRecord detail(BizCrmBusinessFollowRecordIdParam bizCrmBusinessFollowRecordIdParam) {
        return this.queryEntity(bizCrmBusinessFollowRecordIdParam.getId());
    }

    @Override
    public BizCrmBusinessFollowRecord queryEntity(String id) {
        BizCrmBusinessFollowRecord bizCrmBusinessFollowRecord = this.getById(id);
        if(ObjectUtil.isEmpty(bizCrmBusinessFollowRecord)) {
            throw new CommonException("商机跟进记录不存在，id值为：{}", id);
        }
        return bizCrmBusinessFollowRecord;
    }

}
