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
package vip.xiaonuo.mes.modular.projectorder.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.mes.modular.projectorder.entity.BizProjectOrder;
import vip.xiaonuo.mes.modular.projectorder.param.*;

import java.util.List;

/**
 * 销售订单Service接口
 *
 * @author wsx
 * @date  2025/04/07 18:36
 **/
public interface BizProjectOrderService extends IService<BizProjectOrder> {

    /**
     * 获取销售订单分页
     *
     * @author wsx
     * @date  2025/04/07 18:36
     */
    Page<BizProjectOrder> page(BizProjectOrderPageParam bizProjectOrderPageParam);

    /**
     * 添加销售订单
     *
     * @author wsx
     * @date  2025/04/07 18:36
     */
    void add(BizProjectOrderAddParam bizProjectOrderAddParam);

    /**
     * 编辑销售订单
     *
     * @author wsx
     * @date  2025/04/07 18:36
     */
    void edit(BizProjectOrderEditParam bizProjectOrderEditParam);

    /**
     * 删除销售订单
     *
     * @author wsx
     * @date  2025/04/07 18:36
     */
    void delete(List<BizProjectOrderIdParam> bizProjectOrderIdParamList);

    /**
     * 获取销售订单详情
     *
     * @author wsx
     * @date  2025/04/07 18:36
     */
    BizProjectOrder detail(BizProjectOrderIdParam bizProjectOrderIdParam);

    /**
     * 获取销售订单详情
     *
     * @author wsx
     * @date  2025/04/07 18:36
     **/
    BizProjectOrder queryEntity(String id);

    void audit(BizProjectOrderAuditParam bizProjectOrderAuditParam);
}
