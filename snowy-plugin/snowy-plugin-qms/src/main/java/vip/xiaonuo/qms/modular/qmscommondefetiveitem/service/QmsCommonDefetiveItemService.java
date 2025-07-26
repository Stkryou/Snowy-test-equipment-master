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
package vip.xiaonuo.qms.modular.qmscommondefetiveitem.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.qms.modular.qmscommondefetiveitem.entity.QmsCommonDefetiveItem;
import vip.xiaonuo.qms.modular.qmscommondefetiveitem.param.QmsCommonDefetiveItemAddParam;
import vip.xiaonuo.qms.modular.qmscommondefetiveitem.param.QmsCommonDefetiveItemEditParam;
import vip.xiaonuo.qms.modular.qmscommondefetiveitem.param.QmsCommonDefetiveItemIdParam;
import vip.xiaonuo.qms.modular.qmscommondefetiveitem.param.QmsCommonDefetiveItemPageParam;

import java.util.List;

/**
 * qms首末检不良明细表Service接口
 *
 * @author zhangp
 * @date  2025/07/24 10:57
 **/
public interface QmsCommonDefetiveItemService extends IService<QmsCommonDefetiveItem> {

    /**
     * 获取qms首末检不良明细表分页
     *
     * @author zhangp
     * @date  2025/07/24 10:57
     */
    Page<QmsCommonDefetiveItem> page(QmsCommonDefetiveItemPageParam qmsCommonDefetiveItemPageParam);

    /**
     * 添加qms首末检不良明细表
     *
     * @author zhangp
     * @date  2025/07/24 10:57
     */
    void add(QmsCommonDefetiveItemAddParam qmsCommonDefetiveItemAddParam);

    /**
     * 编辑qms首末检不良明细表
     *
     * @author zhangp
     * @date  2025/07/24 10:57
     */
    void edit(QmsCommonDefetiveItemEditParam qmsCommonDefetiveItemEditParam);

    /**
     * 删除qms首末检不良明细表
     *
     * @author zhangp
     * @date  2025/07/24 10:57
     */
    void delete(List<QmsCommonDefetiveItemIdParam> qmsCommonDefetiveItemIdParamList);

    /**
     * 获取qms首末检不良明细表详情
     *
     * @author zhangp
     * @date  2025/07/24 10:57
     */
    QmsCommonDefetiveItem detail(QmsCommonDefetiveItemIdParam qmsCommonDefetiveItemIdParam);

    /**
     * 获取qms首末检不良明细表详情
     *
     * @author zhangp
     * @date  2025/07/24 10:57
     **/
    QmsCommonDefetiveItem queryEntity(String id);

}
