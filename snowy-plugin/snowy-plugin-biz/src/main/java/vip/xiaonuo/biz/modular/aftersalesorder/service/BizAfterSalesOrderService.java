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
package vip.xiaonuo.biz.modular.aftersalesorder.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.biz.modular.aftersalesorder.entity.BizAfterSalesOrder;
import vip.xiaonuo.biz.modular.aftersalesorder.param.*;

import java.util.List;

/**
 * 售后管理-合同订单Service接口
 *
 * @author yjy
 * @date  2025/02/20 18:37
 **/
public interface BizAfterSalesOrderService extends IService<BizAfterSalesOrder> {

    /**
     * 获取售后管理-合同订单分页
     *
     * @author yjy
     * @date  2025/02/20 18:37
     */
    Page<BizAfterSalesOrder> page(BizAfterSalesOrderPageParam bizAfterSalesOrderPageParam);

    /**
     * 添加售后管理-合同订单
     *
     * @author yjy
     * @date  2025/02/20 18:37
     */
    void add(BizAfterSalesOrderAddParam bizAfterSalesOrderAddParam);

    /**
     * 编辑售后管理-合同订单
     *
     * @author yjy
     * @date  2025/02/20 18:37
     */
    void edit(BizAfterSalesOrderEditParam bizAfterSalesOrderEditParam);

    /**
     * 删除售后管理-合同订单
     *
     * @author yjy
     * @date  2025/02/20 18:37
     */
    void delete(List<BizAfterSalesOrderIdParam> bizAfterSalesOrderIdParamList);

    /**
     * 获取售后管理-合同订单详情
     *
     * @author yjy
     * @date  2025/02/20 18:37
     */
    BizAfterSalesOrder detail(BizAfterSalesOrderIdParam bizAfterSalesOrderIdParam);

    /**
     * 获取售后管理-合同订单详情
     *
     * @author yjy
     * @date  2025/02/20 18:37
     **/
    BizAfterSalesOrder queryEntity(String id);

    /**
     * 获取售后管理-合同订单列表
     *
     * @author yjy
     * @date  2025/02/20 18:37
     **/
    List<BizAfterSalesOrder> list(BizAfterSalesOrderListParam bizAfterSalesOrderListParam);

}
