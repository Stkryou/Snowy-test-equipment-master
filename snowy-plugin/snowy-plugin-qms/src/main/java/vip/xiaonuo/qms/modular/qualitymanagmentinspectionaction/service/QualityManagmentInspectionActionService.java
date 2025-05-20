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
package vip.xiaonuo.qms.modular.qualitymanagmentinspectionaction.service;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.servlet.http.HttpServletResponse;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.qms.modular.qualitymanagmentinspectionaction.entity.QualityManagmentInspectionAction;
import vip.xiaonuo.qms.modular.qualitymanagmentinspectionaction.param.QualityManagmentInspectionActionAddParam;
import vip.xiaonuo.qms.modular.qualitymanagmentinspectionaction.param.QualityManagmentInspectionActionEditParam;
import vip.xiaonuo.qms.modular.qualitymanagmentinspectionaction.param.QualityManagmentInspectionActionIdParam;
import vip.xiaonuo.qms.modular.qualitymanagmentinspectionaction.param.QualityManagmentInspectionActionPageParam;

import java.net.http.HttpResponse;
import java.util.List;

/**
 * 质检任务清单Service接口
 *
 * @author zhangp
 * @date  2025/04/15 11:13
 **/
public interface QualityManagmentInspectionActionService extends IService<QualityManagmentInspectionAction> {

    /**
     * 获取质检任务清单分页
     *
     * @author zhangp
     * @date  2025/04/15 11:13
     */
    Page<QualityManagmentInspectionAction> page(QualityManagmentInspectionActionPageParam qualityManagmentInspectionActionPageParam);

    /**
     * 添加质检任务清单
     *
     * @author zhangp
     * @date  2025/04/15 11:13
     */
    void add(QualityManagmentInspectionActionAddParam qualityManagmentInspectionActionAddParam);

    /**
     * 编辑质检任务清单
     *
     * @author zhangp
     * @date  2025/04/15 11:13
     */
    void edit(QualityManagmentInspectionActionEditParam qualityManagmentInspectionActionEditParam);

    /**
     * 删除质检任务清单
     *
     * @author zhangp
     * @date  2025/04/15 11:13
     */
    void delete(List<QualityManagmentInspectionActionIdParam> qualityManagmentInspectionActionIdParamList);

    /**
     * 获取质检任务清单详情
     *
     * @author zhangp
     * @date  2025/04/15 11:13
     */
    QualityManagmentInspectionAction detail(QualityManagmentInspectionActionIdParam qualityManagmentInspectionActionIdParam);

    /**
     * 获取质检任务清单详情
     *
     * @author zhangp
     * @date  2025/04/15 11:13
     **/
    QualityManagmentInspectionAction queryEntity(String id);

    /**
     * 生成质检任务清单及明细
     */
    CommonResult<String> generateTask(JSONObject params);

    /**
     * 质检结果台账导出
     */
    void export(QualityManagmentInspectionAction action, HttpServletResponse response);

}
