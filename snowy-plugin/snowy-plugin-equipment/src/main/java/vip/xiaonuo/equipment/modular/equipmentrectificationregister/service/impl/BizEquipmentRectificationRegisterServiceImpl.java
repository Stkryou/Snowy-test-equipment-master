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
package vip.xiaonuo.equipment.modular.equipmentrectificationregister.service.impl;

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
import vip.xiaonuo.equipment.modular.equipmentrectificationregister.entity.BizEquipmentRectificationRegister;
import vip.xiaonuo.equipment.modular.equipmentrectificationregister.mapper.BizEquipmentRectificationRegisterMapper;
import vip.xiaonuo.equipment.modular.equipmentrectificationregister.param.BizEquipmentRectificationRegisterAddParam;
import vip.xiaonuo.equipment.modular.equipmentrectificationregister.param.BizEquipmentRectificationRegisterEditParam;
import vip.xiaonuo.equipment.modular.equipmentrectificationregister.param.BizEquipmentRectificationRegisterIdParam;
import vip.xiaonuo.equipment.modular.equipmentrectificationregister.param.BizEquipmentRectificationRegisterPageParam;
import vip.xiaonuo.equipment.modular.equipmentrectificationregister.service.BizEquipmentRectificationRegisterService;

import java.util.List;

/**
 * 整改登记Service接口实现类
 *
 * @author wsx
 * @date  2025/01/02 15:54
 **/
@Service
public class BizEquipmentRectificationRegisterServiceImpl extends ServiceImpl<BizEquipmentRectificationRegisterMapper, BizEquipmentRectificationRegister> implements BizEquipmentRectificationRegisterService {


    @Override
    public Page<BizEquipmentRectificationRegister> page(BizEquipmentRectificationRegisterPageParam bizEquipmentRectificationRegisterPageParam) {
        QueryWrapper<BizEquipmentRectificationRegister> queryWrapper = new QueryWrapper<BizEquipmentRectificationRegister>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizEquipmentRectificationRegisterPageParam.getSortField(), bizEquipmentRectificationRegisterPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizEquipmentRectificationRegisterPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizEquipmentRectificationRegisterPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizEquipmentRectificationRegisterPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizEquipmentRectificationRegister::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizEquipmentRectificationRegisterAddParam bizEquipmentRectificationRegisterAddParam) {
        BizEquipmentRectificationRegister bizEquipmentRectificationRegister = BeanUtil.toBean(bizEquipmentRectificationRegisterAddParam, BizEquipmentRectificationRegister.class);
        this.save(bizEquipmentRectificationRegister);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizEquipmentRectificationRegisterEditParam bizEquipmentRectificationRegisterEditParam) {
        BizEquipmentRectificationRegister bizEquipmentRectificationRegister = this.queryEntity(bizEquipmentRectificationRegisterEditParam.getId());
        BeanUtil.copyProperties(bizEquipmentRectificationRegisterEditParam, bizEquipmentRectificationRegister);
        this.updateById(bizEquipmentRectificationRegister);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizEquipmentRectificationRegisterIdParam> bizEquipmentRectificationRegisterIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizEquipmentRectificationRegisterIdParamList, BizEquipmentRectificationRegisterIdParam::getId));
    }

    @Override
    public BizEquipmentRectificationRegister detail(BizEquipmentRectificationRegisterIdParam bizEquipmentRectificationRegisterIdParam) {
        return this.queryEntity(bizEquipmentRectificationRegisterIdParam.getId());
    }

    @Override
    public BizEquipmentRectificationRegister queryEntity(String id) {
        BizEquipmentRectificationRegister bizEquipmentRectificationRegister = this.getById(id);
        if(ObjectUtil.isEmpty(bizEquipmentRectificationRegister)) {
            throw new CommonException("整改登记不存在，id值为：{}", id);
        }
        return bizEquipmentRectificationRegister;
    }

}
