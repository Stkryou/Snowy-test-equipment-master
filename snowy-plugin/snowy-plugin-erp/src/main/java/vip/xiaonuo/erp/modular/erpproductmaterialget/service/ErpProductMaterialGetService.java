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
package vip.xiaonuo.erp.modular.erpproductmaterialget.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.erp.modular.erpproductmaterialget.entity.ErpProductMaterialGet;
import vip.xiaonuo.erp.modular.erpproductmaterialget.param.ErpProductMaterialGetAddParam;
import vip.xiaonuo.erp.modular.erpproductmaterialget.param.ErpProductMaterialGetEditParam;
import vip.xiaonuo.erp.modular.erpproductmaterialget.param.ErpProductMaterialGetIdParam;
import vip.xiaonuo.erp.modular.erpproductmaterialget.param.ErpProductMaterialGetPageParam;

import java.util.List;

/**
 * ERP生产管理生产领料表Service接口
 *
 * @author zhangp
 * @date  2025/04/29 16:54
 **/
public interface ErpProductMaterialGetService extends IService<ErpProductMaterialGet> {

    /**
     * 获取ERP生产管理生产领料表分页
     *
     * @author zhangp
     * @date  2025/04/29 16:54
     */
    Page<ErpProductMaterialGet> page(ErpProductMaterialGetPageParam erpProductMaterialGetPageParam);

    /**
     * 添加ERP生产管理生产领料表
     *
     * @author zhangp
     * @date  2025/04/29 16:54
     */
    void add(ErpProductMaterialGetAddParam erpProductMaterialGetAddParam);

    /**
     * 编辑ERP生产管理生产领料表
     *
     * @author zhangp
     * @date  2025/04/29 16:54
     */
    void edit(ErpProductMaterialGetEditParam erpProductMaterialGetEditParam);

    /**
     * 删除ERP生产管理生产领料表
     *
     * @author zhangp
     * @date  2025/04/29 16:54
     */
    void delete(List<ErpProductMaterialGetIdParam> erpProductMaterialGetIdParamList);

    /**
     * 获取ERP生产管理生产领料表详情
     *
     * @author zhangp
     * @date  2025/04/29 16:54
     */
    ErpProductMaterialGet detail(ErpProductMaterialGetIdParam erpProductMaterialGetIdParam);

    /**
     * 获取ERP生产管理生产领料表详情
     *
     * @author zhangp
     * @date  2025/04/29 16:54
     **/
    ErpProductMaterialGet queryEntity(String id);

}
