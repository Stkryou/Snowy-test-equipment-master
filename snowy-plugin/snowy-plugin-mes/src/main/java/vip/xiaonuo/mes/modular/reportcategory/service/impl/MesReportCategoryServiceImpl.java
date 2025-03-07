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
package vip.xiaonuo.mes.modular.reportcategory.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.tree.Tree;
import cn.hutool.core.lang.tree.TreeNode;
import cn.hutool.core.lang.tree.TreeUtil;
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
import vip.xiaonuo.mes.modular.report.entity.MesReport;
import vip.xiaonuo.mes.modular.report.service.MesReportService;
import vip.xiaonuo.mes.modular.reportcategory.entity.MesReportCategory;
import vip.xiaonuo.mes.modular.reportcategory.mapper.MesReportCategoryMapper;
import vip.xiaonuo.mes.modular.reportcategory.param.MesReportCategoryAddParam;
import vip.xiaonuo.mes.modular.reportcategory.param.MesReportCategoryEditParam;
import vip.xiaonuo.mes.modular.reportcategory.param.MesReportCategoryIdParam;
import vip.xiaonuo.mes.modular.reportcategory.param.MesReportCategoryPageParam;
import vip.xiaonuo.mes.modular.reportcategory.service.MesReportCategoryService;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 报表分类Service接口实现类
 *
 * @author yong
 * @date  2025/03/06 22:09
 **/
@Service
public class MesReportCategoryServiceImpl extends ServiceImpl<MesReportCategoryMapper, MesReportCategory> implements MesReportCategoryService {

    @Resource
    BizOrgApi bizOrgApi;

    @Resource
    MesReportService mesReportService;

    @Override
    public Page<MesReportCategory> page(MesReportCategoryPageParam mesReportCategoryPageParam) {
        QueryWrapper<MesReportCategory> queryWrapper = new QueryWrapper<MesReportCategory>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(mesReportCategoryPageParam.getParentId())) {
            queryWrapper.lambda().like(MesReportCategory::getParentId, mesReportCategoryPageParam.getParentId());
        }
        if(ObjectUtil.isNotEmpty(mesReportCategoryPageParam.getCategoryName())) {
            queryWrapper.lambda().like(MesReportCategory::getCategoryName, mesReportCategoryPageParam.getCategoryName());
        }
        if(ObjectUtil.isAllNotEmpty(mesReportCategoryPageParam.getSortField(), mesReportCategoryPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(mesReportCategoryPageParam.getSortOrder());
            queryWrapper.orderBy(true, mesReportCategoryPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(mesReportCategoryPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(MesReportCategory::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(MesReportCategoryAddParam mesReportCategoryAddParam) {
        MesReportCategory mesReportCategory = BeanUtil.toBean(mesReportCategoryAddParam, MesReportCategory.class);
        this.save(mesReportCategory);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(MesReportCategoryEditParam mesReportCategoryEditParam) {
        MesReportCategory mesReportCategory = this.queryEntity(mesReportCategoryEditParam.getId());
        BeanUtil.copyProperties(mesReportCategoryEditParam, mesReportCategory);
        this.updateById(mesReportCategory);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(MesReportCategoryIdParam mesReportCategoryIdParam) {
        List<MesReport> list = mesReportService.list(new QueryWrapper<MesReport>().lambda().in(MesReport::getCategoryId, mesReportCategoryIdParam.getId()));
        if(CollUtil.isNotEmpty(list))  throw new CommonException("该分类下存在报表，不允许删除!");
        // 执行删除
        this.removeById(mesReportCategoryIdParam.getId());
    }

    @Override
    public MesReportCategory detail(MesReportCategoryIdParam mesReportCategoryIdParam) {
        return this.queryEntity(mesReportCategoryIdParam.getId());
    }

    @Override
    public MesReportCategory queryEntity(String id) {
        MesReportCategory mesReportCategory = this.getById(id);
        if(ObjectUtil.isEmpty(mesReportCategory)) {
            throw new CommonException("报表分类不存在，id值为：{}", id);
        }
        return mesReportCategory;
    }

    @Override
    public List<Tree<String>> tree() {
        //先检测是否有根节点，无根节点则先插入根节点
        MesReportCategory mesReportCategory = this.getOne(new LambdaQueryWrapper<MesReportCategory>().eq(MesReportCategory::getParentId,"-1"));
        if(ObjUtil.isNull(mesReportCategory)){
            MesReportCategory addReportCategory = new MesReportCategory();
            addReportCategory.setParentId("-1");
            addReportCategory.setCategoryName(getCompanyName()); //
            this.save(addReportCategory);
        }
        // 获取所有分类
        List<MesReportCategory> allCategoryList = this.list();
        List<TreeNode<String>> treeNodeList = allCategoryList.stream().map(reportCategory ->
                        new TreeNode<>(reportCategory.getId(), reportCategory.getParentId(),reportCategory.getCategoryName(),reportCategory.getSortCode()).setExtra(JSONUtil.parseObj(Map.of("parentName",reportCategory.getCategoryName()))))
                .collect(Collectors.toList());
        return TreeUtil.build(treeNodeList, "-1");
    }


    public String getCompanyName(){

        List<Tree<String>> orgTree = bizOrgApi.orgTreeSelector();
        Optional<Tree<String>> rootOptional = orgTree.stream().filter(x -> "0".equals(x.getParentId())).findFirst();
        return  rootOptional.get().getName().toString(); //获取公司名称作为根节点
    }

    @Override
    public List<MesReportCategory> list(MesReportCategoryPageParam mesReportCategoryPageParam){
        QueryWrapper<MesReportCategory> queryWrapper = new QueryWrapper<MesReportCategory>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(mesReportCategoryPageParam.getParentId())) {
            queryWrapper.lambda().like(MesReportCategory::getParentId, mesReportCategoryPageParam.getParentId());
        }
        if(ObjectUtil.isNotEmpty(mesReportCategoryPageParam.getCategoryName())) {
            queryWrapper.lambda().like(MesReportCategory::getCategoryName, mesReportCategoryPageParam.getCategoryName());
        }
        if(ObjectUtil.isAllNotEmpty(mesReportCategoryPageParam.getSortField(), mesReportCategoryPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(mesReportCategoryPageParam.getSortOrder());
            queryWrapper.orderBy(true, mesReportCategoryPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(mesReportCategoryPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(MesReportCategory::getId);
        }
        return this.list(queryWrapper);
    }
}
