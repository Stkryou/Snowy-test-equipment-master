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
package vip.xiaonuo.qms.modular.qmscommonprocessinspection.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.qms.modular.qmscommonprocessinspection.entity.QmsCommonProcessInspection;
import vip.xiaonuo.qms.modular.qmscommonprocessinspection.param.QmsCommonProcessInspectionAddParam;
import vip.xiaonuo.qms.modular.qmscommonprocessinspection.param.QmsCommonProcessInspectionEditParam;
import vip.xiaonuo.qms.modular.qmscommonprocessinspection.param.QmsCommonProcessInspectionIdParam;
import vip.xiaonuo.qms.modular.qmscommonprocessinspection.param.QmsCommonProcessInspectionPageParam;

import java.util.List;

/**
 * qms过程巡检Service接口
 *
 * @author zhangp
 * @date  2025/07/24 10:58
 **/
public interface QmsCommonProcessInspectionService extends IService<QmsCommonProcessInspection> {

    /**
     * 获取qms过程巡检分页
     *
     * @author zhangp
     * @date  2025/07/24 10:58
     */
    Page<QmsCommonProcessInspection> page(QmsCommonProcessInspectionPageParam qmsCommonProcessInspectionPageParam);

    /**
     * 添加qms过程巡检
     *
     * @author zhangp
     * @date  2025/07/24 10:58
     */
    void add(QmsCommonProcessInspectionAddParam qmsCommonProcessInspectionAddParam);

    /**
     * 编辑qms过程巡检
     *
     * @author zhangp
     * @date  2025/07/24 10:58
     */
    void edit(QmsCommonProcessInspectionEditParam qmsCommonProcessInspectionEditParam);

    /**
     * 删除qms过程巡检
     *
     * @author zhangp
     * @date  2025/07/24 10:58
     */
    void delete(List<QmsCommonProcessInspectionIdParam> qmsCommonProcessInspectionIdParamList);

    /**
     * 获取qms过程巡检详情
     *
     * @author zhangp
     * @date  2025/07/24 10:58
     */
    QmsCommonProcessInspection detail(QmsCommonProcessInspectionIdParam qmsCommonProcessInspectionIdParam);

    /**
     * 获取qms过程巡检详情
     *
     * @author zhangp
     * @date  2025/07/24 10:58
     **/
    QmsCommonProcessInspection queryEntity(String id);

}
