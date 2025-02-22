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
package vip.xiaonuo.crm.modular.crmbusinessgoods.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.crm.modular.crmbusinessgoods.entity.CrmBusinessGoods;
import vip.xiaonuo.crm.modular.crmbusinessgoods.param.CrmBusinessGoodsAddParam;
import vip.xiaonuo.crm.modular.crmbusinessgoods.param.CrmBusinessGoodsEditParam;
import vip.xiaonuo.crm.modular.crmbusinessgoods.param.CrmBusinessGoodsIdParam;
import vip.xiaonuo.crm.modular.crmbusinessgoods.param.CrmBusinessGoodsPageParam;

import java.util.List;

/**
 * 商机产品Service接口
 *
 * @author wsx
 * @date  2025/02/22 17:13
 **/
public interface CrmBusinessGoodsService extends IService<CrmBusinessGoods> {

    /**
     * 获取商机产品分页
     *
     * @author wsx
     * @date  2025/02/22 17:13
     */
    Page<CrmBusinessGoods> page(CrmBusinessGoodsPageParam crmBusinessGoodsPageParam);

    /**
     * 添加商机产品
     *
     * @author wsx
     * @date  2025/02/22 17:13
     */
    void add(List<CrmBusinessGoodsAddParam> crmBusinessGoodsAddParamList);

    /**
     * 编辑商机产品
     *
     * @author wsx
     * @date  2025/02/22 17:13
     */
    void edit(CrmBusinessGoodsEditParam crmBusinessGoodsEditParam);

    /**
     * 删除商机产品
     *
     * @author wsx
     * @date  2025/02/22 17:13
     */
    void delete(List<CrmBusinessGoodsIdParam> crmBusinessGoodsIdParamList);

    /**
     * 获取商机产品详情
     *
     * @author wsx
     * @date  2025/02/22 17:13
     */
    CrmBusinessGoods detail(CrmBusinessGoodsIdParam crmBusinessGoodsIdParam);

    /**
     * 获取商机产品详情
     *
     * @author wsx
     * @date  2025/02/22 17:13
     **/
    CrmBusinessGoods queryEntity(String id);

    List<CrmBusinessGoods> listByBusinessId(String businessId);

}
