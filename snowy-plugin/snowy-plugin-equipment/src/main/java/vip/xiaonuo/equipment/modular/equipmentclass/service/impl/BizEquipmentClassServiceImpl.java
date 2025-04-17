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
package vip.xiaonuo.equipment.modular.equipmentclass.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.api.BizUserApi;
import vip.xiaonuo.equipment.modular.equipmentclass.entity.EquipmentUser;
import vip.xiaonuo.equipment.modular.equipmentclass.vo.UserNameVO;
import vip.xiaonuo.equipment.modular.equipmentrelation.entity.BizEquipmentRelation;
import vip.xiaonuo.equipment.modular.equipmentrelation.enums.BizEquipmentRelationCategoryEnum;
import vip.xiaonuo.equipment.modular.equipmentrelation.service.BizEquipmentRelationService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.equipment.modular.equipmentclass.entity.BizEquipmentClass;
import vip.xiaonuo.equipment.modular.equipmentclass.mapper.BizEquipmentClassMapper;
import vip.xiaonuo.equipment.modular.equipmentclass.param.BizEquipmentClassAddParam;
import vip.xiaonuo.equipment.modular.equipmentclass.param.BizEquipmentClassEditParam;
import vip.xiaonuo.equipment.modular.equipmentclass.param.BizEquipmentClassIdParam;
import vip.xiaonuo.equipment.modular.equipmentclass.param.BizEquipmentClassPageParam;
import vip.xiaonuo.equipment.modular.equipmentclass.service.BizEquipmentClassService;
import vip.xiaonuo.equipment.modular.equipmentstaff.entity.BizEquipmentStaff;
import vip.xiaonuo.equipment.modular.equipmentstaff.service.BizEquipmentStaffService;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 班组管理Service接口实现类
 *
 * @author wsx
 * @date  2024/12/28 15:58
 **/
@Service
public class BizEquipmentClassServiceImpl extends ServiceImpl<BizEquipmentClassMapper, BizEquipmentClass> implements BizEquipmentClassService {

    @Resource
    private BizEquipmentRelationService equipmentEquipmentRelationService;

    @Resource
    private BizUserApi bizUserApi;

    @Resource
    private BizEquipmentStaffService bizEquipmentStaffService;


