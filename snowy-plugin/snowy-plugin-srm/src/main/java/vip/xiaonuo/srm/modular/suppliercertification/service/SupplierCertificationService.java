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
package vip.xiaonuo.srm.modular.suppliercertification.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.srm.modular.suppliercertification.entity.SupplierCertification;
import vip.xiaonuo.srm.modular.suppliercertification.param.SupplierCertificationAddParam;
import vip.xiaonuo.srm.modular.suppliercertification.param.SupplierCertificationEditParam;
import vip.xiaonuo.srm.modular.suppliercertification.param.SupplierCertificationIdParam;
import vip.xiaonuo.srm.modular.suppliercertification.param.SupplierCertificationPageParam;

import java.util.List;

/**
 * 供应商资质Service接口
 *
 * @author yong
 * @date  2025/02/22 22:08
 **/
public interface SupplierCertificationService extends IService<SupplierCertification> {

    /**
     * 获取供应商资质分页
     *
     * @author yong
     * @date  2025/02/22 22:08
     */
    Page<SupplierCertification> page(SupplierCertificationPageParam supplierCertificationPageParam);

    /**
     * 添加供应商资质
     *
     * @author yong
     * @date  2025/02/22 22:08
     */
    void add(SupplierCertificationAddParam supplierCertificationAddParam);

    /**
     * 编辑供应商资质
     *
     * @author yong
     * @date  2025/02/22 22:08
     */
    void edit(SupplierCertificationEditParam supplierCertificationEditParam);

    /**
     * 删除供应商资质
     *
     * @author yong
     * @date  2025/02/22 22:08
     */
    void delete(List<SupplierCertificationIdParam> supplierCertificationIdParamList);

    /**
     * 获取供应商资质详情
     *
     * @author yong
     * @date  2025/02/22 22:08
     */
    SupplierCertification detail(SupplierCertificationIdParam supplierCertificationIdParam);

    /**
     * 获取供应商资质详情
     *
     * @author yong
     * @date  2025/02/22 22:08
     **/
    SupplierCertification queryEntity(String id);

}
