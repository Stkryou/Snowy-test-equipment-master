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
package vip.xiaonuo.equipment.modular.equipmenttransfer.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.entity.BizEquipmentBasicInfo;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.service.BizEquipmentBasicInfoService;
import vip.xiaonuo.equipment.modular.equipmenttransfer.entity.EquipmentTransfer;
import vip.xiaonuo.equipment.modular.equipmenttransfer.mapper.EquipmentTransferMapper;
import vip.xiaonuo.equipment.modular.equipmenttransfer.param.EquipmentTransferAddParam;
import vip.xiaonuo.equipment.modular.equipmenttransfer.param.EquipmentTransferEditParam;
import vip.xiaonuo.equipment.modular.equipmenttransfer.param.EquipmentTransferIdParam;
import vip.xiaonuo.equipment.modular.equipmenttransfer.param.EquipmentTransferPageParam;
import vip.xiaonuo.equipment.modular.equipmenttransfer.service.EquipmentTransferService;

import java.util.List;

/**
 * 设备管理-调拨与迁移Service接口实现类
 *
 * @author zhangp
 * @date  2025/07/10 14:06
 **/
@Service
public class EquipmentTransferServiceImpl extends ServiceImpl<EquipmentTransferMapper, EquipmentTransfer> implements EquipmentTransferService {


    @Autowired
    private BizEquipmentBasicInfoService basicInfoService;

    @Override
    public Page<EquipmentTransfer> page(EquipmentTransferPageParam equipmentTransferPageParam) {
        QueryWrapper<EquipmentTransfer> queryWrapper = new QueryWrapper<EquipmentTransfer>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(equipmentTransferPageParam.getEquipmentNumber())) {
            queryWrapper.lambda().like(EquipmentTransfer::getEquipmentNumber, equipmentTransferPageParam.getEquipmentNumber());
        }
        if(ObjectUtil.isNotEmpty(equipmentTransferPageParam.getEquipmentId())) {
            queryWrapper.lambda().like(EquipmentTransfer::getEquipmentId, equipmentTransferPageParam.getEquipmentId());
        }
        if(ObjectUtil.isAllNotEmpty(equipmentTransferPageParam.getSortField(), equipmentTransferPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(equipmentTransferPageParam.getSortOrder());
            queryWrapper.orderBy(true, equipmentTransferPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(equipmentTransferPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(EquipmentTransfer::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(EquipmentTransferAddParam equipmentTransferAddParam) {
        EquipmentTransfer equipmentTransfer = BeanUtil.toBean(equipmentTransferAddParam, EquipmentTransfer.class);
        this.save(equipmentTransfer);

        BizEquipmentBasicInfo basicInfo = basicInfoService.getById(equipmentTransferAddParam.getEquipmentId());
        basicInfo.setEquipmentLaibelDept(equipmentTransfer.getLaibelDeptTo());
        basicInfoService.updateById(basicInfo);

    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(EquipmentTransferEditParam equipmentTransferEditParam) {
        EquipmentTransfer equipmentTransfer = this.queryEntity(equipmentTransferEditParam.getId());
        BeanUtil.copyProperties(equipmentTransferEditParam, equipmentTransfer);
        this.updateById(equipmentTransfer);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<EquipmentTransferIdParam> equipmentTransferIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(equipmentTransferIdParamList, EquipmentTransferIdParam::getId));
    }

    @Override
    public EquipmentTransfer detail(EquipmentTransferIdParam equipmentTransferIdParam) {
        return this.queryEntity(equipmentTransferIdParam.getId());
    }

    @Override
    public EquipmentTransfer queryEntity(String id) {
        EquipmentTransfer equipmentTransfer = this.getById(id);
        if(ObjectUtil.isEmpty(equipmentTransfer)) {
            throw new CommonException("设备管理-调拨与迁移不存在，id值为：{}", id);
        }
        return equipmentTransfer;
    }

}
