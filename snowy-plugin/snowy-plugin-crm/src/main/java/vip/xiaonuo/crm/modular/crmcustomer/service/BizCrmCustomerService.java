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
package vip.xiaonuo.crm.modular.crmcustomer.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.crm.modular.crmcustomer.entity.BizCrmCustomer;
import vip.xiaonuo.crm.modular.crmcustomer.param.*;

import java.util.List;

/**
 * 客户档案Service接口
 *
 * @author yjy
 * @date  2025/02/21 17:14
 **/
public interface BizCrmCustomerService extends IService<BizCrmCustomer> {

    /**
     * 获取客户档案分页
     *
     * @author yjy
     * @date  2025/02/21 17:14
     */
    Page<BizCrmCustomer> page(BizCrmCustomerPageParam bizCrmCustomerPageParam);
    /**
     * 获取私海客户档案分页
     *
     * @author yjy
     * @date  2025/02/21 17:14
     */
    Page<BizCrmCustomer> privateSeaPage(BizCrmCustomerPageParam bizCrmCustomerPageParam);

    /**
     * 获取公海客户档案分页
     *
     * @author yjy
     * @date  2025/02/21 17:14
     */
    Page<BizCrmCustomer> publicSeaPage(BizCrmCustomerPageParam bizCrmCustomerPageParam);

    /**
     * 添加客户档案
     *
     * @author yjy
     * @date  2025/02/21 17:14
     */
    void add(BizCrmCustomerAddParam bizCrmCustomerAddParam);

    /**
     * 编辑客户档案
     *
     * @author yjy
     * @date  2025/02/21 17:14
     */
    void edit(BizCrmCustomerEditParam bizCrmCustomerEditParam);

    /**
     * 删除客户档案
     *
     * @author yjy
     * @date  2025/02/21 17:14
     */
    void delete(List<BizCrmCustomerIdParam> bizCrmCustomerIdParamList);

    /**
     * 获取客户档案详情
     *
     * @author yjy
     * @date  2025/02/21 17:14
     */
    BizCrmCustomer detail(BizCrmCustomerIdParam bizCrmCustomerIdParam);

    /**
     * 获取客户档案详情
     *
     * @author yjy
     * @date  2025/02/21 17:14
     **/
    BizCrmCustomer queryEntity(String id);

    void putIntoPublicSea(List<BizCrmCustomerIdParam> bizCrmCustomerIdParamList);

    void receivePublicSea(List<BizCrmCustomerIdParam> bizCrmCustomerIdParamList);

    void allocation(List<BizCrmCustomerAllocationParam> bizCrmCustomerAllocationParams);

    List<BizCrmCustomer> list();

    List<BizCrmCustomer> privateSeaList();
}
