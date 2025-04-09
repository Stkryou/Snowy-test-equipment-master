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
package vip.xiaonuo.mes.modular.financecollection.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.mes.modular.financecollection.entity.BizFinanceCollection;
import vip.xiaonuo.mes.modular.financecollection.param.BizFinanceCollectionAddParam;
import vip.xiaonuo.mes.modular.financecollection.param.BizFinanceCollectionEditParam;
import vip.xiaonuo.mes.modular.financecollection.param.BizFinanceCollectionIdParam;
import vip.xiaonuo.mes.modular.financecollection.param.BizFinanceCollectionPageParam;

import java.util.List;

/**
 * 采购应付款Service接口
 *
 * @author wsx
 * @date  2025/04/07 19:55
 **/
public interface BizFinanceCollectionService extends IService<BizFinanceCollection> {

    /**
     * 获取采购应付款分页
     *
     * @author wsx
     * @date  2025/04/07 19:55
     */
    Page<BizFinanceCollection> page(BizFinanceCollectionPageParam bizFinanceCollectionPageParam);

    /**
     * 添加采购应付款
     *
     * @author wsx
     * @date  2025/04/07 19:55
     */
    void add(BizFinanceCollectionAddParam bizFinanceCollectionAddParam);

    /**
     * 编辑采购应付款
     *
     * @author wsx
     * @date  2025/04/07 19:55
     */
    void edit(BizFinanceCollectionEditParam bizFinanceCollectionEditParam);

    /**
     * 删除采购应付款
     *
     * @author wsx
     * @date  2025/04/07 19:55
     */
    void delete(List<BizFinanceCollectionIdParam> bizFinanceCollectionIdParamList);

    /**
     * 获取采购应付款详情
     *
     * @author wsx
     * @date  2025/04/07 19:55
     */
    BizFinanceCollection detail(BizFinanceCollectionIdParam bizFinanceCollectionIdParam);

    /**
     * 获取采购应付款详情
     *
     * @author wsx
     * @date  2025/04/07 19:55
     **/
    BizFinanceCollection queryEntity(String id);

}
