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
package vip.xiaonuo.equipment.modular.report.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.entity.BizEquipmentBasicInfo;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.service.BizEquipmentBasicInfoService;
import vip.xiaonuo.equipment.modular.equipmentinspectionschedule.entity.BizEquipmentInspectionSchedule;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.entity.BizEquipmentInspectionTask;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.service.BizEquipmentInspectionTaskService;
import vip.xiaonuo.equipment.modular.equipmentrectificationregister.entity.BizEquipmentRectificationRegister;
import vip.xiaonuo.equipment.modular.equipmentrectificationregister.service.BizEquipmentRectificationRegisterService;
import vip.xiaonuo.equipment.modular.equipmentrelation.entity.BizEquipmentRelation;
import vip.xiaonuo.equipment.modular.equipmentrelation.enums.BizEquipmentRelationCategoryEnum;
import vip.xiaonuo.equipment.modular.equipmentrelation.service.BizEquipmentRelationService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.equipment.modular.equipmentrepair.entity.BizEquipmentRepair;
import vip.xiaonuo.equipment.modular.equipmentrepair.service.BizEquipmentRepairService;
import vip.xiaonuo.equipment.modular.equipmentstaff.entity.BizEquipmentStaff;
import vip.xiaonuo.equipment.modular.equipmentstaff.mapper.BizEquipmentStaffMapper;
import vip.xiaonuo.equipment.modular.equipmentstaff.param.BizEquipmentStaffAddParam;
import vip.xiaonuo.equipment.modular.equipmentstaff.param.BizEquipmentStaffEditParam;
import vip.xiaonuo.equipment.modular.equipmentstaff.param.BizEquipmentStaffIdParam;
import vip.xiaonuo.equipment.modular.equipmentstaff.param.BizEquipmentStaffPageParam;
import vip.xiaonuo.equipment.modular.equipmentstaff.service.BizEquipmentStaffService;
import vip.xiaonuo.equipment.modular.report.service.BizEquipmentReportService;
import vip.xiaonuo.equipment.modular.report.vo.HomePageVO;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 设备人员信息Service接口实现类
 *
 * @author wsx
 * @date  2024/12/27 14:15
 **/
@Service
public class BizEquipmentReportServiceImpl implements BizEquipmentReportService {

    @Resource
    BizEquipmentBasicInfoService bizEquipmentBasicInfoService;

    @Resource
    BizEquipmentInspectionTaskService bizEquipmentInspectionTaskService;

    @Resource
    BizEquipmentRepairService bizEquipmentRepairService;

    @Resource
    BizEquipmentRelationService bizEquipmentRelationService;

    @Resource
    BizEquipmentRectificationRegisterService bizEquipmentRectificationRegisterService;


