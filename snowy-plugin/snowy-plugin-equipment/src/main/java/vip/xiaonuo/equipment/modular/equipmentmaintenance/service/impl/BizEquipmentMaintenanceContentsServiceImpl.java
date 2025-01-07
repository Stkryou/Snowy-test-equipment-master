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
package vip.xiaonuo.equipment.modular.equipmentmaintenance.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.equipment.modular.equipmentmaintenance.entity.BizEquipmentMaintenanceContents;
import vip.xiaonuo.equipment.modular.equipmentmaintenance.mapper.BizEquipmentMaintenanceContentsMapper;
import vip.xiaonuo.equipment.modular.equipmentmaintenance.param.BizEquipmentMaintenanceContentsAddParam;
import vip.xiaonuo.equipment.modular.equipmentmaintenance.param.BizEquipmentMaintenanceContentsEditParam;
import vip.xiaonuo.equipment.modular.equipmentmaintenance.param.BizEquipmentMaintenanceContentsIdParam;
import vip.xiaonuo.equipment.modular.equipmentmaintenance.param.BizEquipmentMaintenanceContentsPageParam;
import vip.xiaonuo.equipment.modular.equipmentmaintenance.service.BizEquipmentMaintenanceContentsService;

import java.util.List;

/**
 * 设备保养Service接口实现类
 *
 * @author wsx
 * @date  2025/01/07 18:24
 **/
@Service
public class BizEquipmentMaintenanceContentsServiceImpl extends ServiceImpl<BizEquipmentMaintenanceContentsMapper, BizEquipmentMaintenanceContents> implements BizEquipmentMaintenanceContentsService {


    @Override
    public Page<BizEquipmentMaintenanceContents> page(BizEquipmentMaintenanceContentsPageParam equipmentEquipmentMaintenanceContentsPageParam) {
        QueryWrapper<BizEquipmentMaintenanceContents> queryWrapper = new QueryWrapper<BizEquipmentMaintenanceContents>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(equipmentEquipmentMaintenanceContentsPageParam.getSortField(), equipmentEquipmentMaintenanceContentsPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(equipmentEquipmentMaintenanceContentsPageParam.getSortOrder());
            queryWrapper.orderBy(true, equipmentEquipmentMaintenanceContentsPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(equipmentEquipmentMaintenanceContentsPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizEquipmentMaintenanceContents::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizEquipmentMaintenanceContentsAddParam equipmentEquipmentMaintenanceContentsAddParam) {
        BizEquipmentMaintenanceContents equipmentEquipmentMaintenanceContents = BeanUtil.toBean(equipmentEquipmentMaintenanceContentsAddParam, BizEquipmentMaintenanceContents.class);
        this.save(equipmentEquipmentMaintenanceContents);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizEquipmentMaintenanceContentsEditParam equipmentEquipmentMaintenanceContentsEditParam) {
        BizEquipmentMaintenanceContents equipmentEquipmentMaintenanceContents = this.queryEntity(equipmentEquipmentMaintenanceContentsEditParam.getId());
        BeanUtil.copyProperties(equipmentEquipmentMaintenanceContentsEditParam, equipmentEquipmentMaintenanceContents);
        this.updateById(equipmentEquipmentMaintenanceContents);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizEquipmentMaintenanceContentsIdParam> equipmentEquipmentMaintenanceContentsIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(equipmentEquipmentMaintenanceContentsIdParamList, BizEquipmentMaintenanceContentsIdParam::getId));
    }

    @Override
    public BizEquipmentMaintenanceContents detail(BizEquipmentMaintenanceContentsIdParam equipmentEquipmentMaintenanceContentsIdParam) {
        return this.queryEntity(equipmentEquipmentMaintenanceContentsIdParam.getId());
    }

    @Override
    public BizEquipmentMaintenanceContents queryEntity(String id) {
        BizEquipmentMaintenanceContents equipmentEquipmentMaintenanceContents = this.getById(id);
        if(ObjectUtil.isEmpty(equipmentEquipmentMaintenanceContents)) {
            throw new CommonException("设备保养不存在，id值为：{}", id);
        }
        return equipmentEquipmentMaintenanceContents;
    }

}
