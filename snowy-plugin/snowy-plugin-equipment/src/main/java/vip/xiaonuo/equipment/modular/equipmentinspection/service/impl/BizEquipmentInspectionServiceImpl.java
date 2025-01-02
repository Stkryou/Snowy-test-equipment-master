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
package vip.xiaonuo.equipment.modular.equipmentinspection.service.impl;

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
import vip.xiaonuo.equipment.modular.equipmentinspection.entity.BizEquipmentInspection;
import vip.xiaonuo.equipment.modular.equipmentinspection.mapper.BizEquipmentInspectionMapper;
import vip.xiaonuo.equipment.modular.equipmentinspection.param.BizEquipmentInspectionAddParam;
import vip.xiaonuo.equipment.modular.equipmentinspection.param.BizEquipmentInspectionEditParam;
import vip.xiaonuo.equipment.modular.equipmentinspection.param.BizEquipmentInspectionIdParam;
import vip.xiaonuo.equipment.modular.equipmentinspection.param.BizEquipmentInspectionPageParam;
import vip.xiaonuo.equipment.modular.equipmentinspection.service.BizEquipmentInspectionService;

import java.util.List;

/**
 * 设备巡检点检管理Service接口实现类
 *
 * @author wsx
 * @date  2024/12/28 13:50
 **/
@Service
public class BizEquipmentInspectionServiceImpl extends ServiceImpl<BizEquipmentInspectionMapper, BizEquipmentInspection> implements BizEquipmentInspectionService {


    @Override
    public Page<BizEquipmentInspection> page(BizEquipmentInspectionPageParam equipmentEquipmentInspectionPageParam) {
        QueryWrapper<BizEquipmentInspection> queryWrapper = new QueryWrapper<BizEquipmentInspection>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(equipmentEquipmentInspectionPageParam.getSortField(), equipmentEquipmentInspectionPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(equipmentEquipmentInspectionPageParam.getSortOrder());
            queryWrapper.orderBy(true, equipmentEquipmentInspectionPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(equipmentEquipmentInspectionPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizEquipmentInspection::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizEquipmentInspectionAddParam equipmentEquipmentInspectionAddParam) {
        BizEquipmentInspection equipmentEquipmentInspection = BeanUtil.toBean(equipmentEquipmentInspectionAddParam, BizEquipmentInspection.class);
        this.save(equipmentEquipmentInspection);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizEquipmentInspectionEditParam equipmentEquipmentInspectionEditParam) {
        BizEquipmentInspection equipmentEquipmentInspection = this.queryEntity(equipmentEquipmentInspectionEditParam.getId());
        BeanUtil.copyProperties(equipmentEquipmentInspectionEditParam, equipmentEquipmentInspection);
        this.updateById(equipmentEquipmentInspection);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizEquipmentInspectionIdParam> equipmentEquipmentInspectionIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(equipmentEquipmentInspectionIdParamList, BizEquipmentInspectionIdParam::getId));
    }

    @Override
    public BizEquipmentInspection detail(BizEquipmentInspectionIdParam equipmentEquipmentInspectionIdParam) {
        return this.queryEntity(equipmentEquipmentInspectionIdParam.getId());
    }

    @Override
    public BizEquipmentInspection queryEntity(String id) {
        BizEquipmentInspection equipmentEquipmentInspection = this.getById(id);
        if(ObjectUtil.isEmpty(equipmentEquipmentInspection)) {
            throw new CommonException("设备巡检点检管理不存在，id值为：{}", id);
        }
        return equipmentEquipmentInspection;
    }

}
