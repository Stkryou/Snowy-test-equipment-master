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
package vip.xiaonuo.wms.modular.outwardreceiptdetail.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.wms.modular.outwardreceiptdetail.entity.OutwardReceiptDetail;
import vip.xiaonuo.wms.modular.outwardreceiptdetail.param.OutwardReceiptDetailAddParam;
import vip.xiaonuo.wms.modular.outwardreceiptdetail.param.OutwardReceiptDetailEditParam;
import vip.xiaonuo.wms.modular.outwardreceiptdetail.param.OutwardReceiptDetailIdParam;
import vip.xiaonuo.wms.modular.outwardreceiptdetail.param.OutwardReceiptDetailPageParam;

import java.util.List;

/**
 * 出库单明细Service接口
 *
 * @author yong
 * @date  2025/02/22 16:01
 **/
public interface OutwardReceiptDetailService extends IService<OutwardReceiptDetail> {

    /**
     * 获取出库单明细分页
     *
     * @author yong
     * @date  2025/02/22 16:01
     */
    Page<OutwardReceiptDetail> page(OutwardReceiptDetailPageParam outwardReceiptDetailPageParam);

    /**
     * 添加出库单明细
     *
     * @author yong
     * @date  2025/02/22 16:01
     */
    void add(OutwardReceiptDetailAddParam outwardReceiptDetailAddParam);

    /**
     * 编辑出库单明细
     *
     * @author yong
     * @date  2025/02/22 16:01
     */
    void edit(OutwardReceiptDetailEditParam outwardReceiptDetailEditParam);

    /**
     * 删除出库单明细
     *
     * @author yong
     * @date  2025/02/22 16:01
     */
    void delete(List<OutwardReceiptDetailIdParam> outwardReceiptDetailIdParamList);

    /**
     * 获取出库单明细详情
     *
     * @author yong
     * @date  2025/02/22 16:01
     */
    OutwardReceiptDetail detail(OutwardReceiptDetailIdParam outwardReceiptDetailIdParam);

    /**
     * 获取出库单明细详情
     *
     * @author yong
     * @date  2025/02/22 16:01
     **/
    OutwardReceiptDetail queryEntity(String id);


    /**
     * 根据出库单id获取出库单明细详情
     *
     * @author yong
     * @date  2025/02/22 16:01
     */
    List<OutwardReceiptDetail> getListByBillId(String billId);

}
