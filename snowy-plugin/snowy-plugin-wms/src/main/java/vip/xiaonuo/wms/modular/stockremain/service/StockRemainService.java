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
package vip.xiaonuo.wms.modular.stockremain.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.wms.modular.stockremain.entity.StockRemain;
import vip.xiaonuo.wms.modular.stockremain.param.StockRemainAddParam;
import vip.xiaonuo.wms.modular.stockremain.param.StockRemainEditParam;
import vip.xiaonuo.wms.modular.stockremain.param.StockRemainIdParam;
import vip.xiaonuo.wms.modular.stockremain.param.StockRemainPageParam;

import java.util.List;

/**
 * 库存表Service接口
 *
 * @author yong
 * @date  2025/02/22 20:20
 **/
public interface StockRemainService extends IService<StockRemain> {

    /**
     * 获取库存表分页
     *
     * @author yong
     * @date  2025/02/22 20:20
     */
    Page<StockRemain> page(StockRemainPageParam stockRemainPageParam);

    /**
     * 添加库存表
     *
     * @author yong
     * @date  2025/02/22 20:20
     */
    void add(StockRemainAddParam stockRemainAddParam);

    /**
     * 编辑库存表
     *
     * @author yong
     * @date  2025/02/22 20:20
     */
    void edit(StockRemainEditParam stockRemainEditParam);

    /**
     * 删除库存表
     *
     * @author yong
     * @date  2025/02/22 20:20
     */
    void delete(List<StockRemainIdParam> stockRemainIdParamList);

    /**
     * 获取库存表详情
     *
     * @author yong
     * @date  2025/02/22 20:20
     */
    StockRemain detail(StockRemainIdParam stockRemainIdParam);

    /**
     * 获取库存表详情
     *
     * @author yong
     * @date  2025/02/22 20:20
     **/
    StockRemain queryEntity(String id);

    /**
     * 更新库存表
     *
     * @author yong
     * @date  2025/02/22 20:20
     **/
    Boolean updateStockRemain(String materialId,Integer qty);

    Boolean updateStockRemainById(String stockRemainId,Integer qty);

}
