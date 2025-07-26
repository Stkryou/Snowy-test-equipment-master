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
package vip.xiaonuo.crm.modular.aftersalesreturnvisitrecord.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.crm.modular.aftersalesreturnvisitrecord.entity.BizAfterSalesReturnVisitRecord;
import vip.xiaonuo.crm.modular.aftersalesreturnvisitrecord.param.BizAfterSalesReturnVisitRecordAddParam;
import vip.xiaonuo.crm.modular.aftersalesreturnvisitrecord.param.BizAfterSalesReturnVisitRecordEditParam;
import vip.xiaonuo.crm.modular.aftersalesreturnvisitrecord.param.BizAfterSalesReturnVisitRecordIdParam;
import vip.xiaonuo.crm.modular.aftersalesreturnvisitrecord.param.BizAfterSalesReturnVisitRecordPageParam;

import java.util.List;

/**
 * 售后管理-回访记录Service接口
 *
 * @author wsx
 * @date  2025/07/24 16:30
 **/
public interface BizAfterSalesReturnVisitRecordService extends IService<BizAfterSalesReturnVisitRecord> {

    /**
     * 获取售后管理-回访记录分页
     *
     * @author wsx
     * @date  2025/07/24 16:30
     */
    Page<BizAfterSalesReturnVisitRecord> page(BizAfterSalesReturnVisitRecordPageParam bizAfterSalesReturnVisitRecordPageParam);

    /**
     * 添加售后管理-回访记录
     *
     * @author wsx
     * @date  2025/07/24 16:30
     */
    void add(BizAfterSalesReturnVisitRecordAddParam bizAfterSalesReturnVisitRecordAddParam);

    /**
     * 编辑售后管理-回访记录
     *
     * @author wsx
     * @date  2025/07/24 16:30
     */
    void edit(BizAfterSalesReturnVisitRecordEditParam bizAfterSalesReturnVisitRecordEditParam);

    /**
     * 删除售后管理-回访记录
     *
     * @author wsx
     * @date  2025/07/24 16:30
     */
    void delete(List<BizAfterSalesReturnVisitRecordIdParam> bizAfterSalesReturnVisitRecordIdParamList);

    /**
     * 获取售后管理-回访记录详情
     *
     * @author wsx
     * @date  2025/07/24 16:30
     */
    BizAfterSalesReturnVisitRecord detail(BizAfterSalesReturnVisitRecordIdParam bizAfterSalesReturnVisitRecordIdParam);

    /**
     * 获取售后管理-回访记录详情
     *
     * @author wsx
     * @date  2025/07/24 16:30
     **/
    BizAfterSalesReturnVisitRecord queryEntity(String id);

}
