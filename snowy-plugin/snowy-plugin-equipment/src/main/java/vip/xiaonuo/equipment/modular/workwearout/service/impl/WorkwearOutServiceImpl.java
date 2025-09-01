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
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.equipment.modular.equipmentbackpartsout.entity.EquipmentBackPartsOut;
import vip.xiaonuo.equipment.modular.workwearin.entity.WorkwearIn;
import vip.xiaonuo.equipment.modular.workwearledger.entity.WorkwearLedger;
import vip.xiaonuo.equipment.modular.workwearledger.mapper.WorkwearLedgerMapper;
import vip.xiaonuo.equipment.modular.workwearout.entity.WorkwearOut;
import vip.xiaonuo.equipment.modular.workwearout.mapper.WorkwearOutMapper;
import vip.xiaonuo.equipment.modular.workwearout.param.*;
import vip.xiaonuo.equipment.modular.workwearout.service.WorkwearOutService;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.YearMonth;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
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


    @Resource
    private WorkwearLedgerMapper workwearLedgerMapper;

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

    @Override
    public String getWorkwearNameByWearId(String wearId) {
        WorkwearLedger workwearLedger = workwearLedgerMapper.selectById(wearId);
        if (workwearLedger != null) {
            return workwearLedger.getName();
        }
            return null;
    }


    @Override
    public List<Map<String, Object>> getWorkwearNameAndCount() {
        QueryWrapper<WorkwearOut> queryWrapper = new QueryWrapper<WorkwearOut>().checkSqlInjection();
        queryWrapper.select("workwear_id", "SUM(out_count) as out_count");
        queryWrapper.groupBy("workwear_id");

        List<Map<String, Object>> result = this.listMaps(queryWrapper);

        // 转换结果，只保留name和out_count字段
        return result.stream()
                .map(item -> {
                    String wearId = (String) item.get("workwear_id");
                    String name = getWorkwearNameByWearId(wearId);

                    // 使用传统方式创建Map，允许null值
                    Map<String, Object> resultMap = new HashMap<>();
                    resultMap.put("name", name != null ? name : "未知名称"); // 处理name为null的情况
                    resultMap.put("value", item.get("out_count"));
                    return resultMap;
                })
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }

    @Override
    public List<Map<String, Object>> getWorkwearNameAndCountByMonth() {
        QueryWrapper<WorkwearOut> queryWrapper = new QueryWrapper<WorkwearOut>().checkSqlInjection();
        queryWrapper.select("workwear_id", "SUM(out_count) as out_count");
        queryWrapper.groupBy("workwear_id");

        YearMonth currentMonth = YearMonth.now();
        LocalDateTime startOfMonth = currentMonth.atDay(1).atStartOfDay();
        LocalDateTime endOfMonth = currentMonth.atEndOfMonth().atTime(LocalTime.MAX);

        queryWrapper.lambda()
                .ge(WorkwearOut::getCreateTime, startOfMonth)
                .le(WorkwearOut::getCreateTime, endOfMonth);

        List<Map<String, Object>> result = this.listMaps(queryWrapper);

        // 转换结果，只保留name和out_count字段
        return result.stream()
                .map(item -> {
                    String wearId = (String) item.get("workwear_id");
                    String name = getWorkwearNameByWearId(wearId);

                    return Map.of(
                            "name", name,
                            "value", item.get("out_count")
                    );
                })
                .collect(Collectors.toList());
    }

    @Override
    public List<WorkwearOutCollectionParam> getWorkwearOutCollectionParam() {
        try {
            List<WorkwearOut> workwearOutList = this.list();

            return workwearOutList.stream()
                    .map(workwearOut -> {
                        WorkwearOutCollectionParam collectionParam = new WorkwearOutCollectionParam();

                        collectionParam.setOutClerkName(workwearOut.getOutClerkName());
                        collectionParam.setCreateTime(workwearOut.getCreateTime());

                        String workwearId = workwearOut.getWorkwearId();
                        if (ObjectUtil.isNotEmpty(workwearId)) {
                            WorkwearLedger workwearLedger = workwearLedgerMapper.selectById(workwearId);
                            if (ObjectUtil.isNotEmpty(workwearLedger)) {
                                collectionParam.setName(workwearLedger.getName());
                                collectionParam.setNumber(workwearLedger.getNumber());
                                collectionParam.setSpecification(workwearLedger.getSpecification());
                            }
                        }

                        return collectionParam;
                    })
                    .collect(Collectors.toList());
        } catch (Exception e) {
            throw new CommonException("获取工装出库汇总信息失败: " + e.getMessage());
        }
    }

}
