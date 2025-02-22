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
package vip.xiaonuo.crm.modular.crmbusiness.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.crm.modular.crmbusiness.entity.CrmBusiness;
import vip.xiaonuo.crm.modular.crmbusiness.param.CrmBusinessAddParam;
import vip.xiaonuo.crm.modular.crmbusiness.param.CrmBusinessEditParam;
import vip.xiaonuo.crm.modular.crmbusiness.param.CrmBusinessIdParam;
import vip.xiaonuo.crm.modular.crmbusiness.param.CrmBusinessPageParam;

import java.util.List;

/**
 * 商机管理Service接口
 *
 * @author wsx
 * @date  2025/02/22 19:21
 **/
public interface CrmBusinessService extends IService<CrmBusiness> {

    /**
     * 获取商机管理分页
     *
     * @author wsx
     * @date  2025/02/22 19:21
     */
    Page<CrmBusiness> page(CrmBusinessPageParam crmBusinessPageParam);

    /**
     * 添加商机管理
     *
     * @author wsx
     * @date  2025/02/22 19:21
     */
    void add(CrmBusinessAddParam crmBusinessAddParam);

    /**
     * 编辑商机管理
     *
     * @author wsx
     * @date  2025/02/22 19:21
     */
    void edit(CrmBusinessEditParam crmBusinessEditParam);

    /**
     * 删除商机管理
     *
     * @author wsx
     * @date  2025/02/22 19:21
     */
    void delete(List<CrmBusinessIdParam> crmBusinessIdParamList);

    /**
     * 获取商机管理详情
     *
     * @author wsx
     * @date  2025/02/22 19:21
     */
    CrmBusiness detail(CrmBusinessIdParam crmBusinessIdParam);

    /**
     * 获取商机管理详情
     *
     * @author wsx
     * @date  2025/02/22 19:21
     **/
    CrmBusiness queryEntity(String id);

    void createContract(CrmBusinessIdParam crmBusinessIdParam);
}
