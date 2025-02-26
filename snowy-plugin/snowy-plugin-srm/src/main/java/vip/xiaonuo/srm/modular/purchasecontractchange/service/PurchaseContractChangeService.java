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
package vip.xiaonuo.srm.modular.purchasecontractchange.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.srm.modular.purchasecontractchange.entity.PurchaseContractChange;
import vip.xiaonuo.srm.modular.purchasecontractchange.param.PurchaseContractChangeAddParam;
import vip.xiaonuo.srm.modular.purchasecontractchange.param.PurchaseContractChangeEditParam;
import vip.xiaonuo.srm.modular.purchasecontractchange.param.PurchaseContractChangeIdParam;
import vip.xiaonuo.srm.modular.purchasecontractchange.param.PurchaseContractChangePageParam;

import java.util.List;

/**
 * 采购合同变更管理表Service接口
 *
 * @author wsx
 * @date  2025/02/26 16:43
 **/
public interface PurchaseContractChangeService extends IService<PurchaseContractChange> {

    /**
     * 获取采购合同变更管理表分页
     *
     * @author wsx
     * @date  2025/02/26 16:43
     */
    Page<PurchaseContractChange> page(PurchaseContractChangePageParam purchaseContractChangePageParam);

    /**
     * 添加采购合同变更管理表
     *
     * @author wsx
     * @date  2025/02/26 16:43
     */
    void add(PurchaseContractChangeAddParam purchaseContractChangeAddParam);

    /**
     * 编辑采购合同变更管理表
     *
     * @author wsx
     * @date  2025/02/26 16:43
     */
    void edit(PurchaseContractChangeEditParam purchaseContractChangeEditParam);

    /**
     * 删除采购合同变更管理表
     *
     * @author wsx
     * @date  2025/02/26 16:43
     */
    void delete(List<PurchaseContractChangeIdParam> purchaseContractChangeIdParamList);

    /**
     * 获取采购合同变更管理表详情
     *
     * @author wsx
     * @date  2025/02/26 16:43
     */
    PurchaseContractChange detail(PurchaseContractChangeIdParam purchaseContractChangeIdParam);

    /**
     * 获取采购合同变更管理表详情
     *
     * @author wsx
     * @date  2025/02/26 16:43
     **/
    PurchaseContractChange queryEntity(String id);

}
