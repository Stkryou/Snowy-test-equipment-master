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
package vip.xiaonuo.equipment.modular.equipmentfile.service.impl;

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
import vip.xiaonuo.equipment.modular.equipmentfile.entity.BizEquipmentFile;
import vip.xiaonuo.equipment.modular.equipmentfile.mapper.BizEquipmentFileMapper;
import vip.xiaonuo.equipment.modular.equipmentfile.param.BizEquipmentFileAddParam;
import vip.xiaonuo.equipment.modular.equipmentfile.param.BizEquipmentFileEditParam;
import vip.xiaonuo.equipment.modular.equipmentfile.param.BizEquipmentFileIdParam;
import vip.xiaonuo.equipment.modular.equipmentfile.param.BizEquipmentFilePageParam;
import vip.xiaonuo.equipment.modular.equipmentfile.service.BizEquipmentFileService;

import java.util.List;

/**
 * 设备文件Service接口实现类
 *
 * @author wsx
 * @date  2024/12/28 13:49
 **/
@Service
public class BizEquipmentFileServiceImpl extends ServiceImpl<BizEquipmentFileMapper, BizEquipmentFile> implements BizEquipmentFileService {


    @Override
    public Page<BizEquipmentFile> page(BizEquipmentFilePageParam equipmentEquipmentFilePageParam) {
        QueryWrapper<BizEquipmentFile> queryWrapper = new QueryWrapper<BizEquipmentFile>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(equipmentEquipmentFilePageParam.getSortField(), equipmentEquipmentFilePageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(equipmentEquipmentFilePageParam.getSortOrder());
            queryWrapper.orderBy(true, equipmentEquipmentFilePageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(equipmentEquipmentFilePageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizEquipmentFile::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizEquipmentFileAddParam equipmentEquipmentFileAddParam) {
        BizEquipmentFile equipmentEquipmentFile = BeanUtil.toBean(equipmentEquipmentFileAddParam, BizEquipmentFile.class);
        this.save(equipmentEquipmentFile);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizEquipmentFileEditParam equipmentEquipmentFileEditParam) {
        BizEquipmentFile equipmentEquipmentFile = this.queryEntity(equipmentEquipmentFileEditParam.getId());
        BeanUtil.copyProperties(equipmentEquipmentFileEditParam, equipmentEquipmentFile);
        this.updateById(equipmentEquipmentFile);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizEquipmentFileIdParam> equipmentEquipmentFileIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(equipmentEquipmentFileIdParamList, BizEquipmentFileIdParam::getId));
    }

    @Override
    public BizEquipmentFile detail(BizEquipmentFileIdParam equipmentEquipmentFileIdParam) {
        return this.queryEntity(equipmentEquipmentFileIdParam.getId());
    }

    @Override
    public BizEquipmentFile queryEntity(String id) {
        BizEquipmentFile equipmentEquipmentFile = this.getById(id);
        if(ObjectUtil.isEmpty(equipmentEquipmentFile)) {
            throw new CommonException("设备文件不存在，id值为：{}", id);
        }
        return equipmentEquipmentFile;
    }

}
