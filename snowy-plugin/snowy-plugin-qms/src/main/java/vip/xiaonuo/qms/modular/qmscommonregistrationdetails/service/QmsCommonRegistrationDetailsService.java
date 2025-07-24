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
package vip.xiaonuo.qms.modular.qmscommonregistrationdetails.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.qms.modular.qmscommonregistrationdetails.entity.QmsCommonRegistrationDetails;
import vip.xiaonuo.qms.modular.qmscommonregistrationdetails.param.QmsCommonRegistrationDetailsAddParam;
import vip.xiaonuo.qms.modular.qmscommonregistrationdetails.param.QmsCommonRegistrationDetailsEditParam;
import vip.xiaonuo.qms.modular.qmscommonregistrationdetails.param.QmsCommonRegistrationDetailsIdParam;
import vip.xiaonuo.qms.modular.qmscommonregistrationdetails.param.QmsCommonRegistrationDetailsPageParam;

import java.util.List;

/**
 * qms检验登记明细表Service接口
 *
 * @author zhangp
 * @date  2025/07/24 11:01
 **/
public interface QmsCommonRegistrationDetailsService extends IService<QmsCommonRegistrationDetails> {

    /**
     * 获取qms检验登记明细表分页
     *
     * @author zhangp
     * @date  2025/07/24 11:01
     */
    Page<QmsCommonRegistrationDetails> page(QmsCommonRegistrationDetailsPageParam qmsCommonRegistrationDetailsPageParam);

    /**
     * 添加qms检验登记明细表
     *
     * @author zhangp
     * @date  2025/07/24 11:01
     */
    void add(QmsCommonRegistrationDetailsAddParam qmsCommonRegistrationDetailsAddParam);

    /**
     * 编辑qms检验登记明细表
     *
     * @author zhangp
     * @date  2025/07/24 11:01
     */
    void edit(QmsCommonRegistrationDetailsEditParam qmsCommonRegistrationDetailsEditParam);

    /**
     * 删除qms检验登记明细表
     *
     * @author zhangp
     * @date  2025/07/24 11:01
     */
    void delete(List<QmsCommonRegistrationDetailsIdParam> qmsCommonRegistrationDetailsIdParamList);

    /**
     * 获取qms检验登记明细表详情
     *
     * @author zhangp
     * @date  2025/07/24 11:01
     */
    QmsCommonRegistrationDetails detail(QmsCommonRegistrationDetailsIdParam qmsCommonRegistrationDetailsIdParam);

    /**
     * 获取qms检验登记明细表详情
     *
     * @author zhangp
     * @date  2025/07/24 11:01
     **/
    QmsCommonRegistrationDetails queryEntity(String id);

}
