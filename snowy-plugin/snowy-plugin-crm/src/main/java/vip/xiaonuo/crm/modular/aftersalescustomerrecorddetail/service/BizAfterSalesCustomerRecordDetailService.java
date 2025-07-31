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
package vip.xiaonuo.crm.modular.aftersalescustomerrecorddetail.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.crm.modular.aftersalescustomerrecorddetail.entity.BizAfterSalesCustomerRecordDetail;
import vip.xiaonuo.crm.modular.aftersalescustomerrecorddetail.param.BizAfterSalesCustomerRecordDetailAddParam;
import vip.xiaonuo.crm.modular.aftersalescustomerrecorddetail.param.BizAfterSalesCustomerRecordDetailEditParam;
import vip.xiaonuo.crm.modular.aftersalescustomerrecorddetail.param.BizAfterSalesCustomerRecordDetailIdParam;
import vip.xiaonuo.crm.modular.aftersalescustomerrecorddetail.param.BizAfterSalesCustomerRecordDetailPageParam;

import java.util.List;

/**
 * 售后客户满意度调查详情Service接口
 *
 * @author wsx
 * @date  2025/07/25 14:17
 **/
public interface BizAfterSalesCustomerRecordDetailService extends IService<BizAfterSalesCustomerRecordDetail> {

    /**
     * 获取售后客户满意度调查详情分页
     *
     * @author wsx
     * @date  2025/07/25 14:17
     */
    Page<BizAfterSalesCustomerRecordDetail> page(BizAfterSalesCustomerRecordDetailPageParam bizAfterSalesCustomerRecordDetailPageParam);

    /**
     * 添加售后客户满意度调查详情
     *
     * @author wsx
     * @date  2025/07/25 14:17
     */
    void add(BizAfterSalesCustomerRecordDetailAddParam bizAfterSalesCustomerRecordDetailAddParam);

    /**
     * 编辑售后客户满意度调查详情
     *
     * @author wsx
     * @date  2025/07/25 14:17
     */
    void edit(BizAfterSalesCustomerRecordDetailEditParam bizAfterSalesCustomerRecordDetailEditParam);

    /**
     * 删除售后客户满意度调查详情
     *
     * @author wsx
     * @date  2025/07/25 14:17
     */
    void delete(List<BizAfterSalesCustomerRecordDetailIdParam> bizAfterSalesCustomerRecordDetailIdParamList);

    /**
     * 获取售后客户满意度调查详情详情
     *
     * @author wsx
     * @date  2025/07/25 14:17
     */
    BizAfterSalesCustomerRecordDetail detail(BizAfterSalesCustomerRecordDetailIdParam bizAfterSalesCustomerRecordDetailIdParam);

    /**
     * 获取售后客户满意度调查详情详情
     *
     * @author wsx
     * @date  2025/07/25 14:17
     **/
    BizAfterSalesCustomerRecordDetail queryEntity(String id);

}
