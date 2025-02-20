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
package vip.xiaonuo.biz.modular.worklog.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.biz.modular.worklog.entity.BizWorkLog;
import vip.xiaonuo.biz.modular.worklog.param.BizWorkLogAddParam;
import vip.xiaonuo.biz.modular.worklog.param.BizWorkLogEditParam;
import vip.xiaonuo.biz.modular.worklog.param.BizWorkLogIdParam;
import vip.xiaonuo.biz.modular.worklog.param.BizWorkLogPageParam;
import vip.xiaonuo.biz.modular.worklog.vo.BizWorkLogSummaryVO;

import java.util.List;

/**
 * 工作日志Service接口
 *
 * @author wsx
 * @date  2025/02/13 11:31
 **/
public interface BizWorkLogService extends IService<BizWorkLog> {

    /**
     * 获取工作日志分页
     *
     * @author wsx
     * @date  2025/02/13 11:31
     */
    Page<BizWorkLog> page(BizWorkLogPageParam bizWorkLogPageParam);

    /**
     * 添加工作日志
     *
     * @author wsx
     * @date  2025/02/13 11:31
     */
    void add(List<BizWorkLogAddParam> bizWorkLogAddParams);

    /**
     * 编辑工作日志
     *
     * @author wsx
     * @date  2025/02/13 11:31
     */
    void edit(List<BizWorkLogEditParam> bizWorkLogEditParam);

    /**
     * 删除工作日志
     *
     * @author wsx
     * @date  2025/02/13 11:31
     */
    void delete(List<BizWorkLogIdParam> bizWorkLogIdParamList);

    /**
     * 获取工作日志详情
     *
     * @author wsx
     * @date  2025/02/13 11:31
     */
    BizWorkLog detail(BizWorkLogIdParam bizWorkLogIdParam);

    /**
     * 获取工作日志详情
     *
     * @author wsx
     * @date  2025/02/13 11:31
     **/
    BizWorkLog queryEntity(String id);

    /**
     * 获取工作日志汇总
     *
     * @author yong
     * @date  2025/02/16 15:57
     **/
    Page<BizWorkLogSummaryVO> getWorkLogSummary(BizWorkLogPageParam bizWorkLogPageParam);
}
