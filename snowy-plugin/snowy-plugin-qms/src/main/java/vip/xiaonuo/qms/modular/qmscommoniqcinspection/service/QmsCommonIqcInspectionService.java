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
package vip.xiaonuo.qms.modular.qmscommoniqcinspection.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.qms.modular.qmscommoniqcinspection.entity.QmsCommonIqcInspection;
import vip.xiaonuo.qms.modular.qmscommoniqcinspection.param.QmsCommonIqcInspectionAddParam;
import vip.xiaonuo.qms.modular.qmscommoniqcinspection.param.QmsCommonIqcInspectionEditParam;
import vip.xiaonuo.qms.modular.qmscommoniqcinspection.param.QmsCommonIqcInspectionIdParam;
import vip.xiaonuo.qms.modular.qmscommoniqcinspection.param.QmsCommonIqcInspectionPageParam;

import java.util.List;

/**
 * qms-IQC检验Service接口
 *
 * @author zhangp
 * @date  2025/07/25 09:35
 **/
public interface QmsCommonIqcInspectionService extends IService<QmsCommonIqcInspection> {

    /**
     * 获取qms-IQC检验分页
     *
     * @author zhangp
     * @date  2025/07/25 09:35
     */
    Page<QmsCommonIqcInspection> page(QmsCommonIqcInspectionPageParam qmsCommonIqcInspectionPageParam);

    /**
     * 添加qms-IQC检验
     *
     * @author zhangp
     * @date  2025/07/25 09:35
     */
    void add(QmsCommonIqcInspectionAddParam qmsCommonIqcInspectionAddParam);

    /**
     * 编辑qms-IQC检验
     *
     * @author zhangp
     * @date  2025/07/25 09:35
     */
    void edit(QmsCommonIqcInspectionEditParam qmsCommonIqcInspectionEditParam);

    /**
     * 删除qms-IQC检验
     *
     * @author zhangp
     * @date  2025/07/25 09:35
     */
    void delete(List<QmsCommonIqcInspectionIdParam> qmsCommonIqcInspectionIdParamList);

    /**
     * 获取qms-IQC检验详情
     *
     * @author zhangp
     * @date  2025/07/25 09:35
     */
    QmsCommonIqcInspection detail(QmsCommonIqcInspectionIdParam qmsCommonIqcInspectionIdParam);

    /**
     * 获取qms-IQC检验详情
     *
     * @author zhangp
     * @date  2025/07/25 09:35
     **/
    QmsCommonIqcInspection queryEntity(String id);

}
