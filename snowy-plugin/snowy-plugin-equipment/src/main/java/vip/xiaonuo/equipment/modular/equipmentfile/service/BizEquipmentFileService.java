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
package vip.xiaonuo.equipment.modular.equipmentfile.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.equipment.modular.equipmentfile.entity.BizEquipmentFile;
import vip.xiaonuo.equipment.modular.equipmentfile.param.BizEquipmentFileAddParam;
import vip.xiaonuo.equipment.modular.equipmentfile.param.BizEquipmentFileEditParam;
import vip.xiaonuo.equipment.modular.equipmentfile.param.BizEquipmentFileIdParam;
import vip.xiaonuo.equipment.modular.equipmentfile.param.BizEquipmentFilePageParam;

import java.util.List;

/**
 * 设备文件Service接口
 *
 * @author wsx
 * @date  2024/12/28 13:49
 **/
public interface BizEquipmentFileService extends IService<BizEquipmentFile> {

    /**
     * 获取设备文件分页
     *
     * @author wsx
     * @date  2024/12/28 13:49
     */
    Page<BizEquipmentFile> page(BizEquipmentFilePageParam equipmentEquipmentFilePageParam);

    /**
     * 添加设备文件
     *
     * @author wsx
     * @date  2024/12/28 13:49
     */
    void add(BizEquipmentFileAddParam equipmentEquipmentFileAddParam);

    /**
     * 编辑设备文件
     *
     * @author wsx
     * @date  2024/12/28 13:49
     */
    void edit(BizEquipmentFileEditParam equipmentEquipmentFileEditParam);

    /**
     * 删除设备文件
     *
     * @author wsx
     * @date  2024/12/28 13:49
     */
    void delete(List<BizEquipmentFileIdParam> equipmentEquipmentFileIdParamList);

    /**
     * 获取设备文件详情
     *
     * @author wsx
     * @date  2024/12/28 13:49
     */
    BizEquipmentFile detail(BizEquipmentFileIdParam equipmentEquipmentFileIdParam);

    /**
     * 获取设备文件详情
     *
     * @author wsx
     * @date  2024/12/28 13:49
     **/
    BizEquipmentFile queryEntity(String id);

}
