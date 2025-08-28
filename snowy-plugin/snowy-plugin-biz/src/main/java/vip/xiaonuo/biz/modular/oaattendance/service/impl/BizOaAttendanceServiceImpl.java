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
package vip.xiaonuo.biz.modular.oaattendance.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.modular.oaattendance.vo.BizOaAttendanceVO;
import vip.xiaonuo.biz.modular.oaattendancerecord.entity.BizOaAttendanceRecord;
import vip.xiaonuo.biz.modular.oaattendancerecord.service.BizOaAttendanceRecordService;
import vip.xiaonuo.biz.modular.user.entity.BizUser;
import vip.xiaonuo.biz.modular.user.service.BizUserService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.oaattendance.entity.BizOaAttendance;
import vip.xiaonuo.biz.modular.oaattendance.mapper.BizOaAttendanceMapper;
import vip.xiaonuo.biz.modular.oaattendance.param.BizOaAttendanceAddParam;
import vip.xiaonuo.biz.modular.oaattendance.param.BizOaAttendanceEditParam;
import vip.xiaonuo.biz.modular.oaattendance.param.BizOaAttendanceIdParam;
import vip.xiaonuo.biz.modular.oaattendance.param.BizOaAttendancePageParam;
import vip.xiaonuo.biz.modular.oaattendance.service.BizOaAttendanceService;

import java.time.LocalDate;
import java.util.List;

/**
 * 考勤主表Service接口实现类
 *
 * @author wsx
 * @date  2025/08/28 10:49
 **/
@Service
public class BizOaAttendanceServiceImpl extends ServiceImpl<BizOaAttendanceMapper, BizOaAttendance> implements BizOaAttendanceService {


    @Resource
    private BizOaAttendanceRecordService bizOaAttendanceRecordService;

    @Resource
    private BizUserService bizUserService;

    @Override
    public Page<BizOaAttendanceVO> page(BizOaAttendancePageParam bizOaAttendancePageParam) {
        QueryWrapper<BizOaAttendanceVO> bizOaAttendanceVOQueryWrapper = new QueryWrapper<>();
        if (ObjectUtil.isAllNotEmpty(bizOaAttendancePageParam.getAttendanceDateStart(), bizOaAttendancePageParam.getAttendanceDateEnd())){
            bizOaAttendanceVOQueryWrapper.between("b.attendance_date", bizOaAttendancePageParam.getAttendanceDateStart(), bizOaAttendancePageParam.getAttendanceDateEnd());
        }
        if (ObjectUtil.isNotEmpty(bizOaAttendancePageParam.getUserName())){
            QueryWrapper<BizUser> bizUserQueryWrapper = new QueryWrapper<>();
            bizUserQueryWrapper.lambda().like(BizUser::getName, bizOaAttendancePageParam.getUserName());
            List<BizUser> userList = bizUserService.list(bizUserQueryWrapper);
            if (CollUtil.isNotEmpty(userList)){
                bizOaAttendanceVOQueryWrapper.in("b.user_id", CollUtil.getFieldValues(userList, "id", String.class));
            }else {
                return new Page<>();
            }

        }
        return this.baseMapper.bizOaAttendanceVOPage(CommonPageRequest.defaultPage(), bizOaAttendanceVOQueryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizOaAttendanceAddParam bizOaAttendanceAddParam) {
        QueryWrapper<BizOaAttendance> bizOaAttendanceQueryWrapper = new QueryWrapper<>();
        bizOaAttendanceQueryWrapper.lambda().eq(BizOaAttendance::getUserId, StpUtil.getLoginIdAsString());
        bizOaAttendanceQueryWrapper.lambda().eq(BizOaAttendance::getAttendanceDate,LocalDate.now());
        BizOaAttendance bizOaAttendance = new BizOaAttendance();
        if (this.count(bizOaAttendanceQueryWrapper) == 0){
            bizOaAttendance.setAttendanceType(0);
            bizOaAttendance.setUserId(StpUtil.getLoginIdAsString());
            bizOaAttendance.setAttendanceDate(LocalDate.now());
            this.save(bizOaAttendance);
        }else{
            bizOaAttendance = this.getOne(bizOaAttendanceQueryWrapper);
        }
        QueryWrapper<BizOaAttendanceRecord> bizOaAttendanceRecordQueryWrapper = new QueryWrapper<>();
        bizOaAttendanceRecordQueryWrapper.lambda().eq(BizOaAttendanceRecord::getAttendanceId,bizOaAttendance.getId());
        if (bizOaAttendanceAddParam.getClockType() == 0) {
            bizOaAttendanceRecordQueryWrapper.lambda().eq(BizOaAttendanceRecord::getRecordType,0);
            BizOaAttendanceRecord one = bizOaAttendanceRecordService.getOne(bizOaAttendanceRecordQueryWrapper);
            if (ObjectUtil.isNotEmpty(one)){
                throw new CommonException("您上班已打卡，请勿重复打卡");
            }else{
                BizOaAttendanceRecord bizOaAttendanceRecord = new BizOaAttendanceRecord();
                bizOaAttendanceRecord.setAttendanceId(bizOaAttendance.getId());
                bizOaAttendanceRecord.setRecordType(0);
                bizOaAttendanceRecord.setLateFlag(bizOaAttendanceAddParam.getIsLate());
                bizOaAttendanceRecord.setClockTime(DateUtil.date());
                bizOaAttendanceRecord.setClockAddress(bizOaAttendanceAddParam.getClockAddress());
                bizOaAttendanceRecordService.save(bizOaAttendanceRecord);
            }
        }else {
            bizOaAttendanceRecordQueryWrapper.lambda().eq(BizOaAttendanceRecord::getRecordType,1);
            BizOaAttendanceRecord one = bizOaAttendanceRecordService.getOne(bizOaAttendanceRecordQueryWrapper);
            if (ObjectUtil.isNotEmpty(one)){
                throw new CommonException("您下班已打卡,请勿重复打卡");
            }else{
                BizOaAttendanceRecord bizOaAttendanceRecord = new BizOaAttendanceRecord();
                bizOaAttendanceRecord.setAttendanceId(bizOaAttendance.getId());
                bizOaAttendanceRecord.setRecordType(1);
                bizOaAttendanceRecord.setClockTime(DateUtil.date());
                bizOaAttendanceRecord.setLateFlag(bizOaAttendanceAddParam.getIsLate());
                bizOaAttendanceRecord.setClockAddress(bizOaAttendanceAddParam.getClockAddress());
                bizOaAttendanceRecordService.save(bizOaAttendanceRecord);
            }
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizOaAttendanceEditParam bizOaAttendanceEditParam) {
        BizOaAttendance bizOaAttendance = this.queryEntity(bizOaAttendanceEditParam.getId());
        BeanUtil.copyProperties(bizOaAttendanceEditParam, bizOaAttendance);
        this.updateById(bizOaAttendance);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizOaAttendanceIdParam> bizOaAttendanceIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizOaAttendanceIdParamList, BizOaAttendanceIdParam::getId));
    }

    @Override
    public BizOaAttendance detail(BizOaAttendanceIdParam bizOaAttendanceIdParam) {
        return this.queryEntity(bizOaAttendanceIdParam.getId());
    }

    @Override
    public BizOaAttendance queryEntity(String id) {
        BizOaAttendance bizOaAttendance = this.getById(id);
        if(ObjectUtil.isEmpty(bizOaAttendance)) {
            throw new CommonException("考勤主表不存在，id值为：{}", id);
        }
        return bizOaAttendance;
    }

}
