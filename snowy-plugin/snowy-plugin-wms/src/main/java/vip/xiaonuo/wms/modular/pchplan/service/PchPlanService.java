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
package vip.xiaonuo.wms.modular.pchplan.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.wms.modular.pchplan.entity.PchPlan;
import vip.xiaonuo.wms.modular.pchplan.param.PchPlanAddParam;
import vip.xiaonuo.wms.modular.pchplan.param.PchPlanEditParam;
import vip.xiaonuo.wms.modular.pchplan.param.PchPlanIdParam;
import vip.xiaonuo.wms.modular.pchplan.param.PchPlanPageParam;

import java.util.List;

/**
 * 采购申请Service接口
 *
 * @author yong
 * @date  2025/02/25 14:34
 **/
public interface PchPlanService extends IService<PchPlan> {

    /**
     * 获取采购申请分页
     *
     * @author yong
     * @date  2025/02/25 14:34
     */
    Page<PchPlan> page(PchPlanPageParam pchPlanPageParam);

    /**
     * 添加采购申请
     *
     * @author yong
     * @date  2025/02/25 14:34
     */
    void add(PchPlanAddParam pchPlanAddParam);

    /**
     * 编辑采购申请
     *
     * @author yong
     * @date  2025/02/25 14:34
     */
    void edit(PchPlanEditParam pchPlanEditParam);

    /**
     * 删除采购申请
     *
     * @author yong
     * @date  2025/02/25 14:34
     */
    void delete(List<PchPlanIdParam> pchPlanIdParamList);

    /**
     * 获取采购申请详情
     *
     * @author yong
     * @date  2025/02/25 14:34
     */
    PchPlan detail(PchPlanIdParam pchPlanIdParam);

    /**
     * 获取采购申请详情
     *
     * @author yong
     * @date  2025/02/25 14:34
     **/
    PchPlan queryEntity(String id);


    /**
     * 采购申请审核
     *
     * @author yong
     * @date  2025/02/25 14:34
     **/
    void billAduit(String id);
}
