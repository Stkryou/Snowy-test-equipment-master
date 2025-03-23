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
package vip.xiaonuo.mes.modular.materialcategory.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.lang.tree.Tree;
import cn.hutool.core.lang.tree.TreeNode;
import cn.hutool.core.lang.tree.TreeUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import vip.xiaonuo.biz.api.BizOrgApi;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.mes.modular.materialcategory.entity.MaterialCategory;
import vip.xiaonuo.mes.modular.materialcategory.mapper.MaterialCategoryMapper;
import vip.xiaonuo.mes.modular.materialcategory.param.MaterialCategoryAddParam;
import vip.xiaonuo.mes.modular.materialcategory.param.MaterialCategoryEditParam;
import vip.xiaonuo.mes.modular.materialcategory.param.MaterialCategoryIdParam;
import vip.xiaonuo.mes.modular.materialcategory.param.MaterialCategoryPageParam;
import vip.xiaonuo.mes.modular.materialcategory.service.MaterialCategoryService;
import vip.xiaonuo.mes.modular.materialinfo.entity.MaterialInfo;
import vip.xiaonuo.mes.modular.materialinfo.service.MaterialInfoService;
import vip.xiaonuo.mes.modular.reportcategory.entity.MesReportCategory;


import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 物料类型Service接口实现类
 *
 * @author yong
 * @date  2025/01/02 14:39
 **/
@Service
public class MaterialCategoryServiceImpl extends ServiceImpl<MaterialCategoryMapper, MaterialCategory> implements MaterialCategoryService {

    @Resource
    private MaterialInfoService materialInfoService;

