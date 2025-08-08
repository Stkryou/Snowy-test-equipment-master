package vip.xiaonuo.equipment.modular.report.provider;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import vip.xiaonuo.biz.api.BizUserApi;
import vip.xiaonuo.equipment.api.EquipmentBigScreenApi;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.entity.BizEquipmentBasicInfo;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.service.BizEquipmentBasicInfoService;
import vip.xiaonuo.equipment.modular.equipmentclass.vo.UserNameVO;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.entity.BizEquipmentInspectionTask;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.service.BizEquipmentInspectionTaskService;
import vip.xiaonuo.equipment.modular.equipmentrelation.entity.BizEquipmentRelation;
import vip.xiaonuo.equipment.modular.equipmentrelation.enums.BizEquipmentRelationCategoryEnum;
import vip.xiaonuo.equipment.modular.equipmentrelation.service.BizEquipmentRelationService;
import vip.xiaonuo.equipment.modular.equipmentrepair.entity.BizEquipmentRepair;
import vip.xiaonuo.equipment.modular.equipmentrepair.service.BizEquipmentRepairService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class EquipmentBigScreenProvider implements EquipmentBigScreenApi {


    @Resource
    private BizEquipmentBasicInfoService bizEquipmentBasicInfoService;

    @Resource
    private BizEquipmentInspectionTaskService bizEquipmentInspectionTaskService;

    @Resource
    private BizEquipmentRepairService bizEquipmentRepairService;

    @Resource
    private BizEquipmentRelationService bizEquipmentRelationService;

    @Resource
    private BizUserApi bizUserApi;
    @Override
    public Map<String,Object> getBigScreenData() {
        HashMap<String, Object> result = new HashMap<>();

        // 设备数量
        result.put("equipmentCount", bizEquipmentBasicInfoService.count());

        //待点检数量
        result.put("inspectionCount", bizEquipmentInspectionTaskService.count(
                new QueryWrapper<BizEquipmentInspectionTask>().lambda().eq(BizEquipmentInspectionTask::getTaskType, 1)
                        .eq(BizEquipmentInspectionTask::getTaskStatus, 0)
        ));
        QueryWrapper<BizEquipmentRepair> bizEquipmentRepairQueryWrapper = new QueryWrapper<>();
        bizEquipmentRepairQueryWrapper.lambda().eq(BizEquipmentRepair::getRepairStatus, 0);
        List<BizEquipmentRepair> bizEquipmentRepairs = bizEquipmentRepairService.list(bizEquipmentRepairQueryWrapper);

        //待维修数量
        result.put("repairCount",bizEquipmentRepairs.size());

        // 待处理工单数
        result.put("workOrderCount", bizEquipmentRepairs.size());

        LambdaQueryWrapper<BizEquipmentRepair> queryWrapper = new QueryWrapper<BizEquipmentRepair>().lambda().eq(BizEquipmentRepair::getRepairStatus, 1);
        List<BizEquipmentRepair> repairingRepair = bizEquipmentRepairService.list(queryWrapper);
        if (CollUtil.isNotEmpty(repairingRepair)){
            List<String> equipmentCounts = bizEquipmentRelationService.getRelationTargetIdListByObjectIdListAndCategory(repairingRepair.stream().map(BizEquipmentRepair::getId).toList(), BizEquipmentRelationCategoryEnum.REPAIR_TO_EQUIPMENT.getValue());
            result.put("repairingCount",equipmentCounts.size());
        }else {
            //维修中设备数
            result.put("repairingCount",0);
        }
        // 待处理报修数
        result.put("repairingRepairCount", bizEquipmentRepairs.size() + repairingRepair.size());

        //设备故障排行
        result.put("faultRank",getFaultRank());

        //设备维修时间
        result.put("repairTime",getRepairHour());


        return result;
    }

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
            hashMap.put("value",(value.size()*1.0)/bizEquipmentRelationList.size() *1.0);
            results.add(hashMap);
        }
        return results;
    }

    private List<HashMap<String,Object>> getRepairHour(){

        List<BizEquipmentRepair> bizEquipmentRepairs = bizEquipmentRepairService.list();
        List<BizEquipmentRepair> collect = bizEquipmentRepairs.stream().
                filter(item -> ObjectUtil.isNotNull(item.getStartTime()) && ObjectUtil.isNotNull(item.getEndTime())).sorted((o1, o2) -> {
                    // 计算时间差（毫秒）
                    long duration1 = DateUtil.between(o1.getStartTime(), o1.getEndTime(), DateUnit.MINUTE);
                    long duration2 = DateUtil.between(o2.getStartTime(), o2.getEndTime(), DateUnit.MINUTE);
                    // 倒序排列（从大到小）
                    return Long.compare(duration2, duration1);
                }).toList();
        // 按维修时长降序排序
        List<JSONObject> jsonObjects = bizUserApi.userList();
        HashMap<String, String> userMap = new HashMap<>();
        for (JSONObject jsonObject : jsonObjects) {
            userMap.put(jsonObject.getStr("id"),jsonObject.getStr("name"));
        }
        return collect.stream().map(item -> {
            HashMap<String, Object> map = new HashMap<>();
            map.put("code", item.getRepairNo());
            map.put("createTime", item.getCreateTime());
            map.put("endTime", item.getEndTime());
//            map.put("repairType", item.getRepairType());
            map.put("repairUserName", userMap.getOrDefault(item.getRepairUserId(), "未知"));
            map.put("duration", DateUtil.between(item.getStartTime(), item.getEndTime(), DateUnit.MINUTE));
            map.put("breakDownDescription",item.getBreakDownDescription());
            return map;
        }).collect(Collectors.toList());
    }


}
