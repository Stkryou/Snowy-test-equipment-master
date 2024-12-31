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
package vip.xiaonuo.biz.modular.equipmentclass.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.modular.equipmentrelation.enums.BizEquipmentRelationCategoryEnum;
import vip.xiaonuo.biz.modular.equipmentrelation.service.BizEquipmentRelationService;
import vip.xiaonuo.biz.modular.user.service.BizUserService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.equipmentclass.entity.BizEquipmentClass;
import vip.xiaonuo.biz.modular.equipmentclass.mapper.BizEquipmentClassMapper;
import vip.xiaonuo.biz.modular.equipmentclass.param.BizEquipmentClassAddParam;
import vip.xiaonuo.biz.modular.equipmentclass.param.BizEquipmentClassEditParam;
import vip.xiaonuo.biz.modular.equipmentclass.param.BizEquipmentClassIdParam;
import vip.xiaonuo.biz.modular.equipmentclass.param.BizEquipmentClassPageParam;
import vip.xiaonuo.biz.modular.equipmentclass.service.BizEquipmentClassService;

import java.util.List;

/**
 * 班组管理Service接口实现类
 *
 * @author wsx
 * @date  2024/12/28 15:58
 **/
@Service
public class BizEquipmentClassServiceImpl extends ServiceImpl<BizEquipmentClassMapper, BizEquipmentClass> implements BizEquipmentClassService {

    @Resource
    private BizEquipmentRelationService bizEquipmentRelationService;

    @Resource
    private BizUserService bizUserService;


    @Override
    public Page<BizEquipmentClass> page(BizEquipmentClassPageParam bizEquipmentClassPageParam) {
        QueryWrapper<BizEquipmentClass> queryWrapper = new QueryWrapper<BizEquipmentClass>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizEquipmentClassPageParam.getSortField(), bizEquipmentClassPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizEquipmentClassPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizEquipmentClassPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizEquipmentClassPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizEquipmentClass::getId);
        }
        if (ObjectUtil.isNotEmpty(bizEquipmentClassPageParam.getClassType())){
            queryWrapper.lambda().eq(BizEquipmentClass::getClassType, bizEquipmentClassPageParam.getClassType());
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizEquipmentClassAddParam bizEquipmentClassAddParam) {
        BizEquipmentClass bizEquipmentClass = BeanUtil.toBean(bizEquipmentClassAddParam, BizEquipmentClass.class);
        this.save(bizEquipmentClass);
        if (CollUtil.isNotEmpty(bizEquipmentClassAddParam.getUserIdList())){
            bizEquipmentRelationService.saveRelationBatchWithAppend(bizEquipmentClass.getId(),bizEquipmentClassAddParam.getUserIdList(), BizEquipmentRelationCategoryEnum.CLASS_TO_USER.getValue());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizEquipmentClassEditParam bizEquipmentClassEditParam) {
        BizEquipmentClass bizEquipmentClass = this.queryEntity(bizEquipmentClassEditParam.getId());
        BeanUtil.copyProperties(bizEquipmentClassEditParam, bizEquipmentClass);
        this.updateById(bizEquipmentClass);
        if (CollUtil.isNotEmpty(bizEquipmentClassEditParam.getUserIdList())){
            bizEquipmentRelationService.saveRelationBatchWithAppend(bizEquipmentClass.getId(),bizEquipmentClassEditParam.getUserIdList(), BizEquipmentRelationCategoryEnum.CLASS_TO_USER.getValue());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizEquipmentClassIdParam> bizEquipmentClassIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizEquipmentClassIdParamList, BizEquipmentClassIdParam::getId));
    }

    @Override
    public BizEquipmentClass detail(BizEquipmentClassIdParam bizEquipmentClassIdParam) {
        BizEquipmentClass bizEquipmentClass = this.queryEntity(bizEquipmentClassIdParam.getId());
        List<String> relationTargetIdListByObjectId = bizEquipmentRelationService.getRelationTargetIdListByObjectId(bizEquipmentClass.getId());
        if (CollUtil.isNotEmpty(relationTargetIdListByObjectId)){
            bizUserService.listByIds(relationTargetIdListByObjectId);
            bizEquipmentClass.setUserList(bizUserService.listByIds(relationTargetIdListByObjectId));
        }
        return bizEquipmentClass;
    }

    @Override
    public BizEquipmentClass queryEntity(String id) {
        BizEquipmentClass bizEquipmentClass = this.getById(id);
        if(ObjectUtil.isEmpty(bizEquipmentClass)) {
            throw new CommonException("班组管理不存在，id值为：{}", id);
        }
        return bizEquipmentClass;
    }

}
