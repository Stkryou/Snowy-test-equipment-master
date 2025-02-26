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
package vip.xiaonuo.crm.modular.clue.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.crm.modular.clue.entity.BizClue;
import vip.xiaonuo.crm.modular.clue.param.BizClueAddParam;
import vip.xiaonuo.crm.modular.clue.param.BizClueEditParam;
import vip.xiaonuo.crm.modular.clue.param.BizClueIdParam;
import vip.xiaonuo.crm.modular.clue.param.BizCluePageParam;

import java.util.List;

/**
 * 客户线索管理Service接口
 *
 * @author yjy
 * @date  2025/02/21 17:16
 **/
public interface BizClueService extends IService<BizClue> {

    /**
     * 获取客户线索管理分页
     *
     * @author yjy
     * @date  2025/02/21 17:16
     */
    Page<BizClue> page(BizCluePageParam bizCluePageParam);

    /**
     * 添加客户线索管理
     *
     * @author yjy
     * @date  2025/02/21 17:16
     */
    void add(BizClueAddParam bizClueAddParam);

    /**
     * 编辑客户线索管理
     *
     * @author yjy
     * @date  2025/02/21 17:16
     */
    void edit(BizClueEditParam bizClueEditParam);

    /**
     * 删除客户线索管理
     *
     * @author yjy
     * @date  2025/02/21 17:16
     */
    void delete(List<BizClueIdParam> bizClueIdParamList);

    /**
     * 获取客户线索管理详情
     *
     * @author yjy
     * @date  2025/02/21 17:16
     */
    BizClue detail(BizClueIdParam bizClueIdParam);

    /**
     * 获取客户线索管理详情
     *
     * @author yjy
     * @date  2025/02/21 17:16
     **/
    BizClue queryEntity(String id);

    void convertCustomer(List<BizClueIdParam> bizClueIdParam);
}
