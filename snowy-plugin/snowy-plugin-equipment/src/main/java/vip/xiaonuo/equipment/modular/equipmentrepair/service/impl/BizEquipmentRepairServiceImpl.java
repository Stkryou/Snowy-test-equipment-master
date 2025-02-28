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
package vip.xiaonuo.equipment.modular.equipmentrepair.service.impl;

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
import oshi.driver.mac.net.NetStat;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.api.BizAutoinsApi;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.entity.BizEquipmentBasicInfo;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.service.BizEquipmentBasicInfoService;
import vip.xiaonuo.equipment.modular.equipmentclass.service.BizEquipmentClassService;
import vip.xiaonuo.equipment.modular.equipmentfile.entity.BizEquipmentFile;
import vip.xiaonuo.equipment.modular.equipmentfile.param.BizEquipmentFileAddParam;
import vip.xiaonuo.equipment.modular.equipmentfile.service.BizEquipmentFileService;
import vip.xiaonuo.equipment.modular.equipmentrelation.entity.BizEquipmentRelation;
import vip.xiaonuo.equipment.modular.equipmentrelation.enums.BizEquipmentRelationCategoryEnum;
import vip.xiaonuo.equipment.modular.equipmentrelation.service.BizEquipmentRelationService;
import vip.xiaonuo.equipment.modular.equipmentrepair.entity.BizEquipmentRepair;
import vip.xiaonuo.equipment.modular.equipmentrepair.mapper.BizEquipmentRepairMapper;
import vip.xiaonuo.equipment.modular.equipmentrepair.param.*;
import vip.xiaonuo.equipment.modular.equipmentrepair.service.BizEquipmentRepairService;

import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * 设备维修Service接口实现类
 *
 * @author wsx
 * @date  2025/01/03 13:45
 **/
@Service
public class BizEquipmentRepairServiceImpl extends ServiceImpl<BizEquipmentRepairMapper, BizEquipmentRepair> implements BizEquipmentRepairService {

    @Resource
    private BizEquipmentRelationService bizEquipmentRelationService;

    @Resource
    private BizEquipmentFileService bizEquipmentFileService;

    @Resource
    private BizEquipmentBasicInfoService bizEquipmentBasicInfoService;

    @Resource
    private BizAutoinsApi bizAutoinsApi;


    @Override
    public Page<BizEquipmentRepair> page(BizEquipmentRepairPageParam bizEquipmentRepairPageParam) {
        QueryWrapper<BizEquipmentRepair> queryWrapper = new QueryWrapper<BizEquipmentRepair>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizEquipmentRepairPageParam.getSortField(), bizEquipmentRepairPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizEquipmentRepairPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizEquipmentRepairPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizEquipmentRepairPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizEquipmentRepair::getId);
        }
