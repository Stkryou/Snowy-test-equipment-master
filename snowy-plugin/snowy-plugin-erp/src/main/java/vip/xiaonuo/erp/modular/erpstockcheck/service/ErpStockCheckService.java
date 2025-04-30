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
package vip.xiaonuo.erp.modular.erpstockcheck.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.erp.modular.erpstockcheck.entity.ErpStockCheck;
import vip.xiaonuo.erp.modular.erpstockcheck.param.ErpStockCheckAddParam;
import vip.xiaonuo.erp.modular.erpstockcheck.param.ErpStockCheckEditParam;
import vip.xiaonuo.erp.modular.erpstockcheck.param.ErpStockCheckIdParam;
import vip.xiaonuo.erp.modular.erpstockcheck.param.ErpStockCheckPageParam;

import java.util.List;

/**
 * ERP库存盘点表Service接口
 *
 * @author zhangp
 * @date  2025/04/28 17:49
 **/
public interface ErpStockCheckService extends IService<ErpStockCheck> {

    /**
     * 获取ERP库存盘点表分页
     *
     * @author zhangp
     * @date  2025/04/28 17:49
     */
    Page<ErpStockCheck> page(ErpStockCheckPageParam erpStockCheckPageParam);

    /**
     * 添加ERP库存盘点表
     *
     * @author zhangp
     * @date  2025/04/28 17:49
     */
    void add(ErpStockCheckAddParam erpStockCheckAddParam);

    /**
     * 编辑ERP库存盘点表
     *
     * @author zhangp
     * @date  2025/04/28 17:49
     */
    void edit(ErpStockCheckEditParam erpStockCheckEditParam);

    /**
     * 删除ERP库存盘点表
     *
     * @author zhangp
     * @date  2025/04/28 17:49
     */
    void delete(List<ErpStockCheckIdParam> erpStockCheckIdParamList);

    /**
     * 获取ERP库存盘点表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:49
     */
    ErpStockCheck detail(ErpStockCheckIdParam erpStockCheckIdParam);

    /**
     * 获取ERP库存盘点表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:49
     **/
    ErpStockCheck queryEntity(String id);

}
