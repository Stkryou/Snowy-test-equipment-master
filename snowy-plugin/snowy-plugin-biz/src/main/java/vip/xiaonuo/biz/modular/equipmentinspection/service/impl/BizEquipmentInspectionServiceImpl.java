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
package vip.xiaonuo.biz.modular.equipmentinspection.service.impl;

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
import vip.xiaonuo.biz.modular.equipmentinspection.entity.BizEquipmentInspection;
import vip.xiaonuo.biz.modular.equipmentinspection.mapper.BizEquipmentInspectionMapper;
import vip.xiaonuo.biz.modular.equipmentinspection.param.BizEquipmentInspectionAddParam;
import vip.xiaonuo.biz.modular.equipmentinspection.param.BizEquipmentInspectionEditParam;
import vip.xiaonuo.biz.modular.equipmentinspection.param.BizEquipmentInspectionIdParam;
import vip.xiaonuo.biz.modular.equipmentinspection.param.BizEquipmentInspectionPageParam;
import vip.xiaonuo.biz.modular.equipmentinspection.service.BizEquipmentInspectionService;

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
    public Page<BizEquipmentInspection> page(BizEquipmentInspectionPageParam bizEquipmentInspectionPageParam) {
        QueryWrapper<BizEquipmentInspection> queryWrapper = new QueryWrapper<BizEquipmentInspection>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizEquipmentInspectionPageParam.getSortField(), bizEquipmentInspectionPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizEquipmentInspectionPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizEquipmentInspectionPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizEquipmentInspectionPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizEquipmentInspection::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizEquipmentInspectionAddParam bizEquipmentInspectionAddParam) {
        BizEquipmentInspection bizEquipmentInspection = BeanUtil.toBean(bizEquipmentInspectionAddParam, BizEquipmentInspection.class);
        this.save(bizEquipmentInspection);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizEquipmentInspectionEditParam bizEquipmentInspectionEditParam) {
        BizEquipmentInspection bizEquipmentInspection = this.queryEntity(bizEquipmentInspectionEditParam.getId());
        BeanUtil.copyProperties(bizEquipmentInspectionEditParam, bizEquipmentInspection);
        this.updateById(bizEquipmentInspection);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizEquipmentInspectionIdParam> bizEquipmentInspectionIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizEquipmentInspectionIdParamList, BizEquipmentInspectionIdParam::getId));
    }

    @Override
    public BizEquipmentInspection detail(BizEquipmentInspectionIdParam bizEquipmentInspectionIdParam) {
        return this.queryEntity(bizEquipmentInspectionIdParam.getId());
    }

    @Override
    public BizEquipmentInspection queryEntity(String id) {
        BizEquipmentInspection bizEquipmentInspection = this.getById(id);
        if(ObjectUtil.isEmpty(bizEquipmentInspection)) {
            throw new CommonException("设备巡检点检管理不存在，id值为：{}", id);
        }
        return bizEquipmentInspection;
    }

}
