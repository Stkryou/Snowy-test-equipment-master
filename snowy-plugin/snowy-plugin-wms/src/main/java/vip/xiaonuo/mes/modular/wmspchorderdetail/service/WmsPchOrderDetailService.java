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
package vip.xiaonuo.mes.modular.wmspchorderdetail.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.mes.modular.wmspchorderdetail.entity.WmsPchOrderDetail;
import vip.xiaonuo.mes.modular.wmspchorderdetail.param.WmsPchOrderDetailAddParam;
import vip.xiaonuo.mes.modular.wmspchorderdetail.param.WmsPchOrderDetailEditParam;
import vip.xiaonuo.mes.modular.wmspchorderdetail.param.WmsPchOrderDetailIdParam;
import vip.xiaonuo.mes.modular.wmspchorderdetail.param.WmsPchOrderDetailPageParam;

import java.util.List;

/**
 * 采购订单明细Service接口
 *
 * @author yong
 * @date  2025/04/07 18:39
 **/
public interface WmsPchOrderDetailService extends IService<WmsPchOrderDetail> {

    /**
     * 获取采购订单明细分页
     *
     * @author yong
     * @date  2025/04/07 18:39
     */
    Page<WmsPchOrderDetail> page(WmsPchOrderDetailPageParam wmsPchOrderDetailPageParam);

    /**
     * 添加采购订单明细
     *
     * @author yong
     * @date  2025/04/07 18:39
     */
    void add(WmsPchOrderDetailAddParam wmsPchOrderDetailAddParam);

    /**
     * 编辑采购订单明细
     *
     * @author yong
     * @date  2025/04/07 18:39
     */
    void edit(WmsPchOrderDetailEditParam wmsPchOrderDetailEditParam);

    /**
     * 删除采购订单明细
     *
     * @author yong
     * @date  2025/04/07 18:39
     */
    void delete(List<WmsPchOrderDetailIdParam> wmsPchOrderDetailIdParamList);

    /**
     * 获取采购订单明细详情
     *
     * @author yong
     * @date  2025/04/07 18:39
     */
    WmsPchOrderDetail detail(WmsPchOrderDetailIdParam wmsPchOrderDetailIdParam);

    /**
     * 获取采购订单明细详情
     *
     * @author yong
     * @date  2025/04/07 18:39
     **/
    WmsPchOrderDetail queryEntity(String id);

    /**
     * 通过订单ID获取采购订单明细列表
     *
     * @author yong
     * @date  2025/04/07 18:39
     */
    List<WmsPchOrderDetail> getDetailByOrderId(String orderId);

}
