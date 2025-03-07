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
package vip.xiaonuo.mes.modular.reportparm.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.mes.modular.reportparm.entity.MesReportParm;
import vip.xiaonuo.mes.modular.reportparm.param.MesReportParmAddParam;
import vip.xiaonuo.mes.modular.reportparm.param.MesReportParmEditParam;
import vip.xiaonuo.mes.modular.reportparm.param.MesReportParmIdParam;
import vip.xiaonuo.mes.modular.reportparm.param.MesReportParmPageParam;

import java.util.List;

/**
 * 报表参数表Service接口
 *
 * @author yong
 * @date  2025/03/07 16:11
 **/
public interface MesReportParmService extends IService<MesReportParm> {

    /**
     * 获取报表参数表分页
     *
     * @author yong
     * @date  2025/03/07 16:11
     */
    Page<MesReportParm> page(MesReportParmPageParam mesReportParmPageParam);

    /**
     * 添加报表参数表
     *
     * @author yong
     * @date  2025/03/07 16:11
     */
    void add(MesReportParmAddParam mesReportParmAddParam);

    /**
     * 编辑报表参数表
     *
     * @author yong
     * @date  2025/03/07 16:11
     */
    void edit(MesReportParmEditParam mesReportParmEditParam);

    /**
     * 删除报表参数表
     *
     * @author yong
     * @date  2025/03/07 16:11
     */
    void delete(List<MesReportParmIdParam> mesReportParmIdParamList);

    /**
     * 获取报表参数表详情
     *
     * @author yong
     * @date  2025/03/07 16:11
     */
    MesReportParm detail(MesReportParmIdParam mesReportParmIdParam);

    /**
     * 获取报表参数表详情
     *
     * @author yong
     * @date  2025/03/07 16:11
     **/
    MesReportParm queryEntity(String id);

}