    @Override
    public Page<BizEquipmentClass> page(BizEquipmentClassPageParam equipmentEquipmentClassPageParam) {
        QueryWrapper<BizEquipmentClass> queryWrapper = new QueryWrapper<BizEquipmentClass>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(equipmentEquipmentClassPageParam.getSortField(), equipmentEquipmentClassPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(equipmentEquipmentClassPageParam.getSortOrder());
            queryWrapper.orderBy(true, equipmentEquipmentClassPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(equipmentEquipmentClassPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizEquipmentClass::getId);
        }

        if (ObjectUtil.isNotEmpty(equipmentEquipmentClassPageParam.getClassType())){
            List<Integer> type = new ArrayList<>();
            if (equipmentEquipmentClassPageParam.getClassType().contains(",")) {
                 type = Arrays.stream(equipmentEquipmentClassPageParam.getClassType().split(","))
                        .map(Integer::parseInt)
                        .collect(Collectors.toList());
            }else {
                type = Collections.singletonList(Integer.parseInt(equipmentEquipmentClassPageParam.getClassType()));
            }
            queryWrapper.lambda().in(BizEquipmentClass::getClassType, type);
        }
        Page<BizEquipmentClass> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);
            page.getRecords().forEach(item -> {
                List<String> userIds = equipmentEquipmentRelationService.getRelationTargetIdListByObjectIdAndCategory(item.getId(), BizEquipmentRelationCategoryEnum.CLASS_TO_USER.getValue());
                if (CollUtil.isNotEmpty(userIds)){
                    List<JSONObject> userInfo = bizUserApi.userList(userIds);
                    List<UserNameVO> equipmentUsers = BeanUtil.copyToList(userInfo, UserNameVO.class);
                    item.setUserList(equipmentUsers);
                }
            });
        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizEquipmentClassAddParam equipmentEquipmentClassAddParam) {
        BizEquipmentClass equipmentEquipmentClass = BeanUtil.toBean(equipmentEquipmentClassAddParam, BizEquipmentClass.class);
        this.save(equipmentEquipmentClass);
        if (CollUtil.isNotEmpty(equipmentEquipmentClassAddParam.getUserIdList())){
            List<String> distinctUserIds = new ArrayList<>(new LinkedHashSet<>(equipmentEquipmentClassAddParam.getUserIdList()));
            equipmentEquipmentRelationService.saveRelationBatchWithAppend(equipmentEquipmentClass.getId(),distinctUserIds, BizEquipmentRelationCategoryEnum.CLASS_TO_USER.getValue());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizEquipmentClassEditParam equipmentEquipmentClassEditParam) {
        BizEquipmentClass equipmentEquipmentClass = this.queryEntity(equipmentEquipmentClassEditParam.getId());
        BeanUtil.copyProperties(equipmentEquipmentClassEditParam, equipmentEquipmentClass);
        this.updateById(equipmentEquipmentClass);
        if (CollUtil.isNotEmpty(equipmentEquipmentClassEditParam.getUserIdList())){
            List<BizEquipmentStaff> list = bizEquipmentStaffService.list(new QueryWrapper<BizEquipmentStaff>().lambda().in(BizEquipmentStaff::getStaffId, equipmentEquipmentClassEditParam.getUserIdList()));
            equipmentEquipmentRelationService.saveRelationBatchWithClear(equipmentEquipmentClass.getId(),CollStreamUtil.toList(list, BizEquipmentStaff::getStaffId), BizEquipmentRelationCategoryEnum.CLASS_TO_USER.getValue());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizEquipmentClassIdParam> equipmentEquipmentClassIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(equipmentEquipmentClassIdParamList, BizEquipmentClassIdParam::getId));
    }

    @Override
    public BizEquipmentClass detail(BizEquipmentClassIdParam equipmentEquipmentClassIdParam) {
        BizEquipmentClass equipmentEquipmentClass = this.queryEntity(equipmentEquipmentClassIdParam.getId());
        List<String> relationTargetIdListByObjectId = equipmentEquipmentRelationService.getRelationTargetIdListByObjectId(equipmentEquipmentClass.getId());
        List<JSONObject> userInfo = bizUserApi.userList();
        List<UserNameVO> equipmentUsers = BeanUtil.copyToList(userInfo, UserNameVO.class);
        Map<String, List<UserNameVO>> userNameVOMap= equipmentUsers.stream().collect(Collectors.groupingBy(UserNameVO::getId));
        if (CollUtil.isNotEmpty(relationTargetIdListByObjectId)){
                for (String userId : relationTargetIdListByObjectId) {
                if (userNameVOMap.containsKey(userId)){
                    equipmentEquipmentClass.setUserList(userNameVOMap.get(userId));
                }
            }
        }
        return equipmentEquipmentClass;
    }

    @Override
    public BizEquipmentClass queryEntity(String id) {
        BizEquipmentClass equipmentEquipmentClass = this.getById(id);
        if(ObjectUtil.isEmpty(equipmentEquipmentClass)) {
            throw new CommonException("班组管理不存在，id值为：{}", id);
        }
        return equipmentEquipmentClass;
    }

    @Override
    public HashMap<String, List<String>> getUserNameMapById(List<String> ids) {
        QueryWrapper<BizEquipmentClass> bizEquipmentClassQueryWrapper = new QueryWrapper<>();
        bizEquipmentClassQueryWrapper.lambda().in(BizEquipmentClass::getId, ids);
        List<BizEquipmentClass> bizEquipmentClasses = this.list(bizEquipmentClassQueryWrapper);
        HashMap<String, List<String>> result = new HashMap<>();
        for (BizEquipmentClass bizEquipmentClass : bizEquipmentClasses) {
            List<String> userIds = equipmentEquipmentRelationService.getRelationTargetIdListByObjectIdAndCategory(bizEquipmentClass.getId(), BizEquipmentRelationCategoryEnum.CLASS_TO_USER.getValue());
            result.put(bizEquipmentClass.getId(),userIds);
        }
        return result;
    }

}
