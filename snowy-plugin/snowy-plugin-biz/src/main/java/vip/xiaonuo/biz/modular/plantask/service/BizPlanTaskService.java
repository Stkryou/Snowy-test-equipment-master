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
package vip.xiaonuo.biz.modular.plantask.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.biz.modular.plantask.entity.BizPlanTask;
import vip.xiaonuo.biz.modular.plantask.param.BizPlanTaskAddParam;
import vip.xiaonuo.biz.modular.plantask.param.BizPlanTaskEditParam;
import vip.xiaonuo.biz.modular.plantask.param.BizPlanTaskIdParam;
import vip.xiaonuo.biz.modular.plantask.param.BizPlanTaskPageParam;
import vip.xiaonuo.biz.modular.plantask.vo.BizPlanTaskSummaryVO;

import java.util.List;

/**
 * 计划任务Service接口
 *
 * @author wsx
 * @date  2025/02/12 16:45
 **/
public interface BizPlanTaskService extends IService<BizPlanTask> {

    /**
     * 获取计划任务分页
     *
     * @author wsx
     * @date  2025/02/12 16:45
     */
    Page<BizPlanTask> page(BizPlanTaskPageParam bizPlanTaskPageParam);

    /**
     * 添加计划任务
     *
     * @author wsx
     * @date  2025/02/12 16:45
     */
    void add(BizPlanTaskAddParam bizPlanTaskAddParam);

    /**
     * 编辑计划任务
     *
     * @author wsx
     * @date  2025/02/12 16:45
     */
    void edit(BizPlanTaskEditParam bizPlanTaskEditParam);

    /**
     * 删除计划任务
     *
     * @author wsx
     * @date  2025/02/12 16:45
     */
    void delete(List<BizPlanTaskIdParam> bizPlanTaskIdParamList);

    /**
     * 获取计划任务详情
     *
     * @author wsx
     * @date  2025/02/12 16:45
     */
    BizPlanTask detail(BizPlanTaskIdParam bizPlanTaskIdParam);

    /**
     * 获取计划任务详情
     *
     * @author wsx
     * @date  2025/02/12 16:45
     **/
    BizPlanTask queryEntity(String id);

    Page<BizPlanTask> currentUserPage(BizPlanTaskPageParam bizPlanTaskPageParam);

    /**
     * 获取计划任务汇总
     *
     * @author yong
     * @date  2025/02/16 15:55
     */
    Page<BizPlanTaskSummaryVO> getPlanTaskSummary(BizPlanTaskPageParam bizPlanTaskPageParam);
}
