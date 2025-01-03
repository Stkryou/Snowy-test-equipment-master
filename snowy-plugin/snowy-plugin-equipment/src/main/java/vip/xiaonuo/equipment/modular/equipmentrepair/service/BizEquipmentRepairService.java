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
package vip.xiaonuo.equipment.modular.equipmentrepair.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.equipment.modular.equipmentrepair.entity.BizEquipmentRepair;
import vip.xiaonuo.equipment.modular.equipmentrepair.param.*;

import java.util.List;

/**
 * 设备维修Service接口
 *
 * @author wsx
 * @date  2025/01/03 13:45
 **/
public interface BizEquipmentRepairService extends IService<BizEquipmentRepair> {

    /**
     * 获取设备维修分页
     *
     * @author wsx
     * @date  2025/01/03 13:45
     */
    Page<BizEquipmentRepair> page(BizEquipmentRepairPageParam bizEquipmentRepairPageParam);

    /**
     * 添加设备维修
     *
     * @author wsx
     * @date  2025/01/03 13:45
     */
    void add(BizEquipmentRepairAddParam bizEquipmentRepairAddParam);

    /**
     * 编辑设备维修
     *
     * @author wsx
     * @date  2025/01/03 13:45
     */
    void edit(BizEquipmentRepairEditParam bizEquipmentRepairEditParam);

    /**
     * 删除设备维修
     *
     * @author wsx
     * @date  2025/01/03 13:45
     */
    void delete(List<BizEquipmentRepairIdParam> bizEquipmentRepairIdParamList);

    /**
     * 获取设备维修详情
     *
     * @author wsx
     * @date  2025/01/03 13:45
     */
    BizEquipmentRepair detail(BizEquipmentRepairIdParam bizEquipmentRepairIdParam);

    /**
     * 获取设备维修详情
     *
     * @author wsx
     * @date  2025/01/03 13:45
     **/
    BizEquipmentRepair queryEntity(String id);

    void updateStatus(BizEquipmentRepairUpdateStatusParam equipmentRepairUpdateStatusParam);
}
