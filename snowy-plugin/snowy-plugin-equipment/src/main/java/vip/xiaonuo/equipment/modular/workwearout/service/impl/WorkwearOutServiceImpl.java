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
package vip.xiaonuo.equipment.modular.workwearout.service.impl;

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
import vip.xiaonuo.equipment.modular.equipmentbackpartsout.entity.EquipmentBackPartsOut;
import vip.xiaonuo.equipment.modular.workwearin.entity.WorkwearIn;
import vip.xiaonuo.equipment.modular.workwearout.entity.WorkwearOut;
import vip.xiaonuo.equipment.modular.workwearout.mapper.WorkwearOutMapper;
import vip.xiaonuo.equipment.modular.workwearout.param.WorkwearOutAddParam;
import vip.xiaonuo.equipment.modular.workwearout.param.WorkwearOutEditParam;
import vip.xiaonuo.equipment.modular.workwearout.param.WorkwearOutIdParam;
import vip.xiaonuo.equipment.modular.workwearout.param.WorkwearOutPageParam;
import vip.xiaonuo.equipment.modular.workwearout.service.WorkwearOutService;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

/**
 * 工装出库Service接口实现类
 *
 * @author anran
 * @date  2025/08/26 10:29
 **/
@Service
public class WorkwearOutServiceImpl extends ServiceImpl<WorkwearOutMapper, WorkwearOut> implements WorkwearOutService {


    @Override
    public Page<WorkwearOut> page(WorkwearOutPageParam workwearOutPageParam) {
        QueryWrapper<WorkwearOut> queryWrapper = new QueryWrapper<WorkwearOut>().checkSqlInjection();

        if(ObjectUtil.isNotEmpty(workwearOutPageParam.getNumber())) {
            queryWrapper.lambda().like(WorkwearOut::getNumber, workwearOutPageParam.getNumber());
        }
        if(ObjectUtil.isNotEmpty(workwearOutPageParam.getOutClerkName())) {
            queryWrapper.lambda().like(WorkwearOut::getOutClerkName, workwearOutPageParam.getOutClerkName());
        }
        if(ObjectUtil.isAllNotEmpty(workwearOutPageParam.getSortField(), workwearOutPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(workwearOutPageParam.getSortOrder());
            queryWrapper.orderBy(true, workwearOutPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(workwearOutPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(WorkwearOut::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(WorkwearOutAddParam workwearOutAddParam) {
        WorkwearOut workwearOut = BeanUtil.toBean(workwearOutAddParam, WorkwearOut.class);
        this.save(workwearOut);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(WorkwearOutEditParam workwearOutEditParam) {
        WorkwearOut workwearOut = this.queryEntity(workwearOutEditParam.getId());
        BeanUtil.copyProperties(workwearOutEditParam, workwearOut);
        this.updateById(workwearOut);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<WorkwearOutIdParam> workwearOutIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(workwearOutIdParamList, WorkwearOutIdParam::getId));
    }

    @Override
    public WorkwearOut detail(WorkwearOutIdParam workwearOutIdParam) {
        return this.queryEntity(workwearOutIdParam.getId());
    }

    @Override
    public WorkwearOut queryEntity(String id) {
        WorkwearOut workwearOut = this.getById(id);
        if(ObjectUtil.isEmpty(workwearOut)) {
            throw new CommonException("工装出库不存在，id值为：{}", id);
        }
        return workwearOut;
    }

    @Override
    public String getOutNumber(String prefix) {
        //不要与数据库重复
        List<String> numberList = this.list(new QueryWrapper<WorkwearOut>().lambda().orderByAsc(WorkwearOut::getId))
                .stream()
                .map(WorkwearOut::getNumber)
                .collect(Collectors.toList());

        String number = prefix + String.valueOf(ThreadLocalRandom.current().nextInt(10000000, 99999999 + 1));
        while(numberList.size() != 0 && numberList.contains(number)){
            number = prefix + String.valueOf(ThreadLocalRandom.current().nextInt(10000000, 99999999 + 1));
        }

        return number;
    }

}