    @Override
    public Page<MaterialCategory> page(MaterialCategoryPageParam materialCategoryPageParam) {
        QueryWrapper<MaterialCategory> queryWrapper = new QueryWrapper<MaterialCategory>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(materialCategoryPageParam.getParentId())) {
            queryWrapper.lambda().like(MaterialCategory::getParentId, materialCategoryPageParam.getParentId());
        }
        if(ObjectUtil.isNotEmpty(materialCategoryPageParam.getCategoryName())) {
            queryWrapper.lambda().like(MaterialCategory::getCategoryName, materialCategoryPageParam.getCategoryName());
        }
        if(ObjectUtil.isAllNotEmpty(materialCategoryPageParam.getSortField(), materialCategoryPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(materialCategoryPageParam.getSortOrder());
            queryWrapper.orderBy(true, materialCategoryPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(materialCategoryPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(MaterialCategory::getSortCode);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(MaterialCategoryAddParam materialCategoryAddParam) {
        MaterialCategory materialCategory = BeanUtil.toBean(materialCategoryAddParam, MaterialCategory.class);
        this.save(materialCategory);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(MaterialCategoryEditParam materialCategoryEditParam) {
        MaterialCategory materialCategory = this.queryEntity(materialCategoryEditParam.getId());
        BeanUtil.copyProperties(materialCategoryEditParam, materialCategory);
        this.updateById(materialCategory);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(MaterialCategoryIdParam materialCategoryIdParam) {
        checkDeleteTree(materialCategoryIdParam);
        // 执行删除
        this.removeById(materialCategoryIdParam.getId());
    }

    @Override
    public MaterialCategory detail(MaterialCategoryIdParam materialCategoryIdParam) {
        return this.queryEntity(materialCategoryIdParam.getId());
    }

    @Override
    public MaterialCategory queryEntity(String id) {
        MaterialCategory materialCategory = this.getById(id);
        if(ObjectUtil.isEmpty(materialCategory)) {
            throw new CommonException("物料类型不存在，id值为：{}", id);
        }
        return materialCategory;
    }

    @Override
    public List<Tree<String>> tree(MaterialCategoryPageParam materialCategoryPageParam) {
        //先检测是否有根节点，无根节点则先插入根节点
        MaterialCategory mesReportCategory = this.getOne(new LambdaQueryWrapper<MaterialCategory>().eq(MaterialCategory::getParentId,"-1"));
        if(ObjUtil.isNull(mesReportCategory)){
            MaterialCategory addReportCategory = new MaterialCategory();
            addReportCategory.setParentId("-1");
            addReportCategory.setCategoryName("全部分类"); //
            this.save(addReportCategory);
        }

        QueryWrapper<MaterialCategory> queryWrapper = new QueryWrapper<MaterialCategory>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(materialCategoryPageParam.getCategoryName())) {
            queryWrapper.lambda().like(MaterialCategory::getCategoryName, materialCategoryPageParam.getCategoryName());
        }
        if(ObjectUtil.isAllNotEmpty(materialCategoryPageParam.getSortField(), materialCategoryPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(materialCategoryPageParam.getSortOrder());
            queryWrapper.orderBy(true, materialCategoryPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(materialCategoryPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(MaterialCategory::getSortCode);
        }
        // 获取所有分类
        List<MaterialCategory> categoryList = this.list(queryWrapper);
        // 定义分类集合
        Set<MaterialCategory> categorySetSet = CollectionUtil.newHashSet();
        categoryList.forEach(category -> categorySetSet.addAll(this.getChildListById(this.list(), category.getId(), true)));

        List<TreeNode<String>> treeNodeList = categorySetSet.stream().map(category ->
                        new TreeNode<>(category.getId(), category.getParentId(),
                                category.getCategoryName(), category.getSortCode())
                                .setExtra(Map.of("parentCategoryName",category.getCategoryName())))
                .collect(Collectors.toList());
        return TreeUtil.build(treeNodeList, "-1");
    }

    @Override
    public List<MaterialCategory> getChildListById(List<MaterialCategory> categoryDataList, String id, boolean includeSelf) {
        List<MaterialCategory> resultList = CollectionUtil.newArrayList();
        execRecursionFindChild(categoryDataList, id, resultList);
        if(includeSelf) {
            MaterialCategory self = this.getById(categoryDataList, id);
            if(ObjectUtil.isNotEmpty(self)) {
                resultList.add(self);
            }
        }
        return resultList;
    }

    @Override
    public MaterialCategory getById(List<MaterialCategory> categoryDataList, String id) {
        int index = CollStreamUtil.toList(categoryDataList, MaterialCategory::getId).indexOf(id);
        return index == -1?null:categoryDataList.get(index);
    }

    public void execRecursionFindChild(List<MaterialCategory> categoryDataList, String id, List<MaterialCategory> resultList) {
        categoryDataList.forEach(item -> {
            if(item.getParentId().equals(id)) {
                resultList.add(item);
                execRecursionFindChild(categoryDataList, item.getId(), resultList);
            }
        });
    }

    void checkDeleteTree(MaterialCategoryIdParam materialCategoryIdParam){
        QueryWrapper<MaterialCategory> materialCategoryQueryWrapper = new QueryWrapper<>();
        materialCategoryQueryWrapper.lambda().eq(MaterialCategory::getId, materialCategoryIdParam.getId());
        MaterialCategory materialCategory = this.getOne(materialCategoryQueryWrapper);
        if (ObjectUtil.isNull(materialCategory)){
            throw new CommonException("分类不存在");
        }
        if (materialCategory.getParentId().equals("-1")){
            throw new CommonException("主分类不能删除");
        }
        if (ObjectUtil.isNotNull(materialCategory.getParentId())){
            if (this.count(new QueryWrapper<MaterialCategory>().lambda().eq(MaterialCategory::getParentId, materialCategory.getParentId())) > 0) {
                throw new CommonException("存在子分类，不能删除");
            }
        }
        if (CollUtil.isNotEmpty(materialInfoService.list(new QueryWrapper<MaterialInfo>().lambda().eq(MaterialInfo::getCategoryId, materialCategory.getId())))) {
            throw new CommonException("存在物料，不能删除");
        }
    }

}
