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
package vip.xiaonuo.flw.modular.seal.service;

import cn.hutool.core.lang.tree.Tree;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.flw.modular.seal.entity.FlwSeal;
import vip.xiaonuo.flw.modular.seal.param.FlwSealAddParam;
import vip.xiaonuo.flw.modular.seal.param.FlwSealEditParam;
import vip.xiaonuo.flw.modular.seal.param.FlwSealIdParam;
import vip.xiaonuo.flw.modular.seal.param.FlwSealPageParam;

import java.util.List;

/**
 * 印章管理Service接口
 *
 * @author yubaoshan
 * @date  2024/08/04 23:24
 **/
public interface FlwSealService extends IService<FlwSeal> {

    /**
     * 获取印章管理分页
     *
     * @author yubaoshan
     * @date  2024/08/04 23:24
     */
    Page<FlwSeal> page(FlwSealPageParam flwSealPageParam);

    /**
     * 添加印章管理
     *
     * @author yubaoshan
     * @date  2024/08/04 23:24
     */
    void add(FlwSealAddParam flwSealAddParam);

    /**
     * 编辑印章管理
     *
     * @author yubaoshan
     * @date  2024/08/04 23:24
     */
    void edit(FlwSealEditParam flwSealEditParam);

    /**
     * 删除印章管理
     *
     * @author yubaoshan
     * @date  2024/08/04 23:24
     */
    void delete(List<FlwSealIdParam> flwSealIdParamList);

    /**
     * 印章设为默认
     *
     * @author yubaoshan
     * @date  2024/08/04 23:24
     */
    void setAsDefault(FlwSealIdParam flwSealIdParam);

    /**
     * 获取印章管理详情
     *
     * @author yubaoshan
     * @date  2024/08/04 23:24
     */
    FlwSeal detail(FlwSealIdParam flwSealIdParam);

    /**
     * 获取印章管理详情
     *
     * @author yubaoshan
     * @date  2024/08/04 23:24
     **/
    FlwSeal queryEntity(String id);

    /**
     * 获取机构树
     *
     * @author yubaoshan
     * @date  2024/08/04 23:24
     **/
    List<Tree<String>> orgTreeSelector();
}