//        List<String> currentUserClass = bizEquipmentRelationService.getRelationObjectIdListByTargetIdAndCategory(StpLoginUserUtil.getLoginUser().getId(), BizEquipmentRelationCategoryEnum.CLASS_TO_USER.getValue());
//        if (!StpLoginUserUtil.getLoginUser().getAccount().equals("superAdmin")){
//            if (CollUtil.isNotEmpty(currentUserClass)){
//                queryWrapper.lambda().in(BizEquipmentRepair::getRepairClassId,currentUserClass);
//            }
//        }
        queryWrapper.lambda().orderByAsc(BizEquipmentRepair::getRepairStatus).orderByAsc(BizEquipmentRepair::getRepairPriority);
        Page<BizEquipmentRepair> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);
        page.getRecords().forEach(item->{
            List<String> equipmentIds = bizEquipmentRelationService.getRelationTargetIdListByObjectIdAndCategory(item.getId(), BizEquipmentRelationCategoryEnum.REPAIR_TO_EQUIPMENT.getValue());
            if (CollUtil.isNotEmpty(equipmentIds)){
                item.setEquipmentInfos(bizEquipmentBasicInfoService.listByIds(equipmentIds));
            }
            List<BizEquipmentFile> bizEquipmentFileList = bizEquipmentFileService.list(new QueryWrapper<BizEquipmentFile>().lambda().eq(BizEquipmentFile::getParentId, item.getId()));
            if (CollUtil.isNotEmpty(bizEquipmentFileList)){
                item.setEquipmentFileList(bizEquipmentFileList.stream().map(BizEquipmentFile::getFileUrl).collect(Collectors.toList()));
            }
        });
        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizEquipmentRepairAddParam bizEquipmentRepairAddParam) {
        BizEquipmentRepair bizEquipmentRepair = BeanUtil.toBean(bizEquipmentRepairAddParam, BizEquipmentRepair.class);
        bizEquipmentRepair.setRepairStatus(0);
        bizEquipmentRepair.setRepairNo(bizAutoinsApi.getAutoIns("RQ"));
        this.save(bizEquipmentRepair);
        if (CollUtil.isNotEmpty(bizEquipmentRepairAddParam.getEquipmentIds())){
            bizEquipmentRelationService.saveRelationBatchWithAppend(bizEquipmentRepair.getId(),bizEquipmentRepairAddParam.getEquipmentIds(), BizEquipmentRelationCategoryEnum.REPAIR_TO_EQUIPMENT.getValue());
        }else {
            throw new CommonException("请选择设备");
        }
        if (CollUtil.isNotEmpty(bizEquipmentRepairAddParam.getEquipmentFileAddParamList())){
            List<String> equipmentFileAddParamList = bizEquipmentRepairAddParam.getEquipmentFileAddParamList();
            List<BizEquipmentFile> bizEquipmentFiles = equipmentFileAddParamList.stream().map(equipmentFileAddParam -> {
                BizEquipmentFile bizEquipmentFile = new BizEquipmentFile();
                bizEquipmentFile.setParentId(bizEquipmentRepair.getId());
                bizEquipmentFile.setFileTitle("设备维修现场图片");
                bizEquipmentFile.setFileUrl(equipmentFileAddParam);
                bizEquipmentFile.setFileType(1);
                try {
                    String[] split = equipmentFileAddParam.split(Pattern.quote(StrUtil.DOT), 2);
                    if (ObjectUtil.isNotEmpty(split[1])){
                        bizEquipmentFile.setFileSuffix(split[1]);
                    }
                }finally {
                    bizEquipmentFile.setFileSuffix("Undefined");
                }

                return bizEquipmentFile;
            }).toList();
            bizEquipmentFileService.saveBatch(bizEquipmentFiles);
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizEquipmentRepairEditParam bizEquipmentRepairEditParam) {
        BizEquipmentRepair bizEquipmentRepair = this.queryEntity(bizEquipmentRepairEditParam.getId());
        Integer initRepairStatus = bizEquipmentRepair.getRepairStatus();
        BeanUtil.copyProperties(bizEquipmentRepairEditParam, bizEquipmentRepair);
        if (ObjectUtil.isNotEmpty(bizEquipmentRepairEditParam.getRepairStatus()) && !ObjectUtil.equal(bizEquipmentRepairEditParam.getRepairStatus(), initRepairStatus)) {
            if (ObjectUtil.equal(initRepairStatus, 2)) {
                throw new CommonException("设备维修已验收，不能修改状态");
            }
            switch (bizEquipmentRepairEditParam.getRepairStatus()) {
                case 0 -> throw new CommonException("任务状态不能为待开始");
                case 1 -> {
                    if (!ObjectUtil.equal(initRepairStatus, 0)) {
                        throw new CommonException("当前任务状态不为待开始,不能开始");
                    }
                    bizEquipmentRepair.setRepairStatus(1);
                    bizEquipmentRepair.setStartTime(DateUtil.date());
                }
                case 2 -> {
                    if (!ObjectUtil.equal(initRepairStatus, 1)) {
                        throw new CommonException("当前任务状态不为维修中,不能验收");
                    }
                    bizEquipmentRepair.setRepairStatus(2);
                    bizEquipmentRepair.setEndTime(DateUtil.date());
//                    bizEquipmentRepair.setRepairResult(bizEquipmentRepairEditParam.getRepairResult());
                    bizEquipmentRepair.setRepairUserId(StpLoginUserUtil.getLoginUser().getId());
                }
                case 3 -> {
                    if (!ObjectUtil.equal(initRepairStatus, 2)) {
                        throw new CommonException("当前任务状态不为维修中,不能暂停");
                    }
                    bizEquipmentRepair.setRepairStatus(3);
                }
                default -> throw new CommonException("状态值错误");
            }
            this.updateById(bizEquipmentRepair);
            if (CollUtil.isNotEmpty(bizEquipmentRepairEditParam.getEquipmentIds())) {
                bizEquipmentRelationService.saveRelationBatchWithClear(bizEquipmentRepair.getId(), bizEquipmentRepairEditParam.getEquipmentIds(), BizEquipmentRelationCategoryEnum.REPAIR_TO_EQUIPMENT.getValue());
            } else {
                throw new CommonException("请选择设备");
            }
            if (CollUtil.isNotEmpty(bizEquipmentRepairEditParam.getEquipmentFileAddParamList())) {
                List<String> equipmentFileAddParamList = bizEquipmentRepairEditParam.getEquipmentFileAddParamList();
                QueryWrapper<BizEquipmentFile> bizEquipmentFileQueryWrapper = new QueryWrapper<>();
                bizEquipmentFileQueryWrapper.lambda().eq(BizEquipmentFile::getParentId, bizEquipmentRepair.getId());
                bizEquipmentFileService.remove(bizEquipmentFileQueryWrapper);
                List<BizEquipmentFile> bizEquipmentFiles = equipmentFileAddParamList.stream().map(equipmentFileAddParam -> {
                    BizEquipmentFile bizEquipmentFile = BeanUtil.toBean(equipmentFileAddParam, BizEquipmentFile.class);
                    bizEquipmentFile.setFileTitle("设备维修现场图片");
                    try {
                        String[] split = equipmentFileAddParam.split(Pattern.quote(StrUtil.DOT), 2);
                        if (ObjectUtil.isNotEmpty(split[1])) {
                            bizEquipmentFile.setFileSuffix(split[1]);
                        }
                    } finally {
                        bizEquipmentFile.setFileSuffix("Undefined");
                    }
                    bizEquipmentFile.setFileType(1);
                    bizEquipmentFile.setFileUrl(equipmentFileAddParam);
                    bizEquipmentFile.setParentId(bizEquipmentRepair.getId());
                    return bizEquipmentFile;
                }).toList();
                bizEquipmentFileService.saveBatch(bizEquipmentFiles);
            }
        }
    }
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizEquipmentRepairIdParam> bizEquipmentRepairIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizEquipmentRepairIdParamList, BizEquipmentRepairIdParam::getId));
    }

    @Override
    public BizEquipmentRepair detail(BizEquipmentRepairIdParam bizEquipmentRepairIdParam) {
        BizEquipmentRepair bizEquipmentRepair = this.queryEntity(bizEquipmentRepairIdParam.getId());
        List<String> equipmentIds = bizEquipmentRelationService.getRelationTargetIdListByObjectIdAndCategory(bizEquipmentRepair.getId(), BizEquipmentRelationCategoryEnum.REPAIR_TO_EQUIPMENT.getValue());
        if (ObjectUtil.isNotEmpty(equipmentIds)){
            List<BizEquipmentBasicInfo> bizEquipmentBasicInfos = bizEquipmentBasicInfoService.list(new QueryWrapper<BizEquipmentBasicInfo>().lambda().in(BizEquipmentBasicInfo::getId, equipmentIds));
            if (CollUtil.isNotEmpty(bizEquipmentBasicInfos)){
                bizEquipmentRepair.setEquipmentInfos(bizEquipmentBasicInfos);
            }
        }
        List<BizEquipmentFile> bizEquipmentFileList = bizEquipmentFileService.list(new QueryWrapper<BizEquipmentFile>().lambda().eq(BizEquipmentFile::getParentId, bizEquipmentRepair.getId()));
        if (CollUtil.isNotEmpty(bizEquipmentFileList)){
            bizEquipmentRepair.setEquipmentFileList(bizEquipmentFileList.stream().map(BizEquipmentFile::getFileUrl).collect(Collectors.toList()));
        }
        return bizEquipmentRepair;
    }

    @Override
    public BizEquipmentRepair queryEntity(String id) {
        BizEquipmentRepair bizEquipmentRepair = this.getById(id);
        if(ObjectUtil.isEmpty(bizEquipmentRepair)) {
            throw new CommonException("设备维修不存在，id值为：{}", id);
        }
        return bizEquipmentRepair;
    }

    @Override
    public void updateStatus(BizEquipmentRepairUpdateStatusParam equipmentRepairUpdateStatusParam) {
        BizEquipmentRepair bizEquipmentRepair = queryEntity(equipmentRepairUpdateStatusParam.getId());
        if (ObjectUtil.equal(bizEquipmentRepair.getRepairStatus(),2)){
            throw new CommonException("设备维修已验收，不能修改状态");
        }
        switch (equipmentRepairUpdateStatusParam.getRepairStatus()){
            case 0 -> throw new CommonException("任务状态不能为待开始");
            case 1 -> {
                if (!ObjectUtil.equal(bizEquipmentRepair.getRepairStatus(), 0)){
                    throw new CommonException("当前任务状态不为待开始,不能开始");
                }
                bizEquipmentRepair.setRepairStatus(1);
                bizEquipmentRepair.setStartTime(DateUtil.date());
            }
            case 2 -> {
                if (!ObjectUtil.equal(bizEquipmentRepair.getRepairStatus(), 1)){
                    throw new CommonException("当前任务状态不为维修中,不能验收");
                }
                bizEquipmentRepair.setRepairStatus(2);
                bizEquipmentRepair.setEndTime(DateUtil.date());
                bizEquipmentRepair.setRepairResult(equipmentRepairUpdateStatusParam.getRepairResult());
                bizEquipmentRepair.setRepairUserId(StpLoginUserUtil.getLoginUser().getId());
            }
            case 3 -> {
                if (!ObjectUtil.equal(bizEquipmentRepair.getRepairStatus(), 2)){
                    throw new CommonException("当前任务状态不为维修中,不能暂停");
                }
                bizEquipmentRepair.setRepairStatus(3);
            }
            default -> throw new CommonException("状态值错误");
        }
        this.updateById(bizEquipmentRepair);
    }

}
