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
package vip.xiaonuo.erp.modular.flowquotationform.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.erp.modular.flowquotationform.entity.FlowQuotationform;
import vip.xiaonuo.erp.modular.flowquotationform.param.FlowQuotationformAddParam;
import vip.xiaonuo.erp.modular.flowquotationform.param.FlowQuotationformEditParam;
import vip.xiaonuo.erp.modular.flowquotationform.param.FlowQuotationformIdParam;
import vip.xiaonuo.erp.modular.flowquotationform.param.FlowQuotationformPageParam;

import java.util.List;

/**
 * 工作流-ERP管理-报价单审批流程Service接口
 *
 * @author zhangp
 * @date  2025/05/12 16:54
 **/
public interface FlowQuotationformService extends IService<FlowQuotationform> {

    /**
     * 获取工作流-ERP管理-报价单审批流程分页
     *
     * @author zhangp
     * @date  2025/05/12 16:54
     */
    Page<FlowQuotationform> page(FlowQuotationformPageParam flowQuotationformPageParam);

    /**
     * 添加工作流-ERP管理-报价单审批流程
     *
     * @author zhangp
     * @date  2025/05/12 16:54
     */
    void add(FlowQuotationformAddParam flowQuotationformAddParam);

    /**
     * 编辑工作流-ERP管理-报价单审批流程
     *
     * @author zhangp
     * @date  2025/05/12 16:54
     */
    void edit(FlowQuotationformEditParam flowQuotationformEditParam);

    /**
     * 删除工作流-ERP管理-报价单审批流程
     *
     * @author zhangp
     * @date  2025/05/12 16:54
     */
    void delete(List<FlowQuotationformIdParam> flowQuotationformIdParamList);

    /**
     * 获取工作流-ERP管理-报价单审批流程详情
     *
     * @author zhangp
     * @date  2025/05/12 16:54
     */
    FlowQuotationform detail(FlowQuotationformIdParam flowQuotationformIdParam);

    /**
     * 获取工作流-ERP管理-报价单审批流程详情
     *
     * @author zhangp
     * @date  2025/05/12 16:54
     **/
    FlowQuotationform queryEntity(String id);

}
