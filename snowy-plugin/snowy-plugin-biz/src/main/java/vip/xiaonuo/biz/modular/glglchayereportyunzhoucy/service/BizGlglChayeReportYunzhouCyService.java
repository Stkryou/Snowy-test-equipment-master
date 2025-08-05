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
package vip.xiaonuo.biz.modular.glglchayereportyunzhoucy.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.servlet.http.HttpServletResponse;
import vip.xiaonuo.biz.modular.glglchayereportyunzhoucy.entity.BizGlglChayeReportYunzhouCy;
import vip.xiaonuo.biz.modular.glglchayereportyunzhoucy.param.BizGlglChayeReportYunzhouCyAddParam;
import vip.xiaonuo.biz.modular.glglchayereportyunzhoucy.param.BizGlglChayeReportYunzhouCyEditParam;
import vip.xiaonuo.biz.modular.glglchayereportyunzhoucy.param.BizGlglChayeReportYunzhouCyIdParam;
import vip.xiaonuo.biz.modular.glglchayereportyunzhoucy.param.BizGlglChayeReportYunzhouCyPageParam;


import java.io.IOException;
import java.util.List;

/**
 * 质量管理-云州茶业检验报告Service接口
 *
 * @author gouyu
 * @date  2025/07/28 17:30
 **/
public interface BizGlglChayeReportYunzhouCyService extends IService<BizGlglChayeReportYunzhouCy> {

    /**
     * 获取质量管理-云州茶业检验报告分页
     *
     * @author gouyu
     * @date  2025/07/28 17:30
     */
    Page<BizGlglChayeReportYunzhouCy> page(BizGlglChayeReportYunzhouCyPageParam bizGlglChayeReportYunzhouCyPageParam);

    /**
     * 添加质量管理-云州茶业检验报告
     *
     * @author gouyu
     * @date  2025/07/28 17:30
     */
    void add(BizGlglChayeReportYunzhouCyAddParam bizGlglChayeReportYunzhouCyAddParam);

    /**
     * 编辑质量管理-云州茶业检验报告
     *
     * @author gouyu
     * @date  2025/07/28 17:30
     */
    void edit(BizGlglChayeReportYunzhouCyEditParam bizGlglChayeReportYunzhouCyEditParam);

    /**
     * 删除质量管理-云州茶业检验报告
     *
     * @author gouyu
     * @date  2025/07/28 17:30
     */
    void delete(List<BizGlglChayeReportYunzhouCyIdParam> bizGlglChayeReportYunzhouCyIdParamList);

    /**
     * 获取质量管理-云州茶业检验报告详情
     *
     * @author gouyu
     * @date  2025/07/28 17:30
     */
    BizGlglChayeReportYunzhouCy detail(BizGlglChayeReportYunzhouCyIdParam bizGlglChayeReportYunzhouCyIdParam);

    /**
     * 获取质量管理-云州茶业检验报告详情
     *
     * @author gouyu
     * @date  2025/07/28 17:30
     **/
    BizGlglChayeReportYunzhouCy queryEntity(String id);

    void exportPdf(BizGlglChayeReportYunzhouCyIdParam idParam, HttpServletResponse response) throws IOException;
}
