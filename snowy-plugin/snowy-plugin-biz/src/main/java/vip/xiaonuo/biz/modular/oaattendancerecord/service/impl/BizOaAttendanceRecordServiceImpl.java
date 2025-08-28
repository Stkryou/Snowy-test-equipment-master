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
package vip.xiaonuo.biz.modular.oaattendancerecord.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.modular.oaattendance.entity.BizOaAttendance;
import vip.xiaonuo.biz.modular.oaattendance.service.BizOaAttendanceService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.oaattendancerecord.entity.BizOaAttendanceRecord;
import vip.xiaonuo.biz.modular.oaattendancerecord.mapper.BizOaAttendanceRecordMapper;
import vip.xiaonuo.biz.modular.oaattendancerecord.param.BizOaAttendanceRecordAddParam;
import vip.xiaonuo.biz.modular.oaattendancerecord.param.BizOaAttendanceRecordEditParam;
import vip.xiaonuo.biz.modular.oaattendancerecord.param.BizOaAttendanceRecordIdParam;
import vip.xiaonuo.biz.modular.oaattendancerecord.param.BizOaAttendanceRecordPageParam;
import vip.xiaonuo.biz.modular.oaattendancerecord.service.BizOaAttendanceRecordService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * 考勤记录Service接口实现类
 *
 * @author wsx
 * @date  2025/08/28 10:50
 **/
@Service
public class BizOaAttendanceRecordServiceImpl extends ServiceImpl<BizOaAttendanceRecordMapper, BizOaAttendanceRecord> implements BizOaAttendanceRecordService {

    @Resource
    private BizOaAttendanceService bizOaAttendanceService;

    @Override
    public Page<BizOaAttendanceRecord> page(BizOaAttendanceRecordPageParam bizOaAttendanceRecordPageParam) {
        QueryWrapper<BizOaAttendanceRecord> queryWrapper = new QueryWrapper<BizOaAttendanceRecord>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizOaAttendanceRecordPageParam.getSortField(), bizOaAttendanceRecordPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizOaAttendanceRecordPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizOaAttendanceRecordPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizOaAttendanceRecordPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizOaAttendanceRecord::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizOaAttendanceRecordAddParam bizOaAttendanceRecordAddParam) {
        BizOaAttendanceRecord bizOaAttendanceRecord = BeanUtil.toBean(bizOaAttendanceRecordAddParam, BizOaAttendanceRecord.class);
        this.save(bizOaAttendanceRecord);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizOaAttendanceRecordEditParam bizOaAttendanceRecordEditParam) {
        BizOaAttendanceRecord bizOaAttendanceRecord = this.queryEntity(bizOaAttendanceRecordEditParam.getId());
        BeanUtil.copyProperties(bizOaAttendanceRecordEditParam, bizOaAttendanceRecord);
        this.updateById(bizOaAttendanceRecord);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizOaAttendanceRecordIdParam> bizOaAttendanceRecordIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizOaAttendanceRecordIdParamList, BizOaAttendanceRecordIdParam::getId));
    }

    @Override
    public BizOaAttendanceRecord detail(BizOaAttendanceRecordIdParam bizOaAttendanceRecordIdParam) {
        return this.queryEntity(bizOaAttendanceRecordIdParam.getId());
    }

    @Override
    public BizOaAttendanceRecord queryEntity(String id) {
        BizOaAttendanceRecord bizOaAttendanceRecord = this.getById(id);
        if(ObjectUtil.isEmpty(bizOaAttendanceRecord)) {
            throw new CommonException("考勤记录不存在，id值为：{}", id);
        }
        return bizOaAttendanceRecord;
    }

    @Override
    public List<BizOaAttendanceRecord> today() {
        QueryWrapper<BizOaAttendance> bizOaAttendanceQueryWrapper = new QueryWrapper<>();
        bizOaAttendanceQueryWrapper.lambda().eq(BizOaAttendance::getAttendanceDate, LocalDate.now());
        bizOaAttendanceQueryWrapper.lambda().eq(BizOaAttendance::getUserId, StpUtil.getLoginIdAsString());
        BizOaAttendance bizOaAttendance = bizOaAttendanceService.getOne(bizOaAttendanceQueryWrapper);
        if (ObjectUtil.isEmpty(bizOaAttendance)){
            return new ArrayList<>();
        }
        QueryWrapper<BizOaAttendanceRecord> bizOaAttendanceRecordQueryWrapper = new QueryWrapper<>();
        bizOaAttendanceRecordQueryWrapper.lambda().eq(BizOaAttendanceRecord::getAttendanceId,bizOaAttendance.getId());
        return this.list(bizOaAttendanceRecordQueryWrapper);
    }

}
