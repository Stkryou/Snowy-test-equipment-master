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
package vip.xiaonuo.qms.modular.qmscommoniqcitem.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.qms.modular.qmscommoniqcitem.entity.QmsCommonIqcItem;
import vip.xiaonuo.qms.modular.qmscommoniqcitem.param.QmsCommonIqcItemAddParam;
import vip.xiaonuo.qms.modular.qmscommoniqcitem.param.QmsCommonIqcItemEditParam;
import vip.xiaonuo.qms.modular.qmscommoniqcitem.param.QmsCommonIqcItemIdParam;
import vip.xiaonuo.qms.modular.qmscommoniqcitem.param.QmsCommonIqcItemPageParam;

import java.util.List;

/**
 * qms-IQC质检明细Service接口
 *
 * @author zhangp
 * @date  2025/07/25 09:38
 **/
public interface QmsCommonIqcItemService extends IService<QmsCommonIqcItem> {

    /**
     * 获取qms-IQC质检明细分页
     *
     * @author zhangp
     * @date  2025/07/25 09:38
     */
    Page<QmsCommonIqcItem> page(QmsCommonIqcItemPageParam qmsCommonIqcItemPageParam);

    /**
     * 添加qms-IQC质检明细
     *
     * @author zhangp
     * @date  2025/07/25 09:38
     */
    void add(QmsCommonIqcItemAddParam qmsCommonIqcItemAddParam);

    /**
     * 编辑qms-IQC质检明细
     *
     * @author zhangp
     * @date  2025/07/25 09:38
     */
    void edit(QmsCommonIqcItemEditParam qmsCommonIqcItemEditParam);

    /**
     * 删除qms-IQC质检明细
     *
     * @author zhangp
     * @date  2025/07/25 09:38
     */
    void delete(List<QmsCommonIqcItemIdParam> qmsCommonIqcItemIdParamList);

    /**
     * 获取qms-IQC质检明细详情
     *
     * @author zhangp
     * @date  2025/07/25 09:38
     */
    QmsCommonIqcItem detail(QmsCommonIqcItemIdParam qmsCommonIqcItemIdParam);

    /**
     * 获取qms-IQC质检明细详情
     *
     * @author zhangp
     * @date  2025/07/25 09:38
     **/
    QmsCommonIqcItem queryEntity(String id);

}
