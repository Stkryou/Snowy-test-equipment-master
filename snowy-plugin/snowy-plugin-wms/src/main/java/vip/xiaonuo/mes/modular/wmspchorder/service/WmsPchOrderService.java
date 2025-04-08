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
package vip.xiaonuo. mes.modular.wmspchorder.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo. mes.modular.wmspchorder.entity.WmsPchOrder;
import vip.xiaonuo. mes.modular.wmspchorder.param.WmsPchOrderAddParam;
import vip.xiaonuo. mes.modular.wmspchorder.param.WmsPchOrderEditParam;
import vip.xiaonuo. mes.modular.wmspchorder.param.WmsPchOrderIdParam;
import vip.xiaonuo. mes.modular.wmspchorder.param.WmsPchOrderPageParam;

import java.util.List;

/**
 * 采购订单Service接口
 *
 * @author yong
 * @date  2025/04/07 18:39
 **/
public interface WmsPchOrderService extends IService<WmsPchOrder> {

    /**
     * 获取采购订单分页
     *
     * @author yong
     * @date  2025/04/07 18:39
     */
    Page<WmsPchOrder> page(WmsPchOrderPageParam wmsPchOrderPageParam);

    /**
     * 添加采购订单
     *
     * @author yong
     * @date  2025/04/07 18:39
     */
    void add(WmsPchOrderAddParam wmsPchOrderAddParam);

    /**
     * 编辑采购订单
     *
     * @author yong
     * @date  2025/04/07 18:39
     */
    void edit(WmsPchOrderEditParam wmsPchOrderEditParam);

    /**
     * 删除采购订单
     *
     * @author yong
     * @date  2025/04/07 18:39
     */
    void delete(List<WmsPchOrderIdParam> wmsPchOrderIdParamList);

    /**
     * 获取采购订单详情
     *
     * @author yong
     * @date  2025/04/07 18:39
     */
    WmsPchOrder detail(WmsPchOrderIdParam wmsPchOrderIdParam);

    /**
     * 获取采购订单详情
     *
     * @author yong
     * @date  2025/04/07 18:39
     **/
    WmsPchOrder queryEntity(String id);

    List<WmsPchOrder> list(WmsPchOrderPageParam wmsPchOrderPageParam);

}
