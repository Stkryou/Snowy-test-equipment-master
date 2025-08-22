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
package vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.service;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.entity.QmsQualityManagementInspectionDefModel;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.param.QmsQualityManagmentInspectionItemAddParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.entity.QmsQualityManagmentInspectionProductOrder;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.param.QmsQualityManagmentInspectionProductOrderAddParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.param.QmsQualityManagmentInspectionProductOrderEditParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.param.QmsQualityManagmentInspectionProductOrderIdParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.param.QmsQualityManagmentInspectionProductOrderPageParam;

import java.io.IOException;
import java.util.List;

/**
 * 质检产品工单Service接口
 *
 * @author zhangp
 * @date  2025/03/26 14:35
 **/
public interface QmsQualityManagmentInspectionProductOrderService extends IService<QmsQualityManagmentInspectionProductOrder> {

    /**
     * 获取质检产品工单分页
     *
     * @author zhangp
     * @date  2025/03/26 14:35
     */
    Page<QmsQualityManagmentInspectionProductOrder> page(QmsQualityManagmentInspectionProductOrderPageParam qmsQualityManagmentInspectionProductOrderPageParam);

    /**
     * 添加质检产品工单
     *
     * @author zhangp
     * @date  2025/03/26 14:35
     */
    void add(QmsQualityManagmentInspectionProductOrderAddParam qmsQualityManagmentInspectionProductOrderAddParam);

    /**
     * 编辑质检产品工单
     *
     * @author zhangp
     * @date  2025/03/26 14:35
     */
    void edit(QmsQualityManagmentInspectionProductOrderEditParam qmsQualityManagmentInspectionProductOrderEditParam);

    /**
     * 删除质检产品工单
     *
     * @author zhangp
     * @date  2025/03/26 14:35
     */
    void delete(List<QmsQualityManagmentInspectionProductOrderIdParam> qmsQualityManagmentInspectionProductOrderIdParamList);

    /**
     * 获取质检产品工单详情
     *
     * @author zhangp
     * @date  2025/03/26 14:35
     */
    QmsQualityManagmentInspectionProductOrder detail(QmsQualityManagmentInspectionProductOrderIdParam qmsQualityManagmentInspectionProductOrderIdParam);

    /**
     * 获取质检产品工单详情
     *
     * @author zhangp
     * @date  2025/03/26 14:35
     **/
    QmsQualityManagmentInspectionProductOrder queryEntity(String id);

    JSONObject parseDefModel(MultipartFile file);

    /**
     * 导入模板
     *
     * @author anran
     *
     **/
    void getQmsModTemplate(HttpServletResponse response) throws IOException;

    //更新生产任务ModelId
    void updateModeId();

}
