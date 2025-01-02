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
package vip.xiaonuo.equipment.modular.equipmentinspection.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.equipment.modular.equipmentinspection.entity.BizEquipmentInspection;
import vip.xiaonuo.equipment.modular.equipmentinspection.param.BizEquipmentInspectionAddParam;
import vip.xiaonuo.equipment.modular.equipmentinspection.param.BizEquipmentInspectionEditParam;
import vip.xiaonuo.equipment.modular.equipmentinspection.param.BizEquipmentInspectionIdParam;
import vip.xiaonuo.equipment.modular.equipmentinspection.param.BizEquipmentInspectionPageParam;

import java.util.List;

/**
 * 设备巡检点检管理Service接口
 *
 * @author wsx
 * @date  2024/12/28 13:50
 **/
public interface BizEquipmentInspectionService extends IService<BizEquipmentInspection> {

    /**
     * 获取设备巡检点检管理分页
     *
     * @author wsx
     * @date  2024/12/28 13:50
     */
    Page<BizEquipmentInspection> page(BizEquipmentInspectionPageParam equipmentEquipmentInspectionPageParam);

    /**
     * 添加设备巡检点检管理
     *
     * @author wsx
     * @date  2024/12/28 13:50
     */
    void add(BizEquipmentInspectionAddParam equipmentEquipmentInspectionAddParam);

    /**
     * 编辑设备巡检点检管理
     *
     * @author wsx
     * @date  2024/12/28 13:50
     */
    void edit(BizEquipmentInspectionEditParam equipmentEquipmentInspectionEditParam);

    /**
     * 删除设备巡检点检管理
     *
     * @author wsx
     * @date  2024/12/28 13:50
     */
    void delete(List<BizEquipmentInspectionIdParam> equipmentEquipmentInspectionIdParamList);

    /**
     * 获取设备巡检点检管理详情
     *
     * @author wsx
     * @date  2024/12/28 13:50
     */
    BizEquipmentInspection detail(BizEquipmentInspectionIdParam equipmentEquipmentInspectionIdParam);

    /**
     * 获取设备巡检点检管理详情
     *
     * @author wsx
     * @date  2024/12/28 13:50
     **/
    BizEquipmentInspection queryEntity(String id);

}
