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
package vip.xiaonuo.erp.modular.erpconcretetesting.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.erp.modular.erpconcretetesting.entity.ErpConcreteTesting;
import vip.xiaonuo.erp.modular.erpconcretetesting.param.ErpConcreteTestingAddParam;
import vip.xiaonuo.erp.modular.erpconcretetesting.param.ErpConcreteTestingEditParam;
import vip.xiaonuo.erp.modular.erpconcretetesting.param.ErpConcreteTestingIdParam;
import vip.xiaonuo.erp.modular.erpconcretetesting.param.ErpConcreteTestingPageParam;

import java.util.List;

/**
 * ERP混凝土检验记录Service接口
 *
 * @author zhangp
 * @date  2025/07/11 18:22
 **/
public interface ErpConcreteTestingService extends IService<ErpConcreteTesting> {

    /**
     * 获取ERP混凝土检验记录分页
     *
     * @author zhangp
     * @date  2025/07/11 18:22
     */
    Page<ErpConcreteTesting> page(ErpConcreteTestingPageParam erpConcreteTestingPageParam);

    /**
     * 添加ERP混凝土检验记录
     *
     * @author zhangp
     * @date  2025/07/11 18:22
     */
    void add(ErpConcreteTestingAddParam erpConcreteTestingAddParam);

    /**
     * 编辑ERP混凝土检验记录
     *
     * @author zhangp
     * @date  2025/07/11 18:22
     */
    void edit(ErpConcreteTestingEditParam erpConcreteTestingEditParam);

    /**
     * 删除ERP混凝土检验记录
     *
     * @author zhangp
     * @date  2025/07/11 18:22
     */
    void delete(List<ErpConcreteTestingIdParam> erpConcreteTestingIdParamList);

    /**
     * 获取ERP混凝土检验记录详情
     *
     * @author zhangp
     * @date  2025/07/11 18:22
     */
    ErpConcreteTesting detail(ErpConcreteTestingIdParam erpConcreteTestingIdParam);

    /**
     * 获取ERP混凝土检验记录详情
     *
     * @author zhangp
     * @date  2025/07/11 18:22
     **/
    ErpConcreteTesting queryEntity(String id);

}
