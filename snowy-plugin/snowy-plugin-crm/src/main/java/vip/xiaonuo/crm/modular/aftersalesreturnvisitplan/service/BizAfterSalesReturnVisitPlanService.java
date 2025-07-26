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
package vip.xiaonuo.crm.modular.aftersalesreturnvisitplan.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.crm.modular.aftersalesreturnvisitplan.entity.BizAfterSalesReturnVisitPlan;
import vip.xiaonuo.crm.modular.aftersalesreturnvisitplan.param.BizAfterSalesReturnVisitPlanAddParam;
import vip.xiaonuo.crm.modular.aftersalesreturnvisitplan.param.BizAfterSalesReturnVisitPlanEditParam;
import vip.xiaonuo.crm.modular.aftersalesreturnvisitplan.param.BizAfterSalesReturnVisitPlanIdParam;
import vip.xiaonuo.crm.modular.aftersalesreturnvisitplan.param.BizAfterSalesReturnVisitPlanPageParam;

import java.util.List;

/**
 * 售后管理-回访计划Service接口
 *
 * @author wsx
 * @date  2025/07/24 16:24
 **/
public interface BizAfterSalesReturnVisitPlanService extends IService<BizAfterSalesReturnVisitPlan> {

    /**
     * 获取售后管理-回访计划分页
     *
     * @author wsx
     * @date  2025/07/24 16:24
     */
    Page<BizAfterSalesReturnVisitPlan> page(BizAfterSalesReturnVisitPlanPageParam bizAfterSalesReturnVisitPlanPageParam);

    /**
     * 添加售后管理-回访计划
     *
     * @author wsx
     * @date  2025/07/24 16:24
     */
    void add(BizAfterSalesReturnVisitPlanAddParam bizAfterSalesReturnVisitPlanAddParam);

    /**
     * 编辑售后管理-回访计划
     *
     * @author wsx
     * @date  2025/07/24 16:24
     */
    void edit(BizAfterSalesReturnVisitPlanEditParam bizAfterSalesReturnVisitPlanEditParam);

    /**
     * 删除售后管理-回访计划
     *
     * @author wsx
     * @date  2025/07/24 16:24
     */
    void delete(List<BizAfterSalesReturnVisitPlanIdParam> bizAfterSalesReturnVisitPlanIdParamList);

    /**
     * 获取售后管理-回访计划详情
     *
     * @author wsx
     * @date  2025/07/24 16:24
     */
    BizAfterSalesReturnVisitPlan detail(BizAfterSalesReturnVisitPlanIdParam bizAfterSalesReturnVisitPlanIdParam);

    /**
     * 获取售后管理-回访计划详情
     *
     * @author wsx
     * @date  2025/07/24 16:24
     **/
    BizAfterSalesReturnVisitPlan queryEntity(String id);

}
