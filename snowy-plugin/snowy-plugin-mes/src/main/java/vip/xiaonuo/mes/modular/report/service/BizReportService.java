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
package vip.xiaonuo.mes.modular.report.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.mes.modular.report.entity.BizReport;
import vip.xiaonuo.mes.modular.report.param.BizReportAddParam;
import vip.xiaonuo.mes.modular.report.param.BizReportEditParam;
import vip.xiaonuo.mes.modular.report.param.BizReportIdParam;
import vip.xiaonuo.mes.modular.report.param.BizReportPageParam;

import java.util.List;

/**
 * 报表Service接口
 *
 * @author qf
 * @date  2025/03/06 21:53
 **/
public interface BizReportService extends IService<BizReport> {

    /**
     * 获取报表分页
     *
     * @author qf
     * @date  2025/03/06 21:53
     */
    Page<BizReport> page(BizReportPageParam bizReportPageParam);

    /**
     * 添加报表
     *
     * @author qf
     * @date  2025/03/06 21:53
     */
    void add(BizReportAddParam bizReportAddParam);

    /**
     * 编辑报表
     *
     * @author qf
     * @date  2025/03/06 21:53
     */
    void edit(BizReportEditParam bizReportEditParam);

    /**
     * 删除报表
     *
     * @author qf
     * @date  2025/03/06 21:53
     */
    void delete(List<BizReportIdParam> bizReportIdParamList);

    /**
     * 获取报表详情
     *
     * @author qf
     * @date  2025/03/06 21:53
     */
    BizReport detail(BizReportIdParam bizReportIdParam);

    /**
     * 获取报表详情
     *
     * @author qf
     * @date  2025/03/06 21:53
     **/
    BizReport queryEntity(String id);

}
