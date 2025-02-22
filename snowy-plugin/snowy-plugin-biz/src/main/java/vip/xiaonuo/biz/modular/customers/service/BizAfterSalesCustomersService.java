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
package vip.xiaonuo.biz.modular.customers.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.biz.modular.customers.entity.BizAfterSalesCustomers;
import vip.xiaonuo.biz.modular.customers.param.*;

import java.util.List;

/**
 * 售后管理-客户信息Service接口
 *
 * @author yjy
 * @date  2025/02/20 18:36
 **/
public interface BizAfterSalesCustomersService extends IService<BizAfterSalesCustomers> {

    /**
     * 获取售后管理-客户信息分页
     *
     * @author yjy
     * @date  2025/02/20 18:36
     */
    Page<BizAfterSalesCustomers> page(BizAfterSalesCustomersPageParam bizAfterSalesCustomersPageParam);

    /**
     * 添加售后管理-客户信息
     *
     * @author yjy
     * @date  2025/02/20 18:36
     */
    void add(BizAfterSalesCustomersAddParam bizAfterSalesCustomersAddParam);

    /**
     * 编辑售后管理-客户信息
     *
     * @author yjy
     * @date  2025/02/20 18:36
     */
    void edit(BizAfterSalesCustomersEditParam bizAfterSalesCustomersEditParam);

    /**
     * 删除售后管理-客户信息
     *
     * @author yjy
     * @date  2025/02/20 18:36
     */
    void delete(List<BizAfterSalesCustomersIdParam> bizAfterSalesCustomersIdParamList);

    /**
     * 获取售后管理-客户信息详情
     *
     * @author yjy
     * @date  2025/02/20 18:36
     */
    BizAfterSalesCustomers detail(BizAfterSalesCustomersIdParam bizAfterSalesCustomersIdParam);

    /**
     * 获取售后管理-客户信息详情
     *
     * @author yjy
     * @date  2025/02/20 18:36
     **/
    BizAfterSalesCustomers queryEntity(String id);

    /**
     * 供应商列表
     *
     * @author yjy
     * @date  2025/02/20 18:36
     **/
    List<BizAfterSalesCustomers> list(BizAfterSalesCustomersListParam bizAfterSalesCustomersListParam);

}
