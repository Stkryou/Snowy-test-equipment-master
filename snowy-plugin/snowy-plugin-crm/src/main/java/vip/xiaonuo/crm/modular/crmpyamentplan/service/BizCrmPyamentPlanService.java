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
package vip.xiaonuo.biz.modular.crmpyamentplan.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.biz.modular.crmpyamentplan.entity.BizCrmPyamentPlan;
import vip.xiaonuo.biz.modular.crmpyamentplan.param.BizCrmPyamentPlanAddParam;
import vip.xiaonuo.biz.modular.crmpyamentplan.param.BizCrmPyamentPlanEditParam;
import vip.xiaonuo.biz.modular.crmpyamentplan.param.BizCrmPyamentPlanIdParam;
import vip.xiaonuo.biz.modular.crmpyamentplan.param.BizCrmPyamentPlanPageParam;

import java.util.List;

/**
 * 收款计划Service接口
 *
 * @author yjy
 * @date  2025/02/26 11:09
 **/
public interface BizCrmPyamentPlanService extends IService<BizCrmPyamentPlan> {

    /**
     * 获取收款计划分页
     *
     * @author yjy
     * @date  2025/02/26 11:09
     */
    Page<BizCrmPyamentPlan> page(BizCrmPyamentPlanPageParam bizCrmPyamentPlanPageParam);

    /**
     * 添加收款计划
     *
     * @author yjy
     * @date  2025/02/26 11:09
     */
    void add(BizCrmPyamentPlanAddParam bizCrmPyamentPlanAddParam);

    /**
     * 编辑收款计划
     *
     * @author yjy
     * @date  2025/02/26 11:09
     */
    void edit(BizCrmPyamentPlanEditParam bizCrmPyamentPlanEditParam);

    /**
     * 删除收款计划
     *
     * @author yjy
     * @date  2025/02/26 11:09
     */
    void delete(List<BizCrmPyamentPlanIdParam> bizCrmPyamentPlanIdParamList);

    /**
     * 获取收款计划详情
     *
     * @author yjy
     * @date  2025/02/26 11:09
     */
    BizCrmPyamentPlan detail(BizCrmPyamentPlanIdParam bizCrmPyamentPlanIdParam);

    /**
     * 获取收款计划详情
     *
     * @author yjy
     * @date  2025/02/26 11:09
     **/
    BizCrmPyamentPlan queryEntity(String id);

}
