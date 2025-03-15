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
package vip.xiaonuo.biz.modular.filecategory.service;

import cn.hutool.core.lang.tree.Tree;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.biz.modular.filecategory.entity.BizFileCategory;
import vip.xiaonuo.biz.modular.filecategory.param.BizFileCategoryAddParam;
import vip.xiaonuo.biz.modular.filecategory.param.BizFileCategoryEditParam;
import vip.xiaonuo.biz.modular.filecategory.param.BizFileCategoryIdParam;
import vip.xiaonuo.biz.modular.filecategory.param.BizFileCategoryPageParam;

import java.util.HashSet;
import java.util.List;

/**
 * 文件分类 Service接口
 *
 * @author wsx
 * @date  2025/01/20 15:33
 **/
public interface BizFileCategoryService extends IService<BizFileCategory> {

    /**
     * 获取文件分类 分页
     *
     * @author wsx
     * @date  2025/01/20 15:33
     */
    Page<BizFileCategory> page(BizFileCategoryPageParam bizFileCategoryPageParam);

    /**
     * 添加文件分类 
     *
     * @author wsx
     * @date  2025/01/20 15:33
     */
    void add(BizFileCategoryAddParam bizFileCategoryAddParam);

    /**
     * 编辑文件分类 
     *
     * @author wsx
     * @date  2025/01/20 15:33
     */
    void edit(BizFileCategoryEditParam bizFileCategoryEditParam);

    /**
     * 删除文件分类 
     *
     * @author wsx
     * @date  2025/01/20 15:33
     */
    void delete(BizFileCategoryIdParam bizFileCategoryIdParam);

    /**
     * 获取文件分类 详情
     *
     * @author wsx
     * @date  2025/01/20 15:33
     */
    BizFileCategory detail(BizFileCategoryIdParam bizFileCategoryIdParam);

    /**
     * 获取文件分类 详情
     *
     * @author wsx
     * @date  2025/01/20 15:33
     **/
    BizFileCategory queryEntity(String id);

    List<Tree<String>> tree();


    HashSet<String> getFileCategoryIdsById(String id);

    /**
     * 获取有权限的文件分类Id
     */
    List<String> getFileCategoryIdsByPermission();

    /**
     * 获取根节点
     */
    String getRootId();

    /** 查询指定分类的直接子分类 */
    List<BizFileCategory> getChildCategories(String parentId);

}
