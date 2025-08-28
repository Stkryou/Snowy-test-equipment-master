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
package vip.xiaonuo.equipment.modular.workwearin.service.impl;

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
import vip.xiaonuo.equipment.modular.equipmentbackpartsin.entity.EquipmentBackPartsIn;
import vip.xiaonuo.equipment.modular.workwearin.entity.WorkwearIn;
import vip.xiaonuo.equipment.modular.workwearin.mapper.WorkwearInMapper;
import vip.xiaonuo.equipment.modular.workwearin.param.WorkwearInAddParam;
import vip.xiaonuo.equipment.modular.workwearin.param.WorkwearInEditParam;
import vip.xiaonuo.equipment.modular.workwearin.param.WorkwearInIdParam;
import vip.xiaonuo.equipment.modular.workwearin.param.WorkwearInPageParam;
import vip.xiaonuo.equipment.modular.workwearin.service.WorkwearInService;
import vip.xiaonuo.equipment.modular.workwearledger.entity.WorkwearLedger;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

/**
 * 工装入库Service接口实现类
 *
 * @author anran
 * @date  2025/08/26 10:05
 **/
@Service
public class WorkwearInServiceImpl extends ServiceImpl<WorkwearInMapper, WorkwearIn> implements WorkwearInService {


    @Override
    public Page<WorkwearIn> page(WorkwearInPageParam workwearInPageParam) {
        QueryWrapper<WorkwearIn> queryWrapper = new QueryWrapper<WorkwearIn>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(workwearInPageParam.getNumber())) {
            queryWrapper.lambda().like(WorkwearIn::getNumber, workwearInPageParam.getNumber());
        }
        if(ObjectUtil.isNotEmpty(workwearInPageParam.getReceivingClerkName())) {
            queryWrapper.lambda().like(WorkwearIn::getReceivingClerkName, workwearInPageParam.getReceivingClerkName());
        }
        if(ObjectUtil.isAllNotEmpty(workwearInPageParam.getSortField(), workwearInPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(workwearInPageParam.getSortOrder());
            queryWrapper.orderBy(true, workwearInPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(workwearInPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(WorkwearIn::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(WorkwearInAddParam workwearInAddParam) {
        WorkwearIn workwearIn = BeanUtil.toBean(workwearInAddParam, WorkwearIn.class);
        this.save(workwearIn);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(WorkwearInEditParam workwearInEditParam) {
        WorkwearIn workwearIn = this.queryEntity(workwearInEditParam.getId());
        BeanUtil.copyProperties(workwearInEditParam, workwearIn);
        this.updateById(workwearIn);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<WorkwearInIdParam> workwearInIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(workwearInIdParamList, WorkwearInIdParam::getId));
    }

    @Override
    public WorkwearIn detail(WorkwearInIdParam workwearInIdParam) {
        return this.queryEntity(workwearInIdParam.getId());
    }

    @Override
    public WorkwearIn queryEntity(String id) {
        WorkwearIn workwearIn = this.getById(id);
        if(ObjectUtil.isEmpty(workwearIn)) {
            throw new CommonException("工装入库不存在，id值为：{}", id);
        }
        return workwearIn;
    }

    @Override
    public String getInNumber(String prefix) {
        //不要与数据库重复
        List<String> numberList = this.list(new QueryWrapper<WorkwearIn>().lambda().orderByAsc(WorkwearIn::getId))
                .stream()
                .map(WorkwearIn::getNumber)
                .collect(Collectors.toList());

        String number = prefix + String.valueOf(ThreadLocalRandom.current().nextInt(10000000, 99999999 + 1));
        while(numberList.size() != 0 && numberList.contains(number)){
            number = prefix + String.valueOf(ThreadLocalRandom.current().nextInt(10000000, 99999999 + 1));
        }

        return number;
    }

}
