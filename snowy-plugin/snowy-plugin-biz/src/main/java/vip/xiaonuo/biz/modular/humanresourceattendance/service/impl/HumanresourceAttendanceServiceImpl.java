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
package vip.xiaonuo.biz.modular.humanresourceattendance.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.modular.user.entity.BizUser;
import vip.xiaonuo.biz.modular.user.service.BizUserService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.humanresourceattendance.entity.HumanresourceAttendance;
import vip.xiaonuo.biz.modular.humanresourceattendance.mapper.HumanresourceAttendanceMapper;
import vip.xiaonuo.biz.modular.humanresourceattendance.param.HumanresourceAttendanceAddParam;
import vip.xiaonuo.biz.modular.humanresourceattendance.param.HumanresourceAttendanceEditParam;
import vip.xiaonuo.biz.modular.humanresourceattendance.param.HumanresourceAttendanceIdParam;
import vip.xiaonuo.biz.modular.humanresourceattendance.param.HumanresourceAttendancePageParam;
import vip.xiaonuo.biz.modular.humanresourceattendance.service.HumanresourceAttendanceService;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.flw.api.FlwModelApi;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 人事管理_假勤管理Service接口实现类
 *
 * @author zhangp
 * @date  2025/05/06 17:02
 **/
@Service
public class HumanresourceAttendanceServiceImpl extends ServiceImpl<HumanresourceAttendanceMapper, HumanresourceAttendance> implements HumanresourceAttendanceService {

    @Resource
    private BizUserService bizUserService;

    @Resource
    private FlwModelApi flwModelApi;

    @Override
    public JSONObject statistical (JSONObject params){
        String orgId = params.getStr("orgId");
        Date start = params.getDate("startDate");
        Date end = params.getDate("endDate");
        //
            /**考勤规则
             * 8:30上班卡，18：00下班卡,一天两次卡
             * **/
        String dateStart = "08:30:00";
        String dateEnd = "18:00:00";
        //
        JSONObject result = new JSONObject();
        //员工信息
        List<BizUser> userList = bizUserService.list(new QueryWrapper<BizUser>().lambda().eq(BizUser::getOrgId, orgId));
        if(start == null && end == null){
            return result.set("error", "请选择时间范围");
        }
        //打卡记录信息
        List<HumanresourceAttendance> attendanceList = this.list(new QueryWrapper<HumanresourceAttendance>().lambda().between(HumanresourceAttendance::getCreateTime, start, end));
        int count = 0;
        int countSignIn = 0;
        int countSignInError = 0;
        int leaveTotal = 0;
        int lateTotal = 0;
        String signInRate = "";

        //部门员工编号列表
        List<String> idList = userList.stream().map(BizUser::getEmpNo).toList();

        HashMap<String, Integer> hashMap = new HashMap<>();
        for(String id: idList){
            hashMap.put(id, 0);
        }
        //统计打卡次数
        for(HumanresourceAttendance attendance: attendanceList){
            String id = attendance.getEmpNo();
            if(hashMap.containsKey(id)){

                if(isTimeRange(attendance.getCreateTime(), dateStart, dateEnd)){
                    //迟到人数
                    lateTotal ++;
                }else{
                    hashMap.put(id, hashMap.get(id) + 1);
                }

            }
        }
        //应打卡次数-当前为止-统计实际的
        int coutSignInShould = 10;


        //统计打卡正常的人数
        for(Integer value: hashMap.values()){
            if(value == coutSignInShould){
                countSignIn ++;
            }
        }

        //打卡异常人数
        countSignInError = hashMap.size() - countSignIn;

        //打卡完成率
        signInRate = String.format((double)countSignIn/hashMap.size()*100 + "%");

        //请假人数-通过流程中心的api
        //通过flwModelApi获取请假数据

        count = userList.size();
        result.set("count", count); //总人数-按部门
        result.set("countSignIn", countSignIn); //打卡正常人数
        result.set("countSignInError", countSignInError);//打卡异常人数
        result.set("signInRate", signInRate);//打卡完成率
        result.set("leaveTotal", leaveTotal);//请假人数
        result.set("lateTotal", lateTotal);//迟到人数

        return result;

    }

    /**
     * 判断目标时间是否在指定范围内（支持跨天）
     * @param dateTime 完整日期时间（格式：yyyy-MM-dd HH:mm:ss）
     * @param startTimeStr 开始时间（格式：HH:mm:ss）
     * @param endTimeStr 结束时间（格式：HH:mm:ss）
     * @return true表示在范围内，false表示不在
     */
    public boolean isTimeRange(Date dateTime, String startTimeStr, String endTimeStr){
        try {
            // 解析日期时间，提取时间部分
            String dateTimeStr = dateTime.toString();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalTime targetTime = LocalDateTime.parse(dateTimeStr, formatter).toLocalTime();

            // 解析开始和结束时间
            LocalTime startTime = LocalTime.parse(startTimeStr);
            LocalTime endTime = LocalTime.parse(endTimeStr);

            // 处理跨天情况
            if (startTime.isBefore(endTime)) {
                // 正常时间段（不跨天）
                return !targetTime.isBefore(startTime) && !targetTime.isAfter(endTime);
            } else {
                // 跨天时间段（如23:00-02:00）
                return targetTime.isAfter(startTime) || targetTime.isBefore(endTime);
            }
        } catch (DateTimeParseException e) {
            System.err.println("时间格式错误，请使用 yyyy-MM-dd HH:mm:ss 格式");
            return false;
        }
    }

}