    @Override
    public HomePageVO homePage() {
        HomePageVO homePageVO = new HomePageVO();
        homePageVO.setEquipmentNum(bizEquipmentBasicInfoService.count());
        homePageVO.setPointCheckNum(getPointCheckNum());
        homePageVO.setRepairNum(bizEquipmentRepairService.count(new QueryWrapper<BizEquipmentRepair>().lambda().eq(BizEquipmentRepair::getRepairStatus, 0)));
        homePageVO.setWorkOrderNum(bizEquipmentRepairService.count(new QueryWrapper<BizEquipmentRepair>().lambda().in(BizEquipmentRepair::getRepairStatus, 0,1,3)));
        homePageVO.setRepairReportNum(bizEquipmentRepairService.count(new QueryWrapper<BizEquipmentRepair>().lambda().in(BizEquipmentRepair::getRepairStatus, 0,1)));
        homePageVO.setRepairingNum(bizEquipmentRepairService.count(new QueryWrapper<BizEquipmentRepair>().lambda().eq(BizEquipmentRepair::getRepairStatus, 1)));
        homePageVO.setRepairFinishedNum(bizEquipmentRepairService.count(new QueryWrapper<BizEquipmentRepair>().lambda().eq(BizEquipmentRepair::getRepairStatus, 2).gt(BizEquipmentRepair::getEndTime, DateUtil.beginOfDay(new Date()))));

        homePageVO.setRepairHour(getRepairHour());
        homePageVO.setOverTimeTaskList(bizEquipmentInspectionTaskService.list(new QueryWrapper<BizEquipmentInspectionTask>().lambda().eq(BizEquipmentInspectionTask::getTaskStatus, 4).orderByDesc(BizEquipmentInspectionTask::getId)));
        homePageVO.setFaultRank(getFaultRank());
        homePageVO.setSpotRank(getSpotRank());
        homePageVO.setRepairRecordList(getRepairRecordList());
        return homePageVO;
    }
//
//
    private HashMap<String,Object> getRepairHour(){
        List<BizEquipmentRepair> bizEquipmentRepairs = bizEquipmentRepairService.list();
        HashMap<String, Object> result = new HashMap<>();
        ArrayList<String> nameList = new ArrayList<>();
        ArrayList<Object> valueList = new ArrayList<>();
        if (CollUtil.isNotEmpty(bizEquipmentRepairs)){
            for (BizEquipmentRepair bizEquipmentRepair : bizEquipmentRepairs) {
                if (ObjectUtil.isNotNull(bizEquipmentRepair.getStartTime()) && ObjectUtil.isNotNull(bizEquipmentRepair.getEndTime())){
                    long between = DateUtil.between(bizEquipmentRepair.getStartTime(), bizEquipmentRepair.getEndTime(), DateUnit.HOUR);
                    nameList.add(bizEquipmentRepair.getRepairNo());
                    if (between > 0){
                        valueList.add(between);
                    }else {
                        valueList.add(1);
                    }
                }
            }
        }
        result.put("name",nameList);
        result.put("value",valueList);
        return result;
    }
    //故障排行
    private List<HashMap<String,Object>> getFaultRank(){
        QueryWrapper<BizEquipmentRelation> bizEquipmentRelationQueryWrapper = new QueryWrapper<>();
        bizEquipmentRelationQueryWrapper.lambda().eq(BizEquipmentRelation::getCategory,BizEquipmentRelationCategoryEnum.REPAIR_TO_EQUIPMENT.getValue());
        List<BizEquipmentRelation> bizEquipmentRelationList = bizEquipmentRelationService.list(bizEquipmentRelationQueryWrapper);
        if (CollUtil.isEmpty(bizEquipmentRelationList)){
            return new ArrayList<>();
        }
        Map<String, List<BizEquipmentRelation>> collect = bizEquipmentRelationList.stream().collect(Collectors.groupingBy(BizEquipmentRelation::getTargetId));
        List<BizEquipmentBasicInfo> bizEquipmentBasicInfos = bizEquipmentBasicInfoService.list();
        HashMap<String, String> equipmentInfoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(bizEquipmentBasicInfos)){
            for (BizEquipmentBasicInfo bizEquipmentBasicInfo : bizEquipmentBasicInfos) {
                equipmentInfoMap.put(bizEquipmentBasicInfo.getId(),bizEquipmentBasicInfo.getEquipmentName());
            }
        }
        ArrayList<HashMap<String, Object>> results = new ArrayList<>();
        for (Map.Entry<String, List<BizEquipmentRelation>> entry : collect.entrySet()) {
            List<BizEquipmentRelation> value = entry.getValue();
            HashMap<String, Object> hashMap = new HashMap<>();
            hashMap.put("name",equipmentInfoMap.get(entry.getKey()));
            hashMap.put("value",value.size());
            results.add(hashMap);
        }
        return results;
    }

    /**
     * 维修记录
     */
    private List<BizEquipmentRepair> getRepairRecordList(){
        QueryWrapper<BizEquipmentRepair> bizEquipmentRepairQueryWrapper = new QueryWrapper<>();
        bizEquipmentRepairQueryWrapper.lambda().orderByDesc(BizEquipmentRepair::getId);
        bizEquipmentRepairQueryWrapper.last("limit 5");
        return bizEquipmentRepairService.list(bizEquipmentRepairQueryWrapper);
    }

    private Long getPointCheckNum(){
        QueryWrapper<BizEquipmentInspectionTask> bizEquipmentInspectionTaskQueryWrapper = new QueryWrapper<>();
        bizEquipmentInspectionTaskQueryWrapper.lambda().eq(BizEquipmentInspectionTask::getTaskStatus,0);
        bizEquipmentInspectionTaskQueryWrapper.lambda().eq(BizEquipmentInspectionTask::getTaskType,1);
        return bizEquipmentInspectionTaskService.count(bizEquipmentInspectionTaskQueryWrapper);
    }

    private List<HashMap<String,Object>> getSpotRank(){
        List<BizEquipmentRectificationRegister> bizEquipmentRectificationRegisters = bizEquipmentRectificationRegisterService.list();
        if (CollUtil.isEmpty(bizEquipmentRectificationRegisters)) {
            return new ArrayList<>();
        }

        Map<String, Long> titleCountMap = bizEquipmentRectificationRegisters.stream()
                .collect(Collectors.groupingBy(BizEquipmentRectificationRegister::getTitle, Collectors.counting()));

        ArrayList<HashMap<String, Object>> results = new ArrayList<>();
        for (Map.Entry<String, Long> entry : titleCountMap.entrySet()) {
            HashMap<String, Object> hashMap = new HashMap<>();
            hashMap.put("name", entry.getKey());
            hashMap.put("value", entry.getValue());
            results.add(hashMap);
        }
        return results;
    }
}
