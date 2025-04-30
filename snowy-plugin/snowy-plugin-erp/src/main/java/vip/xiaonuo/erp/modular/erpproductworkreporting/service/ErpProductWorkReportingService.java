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
package vip.xiaonuo.erp.modular.erpproductworkreporting.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.erp.modular.erpproductworkreporting.entity.ErpProductWorkReporting;
import vip.xiaonuo.erp.modular.erpproductworkreporting.param.ErpProductWorkReportingAddParam;
import vip.xiaonuo.erp.modular.erpproductworkreporting.param.ErpProductWorkReportingEditParam;
import vip.xiaonuo.erp.modular.erpproductworkreporting.param.ErpProductWorkReportingIdParam;
import vip.xiaonuo.erp.modular.erpproductworkreporting.param.ErpProductWorkReportingPageParam;

import java.util.List;

/**
 * ERP生产管理生产报工表Service接口
 *
 * @author zhangp
 * @date  2025/04/28 17:39
 **/
public interface ErpProductWorkReportingService extends IService<ErpProductWorkReporting> {

    /**
     * 获取ERP生产管理生产报工表分页
     *
     * @author zhangp
     * @date  2025/04/28 17:39
     */
    Page<ErpProductWorkReporting> page(ErpProductWorkReportingPageParam erpProductWorkReportingPageParam);

    /**
     * 添加ERP生产管理生产报工表
     *
     * @author zhangp
     * @date  2025/04/28 17:39
     */
    void add(ErpProductWorkReportingAddParam erpProductWorkReportingAddParam);

    /**
     * 编辑ERP生产管理生产报工表
     *
     * @author zhangp
     * @date  2025/04/28 17:39
     */
    void edit(ErpProductWorkReportingEditParam erpProductWorkReportingEditParam);

    /**
     * 删除ERP生产管理生产报工表
     *
     * @author zhangp
     * @date  2025/04/28 17:39
     */
    void delete(List<ErpProductWorkReportingIdParam> erpProductWorkReportingIdParamList);

    /**
     * 获取ERP生产管理生产报工表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:39
     */
    ErpProductWorkReporting detail(ErpProductWorkReportingIdParam erpProductWorkReportingIdParam);

    /**
     * 获取ERP生产管理生产报工表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:39
     **/
    ErpProductWorkReporting queryEntity(String id);

}
