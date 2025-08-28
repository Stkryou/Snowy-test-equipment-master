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
package vip.xiaonuo.biz.modular.oacompany.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.biz.modular.oacompany.entity.BizOaCompany;
import vip.xiaonuo.biz.modular.oacompany.param.BizOaCompanyAddParam;
import vip.xiaonuo.biz.modular.oacompany.param.BizOaCompanyEditParam;
import vip.xiaonuo.biz.modular.oacompany.param.BizOaCompanyIdParam;
import vip.xiaonuo.biz.modular.oacompany.param.BizOaCompanyPageParam;

import java.util.List;

/**
 * 公司考勤配置Service接口
 *
 * @author wsx
 * @date  2025/08/28 10:46
 **/
public interface BizOaCompanyService extends IService<BizOaCompany> {

    /**
     * 获取公司考勤配置分页
     *
     * @author wsx
     * @date  2025/08/28 10:46
     */
    Page<BizOaCompany> page(BizOaCompanyPageParam bizOaCompanyPageParam);

    /**
     * 添加公司考勤配置
     *
     * @author wsx
     * @date  2025/08/28 10:46
     */
    void add(BizOaCompanyAddParam bizOaCompanyAddParam);

    /**
     * 编辑公司考勤配置
     *
     * @author wsx
     * @date  2025/08/28 10:46
     */
    void edit(BizOaCompanyEditParam bizOaCompanyEditParam);

    /**
     * 删除公司考勤配置
     *
     * @author wsx
     * @date  2025/08/28 10:46
     */
    void delete(List<BizOaCompanyIdParam> bizOaCompanyIdParamList);

    /**
     * 获取公司考勤配置详情
     *
     * @author wsx
     * @date  2025/08/28 10:46
     */
    BizOaCompany detail(BizOaCompanyIdParam bizOaCompanyIdParam);

    /**
     * 获取公司考勤配置详情
     *
     * @author wsx
     * @date  2025/08/28 10:46
     **/
    BizOaCompany queryEntity(String id);

}
