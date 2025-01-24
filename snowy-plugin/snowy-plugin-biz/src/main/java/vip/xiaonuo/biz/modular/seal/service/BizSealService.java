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
package vip.xiaonuo.biz.modular.seal.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.biz.modular.seal.entity.BizSeal;
import vip.xiaonuo.biz.modular.seal.param.BizSealAddParam;
import vip.xiaonuo.biz.modular.seal.param.BizSealEditParam;
import vip.xiaonuo.biz.modular.seal.param.BizSealIdParam;
import vip.xiaonuo.biz.modular.seal.param.BizSealPageParam;

import java.util.List;

/**
 * 印章管理Service接口
 *
 * @author wsx
 * @date  2025/01/24 14:38
 **/
public interface BizSealService extends IService<BizSeal> {

    /**
     * 获取印章管理分页
     *
     * @author wsx
     * @date  2025/01/24 14:38
     */
    Page<BizSeal> page(BizSealPageParam bizSealPageParam);

    /**
     * 添加印章管理
     *
     * @author wsx
     * @date  2025/01/24 14:38
     */
    void add(BizSealAddParam bizSealAddParam);

    /**
     * 编辑印章管理
     *
     * @author wsx
     * @date  2025/01/24 14:38
     */
    void edit(BizSealEditParam bizSealEditParam);

    /**
     * 删除印章管理
     *
     * @author wsx
     * @date  2025/01/24 14:38
     */
    void delete(List<BizSealIdParam> bizSealIdParamList);

    /**
     * 获取印章管理详情
     *
     * @author wsx
     * @date  2025/01/24 14:38
     */
    BizSeal detail(BizSealIdParam bizSealIdParam);

    /**
     * 获取印章管理详情
     *
     * @author wsx
     * @date  2025/01/24 14:38
     **/
    BizSeal queryEntity(String id);

}
