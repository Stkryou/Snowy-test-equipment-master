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
package vip.xiaonuo.equipment.modular.equipmentstaff.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.equipment.modular.equipmentstaff.entity.BizEquipmentStaff;
import vip.xiaonuo.equipment.modular.equipmentstaff.param.BizEquipmentStaffAddParam;
import vip.xiaonuo.equipment.modular.equipmentstaff.param.BizEquipmentStaffEditParam;
import vip.xiaonuo.equipment.modular.equipmentstaff.param.BizEquipmentStaffIdParam;
import vip.xiaonuo.equipment.modular.equipmentstaff.param.BizEquipmentStaffPageParam;

import java.util.List;

/**
 * 设备人员信息Service接口
 *
 * @author wsx
 * @date  2024/12/27 14:15
 **/
public interface BizEquipmentStaffService extends IService<BizEquipmentStaff> {

    /**
     * 获取设备人员信息分页
     *
     * @author wsx
     * @date  2024/12/27 14:15
     */
    Page<BizEquipmentStaff> page(BizEquipmentStaffPageParam equipmentEquipmentStaffPageParam);

    /**
     * 添加设备人员信息
     *
     * @author wsx
     * @date  2024/12/27 14:15
     */
    void add(BizEquipmentStaffAddParam equipmentEquipmentStaffAddParam);

    /**
     * 编辑设备人员信息
     *
     * @author wsx
     * @date  2024/12/27 14:15
     */
    void edit(BizEquipmentStaffEditParam equipmentEquipmentStaffEditParam);

    /**
     * 删除设备人员信息
     *
     * @author wsx
     * @date  2024/12/27 14:15
     */
    void delete(List<BizEquipmentStaffIdParam> equipmentEquipmentStaffIdParamList);

    /**
     * 获取设备人员信息详情
     *
     * @author wsx
     * @date  2024/12/27 14:15
     */
    BizEquipmentStaff detail(BizEquipmentStaffIdParam equipmentEquipmentStaffIdParam);

    /**
     * 获取设备人员信息详情
     *
     * @author wsx
     * @date  2024/12/27 14:15
     **/
    BizEquipmentStaff queryEntity(String id);

}
