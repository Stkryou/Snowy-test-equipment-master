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
package vip.xiaonuo.erp.modular.erppurchasein.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.erp.modular.erppurchasein.entity.ErpPurchaseIn;
import vip.xiaonuo.erp.modular.erppurchasein.param.ErpPurchaseInAddParam;
import vip.xiaonuo.erp.modular.erppurchasein.param.ErpPurchaseInEditParam;
import vip.xiaonuo.erp.modular.erppurchasein.param.ErpPurchaseInIdParam;
import vip.xiaonuo.erp.modular.erppurchasein.param.ErpPurchaseInPageParam;

import java.util.List;

/**
 * ERP采购入库表Service接口
 *
 * @author zhangp
 * @date  2025/04/28 17:41
 **/
public interface ErpPurchaseInService extends IService<ErpPurchaseIn> {

    /**
     * 获取ERP采购入库表分页
     *
     * @author zhangp
     * @date  2025/04/28 17:41
     */
    Page<ErpPurchaseIn> page(ErpPurchaseInPageParam erpPurchaseInPageParam);

    /**
     * 添加ERP采购入库表
     *
     * @author zhangp
     * @date  2025/04/28 17:41
     */
    void add(ErpPurchaseInAddParam erpPurchaseInAddParam);

    /**
     * 编辑ERP采购入库表
     *
     * @author zhangp
     * @date  2025/04/28 17:41
     */
    void edit(ErpPurchaseInEditParam erpPurchaseInEditParam);

    /**
     * 删除ERP采购入库表
     *
     * @author zhangp
     * @date  2025/04/28 17:41
     */
    void delete(List<ErpPurchaseInIdParam> erpPurchaseInIdParamList);

    /**
     * 获取ERP采购入库表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:41
     */
    ErpPurchaseIn detail(ErpPurchaseInIdParam erpPurchaseInIdParam);

    /**
     * 获取ERP采购入库表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:41
     **/
    ErpPurchaseIn queryEntity(String id);

}
