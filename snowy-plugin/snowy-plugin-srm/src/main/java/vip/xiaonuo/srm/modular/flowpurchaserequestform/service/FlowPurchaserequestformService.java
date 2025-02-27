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
package vip.xiaonuo.srm.modular.flowpurchaserequestform.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.srm.modular.flowpurchaserequestform.entity.FlowPurchaserequestform;
import vip.xiaonuo.srm.modular.flowpurchaserequestform.param.FlowPurchaserequestformAddParam;
import vip.xiaonuo.srm.modular.flowpurchaserequestform.param.FlowPurchaserequestformEditParam;
import vip.xiaonuo.srm.modular.flowpurchaserequestform.param.FlowPurchaserequestformIdParam;
import vip.xiaonuo.srm.modular.flowpurchaserequestform.param.FlowPurchaserequestformPageParam;

import java.util.List;

/**
 * 采购需求申请表Service接口
 *
 * @author yjy
 * @date  2025/02/27 10:21
 **/
public interface FlowPurchaserequestformService extends IService<FlowPurchaserequestform> {

    /**
     * 获取采购需求申请表分页
     *
     * @author yjy
     * @date  2025/02/27 10:21
     */
    Page<FlowPurchaserequestform> page(FlowPurchaserequestformPageParam flowPurchaserequestformPageParam);

    /**
     * 添加采购需求申请表
     *
     * @author yjy
     * @date  2025/02/27 10:21
     */
    void add(FlowPurchaserequestformAddParam flowPurchaserequestformAddParam);

    /**
     * 编辑采购需求申请表
     *
     * @author yjy
     * @date  2025/02/27 10:21
     */
    void edit(FlowPurchaserequestformEditParam flowPurchaserequestformEditParam);

    /**
     * 删除采购需求申请表
     *
     * @author yjy
     * @date  2025/02/27 10:21
     */
    void delete(List<FlowPurchaserequestformIdParam> flowPurchaserequestformIdParamList);

    /**
     * 获取采购需求申请表详情
     *
     * @author yjy
     * @date  2025/02/27 10:21
     */
    FlowPurchaserequestform detail(FlowPurchaserequestformIdParam flowPurchaserequestformIdParam);

    /**
     * 获取采购需求申请表详情
     *
     * @author yjy
     * @date  2025/02/27 10:21
     **/
    FlowPurchaserequestform queryEntity(String id);

}
