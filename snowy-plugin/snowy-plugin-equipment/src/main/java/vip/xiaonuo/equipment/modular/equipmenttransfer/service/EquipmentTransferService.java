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
package vip.xiaonuo.equipment.modular.equipmenttransfer.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.equipment.modular.equipmenttransfer.entity.EquipmentTransfer;
import vip.xiaonuo.equipment.modular.equipmenttransfer.param.EquipmentTransferAddParam;
import vip.xiaonuo.equipment.modular.equipmenttransfer.param.EquipmentTransferEditParam;
import vip.xiaonuo.equipment.modular.equipmenttransfer.param.EquipmentTransferIdParam;
import vip.xiaonuo.equipment.modular.equipmenttransfer.param.EquipmentTransferPageParam;

import java.util.List;

/**
 * 设备管理-调拨与迁移Service接口
 *
 * @author zhangp
 * @date  2025/07/10 14:06
 **/
public interface EquipmentTransferService extends IService<EquipmentTransfer> {

    /**
     * 获取设备管理-调拨与迁移分页
     *
     * @author zhangp
     * @date  2025/07/10 14:06
     */
    Page<EquipmentTransfer> page(EquipmentTransferPageParam equipmentTransferPageParam);

    /**
     * 添加设备管理-调拨与迁移
     *
     * @author zhangp
     * @date  2025/07/10 14:06
     */
    void add(EquipmentTransferAddParam equipmentTransferAddParam);

    /**
     * 编辑设备管理-调拨与迁移
     *
     * @author zhangp
     * @date  2025/07/10 14:06
     */
    void edit(EquipmentTransferEditParam equipmentTransferEditParam);

    /**
     * 删除设备管理-调拨与迁移
     *
     * @author zhangp
     * @date  2025/07/10 14:06
     */
    void delete(List<EquipmentTransferIdParam> equipmentTransferIdParamList);

    /**
     * 获取设备管理-调拨与迁移详情
     *
     * @author zhangp
     * @date  2025/07/10 14:06
     */
    EquipmentTransfer detail(EquipmentTransferIdParam equipmentTransferIdParam);

    /**
     * 获取设备管理-调拨与迁移详情
     *
     * @author zhangp
     * @date  2025/07/10 14:06
     **/
    EquipmentTransfer queryEntity(String id);

}
