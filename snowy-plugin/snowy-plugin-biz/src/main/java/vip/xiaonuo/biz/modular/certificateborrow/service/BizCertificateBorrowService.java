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
package vip.xiaonuo.biz.modular.certificateborrow.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.biz.modular.certificateborrow.entity.BizCertificateBorrow;
import vip.xiaonuo.biz.modular.certificateborrow.param.BizCertificateBorrowAddParam;
import vip.xiaonuo.biz.modular.certificateborrow.param.BizCertificateBorrowEditParam;
import vip.xiaonuo.biz.modular.certificateborrow.param.BizCertificateBorrowIdParam;
import vip.xiaonuo.biz.modular.certificateborrow.param.BizCertificateBorrowPageParam;

import java.util.List;

/**
 * 证书借用Service接口
 *
 * @author yong
 * @date  2025/02/28 11:36
 **/
public interface BizCertificateBorrowService extends IService<BizCertificateBorrow> {

    /**
     * 获取证书借用分页
     *
     * @author yong
     * @date  2025/02/28 11:36
     */
    Page<BizCertificateBorrow> page(BizCertificateBorrowPageParam bizCertificateBorrowPageParam);

    /**
     * 添加证书借用
     *
     * @author yong
     * @date  2025/02/28 11:36
     */
    void add(BizCertificateBorrowAddParam bizCertificateBorrowAddParam);

    /**
     * 编辑证书借用
     *
     * @author yong
     * @date  2025/02/28 11:36
     */
    void edit(BizCertificateBorrowEditParam bizCertificateBorrowEditParam);

    /**
     * 删除证书借用
     *
     * @author yong
     * @date  2025/02/28 11:36
     */
    void delete(List<BizCertificateBorrowIdParam> bizCertificateBorrowIdParamList);

    /**
     * 获取证书借用详情
     *
     * @author yong
     * @date  2025/02/28 11:36
     */
    BizCertificateBorrow detail(BizCertificateBorrowIdParam bizCertificateBorrowIdParam);

    /**
     * 获取证书借用详情
     *
     * @author yong
     * @date  2025/02/28 11:36
     **/
    BizCertificateBorrow queryEntity(String id);

}
