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
package vip.xiaonuo.equipment.modular.equipmentcategory.service.impl;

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
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.entity.BizEquipmentBasicInfo;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.service.BizEquipmentBasicInfoService;
import vip.xiaonuo.equipment.modular.equipmentcategory.entity.BizEquipmentCategory;
import vip.xiaonuo.equipment.modular.equipmentcategory.mapper.BizEquipmentCategoryMapper;
import vip.xiaonuo.equipment.modular.equipmentcategory.param.*;
import vip.xiaonuo.equipment.modular.equipmentcategory.service.BizEquipmentCategoryService;

import java.util.List;

/**
 * 设备分类Service接口实现类
 *
 * @author wsx
 * @date  2024/12/27 14:13
 **/
@Service
public class BizEquipmentCategoryServiceImpl extends ServiceImpl<BizEquipmentCategoryMapper, BizEquipmentCategory> implements BizEquipmentCategoryService {

    @Resource
    private BizEquipmentBasicInfoService bizEquipmentBasicInfoService;

    @Override
    public Page<BizEquipmentCategory> page(BizEquipmentCategoryPageParam equipmentEquipmentCategoryPageParam) {
        QueryWrapper<BizEquipmentCategory> queryWrapper = new QueryWrapper<BizEquipmentCategory>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(equipmentEquipmentCategoryPageParam.getSortField(), equipmentEquipmentCategoryPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(equipmentEquipmentCategoryPageParam.getSortOrder());
            queryWrapper.orderBy(true, equipmentEquipmentCategoryPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(equipmentEquipmentCategoryPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizEquipmentCategory::getSortCode);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizEquipmentCategoryAddParam equipmentEquipmentCategoryAddParam) {
        BizEquipmentCategory equipmentEquipmentCategory = BeanUtil.toBean(equipmentEquipmentCategoryAddParam, BizEquipmentCategory.class);
        this.save(equipmentEquipmentCategory);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizEquipmentCategoryEditParam equipmentEquipmentCategoryEditParam) {
        BizEquipmentCategory equipmentEquipmentCategory = this.queryEntity(equipmentEquipmentCategoryEditParam.getId());
        BeanUtil.copyProperties(equipmentEquipmentCategoryEditParam, equipmentEquipmentCategory);
        this.updateById(equipmentEquipmentCategory);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizEquipmentCategoryIdParam> equipmentEquipmentCategoryIdParamList) {
        checkDelete(equipmentEquipmentCategoryIdParamList);
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(equipmentEquipmentCategoryIdParamList, BizEquipmentCategoryIdParam::getId));
    }

    @Override
    public BizEquipmentCategory detail(BizEquipmentCategoryIdParam equipmentEquipmentCategoryIdParam) {
        return this.queryEntity(equipmentEquipmentCategoryIdParam.getId());
    }

    @Override
    public BizEquipmentCategory queryEntity(String id) {
        BizEquipmentCategory equipmentEquipmentCategory = this.getById(id);
        if(ObjectUtil.isEmpty(equipmentEquipmentCategory)) {
            throw new CommonException("设备分类不存在，id值为：{}", id);
        }
        return equipmentEquipmentCategory;
    }


    void checkDelete(List<BizEquipmentCategoryIdParam> equipmentEquipmentCategoryIdParamList){
        QueryWrapper<BizEquipmentBasicInfo> bizEquipmentBasicInfoQueryWrapper = new QueryWrapper<>();
        bizEquipmentBasicInfoQueryWrapper.lambda().in(BizEquipmentBasicInfo::getEquipmentCategoryId, CollStreamUtil.toList(equipmentEquipmentCategoryIdParamList, BizEquipmentCategoryIdParam::getId));
        if(bizEquipmentBasicInfoService.count(bizEquipmentBasicInfoQueryWrapper) > 0){
            throw new CommonException("设备分类下存在设备，请先删除设备");
        }
    }

    public void importExcelCategory(BizEquipmentImportParam bizEquipmentImportParam) {

            try {
                String equipmentCategoryName = bizEquipmentImportParam.getEquipmentCategoryName();
                BizEquipmentCategoryAddParam bizEquipmentCategoryAddParam = new BizEquipmentCategoryAddParam();


                //名称
                bizEquipmentCategoryAddParam.setCategoryName(equipmentCategoryName);
                //排序号
                Integer sortCode =  this.getBaseMapper().getSortCode();
                bizEquipmentCategoryAddParam.setSortCode(sortCode);
                //分类编号
                bizEquipmentCategoryAddParam.setCategoryNumber("SYS" + String.format("%06d",sortCode));

                BizEquipmentCategory equipmentCategory = BeanUtil.toBean(bizEquipmentCategoryAddParam, BizEquipmentCategory.class);
                // 保存或更新
                this.save(equipmentCategory);

            } catch (Exception e) {
                log.error(">>> 数据导入异常：", e);
            }

    }

}
