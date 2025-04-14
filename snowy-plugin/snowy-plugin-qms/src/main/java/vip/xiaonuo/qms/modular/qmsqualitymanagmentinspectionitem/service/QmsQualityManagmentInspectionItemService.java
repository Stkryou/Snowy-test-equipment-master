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
package vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.service;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.entity.QmsQualityManagementInspectionDefModel;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.entity.QmsQualityManagmentInspectionItem;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.param.QmsQualityManagmentInspectionItemAddParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.param.QmsQualityManagmentInspectionItemEditParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.param.QmsQualityManagmentInspectionItemIdParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.param.QmsQualityManagmentInspectionItemPageParam;

import java.util.List;

/**
 * 质检明细小项表Service接口
 *
 * @author zhangp
 * @date  2025/03/25 14:03
 **/
public interface QmsQualityManagmentInspectionItemService extends IService<QmsQualityManagmentInspectionItem> {

    /**
     * 获取质检明细小项表分页
     *
     * @author zhangp
     * @date  2025/03/25 14:03
     */
    Page<QmsQualityManagmentInspectionItem> page(QmsQualityManagmentInspectionItemPageParam qmsQualityManagmentInspectionItemPageParam);

    /**
     * 添加质检明细小项表
     *
     * @author zhangp
     * @date  2025/03/25 14:03
     */
    void add(QmsQualityManagmentInspectionItemAddParam qmsQualityManagmentInspectionItemAddParam);

    /**
     * 编辑质检明细小项表
     *
     * @author zhangp
     * @date  2025/03/25 14:03
     */
    void edit(QmsQualityManagmentInspectionItemEditParam qualityManagmentInspectionItemEditParam);

    /**
     * 删除质检明细小项表
     *
     * @author zhangp
     * @date  2025/03/25 14:03
     */
    void delete(List<QmsQualityManagmentInspectionItemIdParam> qmsQualityManagmentInspectionItemIdParamList);

    /**
     * 获取质检明细小项表详情
     *
     * @author zhangp
     * @date  2025/03/25 14:03
     */
    QmsQualityManagmentInspectionItem detail(QmsQualityManagmentInspectionItemIdParam qmsQualityManagmentInspectionItemIdParam);

    /**
     * 获取质检明细小项表详情
     *
     * @author zhangp
     * @date  2025/03/25 14:03
     **/
    QmsQualityManagmentInspectionItem queryEntity(String id);

    /**
     * 模板导入
     */
    JSONObject parseQmsItemModel(QmsQualityManagmentInspectionItemAddParam param, int i, QmsQualityManagementInspectionDefModel qmsModel);

    List<QmsQualityManagmentInspectionItem> getList(Wrapper<QmsQualityManagmentInspectionItem> queryWrapper);

    JSONObject duplicateImport(MultipartFile file, String modelId);

}
