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
package vip.xiaonuo.crm.modular.deliveryplan.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.crm.modular.deliveryplan.entity.BizDeliveryPlan;
import vip.xiaonuo.crm.modular.deliveryplan.param.BizDeliveryPlanAddParam;
import vip.xiaonuo.crm.modular.deliveryplan.param.BizDeliveryPlanEditParam;
import vip.xiaonuo.crm.modular.deliveryplan.param.BizDeliveryPlanIdParam;
import vip.xiaonuo.crm.modular.deliveryplan.param.BizDeliveryPlanPageParam;

import java.util.List;

/**
 * 交货计划Service接口
 *
 * @author yjy
 * @date  2025/02/26 11:10
 **/
public interface BizDeliveryPlanService extends IService<BizDeliveryPlan> {

    /**
     * 获取交货计划分页
     *
     * @author yjy
     * @date  2025/02/26 11:10
     */
    Page<BizDeliveryPlan> page(BizDeliveryPlanPageParam bizDeliveryPlanPageParam);

    /**
     * 添加交货计划
     *
     * @author yjy
     * @date  2025/02/26 11:10
     */
    void add(BizDeliveryPlanAddParam bizDeliveryPlanAddParam);

    /**
     * 编辑交货计划
     *
     * @author yjy
     * @date  2025/02/26 11:10
     */
    void edit(BizDeliveryPlanEditParam bizDeliveryPlanEditParam);

    /**
     * 删除交货计划
     *
     * @author yjy
     * @date  2025/02/26 11:10
     */
    void delete(List<BizDeliveryPlanIdParam> bizDeliveryPlanIdParamList);

    /**
     * 获取交货计划详情
     *
     * @author yjy
     * @date  2025/02/26 11:10
     */
    BizDeliveryPlan detail(BizDeliveryPlanIdParam bizDeliveryPlanIdParam);

    /**
     * 获取交货计划详情
     *
     * @author yjy
     * @date  2025/02/26 11:10
     **/
    BizDeliveryPlan queryEntity(String id);

}
