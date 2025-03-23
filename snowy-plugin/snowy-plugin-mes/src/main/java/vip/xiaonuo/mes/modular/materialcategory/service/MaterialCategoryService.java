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
package vip.xiaonuo.mes.modular.materialcategory.service;

import cn.hutool.core.lang.tree.Tree;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.mes.modular.materialcategory.entity.MaterialCategory;
import vip.xiaonuo.mes.modular.materialcategory.param.MaterialCategoryAddParam;
import vip.xiaonuo.mes.modular.materialcategory.param.MaterialCategoryEditParam;
import vip.xiaonuo.mes.modular.materialcategory.param.MaterialCategoryIdParam;
import vip.xiaonuo.mes.modular.materialcategory.param.MaterialCategoryPageParam;


import java.util.List;

/**
 * 物料类型Service接口
 *
 * @author yong
 * @date  2025/01/02 11:09
 **/
public interface MaterialCategoryService extends IService<MaterialCategory> {

    /**
     * 获取物料类型分页
     *
     * @author yong
     * @date  2025/01/02 11:09
     */
    Page<MaterialCategory> page(MaterialCategoryPageParam materialCategoryPageParam);

    /**
     * 添加物料类型
     *
     * @author yong
     * @date  2025/01/02 11:09
     */
    void add(MaterialCategoryAddParam materialCategoryAddParam);

    /**
     * 编辑物料类型
     *
     * @author yong
     * @date  2025/01/02 11:09
     */
    void edit(MaterialCategoryEditParam materialCategoryEditParam);

    /**
     * 删除物料类型
     *
     * @author yong
     * @date  2025/01/02 11:09
     */
    void delete(MaterialCategoryIdParam materialCategoryIdParam);

    /**
     * 获取物料类型详情
     *
     * @author yong
     * @date  2025/01/02 11:09
     */
    MaterialCategory detail(MaterialCategoryIdParam materialCategoryIdParam);

    /**
     * 获取物料类型详情
     *
     * @author yong
     * @date  2025/01/02 11:09
     **/
    MaterialCategory queryEntity(String id);

    /**
     * 获取分类树
     *
     * @author yong
     * @date  2025/01/02 14:39
     */
    List<Tree<String>> tree(MaterialCategoryPageParam materialCategoryPageParam);

    /**
     * 根据id获取所有的子数据列表
     *
     * @author yong
     * @date  2025/01/02 14:39
     **/
    List<MaterialCategory> getChildListById(List<MaterialCategory> categoryDataList, String id, boolean includeSelf);

    /**
     * 根据id获取数据
     *
     * @author yong
     * @date  2025/01/02 14:39
     **/
    MaterialCategory getById(List<MaterialCategory> categoryDataList, String id);
}
