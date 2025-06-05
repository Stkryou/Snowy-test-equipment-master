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
package vip.xiaonuo.biz.modular.humanresourceattendancerecord.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.apache.poi.hpsf.Decimal;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.modular.humanresourceattendancerecord.param.*;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.humanresourceattendancerecord.entity.HumanresourceAttendanceRecord;
import vip.xiaonuo.biz.modular.humanresourceattendancerecord.mapper.HumanresourceAttendanceRecordMapper;
import vip.xiaonuo.biz.modular.humanresourceattendancerecord.service.HumanresourceAttendanceRecordService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 人事管理-考勤记录表Service接口实现类
 *
 * @author zhangp
 * @date  2025/06/05 08:51
 **/
@Service
public class HumanresourceAttendanceRecordServiceImpl extends ServiceImpl<HumanresourceAttendanceRecordMapper, HumanresourceAttendanceRecord> implements HumanresourceAttendanceRecordService {


    @Override
    public Page<HumanresourceAttendanceRecord> page(HumanresourceAttendanceRecordPageParam humanresourceAttendanceRecordPageParam) {
        QueryWrapper<HumanresourceAttendanceRecord> queryWrapper = new QueryWrapper<HumanresourceAttendanceRecord>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(humanresourceAttendanceRecordPageParam.getFactory())){
            queryWrapper.lambda().like(HumanresourceAttendanceRecord::getFactory, humanresourceAttendanceRecordPageParam.getFactory());
        }else{
//            return null;
        }
        if(ObjectUtil.isNotEmpty(humanresourceAttendanceRecordPageParam.getName())) {
            queryWrapper.lambda().like(HumanresourceAttendanceRecord::getName, humanresourceAttendanceRecordPageParam.getName());
        }
        if(ObjectUtil.isNotEmpty(humanresourceAttendanceRecordPageParam.getStartDate())){
            queryWrapper.lambda().ge(HumanresourceAttendanceRecord::getAttendanceDate, humanresourceAttendanceRecordPageParam.getStartDate());
        }
        if(ObjectUtil.isNotEmpty(humanresourceAttendanceRecordPageParam.getEndDate())){
            queryWrapper.lambda().le(HumanresourceAttendanceRecord::getAttendanceDate, humanresourceAttendanceRecordPageParam.getEndDate());
        }
        if(ObjectUtil.isEmpty(humanresourceAttendanceRecordPageParam.getStartDate()) && ObjectUtil.isEmpty(humanresourceAttendanceRecordPageParam.getEndDate())){
            //无参数则默认当天的时间
            // 1. 计算当天的开始时间（00:00:00）
            Date startOfDay = Date.from(LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant());
            // 2. 计算当天的结束时间（23:59:59.999）
            Date endOfDay = Date.from(LocalDate.now().plusDays(1).atStartOfDay(ZoneId.systemDefault()).minusNanos(1).toInstant());
            //3.日期筛选
            queryWrapper.lambda().between(HumanresourceAttendanceRecord::getAttendanceDate, startOfDay, endOfDay);
        }
        if(ObjectUtil.isAllNotEmpty(humanresourceAttendanceRecordPageParam.getSortField(), humanresourceAttendanceRecordPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(humanresourceAttendanceRecordPageParam.getSortOrder());
            queryWrapper.orderBy(true, humanresourceAttendanceRecordPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(humanresourceAttendanceRecordPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(HumanresourceAttendanceRecord::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(HumanresourceAttendanceRecordAddParam humanresourceAttendanceRecordAddParam) {
        HumanresourceAttendanceRecord humanresourceAttendanceRecord = BeanUtil.toBean(humanresourceAttendanceRecordAddParam, HumanresourceAttendanceRecord.class);
        this.save(humanresourceAttendanceRecord);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(HumanresourceAttendanceRecordEditParam humanresourceAttendanceRecordEditParam) {
        HumanresourceAttendanceRecord humanresourceAttendanceRecord = this.queryEntity(humanresourceAttendanceRecordEditParam.getId());
        BeanUtil.copyProperties(humanresourceAttendanceRecordEditParam, humanresourceAttendanceRecord);
        this.updateById(humanresourceAttendanceRecord);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<HumanresourceAttendanceRecordIdParam> humanresourceAttendanceRecordIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(humanresourceAttendanceRecordIdParamList, HumanresourceAttendanceRecordIdParam::getId));
    }

    @Override
    public HumanresourceAttendanceRecord detail(HumanresourceAttendanceRecordIdParam humanresourceAttendanceRecordIdParam) {
        return this.queryEntity(humanresourceAttendanceRecordIdParam.getId());
    }

    @Override
    public HumanresourceAttendanceRecord queryEntity(String id) {
        HumanresourceAttendanceRecord humanresourceAttendanceRecord = this.getById(id);
        if(ObjectUtil.isEmpty(humanresourceAttendanceRecord)) {
            throw new CommonException("人事管理-考勤记录表不存在，id值为：{}", id);
        }
        return humanresourceAttendanceRecord;
    }

    @Override
    public List<JSONObject> getDayData(HumanresourceAttendanceRecordDayParam dayParam){
        QueryWrapper<HumanresourceAttendanceRecord> queryWrapper = new QueryWrapper<HumanresourceAttendanceRecord>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(dayParam.getFactory())){
            queryWrapper.lambda().like(HumanresourceAttendanceRecord::getFactory, dayParam.getFactory());
        }else{
//            return null;
        }
        if(ObjectUtil.isNotEmpty(dayParam.getSelectDate())){
            // 1. 将 Date 转换为 LocalDate
            LocalDate targetDate = dayParam.getSelectDate().toInstant()
                    .atZone(ZoneId.systemDefault())
                    .toLocalDate();

            // 2. 计算选择日期的开始时间（00:00:00）
            Date startOfDay = Date.from(targetDate.atStartOfDay(ZoneId.systemDefault()).toInstant());

            // 3. 计算选择日期的结束时间（23:59:59.999）
            Date endOfDay = Date.from(targetDate.plusDays(1).atStartOfDay(ZoneId.systemDefault()).toInstant().minusNanos(1));
            queryWrapper.lambda().between(HumanresourceAttendanceRecord::getAttendanceDate, startOfDay, endOfDay);
        }else{
            //无参数则默认当天的时间
            // 1. 计算当天的开始时间（00:00:00）
            Date startOfDay = Date.from(LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant());
            // 2. 计算当天的结束时间（23:59:59.999）
            Date endOfDay = Date.from(LocalDate.now().plusDays(1).atStartOfDay(ZoneId.systemDefault()).minusNanos(1).toInstant());
            //3.日期筛选
            queryWrapper.lambda().between(HumanresourceAttendanceRecord::getAttendanceDate, startOfDay, endOfDay);
        }
        //单日数据只统计姓名，岗位，部门，打卡时间，状态，备注
        queryWrapper.lambda().select(HumanresourceAttendanceRecord::getName,
                HumanresourceAttendanceRecord::getPosition,
                HumanresourceAttendanceRecord::getDepartment,
                HumanresourceAttendanceRecord::getPunchTime,
                HumanresourceAttendanceRecord::getStatus,
                HumanresourceAttendanceRecord::getRemark);

        List<HumanresourceAttendanceRecord> recordList = this.list(queryWrapper);

        List<JSONObject> jsonList = recordList.stream().map(record -> {
            JSONObject jsonObject = JSONUtil.createObj()
                    .set("name", record.getName())
                    .set("position", record.getPosition())
                    .set("department", record.getDepartment())
                    .set("punchTime", record.getPunchTime())
                    .set("status", record.getStatus())
                    .set("remark", record.getRemark());
            return jsonObject;
        }).collect(Collectors.toList());


        return jsonList;
    }

    @Override
    public List<JSONObject> getMonthData(HumanresourceAttendanceRecordMonthParam monthParam){
        QueryWrapper<HumanresourceAttendanceRecord> queryWrapper = new QueryWrapper<HumanresourceAttendanceRecord>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(monthParam.getFactory())){
            queryWrapper.lambda().like(HumanresourceAttendanceRecord::getFactory, monthParam.getFactory());
        }else{
//            return null;
        }
        if (ObjectUtil.isNotEmpty(monthParam.getSelectDate())) {
            // 1. 将 Date 转换为 LocalDate（假设 monthParam.getSelectDate() 是某一天，但我们取它的年月）
            LocalDate targetDate = monthParam.getSelectDate().toInstant()
                    .atZone(ZoneId.systemDefault())
                    .toLocalDate();

            // 2. 获取该月的第一天（00:00:00）
            LocalDate firstDayOfMonth = targetDate.withDayOfMonth(1); // 该月第一天
            Date startOfMonth = Date.from(firstDayOfMonth.atStartOfDay(ZoneId.systemDefault()).toInstant());

            // 3. 获取该月的最后一天（23:59:59.999）
            LocalDate lastDayOfMonth = targetDate.withDayOfMonth(targetDate.lengthOfMonth()); // 该月最后一天
            Date endOfMonth = Date.from(
                    lastDayOfMonth.plusDays(1)  // 下个月第一天
                            .atStartOfDay(ZoneId.systemDefault())
                            .minusNanos(1)      // 减去1纳秒，得到上个月最后一天的23:59:59.999
                            .toInstant()
            );

            // 4. 使用 between 查询该月的数据
            queryWrapper.lambda().between(HumanresourceAttendanceRecord::getAttendanceDate, startOfMonth, endOfMonth);
        } else {
            // 无参数则默认当月的所有数据
            LocalDate now = LocalDate.now();
            LocalDate firstDayOfCurrentMonth = now.withDayOfMonth(1);
            LocalDate lastDayOfCurrentMonth = now.withDayOfMonth(now.lengthOfMonth());

            Date startOfMonth = Date.from(firstDayOfCurrentMonth.atStartOfDay(ZoneId.systemDefault()).toInstant());
            Date endOfMonth = Date.from(
                    lastDayOfCurrentMonth.plusDays(1)
                            .atStartOfDay(ZoneId.systemDefault())
                            .minusNanos(1)
                            .toInstant()
            );

            queryWrapper.lambda().between(HumanresourceAttendanceRecord::getAttendanceDate, startOfMonth, endOfMonth);
        }

        // 单日数据只统计姓名、迟到天数、出勤天数、请假天数、旷工天数、加班天数
        queryWrapper.lambda().select(
                HumanresourceAttendanceRecord::getName,
                HumanresourceAttendanceRecord::getLateCount,
                HumanresourceAttendanceRecord::getActualAttendanceDays,
                HumanresourceAttendanceRecord::getLeaveDays,
                HumanresourceAttendanceRecord::getAbsentDays,
                HumanresourceAttendanceRecord::getOvertimeDays
        );

        //月份则叠加所有
        List<HumanresourceAttendanceRecord> recordList = this.list(queryWrapper);

        List<JSONObject> result = recordList.stream()
                .collect(Collectors.groupingBy(HumanresourceAttendanceRecord::getName))
                .values()
                .stream()
                .map(list -> {
                    // 取第一个对象的姓名
                    String name = list.get(0).getName();
                    // 累加各项
                    int lateCount = list.stream().map(r -> Optional.ofNullable(r.getLateCount()).orElse(0)).mapToInt(Integer::intValue).sum();
                    int actualAttendanceDays = list.stream().map(r -> Optional.ofNullable(r.getActualAttendanceDays()).orElse(0)).mapToInt(Integer::intValue).sum();
                    BigDecimal leaveDays = list.stream().map(r -> Optional.ofNullable(r.getLeaveDays()).orElse(BigDecimal.ZERO)).reduce(BigDecimal.ZERO, BigDecimal::add);
                    BigDecimal absentDays = list.stream().map(r -> Optional.ofNullable(r.getAbsentDays()).orElse(BigDecimal.ZERO)).reduce(BigDecimal.ZERO, BigDecimal::add);
                    BigDecimal overtimeDays = list.stream().map(r -> Optional.ofNullable(r.getOvertimeDays()).orElse(BigDecimal.ZERO)).reduce(BigDecimal.ZERO, BigDecimal::add);

                    JSONObject json = JSONUtil.createObj()
                            .set("name", name)
                            .set("lateCount", lateCount)
                            .set("actualAttendanceDays", actualAttendanceDays)
                            .set("leaveDays", leaveDays)
                            .set("absentDays", absentDays)
                            .set("overtimeDays", overtimeDays);
                    return json;
                })
                .collect(Collectors.toList());

        return result;
    }

    @Override
    public List<JSONObject> getLateData(HumanresourceAttendanceRecordLateParam lateParam){
        QueryWrapper<HumanresourceAttendanceRecord> queryWrapper = new QueryWrapper<HumanresourceAttendanceRecord>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(lateParam.getFactory())){
            queryWrapper.lambda().like(HumanresourceAttendanceRecord::getFactory, lateParam.getFactory());
        }else{
//            return null;
        }
        if(ObjectUtil.isNotEmpty(lateParam.getStartDate())){
            queryWrapper.lambda().ge(HumanresourceAttendanceRecord::getAttendanceDate, lateParam.getStartDate());
        }
        if(ObjectUtil.isNotEmpty(lateParam.getEndDate())){
            queryWrapper.lambda().le(HumanresourceAttendanceRecord::getAttendanceDate, lateParam.getEndDate());
        }
        if(ObjectUtil.isEmpty(lateParam.getStartDate()) && ObjectUtil.isEmpty(lateParam.getEndDate())){
            //当月数据
            LocalDate now = LocalDate.now();
            LocalDate firstDayOfCurrentMonth = now.withDayOfMonth(1);
            LocalDate lastDayOfCurrentMonth = now.withDayOfMonth(now.lengthOfMonth());

            Date startOfMonth = Date.from(firstDayOfCurrentMonth.atStartOfDay(ZoneId.systemDefault()).toInstant());
            Date endOfMonth = Date.from(
                    lastDayOfCurrentMonth.plusDays(1)
                            .atStartOfDay(ZoneId.systemDefault())
                            .minusNanos(1)
                            .toInstant()
            );

            queryWrapper.lambda().between(HumanresourceAttendanceRecord::getAttendanceDate, startOfMonth, endOfMonth);
        }
        //有迟到记录的信息
        queryWrapper.lambda().ge(HumanresourceAttendanceRecord::getLateCount, 0);

        List<HumanresourceAttendanceRecord> recordList = this.list(queryWrapper);
        List<JSONObject> jsonList = recordList.stream().map(record -> {
            JSONObject jsonObject = JSONUtil.createObj()
                    .set("name", record.getName())
                    .set("position", record.getPosition())
                    .set("department", record.getDepartment())
                    .set("punchTime", record.getPunchTime())
                    .set("lateCount", record.getLateCount())
                    .set("leaveDays", record.getLeaveDays())
                    .set("attendanceDate", record.getAttendanceDate());
            return jsonObject;
        }).collect(Collectors.toList());

        return jsonList;
    }

    @Override
    public List<JSONObject> gePersonData(HumanresourceAttendanceRecordPersonParam personParam){
        QueryWrapper<HumanresourceAttendanceRecord> queryWrapper = new QueryWrapper<HumanresourceAttendanceRecord>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(personParam.getFactory())){
            queryWrapper.lambda().like(HumanresourceAttendanceRecord::getFactory, personParam.getFactory());
        }else{
//            return null;
        }
        if(ObjectUtil.isNotEmpty(personParam.getStartDate())){
            queryWrapper.lambda().ge(HumanresourceAttendanceRecord::getAttendanceDate, personParam.getStartDate());
        }
        if(ObjectUtil.isNotEmpty(personParam.getEndDate())){
            queryWrapper.lambda().le(HumanresourceAttendanceRecord::getAttendanceDate, personParam.getEndDate());
        }
        if(ObjectUtil.isEmpty(personParam.getStartDate()) && ObjectUtil.isEmpty(personParam.getEndDate())){
            // 无参数则默认当月的所有数据
            LocalDate now = LocalDate.now();
            LocalDate firstDayOfCurrentMonth = now.withDayOfMonth(1);
            LocalDate lastDayOfCurrentMonth = now.withDayOfMonth(now.lengthOfMonth());

            Date startOfMonth = Date.from(firstDayOfCurrentMonth.atStartOfDay(ZoneId.systemDefault()).toInstant());
            Date endOfMonth = Date.from(lastDayOfCurrentMonth.plusDays(1).atStartOfDay(ZoneId.systemDefault()).minusNanos(1).toInstant());

            queryWrapper.lambda().between(HumanresourceAttendanceRecord::getAttendanceDate, startOfMonth, endOfMonth);

        }
        if(ObjectUtil.isNotEmpty(personParam.getPersonnelNo())){
            queryWrapper.lambda().eq(HumanresourceAttendanceRecord::getPersonnelNo, personParam.getPersonnelNo());
        }

        List<HumanresourceAttendanceRecord> recordList = this.list(queryWrapper);

        List<JSONObject> result = recordList.stream()
                .collect(Collectors.groupingBy(HumanresourceAttendanceRecord::getName))
                .values()
                .stream()
                .map(list -> {
                    // 取第一个对象的姓名
                    String name = list.get(0).getName();
                    // 累加各项
                    int lateCount = list.stream().map(r -> Optional.ofNullable(r.getLateCount()).orElse(0)).mapToInt(Integer::intValue).sum();
                    int actualAttendanceDays = list.stream().map(r -> Optional.ofNullable(r.getActualAttendanceDays()).orElse(0)).mapToInt(Integer::intValue).sum();
                    BigDecimal leaveDays = list.stream().map(r -> Optional.ofNullable(r.getLeaveDays()).orElse(BigDecimal.ZERO)).reduce(BigDecimal.ZERO, BigDecimal::add);
                    BigDecimal absentDays = list.stream().map(r -> Optional.ofNullable(r.getAbsentDays()).orElse(BigDecimal.ZERO)).reduce(BigDecimal.ZERO, BigDecimal::add);
                    BigDecimal overtimeDays = list.stream().map(r -> Optional.ofNullable(r.getOvertimeDays()).orElse(BigDecimal.ZERO)).reduce(BigDecimal.ZERO, BigDecimal::add);

                    JSONObject json = JSONUtil.createObj()
                            .set("name", name)
                            .set("lateCount", lateCount)
                            .set("actualAttendanceDays", actualAttendanceDays)
                            .set("leaveDays", leaveDays)
                            .set("absentDays", absentDays)
                            .set("overtimeDays", overtimeDays);
                    return json;
                })
                .collect(Collectors.toList());

        return result;
    }

}
