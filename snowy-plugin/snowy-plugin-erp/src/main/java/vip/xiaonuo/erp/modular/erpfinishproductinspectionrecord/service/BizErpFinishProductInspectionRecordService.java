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
package vip.xiaonuo.erp.modular.erpfinishproductinspectionrecord.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.erp.modular.erpfinishproductinspectionrecord.entity.BizErpFinishProductInspectionRecord;
import vip.xiaonuo.erp.modular.erpfinishproductinspectionrecord.param.BizErpFinishProductInspectionRecordAddParam;
import vip.xiaonuo.erp.modular.erpfinishproductinspectionrecord.param.BizErpFinishProductInspectionRecordEditParam;
import vip.xiaonuo.erp.modular.erpfinishproductinspectionrecord.param.BizErpFinishProductInspectionRecordIdParam;
import vip.xiaonuo.erp.modular.erpfinishproductinspectionrecord.param.BizErpFinishProductInspectionRecordPageParam;

import java.util.List;
import java.util.Map;

/**
 * 成品检验记录Service接口
 *
 * @author anran
 * @date  2025/08/15 15:40
 **/
public interface BizErpFinishProductInspectionRecordService extends IService<BizErpFinishProductInspectionRecord> {

    /**
     * 获取成品检验记录分页
     *
     * @author anran
     * @date  2025/08/15 15:40
     */
    Page<BizErpFinishProductInspectionRecord> page(BizErpFinishProductInspectionRecordPageParam bizErpFinishProductInspectionRecordPageParam);

    /**
     * 添加成品检验记录
     *
     * @author anran
     * @date  2025/08/15 15:40
     */
    void add(BizErpFinishProductInspectionRecordAddParam bizErpFinishProductInspectionRecordAddParam);

    /**
     * 编辑成品检验记录
     *
     * @author anran
     * @date  2025/08/15 15:40
     */
    void edit(BizErpFinishProductInspectionRecordEditParam bizErpFinishProductInspectionRecordEditParam);

    /**
     * 删除成品检验记录
     *
     * @author anran
     * @date  2025/08/15 15:40
     */
    void delete(List<BizErpFinishProductInspectionRecordIdParam> bizErpFinishProductInspectionRecordIdParamList);

    /**
     * 获取成品检验记录详情
     *
     * @author anran
     * @date  2025/08/15 15:40
     */
    BizErpFinishProductInspectionRecord detail(BizErpFinishProductInspectionRecordIdParam bizErpFinishProductInspectionRecordIdParam);

    /**
     * 获取成品检验记录详情
     *
     * @author anran
     * @date  2025/08/15 15:40
     **/
    BizErpFinishProductInspectionRecord queryEntity(String id);

    /**
     * 通过工单编号获取所有ID
     *
     */
    List<Map> getAllIdByProductOrderNumber(String productOrderNumber);
}
