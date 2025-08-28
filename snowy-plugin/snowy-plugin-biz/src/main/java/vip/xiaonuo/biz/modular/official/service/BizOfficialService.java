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
package vip.xiaonuo.biz.modular.official.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.biz.modular.official.entity.BizOfficial;
import vip.xiaonuo.biz.modular.official.param.BizOfficialAddParam;
import vip.xiaonuo.biz.modular.official.param.BizOfficialEditParam;
import vip.xiaonuo.biz.modular.official.param.BizOfficialIdParam;
import vip.xiaonuo.biz.modular.official.param.BizOfficialPageParam;

import java.util.List;

/**
 * 发文管理Service接口
 *
 * @author anran
 * @date  2025/08/27 15:20
 **/
public interface BizOfficialService extends IService<BizOfficial> {

    /**
     * 获取发文管理分页
     *
     * @author anran
     * @date  2025/08/27 15:20
     */
    Page<BizOfficial> page(BizOfficialPageParam bizOfficialPageParam);

    /**
     * 添加发文管理
     *
     * @author anran
     * @date  2025/08/27 15:20
     */
    void add(BizOfficialAddParam bizOfficialAddParam);

    /**
     * 编辑发文管理
     *
     * @author anran
     * @date  2025/08/27 15:20
     */
    void edit(BizOfficialEditParam bizOfficialEditParam);

    /**
     * 删除发文管理
     *
     * @author anran
     * @date  2025/08/27 15:20
     */
    void delete(List<BizOfficialIdParam> bizOfficialIdParamList);

    /**
     * 获取发文管理详情
     *
     * @author anran
     * @date  2025/08/27 15:20
     */
    BizOfficial detail(BizOfficialIdParam bizOfficialIdParam);

    /**
     * 获取发文管理详情
     *
     * @author anran
     * @date  2025/08/27 15:20
     **/
    BizOfficial queryEntity(String id);

}
