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
package vip.xiaonuo.wms.modular.warehousereceipt.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.wms.modular.warehousereceipt.entity.WmsWarehouseReceipt;
import vip.xiaonuo.wms.modular.warehousereceipt.param.WmsWarehouseReceiptAddParam;
import vip.xiaonuo.wms.modular.warehousereceipt.param.WmsWarehouseReceiptEditParam;
import vip.xiaonuo.wms.modular.warehousereceipt.param.WmsWarehouseReceiptIdParam;
import vip.xiaonuo.wms.modular.warehousereceipt.param.WmsWarehouseReceiptPageParam;

import java.util.List;

/**
 * 仓库管理-入库单Service接口
 *
 * @author qf
 * @date  2025/02/22 09:33
 **/
public interface WmsWarehouseReceiptService extends IService<WmsWarehouseReceipt> {

    /**
     * 获取仓库管理-入库单分页
     *
     * @author qf
     * @date  2025/02/22 09:33
     */
    Page<WmsWarehouseReceipt> page(WmsWarehouseReceiptPageParam wmsWarehouseReceiptPageParam);

    /**
     * 添加仓库管理-入库单
     *
     * @author qf
     * @date  2025/02/22 09:33
     */
    void add(WmsWarehouseReceiptAddParam wmsWarehouseReceiptAddParam);

    /**
     * 编辑仓库管理-入库单
     *
     * @author qf
     * @date  2025/02/22 09:33
     */
    void edit(WmsWarehouseReceiptEditParam wmsWarehouseReceiptEditParam);

    /**
     * 删除仓库管理-入库单
     *
     * @author qf
     * @date  2025/02/22 09:33
     */
    void delete(List<WmsWarehouseReceiptIdParam> wmsWarehouseReceiptIdParamList);

    /**
     * 获取仓库管理-入库单详情
     *
     * @author qf
     * @date  2025/02/22 09:33
     */
    WmsWarehouseReceipt detail(WmsWarehouseReceiptIdParam wmsWarehouseReceiptIdParam);

    /**
     * 获取仓库管理-入库单详情
     *
     * @author qf
     * @date  2025/02/22 09:33
     **/
    WmsWarehouseReceipt queryEntity(String id);

    /**
     * 入库单审核
     *
     * @author qf
     * @date  2025/02/22 09:33
     **/
    void audit(List<String> ids);

}
