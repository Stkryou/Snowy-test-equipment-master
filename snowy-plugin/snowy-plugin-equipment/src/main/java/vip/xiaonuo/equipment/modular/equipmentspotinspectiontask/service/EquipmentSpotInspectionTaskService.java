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
package vip.xiaonuo.equipment.modular.equipmentspotinspectiontask.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.entity.BizEquipmentInspectionTask;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.param.BizEquipmentInspectionTaskUpdateStatusParam;
import vip.xiaonuo.equipment.modular.equipmentspotinspectiontask.entity.EquipmentSpotInspectionTask;
import vip.xiaonuo.equipment.modular.equipmentspotinspectiontask.param.*;

import java.util.List;

/**
 * 点检任务Service接口
 *
 * @author anran
 * @date  2025/08/30 15:02
 **/
public interface EquipmentSpotInspectionTaskService extends IService<EquipmentSpotInspectionTask> {

    /**
     * 获取点检任务分页
     *
     * @author anran
     * @date  2025/08/30 15:02
     */
    Page<EquipmentSpotInspectionTask> page(EquipmentSpotInspectionTaskPageParam equipmentSpotInspectionTaskPageParam);

    /**
     * 添加点检任务
     *
     * @author anran
     * @date  2025/08/30 15:02
     */
    void add(EquipmentSpotInspectionTaskAddParam equipmentSpotInspectionTaskAddParam);

    /**
     * 编辑点检任务
     *
     * @author anran
     * @date  2025/08/30 15:02
     */
    void edit(EquipmentSpotInspectionTaskEditParam equipmentSpotInspectionTaskEditParam);

    /**
     * 删除点检任务
     *
     * @author anran
     * @date  2025/08/30 15:02
     */
    void delete(List<EquipmentSpotInspectionTaskIdParam> equipmentSpotInspectionTaskIdParamList);

    /**
     * 获取点检任务详情
     *
     * @author anran
     * @date  2025/08/30 15:02
     */
    EquipmentSpotInspectionTask detail(EquipmentSpotInspectionTaskIdParam equipmentSpotInspectionTaskIdParam);

    /**
     * 获取点检任务详情
     *
     * @author anran
     * @date  2025/08/30 15:02
     **/
    EquipmentSpotInspectionTask queryEntity(String id);

    /**
     * 更新状态
     */
    void updateStatus(EquipmentSpotInspectionTaskUpdateParam equipmentSpotInspectionTaskUpdateParam);

    List<EquipmentSpotInspectionTask> lastTask();

    void createResultList(List<EquipmentSpotInspectionTask> equipmentSpotInspectionTasks);

}
