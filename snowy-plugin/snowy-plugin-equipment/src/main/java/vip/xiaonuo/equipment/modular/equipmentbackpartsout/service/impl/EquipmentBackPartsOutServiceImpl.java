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
package vip.xiaonuo.equipment.modular.equipmentbackpartsout.service.impl;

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
import vip.xiaonuo.equipment.modular.equipmentbackparts.entity.EquipmentBackParts;
import vip.xiaonuo.equipment.modular.equipmentbackparts.service.EquipmentBackPartsService;
import vip.xiaonuo.equipment.modular.equipmentbackpartsin.entity.EquipmentBackPartsIn;
import vip.xiaonuo.equipment.modular.equipmentbackpartsout.entity.EquipmentBackPartsOut;
import vip.xiaonuo.equipment.modular.equipmentbackpartsout.mapper.EquipmentBackPartsOutMapper;
import vip.xiaonuo.equipment.modular.equipmentbackpartsout.param.EquipmentBackPartsOutAddParam;
import vip.xiaonuo.equipment.modular.equipmentbackpartsout.param.EquipmentBackPartsOutEditParam;
import vip.xiaonuo.equipment.modular.equipmentbackpartsout.param.EquipmentBackPartsOutIdParam;
import vip.xiaonuo.equipment.modular.equipmentbackpartsout.param.EquipmentBackPartsOutPageParam;
import vip.xiaonuo.equipment.modular.equipmentbackpartsout.service.EquipmentBackPartsOutService;

import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

/**
 * 设备-备品备件出库表Service接口实现类
 *
 * @author zhangp
 * @date  2025/05/27 18:05
 **/
@Service
public class EquipmentBackPartsOutServiceImpl extends ServiceImpl<EquipmentBackPartsOutMapper, EquipmentBackPartsOut> implements EquipmentBackPartsOutService {

    @Autowired
    private EquipmentBackPartsService backPartsService;

    @Override
    public Page<EquipmentBackPartsOut> page(EquipmentBackPartsOutPageParam equipmentBackPartsOutPageParam) {
        QueryWrapper<EquipmentBackPartsOut> queryWrapper = new QueryWrapper<EquipmentBackPartsOut>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(equipmentBackPartsOutPageParam.getBackId())){
            queryWrapper.lambda().eq(EquipmentBackPartsOut::getBackId, equipmentBackPartsOutPageParam.getBackId());
        }
        if(ObjectUtil.isNotEmpty(equipmentBackPartsOutPageParam.getNumber())) {
            queryWrapper.lambda().like(EquipmentBackPartsOut::getNumber, equipmentBackPartsOutPageParam.getNumber());
        }
        if(ObjectUtil.isNotEmpty(equipmentBackPartsOutPageParam.getOutClerkName())) {
            queryWrapper.lambda().like(EquipmentBackPartsOut::getOutClerkName, equipmentBackPartsOutPageParam.getOutClerkName());
        }
        if(ObjectUtil.isAllNotEmpty(equipmentBackPartsOutPageParam.getSortField(), equipmentBackPartsOutPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(equipmentBackPartsOutPageParam.getSortOrder());
            queryWrapper.orderBy(true, equipmentBackPartsOutPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(equipmentBackPartsOutPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(EquipmentBackPartsOut::getId);
        }
        Page<EquipmentBackPartsOut> page =  this.page(CommonPageRequest.defaultPage(), queryWrapper);

        //获取备品备件Id信息
        List<String> backIdList = page.getRecords().stream().map(EquipmentBackPartsOut::getBackId).collect(Collectors.toList());

        if(ObjectUtil.isNotEmpty(backIdList)){
            List<EquipmentBackParts> backParts = backPartsService.list(new QueryWrapper<EquipmentBackParts>()
                    .lambda().in(EquipmentBackParts::getId, backIdList));
            //处理backId与对象的映射关系
            HashMap<String, EquipmentBackParts> backPartsHashMap = new HashMap<>();
            for(EquipmentBackParts backpart: backParts){
                if(!backPartsHashMap.containsKey(backpart.getId())){
                    backPartsHashMap.put(backpart.getId(), backpart);
                }
            }
            //返回数据处理
            page.getRecords().forEach(backpartOut ->{
                if(backPartsHashMap.containsKey(backpartOut.getBackId())){
                    backpartOut.setBackParts(backPartsHashMap.get(backpartOut.getBackId()));
                }
            });
        }

        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(EquipmentBackPartsOutAddParam equipmentBackPartsOutAddParam) {
        EquipmentBackPartsOut equipmentBackPartsOut = BeanUtil.toBean(equipmentBackPartsOutAddParam, EquipmentBackPartsOut.class);
        this.save(equipmentBackPartsOut);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(EquipmentBackPartsOutEditParam equipmentBackPartsOutEditParam) {
        EquipmentBackPartsOut equipmentBackPartsOut = this.queryEntity(equipmentBackPartsOutEditParam.getId());
        BeanUtil.copyProperties(equipmentBackPartsOutEditParam, equipmentBackPartsOut);
        this.updateById(equipmentBackPartsOut);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<EquipmentBackPartsOutIdParam> equipmentBackPartsOutIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(equipmentBackPartsOutIdParamList, EquipmentBackPartsOutIdParam::getId));
    }

    @Override
    public EquipmentBackPartsOut detail(EquipmentBackPartsOutIdParam equipmentBackPartsOutIdParam) {
        return this.queryEntity(equipmentBackPartsOutIdParam.getId());
    }

    @Override
    public EquipmentBackPartsOut queryEntity(String id) {
        EquipmentBackPartsOut equipmentBackPartsOut = this.getById(id);
        if(ObjectUtil.isEmpty(equipmentBackPartsOut)) {
            throw new CommonException("设备-备品备件出库表不存在，id值为：{}", id);
        }
        return equipmentBackPartsOut;
    }

    @Override
    public String getOutNumber(String prefix){
        //不要与数据库重复
        List<String> numberList = this.list(new QueryWrapper<EquipmentBackPartsOut>().lambda().orderByAsc(EquipmentBackPartsOut::getId))
                .stream()
                .map(EquipmentBackPartsOut::getNumber)
                .collect(Collectors.toList());

        String number = prefix + String.valueOf(ThreadLocalRandom.current().nextInt(10000000, 99999999 + 1));
        while(numberList.size() != 0 && numberList.contains(number)){
            number = prefix + String.valueOf(ThreadLocalRandom.current().nextInt(10000000, 99999999 + 1));
        }

        return number;
    }

}
