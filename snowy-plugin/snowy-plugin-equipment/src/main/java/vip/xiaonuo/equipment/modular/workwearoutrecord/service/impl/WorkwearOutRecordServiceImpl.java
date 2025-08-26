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
package vip.xiaonuo.equipment.modular.workwearoutrecord.service.impl;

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
import vip.xiaonuo.equipment.modular.workwearoutrecord.entity.WorkwearOutRecord;
import vip.xiaonuo.equipment.modular.workwearoutrecord.mapper.WorkwearOutRecordMapper;
import vip.xiaonuo.equipment.modular.workwearoutrecord.param.WorkwearOutRecordAddParam;
import vip.xiaonuo.equipment.modular.workwearoutrecord.param.WorkwearOutRecordEditParam;
import vip.xiaonuo.equipment.modular.workwearoutrecord.param.WorkwearOutRecordIdParam;
import vip.xiaonuo.equipment.modular.workwearoutrecord.param.WorkwearOutRecordPageParam;
import vip.xiaonuo.equipment.modular.workwearoutrecord.service.WorkwearOutRecordService;

import java.util.List;

/**
 * 工装出库报表Service接口实现类
 *
 * @author anran
 * @date  2025/08/26 10:31
 **/
@Service
public class WorkwearOutRecordServiceImpl extends ServiceImpl<WorkwearOutRecordMapper, WorkwearOutRecord> implements WorkwearOutRecordService {


    @Override
    public Page<WorkwearOutRecord> page(WorkwearOutRecordPageParam workwearOutRecordPageParam) {
        QueryWrapper<WorkwearOutRecord> queryWrapper = new QueryWrapper<WorkwearOutRecord>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(workwearOutRecordPageParam.getSortField(), workwearOutRecordPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(workwearOutRecordPageParam.getSortOrder());
            queryWrapper.orderBy(true, workwearOutRecordPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(workwearOutRecordPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(WorkwearOutRecord::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(WorkwearOutRecordAddParam workwearOutRecordAddParam) {
        WorkwearOutRecord workwearOutRecord = BeanUtil.toBean(workwearOutRecordAddParam, WorkwearOutRecord.class);
        this.save(workwearOutRecord);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(WorkwearOutRecordEditParam workwearOutRecordEditParam) {
        WorkwearOutRecord workwearOutRecord = this.queryEntity(workwearOutRecordEditParam.getId());
        BeanUtil.copyProperties(workwearOutRecordEditParam, workwearOutRecord);
        this.updateById(workwearOutRecord);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<WorkwearOutRecordIdParam> workwearOutRecordIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(workwearOutRecordIdParamList, WorkwearOutRecordIdParam::getId));
    }

    @Override
    public WorkwearOutRecord detail(WorkwearOutRecordIdParam workwearOutRecordIdParam) {
        return this.queryEntity(workwearOutRecordIdParam.getId());
    }

    @Override
    public WorkwearOutRecord queryEntity(String id) {
        WorkwearOutRecord workwearOutRecord = this.getById(id);
        if(ObjectUtil.isEmpty(workwearOutRecord)) {
            throw new CommonException("工装出库报表不存在，id值为：{}", id);
        }
        return workwearOutRecord;
    }

}
