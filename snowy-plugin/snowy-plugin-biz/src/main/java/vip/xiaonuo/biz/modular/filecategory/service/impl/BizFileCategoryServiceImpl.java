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
package vip.xiaonuo.biz.modular.filecategory.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.tree.Tree;
import cn.hutool.core.lang.tree.TreeNode;
import cn.hutool.core.lang.tree.TreeUtil;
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
import vip.xiaonuo.biz.modular.filecategory.entity.BizFileCategory;
import vip.xiaonuo.biz.modular.filecategory.mapper.BizFileCategoryMapper;
import vip.xiaonuo.biz.modular.filecategory.param.BizFileCategoryAddParam;
import vip.xiaonuo.biz.modular.filecategory.param.BizFileCategoryEditParam;
import vip.xiaonuo.biz.modular.filecategory.param.BizFileCategoryIdParam;
import vip.xiaonuo.biz.modular.filecategory.param.BizFileCategoryPageParam;
import vip.xiaonuo.biz.modular.filecategory.service.BizFileCategoryService;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 文件分类 Service接口实现类
 *
 * @author wsx
 * @date  2025/01/20 15:33
 **/
@Service
public class BizFileCategoryServiceImpl extends ServiceImpl<BizFileCategoryMapper, BizFileCategory> implements BizFileCategoryService {


    @Override
    public Page<BizFileCategory> page(BizFileCategoryPageParam bizFileCategoryPageParam) {
        QueryWrapper<BizFileCategory> queryWrapper = new QueryWrapper<BizFileCategory>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizFileCategoryPageParam.getSortField(), bizFileCategoryPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizFileCategoryPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizFileCategoryPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizFileCategoryPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizFileCategory::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizFileCategoryAddParam bizFileCategoryAddParam) {
        // 参数校验
        if (bizFileCategoryAddParam == null || bizFileCategoryAddParam.getParentId() == null ||
                bizFileCategoryAddParam.getCategoryName() == null) {
            throw new IllegalArgumentException("参数不能为空");
        }

        // 直接查询是否存在同名分类
        long count = this.count(new QueryWrapper<BizFileCategory>()
                .lambda()
                .eq(BizFileCategory::getParentId, bizFileCategoryAddParam.getParentId())
                .eq(BizFileCategory::getCategoryName, bizFileCategoryAddParam.getCategoryName()));

        if (count > 0) {
            throw new CommonException("文件分类名称重复，请重新输入: " + bizFileCategoryAddParam.getCategoryName());
        }

        // 转换并保存
        BizFileCategory bizFileCategory = BeanUtil.toBean(bizFileCategoryAddParam, BizFileCategory.class);
        this.save(bizFileCategory);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizFileCategoryEditParam bizFileCategoryEditParam) {
        BizFileCategory bizFileCategory = this.queryEntity(bizFileCategoryEditParam.getId());
        BeanUtil.copyProperties(bizFileCategoryEditParam, bizFileCategory);
        this.updateById(bizFileCategory);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizFileCategoryIdParam> bizFileCategoryIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizFileCategoryIdParamList, BizFileCategoryIdParam::getId));
    }

    @Override
    public BizFileCategory detail(BizFileCategoryIdParam bizFileCategoryIdParam) {
        return this.queryEntity(bizFileCategoryIdParam.getId());
    }

    @Override
    public BizFileCategory queryEntity(String id) {
        BizFileCategory bizFileCategory = this.getById(id);
        if(ObjectUtil.isEmpty(bizFileCategory)) {
            throw new CommonException("文件分类 不存在，id值为：{}", id);
        }
        return bizFileCategory;
    }

    @Override
    public List<Tree<String>> tree() {
        //查询是否存在根节点
        BizFileCategory parentNode = this.getOne(new QueryWrapper<BizFileCategory>().lambda().eq(BizFileCategory::getParentId, "0"));
        if (ObjectUtil.isNull(parentNode)){
            BizFileCategory bizFileCategory = new BizFileCategory();
            bizFileCategory.setCategoryName("文件分类");
            bizFileCategory.setParentId("0");
            bizFileCategory.setSort(0);
            this.save(bizFileCategory);
        }
        List<BizFileCategory> bizDocumentCategoryList = this.list();
        List<TreeNode<String>> treeNodeList = bizDocumentCategoryList.stream().map(bizFileCategory ->
                new TreeNode<>(bizFileCategory.getId(), bizFileCategory.getParentId(), bizFileCategory.getCategoryName(),bizFileCategory.getSort())).collect(Collectors.toList());
        return TreeUtil.build(treeNodeList, "0");
    }

    @Override
    public HashSet<String> getFileCategoryIdsById(String id) {
        if (ObjectUtil.isEmpty(id)) {
            return new HashSet<>();
        }

        HashSet<String> ids = new HashSet<>();
        Deque<String> stack = new ArrayDeque<>();
        stack.push(id);

        while (!stack.isEmpty()) {
            String currentId = stack.pop();
            ids.add(currentId);

            HashSet<String> childIds = getChildIds(currentId);
            if (CollUtil.isNotEmpty(childIds)) {
                for (String childId : childIds) {
                    if (!ids.contains(childId)) { // 避免重复添加
                        stack.push(childId);
                    }
                }
            }
        }

        return ids;
    }

    HashSet<String> getChildIds(String id) {
        List<BizFileCategory> children = this.list(new QueryWrapper<BizFileCategory>().lambda().eq(BizFileCategory::getParentId, id));
        if (CollUtil.isEmpty(children)) {
            return new HashSet<>();
        }
        Set<String> ids = children.stream().map(BizFileCategory::getId).collect(Collectors.toSet());
        return (HashSet<String>) ids;
    }

}
