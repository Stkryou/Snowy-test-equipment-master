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
package vip.xiaonuo.biz.modular.certificate.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.biz.modular.certificate.entity.BizCertificate;
import vip.xiaonuo.biz.modular.certificate.param.BizCertificateAddParam;
import vip.xiaonuo.biz.modular.certificate.param.BizCertificateEditParam;
import vip.xiaonuo.biz.modular.certificate.param.BizCertificateIdParam;
import vip.xiaonuo.biz.modular.certificate.param.BizCertificatePageParam;

import java.util.List;

/**
 * 证件信息 Service接口
 *
 * @author yong
 * @date  2025/02/28 11:03
 **/
public interface BizCertificateService extends IService<BizCertificate> {

    /**
     * 获取证件信息 分页
     *
     * @author yong
     * @date  2025/02/28 11:03
     */
    Page<BizCertificate> page(BizCertificatePageParam bizCertificatePageParam);

    /**
     * 添加证件信息 
     *
     * @author yong
     * @date  2025/02/28 11:03
     */
    void add(BizCertificateAddParam bizCertificateAddParam);

    /**
     * 编辑证件信息 
     *
     * @author yong
     * @date  2025/02/28 11:03
     */
    void edit(BizCertificateEditParam bizCertificateEditParam);

    /**
     * 删除证件信息 
     *
     * @author yong
     * @date  2025/02/28 11:03
     */
    void delete(List<BizCertificateIdParam> bizCertificateIdParamList);

    /**
     * 获取证件信息 详情
     *
     * @author yong
     * @date  2025/02/28 11:03
     */
    BizCertificate detail(BizCertificateIdParam bizCertificateIdParam);

    /**
     * 获取证件信息 详情
     *
     * @author yong
     * @date  2025/02/28 11:03
     **/
    BizCertificate queryEntity(String id);

    /**
     * 获取证件信息列表
     *
     * @author yong
     * @date  2025/02/28 11:03
     */
    List<BizCertificate> list(BizCertificatePageParam bizCertificatePageParam);

}
