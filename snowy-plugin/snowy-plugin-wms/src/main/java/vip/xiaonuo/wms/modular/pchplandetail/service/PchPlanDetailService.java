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
package vip.xiaonuo.wms.modular.pchplandetail.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.wms.modular.pchplandetail.entity.PchPlanDetail;
import vip.xiaonuo.wms.modular.pchplandetail.param.PchPlanDetailAddParam;
import vip.xiaonuo.wms.modular.pchplandetail.param.PchPlanDetailEditParam;
import vip.xiaonuo.wms.modular.pchplandetail.param.PchPlanDetailIdParam;
import vip.xiaonuo.wms.modular.pchplandetail.param.PchPlanDetailPageParam;

import java.util.List;

/**
 * 采购计划明细Service接口
 *
 * @author yong
 * @date  2025/02/25 14:36
 **/
public interface PchPlanDetailService extends IService<PchPlanDetail> {

    /**
     * 获取采购计划明细分页
     *
     * @author yong
     * @date  2025/02/25 14:36
     */
    Page<PchPlanDetail> page(PchPlanDetailPageParam pchPlanDetailPageParam);

    /**
     * 添加采购计划明细
     *
     * @author yong
     * @date  2025/02/25 14:36
     */
    void add(PchPlanDetailAddParam pchPlanDetailAddParam);

    /**
     * 编辑采购计划明细
     *
     * @author yong
     * @date  2025/02/25 14:36
     */
    void edit(PchPlanDetailEditParam pchPlanDetailEditParam);

    /**
     * 删除采购计划明细
     *
     * @author yong
     * @date  2025/02/25 14:36
     */
    void delete(List<PchPlanDetailIdParam> pchPlanDetailIdParamList);

    /**
     * 获取采购计划明细详情
     *
     * @author yong
     * @date  2025/02/25 14:36
     */
    PchPlanDetail detail(PchPlanDetailIdParam pchPlanDetailIdParam);

    /**
     * 获取采购计划明细详情
     *
     * @author yong
     * @date  2025/02/25 14:36
     **/
    PchPlanDetail queryEntity(String id);

    /**
     * 根据计划id获取采购计划明细
     *
     * @author yong
     * @date  2025/02/25 14:36
     **/
    List<PchPlanDetail> getDetailByBillId(String billId);

}
