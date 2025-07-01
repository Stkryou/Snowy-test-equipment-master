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
import cn.hutool.core.bean.copier.CopyOptions;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.hpsf.Decimal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.modular.humanresourceattendancerecord.param.*;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.humanresourceattendancerecord.entity.HumanresourceAttendanceRecord;
import vip.xiaonuo.biz.modular.humanresourceattendancerecord.mapper.HumanresourceAttendanceRecordMapper;
import vip.xiaonuo.biz.modular.humanresourceattendancerecord.service.HumanresourceAttendanceRecordService;
import vip.xiaonuo.common.util.CommonExcelUtil;
import vip.xiaonuo.common.util.CommonResponseUtil;
import vip.xiaonuo.common.util.FieldHandler;
import vip.xiaonuo.ten.api.TenApi;

import java.io.IOException;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 人事管理-考勤记录表Service接口实现类
 *
 * @author zhangp
 * @date  2025/06/05 08:51
 **/
@Service
public class HumanresourceAttendanceRecordServiceImpl extends ServiceImpl<HumanresourceAttendanceRecordMapper, HumanresourceAttendanceRecord> implements HumanresourceAttendanceRecordService {

    @Autowired
    private TenApi tenApi;

    @Override
    public Page<HumanresourceAttendanceRecord> page(HumanresourceAttendanceRecordPageParam humanresourceAttendanceRecordPageParam) {
        QueryWrapper<HumanresourceAttendanceRecord> queryWrapper = new QueryWrapper<HumanresourceAttendanceRecord>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(humanresourceAttendanceRecordPageParam.getFactory())){
            queryWrapper.lambda().like(HumanresourceAttendanceRecord::getFactory, humanresourceAttendanceRecordPageParam.getFactory());
        }else{
            return null;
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

    @Override
    public JSONObject getEventList(List<HumanresourceAttendanceOriginEventParam> originEventParams){
        try{
            tenApi.put("1891402035136315393");
            List<HumanresourceAttendanceEventParam> eventList = new ArrayList<>();
            for(HumanresourceAttendanceOriginEventParam originEventParam: originEventParams){
                HumanresourceAttendanceEventParam eventParam = new HumanresourceAttendanceEventParam();
                eventParam.setFactory(originEventParam.getAreaName());
                eventParam.setName(originEventParam.getName());
                eventParam.setPunchTime(originEventParam.getEventTime());
                eventParam.setDepartment(originEventParam.getDeptName());
                eventParam.setId(originEventParam.getId());
                eventParam.setPersonnelNo(originEventParam.getPin());
                eventParam.setAttendanceArea(originEventParam.getAreaName());
                eventParam.setAttendanceDate(originEventParam.getEventTime());

                eventList.add(eventParam);
            }
            List<HumanresourceAttendanceRecord> recordList = BeanUtil.copyToList(eventList, HumanresourceAttendanceRecord.class, CopyOptions.create().ignoreCase());
            this.saveOrUpdateBatch(recordList);
            return JSONUtil.createObj().set("sucess", "插入"+recordList.size()+"条数据");
        }catch (Exception e){
            return JSONUtil.createObj().set("error", "插入失败").set("msg", e.getMessage());
        }finally {
            tenApi.remove();
        }

    }

    @Override
    public void export(HumanresourceAttendanceRecordPageParam pageParam, String exportType, HttpServletResponse response) throws IOException {
        QueryWrapper<HumanresourceAttendanceRecord> queryWrapper = new QueryWrapper<HumanresourceAttendanceRecord>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(pageParam.getFactory())) {
            queryWrapper.lambda().like(HumanresourceAttendanceRecord::getFactory, pageParam.getFactory());
        }
        if(ObjectUtil.isNotEmpty(pageParam.getName())) {
            queryWrapper.lambda().like(HumanresourceAttendanceRecord::getName, pageParam.getName());
        }
        if(ObjectUtil.isNotEmpty(pageParam.getStartDate())) {
            queryWrapper.lambda().ge(HumanresourceAttendanceRecord::getPunchTime, pageParam.getStartDate());
        }
        if(ObjectUtil.isNotEmpty(pageParam.getEndDate())) {
            queryWrapper.lambda().le(HumanresourceAttendanceRecord::getPunchTime, pageParam.getEndDate());
        }
        if(ObjectUtil.isAllNotEmpty(pageParam.getSortField(), pageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(pageParam.getSortOrder());
            queryWrapper.orderBy(true, pageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(pageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(HumanresourceAttendanceRecord::getId);
        }
        //当页还是全部
        List<HumanresourceAttendanceRecord> recordList = new ArrayList<>();
        if(exportType.equals("current")){
            recordList = this.page(CommonPageRequest.defaultPage(), queryWrapper).getRecords();
        }else if(exportType.equals("all_pages")){
            recordList = this.list(queryWrapper);
        }else{
            recordList = this.list(queryWrapper);
        }

        //获取日期后缀生成文件名称
        String str = LocalDateTimeUtil.now().toString();
        String suffix = str.replaceAll("[^0-9]", "").substring(0, 14);
        String fileName = "考勤事件导出信息" + suffix + ".xlsx";
        String encodeFileName = URLEncoder.encode(fileName, StandardCharsets.UTF_8);
        try{
            List<FieldHandler<?>> fieldHandlers = Arrays.asList(
                    new FieldHandler<>("工厂名称", backPart -> ((HumanresourceAttendanceRecord) backPart).getFactory()),
                    new FieldHandler<>("员工编号", backPart -> ((HumanresourceAttendanceRecord) backPart).getPersonnelNo()),
                    new FieldHandler<>("员工姓名", backPart -> ((HumanresourceAttendanceRecord) backPart).getName()),
                    new FieldHandler<>("打卡时间", backPart -> {
                        Date punchTime = ((HumanresourceAttendanceRecord) backPart).getPunchTime();
                        return punchTime != null ? new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(punchTime) : "";
                    }),
                    new FieldHandler<>("考勤区域", backPart -> ((HumanresourceAttendanceRecord) backPart).getAttendanceArea()),
                    new FieldHandler<>("部门名称", backPart -> ((HumanresourceAttendanceRecord) backPart).getDepartment()),
                    new FieldHandler<>("考勤日期", backPart -> {
                        Date attendanceDate = ((HumanresourceAttendanceRecord) backPart).getAttendanceDate();
                        return attendanceDate != null ? new SimpleDateFormat("yyyy-MM-dd").format(attendanceDate) : "";
                    })
            );
            CommonExcelUtil excelUtil = new CommonExcelUtil();
            excelUtil.exportToExcel(recordList, encodeFileName, response, fieldHandlers);
        }catch (Exception e){
            log.error(">>> 导出失败：", e);
            CommonResponseUtil.renderError(response, "导出失败");
        }
    }

}
