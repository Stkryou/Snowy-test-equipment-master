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
package vip.xiaonuo.biz.modular.trainingscheme.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.biz.modular.trainingscheme.entity.BizTrainingScheme;
import vip.xiaonuo.biz.modular.trainingscheme.param.BizTrainingSchemeAddParam;
import vip.xiaonuo.biz.modular.trainingscheme.param.BizTrainingSchemeEditParam;
import vip.xiaonuo.biz.modular.trainingscheme.param.BizTrainingSchemeIdParam;
import vip.xiaonuo.biz.modular.trainingscheme.param.BizTrainingSchemePageParam;

import java.util.List;

/**
 * 培训计划Service接口
 *
 * @author wsx
 * @date  2025/08/28 17:44
 **/
public interface BizTrainingSchemeService extends IService<BizTrainingScheme> {

    /**
     * 获取培训计划分页
     *
     * @author wsx
     * @date  2025/08/28 17:44
     */
    Page<BizTrainingScheme> page(BizTrainingSchemePageParam bizTrainingSchemePageParam);

    /**
     * 添加培训计划
     *
     * @author wsx
     * @date  2025/08/28 17:44
     */
    void add(BizTrainingSchemeAddParam bizTrainingSchemeAddParam);

    /**
     * 编辑培训计划
     *
     * @author wsx
     * @date  2025/08/28 17:44
     */
    void edit(BizTrainingSchemeEditParam bizTrainingSchemeEditParam);

    /**
     * 删除培训计划
     *
     * @author wsx
     * @date  2025/08/28 17:44
     */
    void delete(List<BizTrainingSchemeIdParam> bizTrainingSchemeIdParamList);

    /**
     * 获取培训计划详情
     *
     * @author wsx
     * @date  2025/08/28 17:44
     */
    BizTrainingScheme detail(BizTrainingSchemeIdParam bizTrainingSchemeIdParam);

    /**
     * 获取培训计划详情
     *
     * @author wsx
     * @date  2025/08/28 17:44
     **/
    BizTrainingScheme queryEntity(String id);

}
