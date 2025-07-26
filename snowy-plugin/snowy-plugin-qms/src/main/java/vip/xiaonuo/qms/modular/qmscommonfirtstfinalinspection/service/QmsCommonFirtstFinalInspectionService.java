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
package vip.xiaonuo.qms.modular.qmscommonfirtstfinalinspection.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.qms.modular.qmscommonfirtstfinalinspection.entity.QmsCommonFirtstFinalInspection;
import vip.xiaonuo.qms.modular.qmscommonfirtstfinalinspection.param.QmsCommonFirtstFinalInspectionAddParam;
import vip.xiaonuo.qms.modular.qmscommonfirtstfinalinspection.param.QmsCommonFirtstFinalInspectionEditParam;
import vip.xiaonuo.qms.modular.qmscommonfirtstfinalinspection.param.QmsCommonFirtstFinalInspectionIdParam;
import vip.xiaonuo.qms.modular.qmscommonfirtstfinalinspection.param.QmsCommonFirtstFinalInspectionPageParam;

import java.util.List;

/**
 * qms首末检验表Service接口
 *
 * @author zhangp
 * @date  2025/07/24 10:55
 **/
public interface QmsCommonFirtstFinalInspectionService extends IService<QmsCommonFirtstFinalInspection> {

    /**
     * 获取qms首末检验表分页
     *
     * @author zhangp
     * @date  2025/07/24 10:55
     */
    Page<QmsCommonFirtstFinalInspection> page(QmsCommonFirtstFinalInspectionPageParam qmsCommonFirtstFinalInspectionPageParam);

    /**
     * 添加qms首末检验表
     *
     * @author zhangp
     * @date  2025/07/24 10:55
     */
    void add(QmsCommonFirtstFinalInspectionAddParam qmsCommonFirtstFinalInspectionAddParam);

    /**
     * 编辑qms首末检验表
     *
     * @author zhangp
     * @date  2025/07/24 10:55
     */
    void edit(QmsCommonFirtstFinalInspectionEditParam qmsCommonFirtstFinalInspectionEditParam);

    /**
     * 删除qms首末检验表
     *
     * @author zhangp
     * @date  2025/07/24 10:55
     */
    void delete(List<QmsCommonFirtstFinalInspectionIdParam> qmsCommonFirtstFinalInspectionIdParamList);

    /**
     * 获取qms首末检验表详情
     *
     * @author zhangp
     * @date  2025/07/24 10:55
     */
    QmsCommonFirtstFinalInspection detail(QmsCommonFirtstFinalInspectionIdParam qmsCommonFirtstFinalInspectionIdParam);

    /**
     * 获取qms首末检验表详情
     *
     * @author zhangp
     * @date  2025/07/24 10:55
     **/
    QmsCommonFirtstFinalInspection queryEntity(String id);

}
