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
package vip.xiaonuo.qms.modular.qualityipqcmodel.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.qms.modular.qualityipqcmodel.entity.QualityIpqcModel;
import vip.xiaonuo.qms.modular.qualityipqcmodel.param.QualityIpqcModelAddParam;
import vip.xiaonuo.qms.modular.qualityipqcmodel.param.QualityIpqcModelEditParam;
import vip.xiaonuo.qms.modular.qualityipqcmodel.param.QualityIpqcModelIdParam;
import vip.xiaonuo.qms.modular.qualityipqcmodel.param.QualityIpqcModelPageParam;

import java.util.List;

/**
 * 质检IPQC模版表Service接口
 *
 * @author zhangp
 * @date  2025/05/23 16:14
 **/
public interface QualityIpqcModelService extends IService<QualityIpqcModel> {

    /**
     * 获取质检IPQC模版表分页
     *
     * @author zhangp
     * @date  2025/05/23 16:14
     */
    Page<QualityIpqcModel> page(QualityIpqcModelPageParam qualityIpqcModelPageParam);

    /**
     * 添加质检IPQC模版表
     *
     * @author zhangp
     * @date  2025/05/23 16:14
     */
    void add(QualityIpqcModelAddParam qualityIpqcModelAddParam);

    /**
     * 编辑质检IPQC模版表
     *
     * @author zhangp
     * @date  2025/05/23 16:14
     */
    void edit(QualityIpqcModelEditParam qualityIpqcModelEditParam);

    /**
     * 删除质检IPQC模版表
     *
     * @author zhangp
     * @date  2025/05/23 16:14
     */
    void delete(List<QualityIpqcModelIdParam> qualityIpqcModelIdParamList);

    /**
     * 获取质检IPQC模版表详情
     *
     * @author zhangp
     * @date  2025/05/23 16:14
     */
    QualityIpqcModel detail(QualityIpqcModelIdParam qualityIpqcModelIdParam);

    /**
     * 获取质检IPQC模版表详情
     *
     * @author zhangp
     * @date  2025/05/23 16:14
     **/
    QualityIpqcModel queryEntity(String id);

    /**
     * 获取model列表
     */
    List<QualityIpqcModel> getModelList();

    List<QualityIpqcModel> getModesByIdList(List<String> modelIds);
}
