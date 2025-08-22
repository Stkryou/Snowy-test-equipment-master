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
package vip.xiaonuo.qms.modular.qmsincomingmaterialinspection.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.qms.modular.qmsincomingmaterialinspection.entity.QmsErpIncomingMaterialInspection;
import vip.xiaonuo.qms.modular.qmsincomingmaterialinspection.param.*;

import java.util.List;

/**
 * 来料检验良率Service接口
 *
 * @author anran
 * @date  2025/08/16 17:10
 **/
public interface QmsErpIncomingMaterialInspectionService extends IService<QmsErpIncomingMaterialInspection> {

    /**
     * 获取来料检验良率分页
     *
     * @author anran
     * @date  2025/08/16 17:10
     */
    Page<QmsErpIncomingMaterialInspection> page(QmsErpIncomingMaterialInspectionPageParam qmsErpIncomingMaterialInspectionPageParam);

    /**
     * 添加来料检验良率
     *
     * @author anran
     * @date  2025/08/16 17:10
     */
    void add(QmsErpIncomingMaterialInspectionAddParam qmsErpIncomingMaterialInspectionAddParam);

    /**
     * 编辑来料检验良率
     *
     * @author anran
     * @date  2025/08/16 17:10
     */
    void edit(QmsErpIncomingMaterialInspectionEditParam qmsErpIncomingMaterialInspectionEditParam);

    /**
     * 删除来料检验良率
     *
     * @author anran
     * @date  2025/08/16 17:10
     */
    void delete(List<QmsErpIncomingMaterialInspectionIdParam> qmsErpIncomingMaterialInspectionIdParamList);

    /**
     * 获取来料检验良率详情
     *
     * @author anran
     * @date  2025/08/16 17:10
     */
    QmsErpIncomingMaterialInspection detail(QmsErpIncomingMaterialInspectionIdParam qmsErpIncomingMaterialInspectionIdParam);

    /**
     * 获取来料检验良率详情
     *
     * @author anran
     * @date  2025/08/16 17:10
     **/
    QmsErpIncomingMaterialInspection queryEntity(String id);

    /**
     * 通过工单编号获取所有数据
     *
     */
    Page<QmsErpIncomingMaterialInspectionAddParam> getAllIdByNumber(String incomingNumber);

    /**
     * 通过数据获取所有数据
     *
     */
    Page<QmsErpIncomingMaterialInspection> getAllIdByInspection(QmsErpIncomingMaterialInspectionFindParam findParam);

    long count();

    List<QmsErpIncomingMaterialInspectionScreenParam> getAll();
}
