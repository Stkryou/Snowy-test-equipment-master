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
package vip.xiaonuo.biz.modular.humanresourcerecord.service.impl;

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
import vip.xiaonuo.biz.modular.humanresourcerecord.entity.HumanresourceRecord;
import vip.xiaonuo.biz.modular.humanresourcerecord.mapper.HumanresourceRecordMapper;
import vip.xiaonuo.biz.modular.humanresourcerecord.param.HumanresourceRecordAddParam;
import vip.xiaonuo.biz.modular.humanresourcerecord.param.HumanresourceRecordEditParam;
import vip.xiaonuo.biz.modular.humanresourcerecord.param.HumanresourceRecordIdParam;
import vip.xiaonuo.biz.modular.humanresourcerecord.param.HumanresourceRecordPageParam;
import vip.xiaonuo.biz.modular.humanresourcerecord.service.HumanresourceRecordService;

import java.util.List;

/**
 * 人事管理_人事档案Service接口实现类
 *
 * @author zhangp
 * @date  2025/05/06 14:25
 **/
@Service
public class HumanresourceRecordServiceImpl extends ServiceImpl<HumanresourceRecordMapper, HumanresourceRecord> implements HumanresourceRecordService {


    @Override
    public Page<HumanresourceRecord> page(HumanresourceRecordPageParam humanresourceRecordPageParam) {
        QueryWrapper<HumanresourceRecord> queryWrapper = new QueryWrapper<HumanresourceRecord>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(humanresourceRecordPageParam.getName())) {
            queryWrapper.lambda().eq(HumanresourceRecord::getName, humanresourceRecordPageParam.getName());
        }
        if(ObjectUtil.isNotEmpty(humanresourceRecordPageParam.getStatus())) {
            queryWrapper.lambda().eq(HumanresourceRecord::getStatus, humanresourceRecordPageParam.getStatus());
        }
        if(ObjectUtil.isAllNotEmpty(humanresourceRecordPageParam.getSortField(), humanresourceRecordPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(humanresourceRecordPageParam.getSortOrder());
            queryWrapper.orderBy(true, humanresourceRecordPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(humanresourceRecordPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(HumanresourceRecord::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(HumanresourceRecordAddParam humanresourceRecordAddParam) {
        HumanresourceRecord humanresourceRecord = BeanUtil.toBean(humanresourceRecordAddParam, HumanresourceRecord.class);
        this.save(humanresourceRecord);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(HumanresourceRecordEditParam humanresourceRecordEditParam) {
        HumanresourceRecord humanresourceRecord = this.queryEntity(humanresourceRecordEditParam.getId());
        BeanUtil.copyProperties(humanresourceRecordEditParam, humanresourceRecord);
        this.updateById(humanresourceRecord);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<HumanresourceRecordIdParam> humanresourceRecordIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(humanresourceRecordIdParamList, HumanresourceRecordIdParam::getId));
    }

    @Override
    public HumanresourceRecord detail(HumanresourceRecordIdParam humanresourceRecordIdParam) {
        return this.queryEntity(humanresourceRecordIdParam.getId());
    }

    @Override
    public HumanresourceRecord queryEntity(String id) {
        HumanresourceRecord humanresourceRecord = this.getById(id);
        if(ObjectUtil.isEmpty(humanresourceRecord)) {
            throw new CommonException("人事管理_人事档案不存在，id值为：{}", id);
        }
        return humanresourceRecord;
    }

}
