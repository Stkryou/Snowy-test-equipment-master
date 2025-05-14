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
package vip.xiaonuo.erp.modular.erpsaleorder.service;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.erp.modular.erpsaleorder.entity.ErpSaleOrder;
import vip.xiaonuo.erp.modular.erpsaleorder.param.ErpSaleOrderAddParam;
import vip.xiaonuo.erp.modular.erpsaleorder.param.ErpSaleOrderEditParam;
import vip.xiaonuo.erp.modular.erpsaleorder.param.ErpSaleOrderIdParam;
import vip.xiaonuo.erp.modular.erpsaleorder.param.ErpSaleOrderPageParam;

import java.util.List;

/**
 * ERP销售订单表Service接口
 *
 * @author zhangp
 * @date  2025/04/28 17:46
 **/
public interface ErpSaleOrderService extends IService<ErpSaleOrder> {

    /**
     * 获取ERP销售订单表分页
     *
     * @author zhangp
     * @date  2025/04/28 17:46
     */
    Page<ErpSaleOrder> page(ErpSaleOrderPageParam erpSaleOrderPageParam);

    /**
     * 添加ERP销售订单表
     *
     * @author zhangp
     * @date  2025/04/28 17:46
     */
    void add(ErpSaleOrderAddParam erpSaleOrderAddParam);

    /**
     * 编辑ERP销售订单表
     *
     * @author zhangp
     * @date  2025/04/28 17:46
     */
    void edit(ErpSaleOrderEditParam erpSaleOrderEditParam);

    /**
     * 删除ERP销售订单表
     *
     * @author zhangp
     * @date  2025/04/28 17:46
     */
    void delete(List<ErpSaleOrderIdParam> erpSaleOrderIdParamList);

    /**
     * 获取ERP销售订单表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:46
     */
    ErpSaleOrder detail(ErpSaleOrderIdParam erpSaleOrderIdParam);

    /**
     * 获取ERP销售订单表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:46
     **/
    ErpSaleOrder queryEntity(String id);

    /**
     * 销售订单生成生产计划
     * @param saleOrder
     * @return
     */
    JSONObject generateProductPlan(ErpSaleOrder saleOrder);

    /**
     * 销售订单确认
     * @param saleOrder
     * @return
     */
    JSONObject saleOrderConform(ErpSaleOrder saleOrder);

}
