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
package vip.xiaonuo.mes.modular.reportcategory.service;

import cn.hutool.core.lang.tree.Tree;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.mes.modular.reportcategory.entity.MesReportCategory;
import vip.xiaonuo.mes.modular.reportcategory.param.MesReportCategoryAddParam;
import vip.xiaonuo.mes.modular.reportcategory.param.MesReportCategoryEditParam;
import vip.xiaonuo.mes.modular.reportcategory.param.MesReportCategoryIdParam;
import vip.xiaonuo.mes.modular.reportcategory.param.MesReportCategoryPageParam;

import java.util.List;

/**
 * 报表分类Service接口
 *
 * @author yong
 * @date  2025/03/06 22:09
 **/
public interface MesReportCategoryService extends IService<MesReportCategory> {

    /**
     * 获取报表分类分页
     *
     * @author yong
     * @date  2025/03/06 22:09
     */
    Page<MesReportCategory> page(MesReportCategoryPageParam mesReportCategoryPageParam);

    /**
     * 添加报表分类
     *
     * @author yong
     * @date  2025/03/06 22:09
     */
    void add(MesReportCategoryAddParam mesReportCategoryAddParam);

    /**
     * 编辑报表分类
     *
     * @author yong
     * @date  2025/03/06 22:09
     */
    void edit(MesReportCategoryEditParam mesReportCategoryEditParam);

    /**
     * 删除报表分类
     *
     * @author yong
     * @date  2025/03/06 22:09
     */
    void delete(MesReportCategoryIdParam mesReportCategoryIdParam);

    /**
     * 获取报表分类详情
     *
     * @author yong
     * @date  2025/03/06 22:09
     */
    MesReportCategory detail(MesReportCategoryIdParam mesReportCategoryIdParam);

    /**
     * 获取报表分类详情
     *
     * @author yong
     * @date  2025/03/06 22:09
     **/
    MesReportCategory queryEntity(String id);

    /**
     * 获取报表分类树
     *
     * @author qf
     * @date  2025/03/06 22:03
     **/
    List<Tree<String>> tree();

    /**
     * 获取报表分类列表
     *
     * @author qf
     * @date  2025/03/06 22:03
     **/
    List<MesReportCategory> list(MesReportCategoryPageParam mesReportCategoryPageParam);

}
