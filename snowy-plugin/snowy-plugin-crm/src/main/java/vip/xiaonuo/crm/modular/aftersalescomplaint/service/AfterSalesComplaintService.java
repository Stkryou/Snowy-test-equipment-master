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
package vip.xiaonuo.crm.modular.aftersalescomplaint.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.crm.modular.aftersalescomplaint.entity.AfterSalesComplaint;
import vip.xiaonuo.crm.modular.aftersalescomplaint.param.AfterSalesComplaintAddParam;
import vip.xiaonuo.crm.modular.aftersalescomplaint.param.AfterSalesComplaintEditParam;
import vip.xiaonuo.crm.modular.aftersalescomplaint.param.AfterSalesComplaintIdParam;
import vip.xiaonuo.crm.modular.aftersalescomplaint.param.AfterSalesComplaintPageParam;

import java.util.List;

/**
 * 客户投诉Service接口
 *
 * @author yong
 * @date  2025/07/24 15:15
 **/
public interface AfterSalesComplaintService extends IService<AfterSalesComplaint> {

    /**
     * 获取客户投诉分页
     *
     * @author yong
     * @date  2025/07/24 15:15
     */
    Page<AfterSalesComplaint> page(AfterSalesComplaintPageParam afterSalesComplaintPageParam);

    /**
     * 添加客户投诉
     *
     * @author yong
     * @date  2025/07/24 15:15
     */
    void add(AfterSalesComplaintAddParam afterSalesComplaintAddParam);

    /**
     * 编辑客户投诉
     *
     * @author yong
     * @date  2025/07/24 15:15
     */
    void edit(AfterSalesComplaintEditParam afterSalesComplaintEditParam);

    /**
     * 删除客户投诉
     *
     * @author yong
     * @date  2025/07/24 15:15
     */
    void delete(List<AfterSalesComplaintIdParam> afterSalesComplaintIdParamList);

    /**
     * 获取客户投诉详情
     *
     * @author yong
     * @date  2025/07/24 15:15
     */
    AfterSalesComplaint detail(AfterSalesComplaintIdParam afterSalesComplaintIdParam);

    /**
     * 获取客户投诉详情
     *
     * @author yong
     * @date  2025/07/24 15:15
     **/
    AfterSalesComplaint queryEntity(String id);

}
