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
package vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.service;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.entity.QmsQualityManagementInspectionDefModel;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.param.QmsQualityManagementInspectionDefModelAddParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.param.QmsQualityManagementInspectionDefModelEditParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.param.QmsQualityManagementInspectionDefModelIdParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.param.QmsQualityManagementInspectionDefModelPageParam;

import java.io.IOException;
import java.net.http.HttpResponse;
import java.util.List;

/**
 * 质量管理_质检定义_模版Service接口
 *
 * @author liyp
 * @date  2025/03/25 09:46
 **/
public interface QmsQualityManagementInspectionDefModelService extends IService<QmsQualityManagementInspectionDefModel> {

    /**
     * 获取质量管理_质检定义_模版分页
     *
     * @author liyp
     * @date  2025/03/25 09:46
     */
    Page<QmsQualityManagementInspectionDefModel> page(QmsQualityManagementInspectionDefModelPageParam qmsQualityManagementInspectionDefModelPageParam);

    /**
     * 添加质量管理_质检定义_模版
     *
     * @author liyp
     * @date  2025/03/25 09:46
     */
    void add(QmsQualityManagementInspectionDefModelAddParam qmsQualityManagementInspectionDefModelAddParam);

    /**
     * 编辑质量管理_质检定义_模版
     *
     * @author liyp
     * @date  2025/03/25 09:46
     */
    void edit(QmsQualityManagementInspectionDefModelEditParam qmsQualityManagementInspectionDefModelEditParam);

    /**
     * 删除质量管理_质检定义_模版
     *
     * @author liyp
     * @date  2025/03/25 09:46
     */
    void delete(List<QmsQualityManagementInspectionDefModelIdParam> qmsQualityManagementInspectionDefModelIdParamList);

    /**
     * 获取质量管理_质检定义_模版详情
     *
     * @author liyp
     * @date  2025/03/25 09:46
     */
    QmsQualityManagementInspectionDefModel detail(QmsQualityManagementInspectionDefModelIdParam qmsQualityManagementInspectionDefModelIdParam);

    /**
     * 获取质量管理_质检定义_模版详情
     *
     * @author liyp
     * @date  2025/03/25 09:46
     **/
    QmsQualityManagementInspectionDefModel queryEntity(String id);

    JSONObject parseDefModel(MultipartFile file);

    /**
     * 获取模板
     * @param response
     */
    void getQmsModTemplate(HttpServletResponse response) throws IOException;

    /**
     * 导出模版
     * @param ids
     * @param response
     */
    void exportModel(String[] ids, HttpServletResponse response) throws IOException;
}
