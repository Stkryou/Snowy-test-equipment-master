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
package vip.xiaonuo.mes.modular.outwardreceipt.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.mes.modular.outwardreceipt.entity.WmsOutwardReceipt;
import vip.xiaonuo.mes.modular.outwardreceipt.param.WmsOutwardReceiptAddParam;
import vip.xiaonuo.mes.modular.outwardreceipt.param.WmsOutwardReceiptEditParam;
import vip.xiaonuo.mes.modular.outwardreceipt.param.WmsOutwardReceiptIdParam;
import vip.xiaonuo.mes.modular.outwardreceipt.param.WmsOutwardReceiptPageParam;

import java.util.List;

/**
 * 仓库管理-出库单Service接口
 *
 * @author qf
 * @date  2025/02/22 09:35
 **/
public interface WmsOutwardReceiptService extends IService<WmsOutwardReceipt> {

    /**
     * 获取仓库管理-出库单分页
     *
     * @author qf
     * @date  2025/02/22 09:35
     */
    Page<WmsOutwardReceipt> page(WmsOutwardReceiptPageParam wmsOutwardReceiptPageParam);

    /**
     * 添加仓库管理-出库单
     *
     * @author qf
     * @date  2025/02/22 09:35
     */
    void add(WmsOutwardReceiptAddParam wmsOutwardReceiptAddParam);

    /**
     * 编辑仓库管理-出库单
     *
     * @author qf
     * @date  2025/02/22 09:35
     */
    void edit(WmsOutwardReceiptEditParam wmsOutwardReceiptEditParam);

    /**
     * 删除仓库管理-出库单
     *
     * @author qf
     * @date  2025/02/22 09:35
     */
    void delete(List<WmsOutwardReceiptIdParam> wmsOutwardReceiptIdParamList);

    /**
     * 获取仓库管理-出库单详情
     *
     * @author qf
     * @date  2025/02/22 09:35
     */
    WmsOutwardReceipt detail(WmsOutwardReceiptIdParam wmsOutwardReceiptIdParam);

    /**
     * 获取仓库管理-出库单详情
     *
     * @author qf
     * @date  2025/02/22 09:35
     **/
    WmsOutwardReceipt queryEntity(String id);

    /**
     * 出库单审核
     *
     * @author qf
     * @date  2025/02/22 09:35
     **/
    void audit(String id);
}
