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
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.entity.BizEquipmentInspectionTask;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.service.BizEquipmentInspectionTaskService;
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

import java.util.Date;
import java.util.HashMap;
import java.util.List;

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

    @Override
    public HomePageVO homePage() {
        long pointCheckNum = bizEquipmentInspectionTaskService.count(new QueryWrapper<BizEquipmentInspectionTask>().lambda().eq(BizEquipmentInspectionTask::getTaskType, 1));
        HomePageVO homePageVO = new HomePageVO();
        homePageVO.setEquipmentNum(bizEquipmentBasicInfoService.count());
        homePageVO.setPointCheckNum(pointCheckNum);
        homePageVO.setRepairNum(bizEquipmentRepairService.count(new QueryWrapper<BizEquipmentRepair>().lambda().eq(BizEquipmentRepair::getRepairStatus, 0)));
        homePageVO.setWorkOrderNum(bizEquipmentRepairService.count(new QueryWrapper<BizEquipmentRepair>().lambda().ne(BizEquipmentRepair::getRepairStatus, 2).or().ne(BizEquipmentRepair::getRepairStatus, 3)));
        homePageVO.setRepairReportNum(bizEquipmentRepairService.count(new QueryWrapper<BizEquipmentRepair>().lambda().eq(BizEquipmentRepair::getRepairStatus, 0).or().eq(BizEquipmentRepair::getRepairStatus, 1)));
        homePageVO.setRepairingNum(bizEquipmentRepairService.count(new QueryWrapper<BizEquipmentRepair>().lambda().eq(BizEquipmentRepair::getRepairStatus, 1)));
        homePageVO.setRepairFinishedNum(bizEquipmentRepairService.count(new QueryWrapper<BizEquipmentRepair>().lambda().eq(BizEquipmentRepair::getRepairStatus, 2).gt(BizEquipmentRepair::getEndTime, DateUtil.beginOfDay(new Date()))));

//        homePageVO.setRepairHour(bizEquipmentRepairService.getRepairHour());
        homePageVO.setOverTimeTaskList(bizEquipmentInspectionTaskService.list(new QueryWrapper<BizEquipmentInspectionTask>().lambda().eq(BizEquipmentInspectionTask::getTaskStatus, 4).orderByDesc(BizEquipmentInspectionTask::getId)));
//        homePageVO.setFaultRank(bizEquipmentRepairService.getFaultRank());
        homePageVO.setRepairRecordList(getRepairRecordList());
        return homePageVO;
    }
//
//
    private List<HashMap<String,Object>> getRepairHour(){
//        bizEquipmentRelationService
        return null;
    }
    //故障排行
    private List<HashMap<String,Object>> getFaultRank(){
        QueryWrapper<BizEquipmentRepair> bizEquipmentRepairQueryWrapper = new QueryWrapper<>();
//        bizEquipmentRelationService.getRelationBy
        return null;
    }

    /**
     * 维修记录
     */
    private List<BizEquipmentRepair> getRepairRecordList(){
        QueryWrapper<BizEquipmentRepair> bizEquipmentRepairQueryWrapper = new QueryWrapper<>();
        bizEquipmentRepairQueryWrapper.lambda().orderByDesc(BizEquipmentRepair::getId);
        bizEquipmentRepairQueryWrapper.last("limit 10");
        return bizEquipmentRepairService.list(bizEquipmentRepairQueryWrapper);
    }
}
