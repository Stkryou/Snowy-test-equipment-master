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
package vip.xiaonuo.erp.modular.erppurchaserequisition.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.erp.modular.erppurchaserequisition.entity.ErpPurchaseRequisition;
import vip.xiaonuo.erp.modular.erppurchaserequisition.param.ErpPurchaseRequisitionAddParam;
import vip.xiaonuo.erp.modular.erppurchaserequisition.param.ErpPurchaseRequisitionEditParam;
import vip.xiaonuo.erp.modular.erppurchaserequisition.param.ErpPurchaseRequisitionIdParam;
import vip.xiaonuo.erp.modular.erppurchaserequisition.param.ErpPurchaseRequisitionPageParam;

import java.util.List;

/**
 * ERP采购申请表Service接口
 *
 * @author zhangp
 * @date  2025/04/28 17:43
 **/
public interface ErpPurchaseRequisitionService extends IService<ErpPurchaseRequisition> {

    /**
     * 获取ERP采购申请表分页
     *
     * @author zhangp
     * @date  2025/04/28 17:43
     */
    Page<ErpPurchaseRequisition> page(ErpPurchaseRequisitionPageParam erpPurchaseRequisitionPageParam);

    /**
     * 添加ERP采购申请表
     *
     * @author zhangp
     * @date  2025/04/28 17:43
     */
    void add(ErpPurchaseRequisitionAddParam erpPurchaseRequisitionAddParam);

    /**
     * 编辑ERP采购申请表
     *
     * @author zhangp
     * @date  2025/04/28 17:43
     */
    void edit(ErpPurchaseRequisitionEditParam erpPurchaseRequisitionEditParam);

    /**
     * 删除ERP采购申请表
     *
     * @author zhangp
     * @date  2025/04/28 17:43
     */
    void delete(List<ErpPurchaseRequisitionIdParam> erpPurchaseRequisitionIdParamList);


    void review(ErpPurchaseRequisition erpPurchaseRequisitionIdParamreview);

    /**
     * 获取ERP采购申请表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:43
     */
    ErpPurchaseRequisition detail(ErpPurchaseRequisitionIdParam erpPurchaseRequisitionIdParam);

    /**
     * 获取ERP采购申请表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:43
     **/
    ErpPurchaseRequisition queryEntity(String id);

}
