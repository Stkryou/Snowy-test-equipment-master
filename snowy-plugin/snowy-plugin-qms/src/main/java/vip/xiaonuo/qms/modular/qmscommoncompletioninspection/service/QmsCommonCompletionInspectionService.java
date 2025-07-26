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
package vip.xiaonuo.qms.modular.qmscommoncompletioninspection.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.qms.modular.qmscommoncompletioninspection.entity.QmsCommonCompletionInspection;
import vip.xiaonuo.qms.modular.qmscommoncompletioninspection.param.QmsCommonCompletionInspectionAddParam;
import vip.xiaonuo.qms.modular.qmscommoncompletioninspection.param.QmsCommonCompletionInspectionEditParam;
import vip.xiaonuo.qms.modular.qmscommoncompletioninspection.param.QmsCommonCompletionInspectionIdParam;
import vip.xiaonuo.qms.modular.qmscommoncompletioninspection.param.QmsCommonCompletionInspectionPageParam;

import java.util.List;

/**
 * qms完工检验表Service接口
 *
 * @author zhangp
 * @date  2025/07/24 11:00
 **/
public interface QmsCommonCompletionInspectionService extends IService<QmsCommonCompletionInspection> {

    /**
     * 获取qms完工检验表分页
     *
     * @author zhangp
     * @date  2025/07/24 11:00
     */
    Page<QmsCommonCompletionInspection> page(QmsCommonCompletionInspectionPageParam qmsCommonCompletionInspectionPageParam);

    /**
     * 添加qms完工检验表
     *
     * @author zhangp
     * @date  2025/07/24 11:00
     */
    void add(QmsCommonCompletionInspectionAddParam qmsCommonCompletionInspectionAddParam);

    /**
     * 编辑qms完工检验表
     *
     * @author zhangp
     * @date  2025/07/24 11:00
     */
    void edit(QmsCommonCompletionInspectionEditParam qmsCommonCompletionInspectionEditParam);

    /**
     * 删除qms完工检验表
     *
     * @author zhangp
     * @date  2025/07/24 11:00
     */
    void delete(List<QmsCommonCompletionInspectionIdParam> qmsCommonCompletionInspectionIdParamList);

    /**
     * 获取qms完工检验表详情
     *
     * @author zhangp
     * @date  2025/07/24 11:00
     */
    QmsCommonCompletionInspection detail(QmsCommonCompletionInspectionIdParam qmsCommonCompletionInspectionIdParam);

    /**
     * 获取qms完工检验表详情
     *
     * @author zhangp
     * @date  2025/07/24 11:00
     **/
    QmsCommonCompletionInspection queryEntity(String id);

}
