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
package vip.xiaonuo.erp.modular.erpsupplier.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.erp.modular.erpsupplier.entity.ErpSupplier;
import vip.xiaonuo.erp.modular.erpsupplier.param.ErpSupplierAddParam;
import vip.xiaonuo.erp.modular.erpsupplier.param.ErpSupplierEditParam;
import vip.xiaonuo.erp.modular.erpsupplier.param.ErpSupplierIdParam;
import vip.xiaonuo.erp.modular.erpsupplier.param.ErpSupplierPageParam;

import java.util.List;

/**
 * EPR供应商管理表Service接口
 *
 * @author zhangp
 * @date  2025/04/28 17:53
 **/
public interface ErpSupplierService extends IService<ErpSupplier> {

    /**
     * 获取EPR供应商管理表分页
     *
     * @author zhangp
     * @date  2025/04/28 17:53
     */
    Page<ErpSupplier> page(ErpSupplierPageParam erpSupplierPageParam);

    /**
     * 添加EPR供应商管理表
     *
     * @author zhangp
     * @date  2025/04/28 17:53
     */
    void add(ErpSupplierAddParam erpSupplierAddParam);

    /**
     * 编辑EPR供应商管理表
     *
     * @author zhangp
     * @date  2025/04/28 17:53
     */
    void edit(ErpSupplierEditParam erpSupplierEditParam);

    /**
     * 删除EPR供应商管理表
     *
     * @author zhangp
     * @date  2025/04/28 17:53
     */
    void delete(List<ErpSupplierIdParam> erpSupplierIdParamList);

    /**
     * 获取EPR供应商管理表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:53
     */
    ErpSupplier detail(ErpSupplierIdParam erpSupplierIdParam);

    /**
     * 获取EPR供应商管理表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:53
     **/
    ErpSupplier queryEntity(String id);

}
