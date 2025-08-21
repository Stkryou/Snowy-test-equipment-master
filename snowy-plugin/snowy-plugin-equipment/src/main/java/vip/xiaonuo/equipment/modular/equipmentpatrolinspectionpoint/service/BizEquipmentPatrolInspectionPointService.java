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
package vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.vo.EquipmentBasicInfoVO;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.entity.BizEquipmentPatrolInspectionPoint;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.param.BizEquipmentPatrolInspectionPointAddParam;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.param.BizEquipmentPatrolInspectionPointEditParam;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.param.BizEquipmentPatrolInspectionPointIdParam;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.param.BizEquipmentPatrolInspectionPointPageParam;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.vo.EquipmentStatusInfoVO;

import java.util.List;
import java.util.Map;

/**
 * 设备巡检点Service接口
 *
 * @author wsx
 * @date  2024/12/28 13:51
 **/
public interface BizEquipmentPatrolInspectionPointService extends IService<BizEquipmentPatrolInspectionPoint> {

    /**
     * 获取设备巡检点分页
     *
     * @author wsx
     * @date  2024/12/28 13:51
     */
    Page<BizEquipmentPatrolInspectionPoint> page(BizEquipmentPatrolInspectionPointPageParam equipmentEquipmentPatrolInspectionPointPageParam);

    /**
     * 添加设备巡检点
     *
     * @author wsx
     * @date  2024/12/28 13:51
     */
    void add(BizEquipmentPatrolInspectionPointAddParam equipmentEquipmentPatrolInspectionPointAddParam);

    /**
     * 编辑设备巡检点
     *
     * @author wsx
     * @date  2024/12/28 13:51
     */
    void edit(BizEquipmentPatrolInspectionPointEditParam equipmentEquipmentPatrolInspectionPointEditParam);

    /**
     * 删除设备巡检点
     *
     * @author wsx
     * @date  2024/12/28 13:51
     */
    void delete(List<BizEquipmentPatrolInspectionPointIdParam> equipmentEquipmentPatrolInspectionPointIdParamList);

    /**
     * 获取设备巡检点详情
     *
     * @author wsx
     * @date  2024/12/28 13:51
     */
    BizEquipmentPatrolInspectionPoint detail(BizEquipmentPatrolInspectionPointIdParam equipmentEquipmentPatrolInspectionPointIdParam);

    /**
     * 获取设备巡检点详情
     *
     * @author wsx
     * @date  2024/12/28 13:51
     **/
    BizEquipmentPatrolInspectionPoint queryEntity(String id);


    /**
     * 获取点位id 名称map
     *
     */
    Map<String, String> getPointIdNameMap();

    List<EquipmentStatusInfoVO> equipmentPage(BizEquipmentPatrolInspectionPointPageParam equipmentEquipmentPatrolInspectionPointPageParam);
}
