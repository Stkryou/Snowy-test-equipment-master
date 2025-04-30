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
package vip.xiaonuo.erp.modular.erpproductproductorder.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.erp.modular.erpproductproductorder.entity.ErpProductProductOrder;
import vip.xiaonuo.erp.modular.erpproductproductorder.param.ErpProductProductOrderAddParam;
import vip.xiaonuo.erp.modular.erpproductproductorder.param.ErpProductProductOrderEditParam;
import vip.xiaonuo.erp.modular.erpproductproductorder.param.ErpProductProductOrderIdParam;
import vip.xiaonuo.erp.modular.erpproductproductorder.param.ErpProductProductOrderPageParam;

import java.util.List;

/**
 * EPR生产管理生产工单表Service接口
 *
 * @author zhangp
 * @date  2025/04/28 17:37
 **/
public interface ErpProductProductOrderService extends IService<ErpProductProductOrder> {

    /**
     * 获取EPR生产管理生产工单表分页
     *
     * @author zhangp
     * @date  2025/04/28 17:37
     */
    Page<ErpProductProductOrder> page(ErpProductProductOrderPageParam erpProductProductOrderPageParam);

    /**
     * 添加EPR生产管理生产工单表
     *
     * @author zhangp
     * @date  2025/04/28 17:37
     */
    void add(ErpProductProductOrderAddParam erpProductProductOrderAddParam);

    /**
     * 编辑EPR生产管理生产工单表
     *
     * @author zhangp
     * @date  2025/04/28 17:37
     */
    void edit(ErpProductProductOrderEditParam erpProductProductOrderEditParam);

    /**
     * 删除EPR生产管理生产工单表
     *
     * @author zhangp
     * @date  2025/04/28 17:37
     */
    void delete(List<ErpProductProductOrderIdParam> erpProductProductOrderIdParamList);

    /**
     * 获取EPR生产管理生产工单表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:37
     */
    ErpProductProductOrder detail(ErpProductProductOrderIdParam erpProductProductOrderIdParam);

    /**
     * 获取EPR生产管理生产工单表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:37
     **/
    ErpProductProductOrder queryEntity(String id);

}
