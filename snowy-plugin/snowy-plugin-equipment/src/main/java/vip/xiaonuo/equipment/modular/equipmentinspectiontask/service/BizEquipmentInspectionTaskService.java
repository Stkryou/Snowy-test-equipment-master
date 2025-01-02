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
package vip.xiaonuo.equipment.modular.equipmentinspectiontask.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.entity.BizEquipmentInspectionTask;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.param.BizEquipmentInspectionTaskAddParam;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.param.BizEquipmentInspectionTaskEditParam;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.param.BizEquipmentInspectionTaskIdParam;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.param.BizEquipmentInspectionTaskPageParam;

import java.util.List;

/**
 * 点巡检任务Service接口
 *
 * @author wsx
 * @date  2024/12/28 13:50
 **/
public interface BizEquipmentInspectionTaskService extends IService<BizEquipmentInspectionTask> {

    /**
     * 获取点巡检任务分页
     *
     * @author wsx
     * @date  2024/12/28 13:50
     */
    Page<BizEquipmentInspectionTask> page(BizEquipmentInspectionTaskPageParam equipmentEquipmentInspectionTaskPageParam);

    /**
     * 添加点巡检任务
     *
     * @author wsx
     * @date  2024/12/28 13:50
     */
    void add(BizEquipmentInspectionTaskAddParam equipmentEquipmentInspectionTaskAddParam);

    /**
     * 编辑点巡检任务
     *
     * @author wsx
     * @date  2024/12/28 13:50
     */
    void edit(BizEquipmentInspectionTaskEditParam equipmentEquipmentInspectionTaskEditParam);

    /**
     * 删除点巡检任务
     *
     * @author wsx
     * @date  2024/12/28 13:50
     */
    void delete(List<BizEquipmentInspectionTaskIdParam> equipmentEquipmentInspectionTaskIdParamList);

    /**
     * 获取点巡检任务详情
     *
     * @author wsx
     * @date  2024/12/28 13:50
     */
    BizEquipmentInspectionTask detail(BizEquipmentInspectionTaskIdParam equipmentEquipmentInspectionTaskIdParam);

    /**
     * 获取点巡检任务详情
     *
     * @author wsx
     * @date  2024/12/28 13:50
     **/
    BizEquipmentInspectionTask queryEntity(String id);

    /**
     * 获取上次任务
     * @return
     */
    List<BizEquipmentInspectionTask> lastTask();

}
