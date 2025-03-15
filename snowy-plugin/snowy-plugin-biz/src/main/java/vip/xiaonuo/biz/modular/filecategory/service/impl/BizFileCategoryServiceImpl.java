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
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.tree.Tree;
import cn.hutool.core.lang.tree.TreeNode;
import cn.hutool.core.lang.tree.TreeUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.modular.filecategory.entity.BizFileCategory;
import vip.xiaonuo.biz.modular.filecategory.mapper.BizFileCategoryMapper;
import vip.xiaonuo.biz.modular.filecategory.param.BizFileCategoryAddParam;
import vip.xiaonuo.biz.modular.filecategory.param.BizFileCategoryEditParam;
import vip.xiaonuo.biz.modular.filecategory.param.BizFileCategoryIdParam;
import vip.xiaonuo.biz.modular.filecategory.param.BizFileCategoryPageParam;
import vip.xiaonuo.biz.modular.filecategory.service.BizFileCategoryService;
import vip.xiaonuo.biz.modular.org.entity.BizOrg;
import vip.xiaonuo.biz.modular.org.service.BizOrgService;
import vip.xiaonuo.biz.modular.relation.enums.BizRelationCategoryEnum;
import vip.xiaonuo.biz.modular.relation.service.BizRelationService;
import vip.xiaonuo.biz.modular.user.entity.BizUser;
import vip.xiaonuo.biz.modular.user.service.BizUserService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;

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

    @Resource
    private BizRelationService bizRelationService;

    @Resource
    private BizOrgService bizOrgService;

    @Resource
    private BizUserService bizUserService;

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
        //用户集合
        Set<String> userIds = new HashSet<>();
        //添加自身id
        String id = StpLoginUserUtil.getLoginUser().getId();
        userIds.add(id);
        if (CollUtil.isNotEmpty(bizFileCategoryAddParam.getOrgIds())){
            List<BizOrg> allOrgList = bizOrgService.getAllOrgList();
            List<BizOrg> childListByIdList = bizOrgService.getChildListByIdList(allOrgList, bizFileCategoryAddParam.getOrgIds(), true);
            Set<String> userSet = bizUserService.getUserListByOrgList(childListByIdList.stream().map(BizOrg::getId).toList());
            userIds.addAll(userSet);

        }
        bizRelationService.saveRelationBatchWithAppend(bizFileCategory.getId(), userIds.stream().toList(), BizRelationCategoryEnum.BIZ_FILE_CATEGORY_USER.getValue());
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizFileCategoryEditParam bizFileCategoryEditParam) {
        String currentUserId = StpLoginUserUtil.getLoginUser().getId();
        BizFileCategory bizFileCategory = this.queryEntity(bizFileCategoryEditParam.getId());
        if (!ObjectUtil.equal(bizFileCategory.getCreateUser(), currentUserId)){
            throw new CommonException("您没有权限修改该分类");
        }
        BeanUtil.copyProperties(bizFileCategoryEditParam, bizFileCategory);
        this.updateById(bizFileCategory);
        //用户集合
        Set<String> userIds = new HashSet<>();
        //添加自身id
        String id = StpLoginUserUtil.getLoginUser().getId();
        userIds.add(id);
        if (CollUtil.isNotEmpty(bizFileCategoryEditParam.getOrgIds())){
            List<BizOrg> allOrgList = bizOrgService.getAllOrgList();
            List<BizOrg> childListByIdList = bizOrgService.getChildListByIdList(allOrgList, bizFileCategoryEditParam.getOrgIds(), true);
            Set<String> userSet = bizUserService.getUserListByOrgList(childListByIdList.stream().map(BizOrg::getId).toList());
            userIds.addAll(userSet);

        }
        bizRelationService.saveRelationBatchWithClear(bizFileCategory.getId(), userIds.stream().toList(), BizRelationCategoryEnum.BIZ_FILE_CATEGORY_USER.getValue());
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(BizFileCategoryIdParam bizFileCategoryIdParam) {
        String currentUserId = StpLoginUserUtil.getLoginUser().getId();
        //删除树形结构
        BizFileCategory bizFileCategory = queryEntity(bizFileCategoryIdParam.getId());
        if (!ObjectUtil.equal(bizFileCategory.getCreateUser(), currentUserId)){
            throw new CommonException("您没有权限删除该分类");
        }
        //存在子节点不允许删除
        HashSet<String> childIds = getChildIds(bizFileCategoryIdParam.getId());
        if (ObjectUtil.isNotEmpty(childIds)){
            throw new CommonException("存在子分类不允许删除");
        }
        // 执行删除
        this.removeById(bizFileCategoryIdParam.getId());
    }

    @Override
    public BizFileCategory detail(BizFileCategoryIdParam bizFileCategoryIdParam) {
        BizFileCategory bizFileCategory = this.queryEntity(bizFileCategoryIdParam.getId());
        List<String> userIds = bizRelationService.getRelationTargetIdListByObjectIdAndCategory(bizFileCategory.getId(), BizRelationCategoryEnum.BIZ_FILE_CATEGORY_USER.getValue());
        List<BizUser> userList = bizUserService.listByIds(userIds);
        List<BizOrg> bizOrgs = bizOrgService.listByIds(userList.stream().map(BizUser::getOrgId).toList());
        if (CollUtil.isNotEmpty(bizOrgs)){
            bizFileCategory.setOrgList(bizOrgs.stream().map(BizOrg::getId).toList());
        }
        return bizFileCategory;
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
        String currentUserId = StpLoginUserUtil.getLoginUser().getId();
        ArrayList<String> categoryIds = new ArrayList<>(bizRelationService.getRelationObjectIdListByTargetIdAndCategory(currentUserId, BizRelationCategoryEnum.BIZ_FILE_CATEGORY_USER.getValue()));
        //查询是否存在根节点
        BizFileCategory parentNode = this.getOne(new QueryWrapper<BizFileCategory>().lambda().eq(BizFileCategory::getParentId, "0"));
        if (ObjectUtil.isNull(parentNode)){
            BizFileCategory bizFileCategory = new BizFileCategory();
            bizFileCategory.setCategoryName("文件分类");
            bizFileCategory.setParentId("0");
            bizFileCategory.setSort(0);
            this.save(bizFileCategory);
            categoryIds.add(bizFileCategory.getId());
        }else {
            categoryIds.add(parentNode.getId());
        }
        List<BizFileCategory> bizDocumentCategoryList = this.listByIds(categoryIds);
//        List<TreeNode<String>> treeNodeList = bizDocumentCategoryList.stream().map(bizFileCategory ->
//                    new TreeNode<>(bizFileCategory.getId(), bizFileCategory.getParentId(), bizFileCategory.getCategoryName(),bizFileCategory.getSort())).collect(Collectors.toList());
        List<TreeNode<String>> treeNodeList = bizDocumentCategoryList.stream().map(category -> {
            TreeNode<String> stringTreeNode = new TreeNode<>(category.getId(), category.getParentId(), category.getCategoryName(), category.getSort());
            HashMap<String, Object> valueMap = new HashMap<>();
            valueMap.put("levelNumber", null);
            stringTreeNode.setExtra(valueMap);
            return stringTreeNode;
        }).collect(Collectors.toList());
        List<Tree<String>> root = TreeUtil.build(treeNodeList, "0");
        this.addLevelNumber(root,"");
//        this.calculateChildrenMaxWeight(root);
        return root;
    }

    // 递归设置层级序号
    private void addLevelNumber(List<Tree<String>> treeList, String parentNumber){
        if (CollUtil.isEmpty(treeList)) {
            return;
        }
        for (int i = 0; i < treeList.size(); i++) {
            Tree<String> node = treeList.get(i);
            String currentNumber = parentNumber.isEmpty() ? String.valueOf(i + 1)
                    : parentNumber + "." + (i + 1);
            node.putExtra("levelNumber", currentNumber);
            // 递归处理子节点
            addLevelNumber(node.getChildren(), currentNumber);
            if (CollUtil.isEmpty(node.getChildren())){
                node.putExtra("childrenmaxweight",1);
            }else{
                List<Map<String,Object>> filterList = node.getChildren().stream().collect(Collectors.toList());
                Integer[] values = filterList.stream().map(map -> map.get("weight")).toArray(Integer[]::new);
                int[] arr= Arrays.stream(values).mapToInt(Integer::valueOf).toArray();
                int maxInt = Arrays.stream(arr).max().getAsInt();
                node.putExtra("childrenmaxweight",maxInt+1);
            }

        }
    }

    /**
     * 计算节点的子节点最大权重
     * 递归遍历树结构，计算每个节点的子节点中的最大权重值并设置到节点的extra属性中
     *
     * @param treeList 树节点列表
     * @return 返回当前层级的最大权重值
     */
    private int calculateChildrenMaxWeight(List<Tree<String>> treeList) {
        // 如果当前节点列表为空，则返回0表示没有子节点
        if (CollUtil.isEmpty(treeList)) {
            return 0;
        }

        int maxWeight = 0;
        for (Tree<String> node : treeList) {
            // 获取当前节点的权重值，默认为0
            // 使用node.get(key)方法获取extra中的属性值
            Integer weightObj = (Integer) node.get("weight");
            int currentWeight = ObjectUtil.defaultIfNull(weightObj, 0);

            // 递归计算当前节点的所有子节点中的最大权重值
            int childrenMaxWeight = calculateChildrenMaxWeight(node.getChildren());

            // 更新当前层级的最大权重值：当前节点的权重、子节点的最大权重中的较大值
            maxWeight = Math.max(maxWeight, Math.max(currentWeight, childrenMaxWeight))+1;

            // 将子节点的最大权重值设置到当前节点的额外属性中
            // 注意：这里设置的是子节点的最大权重，而不是包含自身的最大权重
            node.putExtra("childrenmaxweight", childrenMaxWeight);
        }

        // 返回当前层级（包括所有子节点）的最大权重值，供上层调用使用
        return maxWeight;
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

    @Override
    public List<String> getFileCategoryIdsByPermission() {
        String currentUserId = StpLoginUserUtil.getLoginUser().getId();
        if (ObjectUtil.isNotEmpty(currentUserId)){
            return bizRelationService.getRelationObjectIdListByTargetIdAndCategory(currentUserId, BizRelationCategoryEnum.BIZ_FILE_CATEGORY_USER.getValue());
        }
        return null;
    }

    @Override
    public String getRootId() {
        BizFileCategory parentNode = this.getOne(new QueryWrapper<BizFileCategory>().lambda().eq(BizFileCategory::getParentId, "0"));
        if (ObjectUtil.isNull(parentNode)){
            throw new CommonException("文件分类不存在");
        }
        return parentNode.getId();
    }

    HashSet<String> getChildIds(String id) {
        List<BizFileCategory> children = this.list(new QueryWrapper<BizFileCategory>().lambda().eq(BizFileCategory::getParentId, id));
        if (CollUtil.isEmpty(children)) {
            return new HashSet<>();
        }
        Set<String> ids = children.stream().map(BizFileCategory::getId).collect(Collectors.toSet());
        return (HashSet<String>) ids;
    }

    @Override
    public List<BizFileCategory> getChildCategories(String parentId) {
//        QueryWrapper<BizFileCategory> queryWrapper = new QueryWrapper<>();
//        queryWrapper.lambda().eq(BizFileCategory::getParentId, parentId);
//        return this.list(queryWrapper);
        List<BizFileCategory> result = new ArrayList<>();
        List<BizFileCategory> children = getChildren(parentId);
        result.addAll(children);
        for(BizFileCategory child: children){
            result.addAll(getChildCategories(child.getId()));//递归查找子节点后代
        }
        return result;
    }

    private List<BizFileCategory> getChildren(String parentId) {
        QueryWrapper<BizFileCategory> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(BizFileCategory::getParentId, parentId);
        return this.list(queryWrapper);
    }

}
