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
package vip.xiaonuo.mes.modular.projectorderproduct.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.mes.modular.projectorderproduct.entity.BizProjectOrderProduct;
import vip.xiaonuo.mes.modular.projectorderproduct.param.BizProjectOrderProductAddParam;
import vip.xiaonuo.mes.modular.projectorderproduct.param.BizProjectOrderProductEditParam;
import vip.xiaonuo.mes.modular.projectorderproduct.param.BizProjectOrderProductIdParam;
import vip.xiaonuo.mes.modular.projectorderproduct.param.BizProjectOrderProductPageParam;

import java.util.List;

/**
 * 销售订单产品Service接口
 *
 * @author wsx
 * @date  2025/04/07 18:44
 **/
public interface BizProjectOrderProductService extends IService<BizProjectOrderProduct> {

    /**
     * 获取销售订单产品分页
     *
     * @author wsx
     * @date  2025/04/07 18:44
     */
    Page<BizProjectOrderProduct> page(BizProjectOrderProductPageParam bizProjectOrderProductPageParam);

    /**
     * 添加销售订单产品
     *
     * @author wsx
     * @date  2025/04/07 18:44
     */
    void add(BizProjectOrderProductAddParam bizProjectOrderProductAddParam);

    /**
     * 编辑销售订单产品
     *
     * @author wsx
     * @date  2025/04/07 18:44
     */
    void edit(BizProjectOrderProductEditParam bizProjectOrderProductEditParam);

    /**
     * 删除销售订单产品
     *
     * @author wsx
     * @date  2025/04/07 18:44
     */
    void delete(List<BizProjectOrderProductIdParam> bizProjectOrderProductIdParamList);

    /**
     * 获取销售订单产品详情
     *
     * @author wsx
     * @date  2025/04/07 18:44
     */
    BizProjectOrderProduct detail(BizProjectOrderProductIdParam bizProjectOrderProductIdParam);

    /**
     * 获取销售订单产品详情
     *
     * @author wsx
     * @date  2025/04/07 18:44
     **/
    BizProjectOrderProduct queryEntity(String id);

}
