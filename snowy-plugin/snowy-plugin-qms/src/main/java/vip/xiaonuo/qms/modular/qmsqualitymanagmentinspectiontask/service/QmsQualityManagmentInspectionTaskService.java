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
package vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.service;

import cn.hutool.json.JSON;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import org.apache.ibatis.annotations.Param;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.entity.QmsQualityManagmentInspectionItem;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.entity.QmsQualityManagmentInspectionProductOrder;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.entity.QmsQualityManagmentInspectionTask;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.param.QmsQualityManagmentInspectionTaskAddParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.param.QmsQualityManagmentInspectionTaskEditParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.param.QmsQualityManagmentInspectionTaskIdParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.param.QmsQualityManagmentInspectionTaskPageParam;

import java.util.List;

/**
 * 质量管理_任务执行_模块管理Service接口
 *
 * @author zhangp
 * @date  2025/03/26 14:51
 **/
public interface QmsQualityManagmentInspectionTaskService extends IService<QmsQualityManagmentInspectionTask> {

    /**
     * 获取质量管理_任务执行_模块管理分页
     *
     * @author zhangp
     * @date  2025/03/26 14:51
     */
    Page<QmsQualityManagmentInspectionTask> page(QmsQualityManagmentInspectionTaskPageParam qmsQualityManagmentInspectionTaskPageParam);

    /**
     * 添加质量管理_任务执行_模块管理
     *
     * @author zhangp
     * @date  2025/03/26 14:51
     */
    void add(QmsQualityManagmentInspectionTaskAddParam qmsQualityManagmentInspectionTaskAddParam);

    /**
     * 编辑质量管理_任务执行_模块管理
     *
     * @author zhangp
     * @date  2025/03/26 14:51
     */
    void edit(List<QmsQualityManagmentInspectionTaskEditParam> qmsQualityManagmentInspectionTaskEditParam);

    /**
     * 删除质量管理_任务执行_模块管理
     *
     * @author zhangp
     * @date  2025/03/26 14:51
     */
    void delete(List<QmsQualityManagmentInspectionTaskIdParam> qmsQualityManagmentInspectionTaskIdParamList);

    /**
     * 获取质量管理_任务执行_模块管理详情
     *
     * @author zhangp
     * @date  2025/03/26 14:51
     */
    QmsQualityManagmentInspectionTask detail(QmsQualityManagmentInspectionTaskIdParam qmsQualityManagmentInspectionTaskIdParam);

    /**
     * 获取质量管理_任务执行_模块管理详情
     *
     * @author zhangp
     * @date  2025/03/26 14:51
     **/
    QmsQualityManagmentInspectionTask queryEntity(String id);

    /**
     * 批量生成task
     */
    void generateTask(List<QmsQualityManagmentInspectionItem> qmsItemList, QmsQualityManagmentInspectionProductOrder product, String CheckType, String actionId);

    List<String> getAllProcessName(QmsQualityManagmentInspectionTaskPageParam pageParam);
}
