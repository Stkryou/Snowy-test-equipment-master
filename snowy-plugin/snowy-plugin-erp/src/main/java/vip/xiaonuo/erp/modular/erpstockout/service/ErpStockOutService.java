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
package vip.xiaonuo.erp.modular.erpstockout.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.erp.modular.erpstockout.entity.ErpStockOut;
import vip.xiaonuo.erp.modular.erpstockout.param.ErpStockOutAddParam;
import vip.xiaonuo.erp.modular.erpstockout.param.ErpStockOutEditParam;
import vip.xiaonuo.erp.modular.erpstockout.param.ErpStockOutIdParam;
import vip.xiaonuo.erp.modular.erpstockout.param.ErpStockOutPageParam;

import java.util.List;

/**
 * ERP其他出库单表Service接口
 *
 * @author zhangp
 * @date  2025/04/28 17:52
 **/
public interface ErpStockOutService extends IService<ErpStockOut> {

    /**
     * 获取ERP其他出库单表分页
     *
     * @author zhangp
     * @date  2025/04/28 17:52
     */
    Page<ErpStockOut> page(ErpStockOutPageParam erpStockOutPageParam);

    /**
     * 添加ERP其他出库单表
     *
     * @author zhangp
     * @date  2025/04/28 17:52
     */
    void add(ErpStockOutAddParam erpStockOutAddParam);

    /**
     * 编辑ERP其他出库单表
     *
     * @author zhangp
     * @date  2025/04/28 17:52
     */
    void edit(ErpStockOutEditParam erpStockOutEditParam);

    /**
     * 删除ERP其他出库单表
     *
     * @author zhangp
     * @date  2025/04/28 17:52
     */
    void delete(List<ErpStockOutIdParam> erpStockOutIdParamList);

    /**
     * 获取ERP其他出库单表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:52
     */
    ErpStockOut detail(ErpStockOutIdParam erpStockOutIdParam);

    /**
     * 获取ERP其他出库单表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:52
     **/
    ErpStockOut queryEntity(String id);

}
