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

import cn.hutool.core.lang.tree.Tree;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.mes.modular.report.entity.MesReport;
import vip.xiaonuo.mes.modular.report.param.MesReportAddParam;
import vip.xiaonuo.mes.modular.report.param.MesReportEditParam;
import vip.xiaonuo.mes.modular.report.param.MesReportIdParam;
import vip.xiaonuo.mes.modular.report.param.MesReportPageParam;

import java.util.List;
import java.util.Map;

/**
 * 报表Service接口
 *
 * @author qf
 * @date  2025/03/06 22:03
 **/
public interface MesReportService extends IService<MesReport> {

    /**
     * 获取报表分页
     *
     * @author qf
     * @date  2025/03/06 22:03
     */
    Page<MesReport> page(MesReportPageParam mesReportPageParam);

    /**
     * 添加报表
     *
     * @author qf
     * @date  2025/03/06 22:03
     */
    void add(MesReportAddParam mesReportAddParam);

    /**
     * 编辑报表
     *
     * @author qf
     * @date  2025/03/06 22:03
     */
    void edit(MesReportEditParam mesReportEditParam);

    /**
     * 删除报表
     *
     * @author qf
     * @date  2025/03/06 22:03
     */
    void delete(List<MesReportIdParam> mesReportIdParamList);

    /**
     * 获取报表详情
     *
     * @author qf
     * @date  2025/03/06 22:03
     */
    Map<String, List<Map<String, Object>>> detail(MesReportIdParam mesReportIdParam);

    /**
     * 获取报表详情
     *
     * @author qf
     * @date  2025/03/06 22:03
     **/
    MesReport queryEntity(String id);


    /**
     * 根据分类ID获取报表列表
     *
     * @author qf
     * @date  2025/03/06 22:03
     */
    List<MesReport> getListByCategoryId(String CategoryId);

    /**
     * 配置报表
     *
     * @author qf
     * @date  2025/03/06 22:03
     */
    void updateContent(MesReportEditParam mesReportEditParam);
}
