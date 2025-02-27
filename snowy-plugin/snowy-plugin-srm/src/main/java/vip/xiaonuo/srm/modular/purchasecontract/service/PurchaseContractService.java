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
package vip.xiaonuo.srm.modular.purchasecontract.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.srm.modular.purchasecontract.entity.PurchaseContract;
import vip.xiaonuo.srm.modular.purchasecontract.param.PurchaseContractAddParam;
import vip.xiaonuo.srm.modular.purchasecontract.param.PurchaseContractEditParam;
import vip.xiaonuo.srm.modular.purchasecontract.param.PurchaseContractIdParam;
import vip.xiaonuo.srm.modular.purchasecontract.param.PurchaseContractPageParam;

import java.util.List;

/**
 * 采购合同管理表Service接口
 *
 * @author wsx
 * @date  2025/02/26 16:24
 **/
public interface PurchaseContractService extends IService<PurchaseContract> {

    /**
     * 获取采购合同管理表分页
     *
     * @author wsx
     * @date  2025/02/26 16:24
     */
    Page<PurchaseContract> page(PurchaseContractPageParam purchaseContractPageParam);

    /**
     * 添加采购合同管理表
     *
     * @author wsx
     * @date  2025/02/26 16:24
     */
    void add(PurchaseContractAddParam purchaseContractAddParam);

    /**
     * 编辑采购合同管理表
     *
     * @author wsx
     * @date  2025/02/26 16:24
     */
    void edit(PurchaseContractEditParam purchaseContractEditParam);

    /**
     * 删除采购合同管理表
     *
     * @author wsx
     * @date  2025/02/26 16:24
     */
    void delete(List<PurchaseContractIdParam> purchaseContractIdParamList);

    /**
     * 获取采购合同管理表详情
     *
     * @author wsx
     * @date  2025/02/26 16:24
     */
    PurchaseContract detail(PurchaseContractIdParam purchaseContractIdParam);

    /**
     * 获取采购合同管理表详情
     *
     * @author wsx
     * @date  2025/02/26 16:24
     **/
    PurchaseContract queryEntity(String id);

    /**
     * 获取采购合同管理表列表
     *
     * @author wsx
     * @date  2025/02/26 16:24
     */
    List<PurchaseContract> list(PurchaseContractPageParam purchaseContractPageParam);

}
