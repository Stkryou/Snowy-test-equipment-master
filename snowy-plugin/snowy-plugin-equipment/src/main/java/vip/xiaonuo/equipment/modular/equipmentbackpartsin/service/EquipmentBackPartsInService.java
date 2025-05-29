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
package vip.xiaonuo.equipment.modular.equipmentbackpartsin.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.equipment.modular.equipmentbackpartsin.entity.EquipmentBackPartsIn;
import vip.xiaonuo.equipment.modular.equipmentbackpartsin.param.EquipmentBackPartsInAddParam;
import vip.xiaonuo.equipment.modular.equipmentbackpartsin.param.EquipmentBackPartsInEditParam;
import vip.xiaonuo.equipment.modular.equipmentbackpartsin.param.EquipmentBackPartsInIdParam;
import vip.xiaonuo.equipment.modular.equipmentbackpartsin.param.EquipmentBackPartsInPageParam;

import java.util.List;

/**
 * 设备-备品备件入库表Service接口
 *
 * @author zhangp
 * @date  2025/05/27 18:01
 **/
public interface EquipmentBackPartsInService extends IService<EquipmentBackPartsIn> {

    /**
     * 获取设备-备品备件入库表分页
     *
     * @author zhangp
     * @date  2025/05/27 18:01
     */
    Page<EquipmentBackPartsIn> page(EquipmentBackPartsInPageParam equipmentBackPartsInPageParam);

    /**
     * 添加设备-备品备件入库表
     *
     * @author zhangp
     * @date  2025/05/27 18:01
     */
    void add(EquipmentBackPartsInAddParam equipmentBackPartsInAddParam);

    /**
     * 编辑设备-备品备件入库表
     *
     * @author zhangp
     * @date  2025/05/27 18:01
     */
    void edit(EquipmentBackPartsInEditParam equipmentBackPartsInEditParam);

    /**
     * 删除设备-备品备件入库表
     *
     * @author zhangp
     * @date  2025/05/27 18:01
     */
    void delete(List<EquipmentBackPartsInIdParam> equipmentBackPartsInIdParamList);

    /**
     * 获取设备-备品备件入库表详情
     *
     * @author zhangp
     * @date  2025/05/27 18:01
     */
    EquipmentBackPartsIn detail(EquipmentBackPartsInIdParam equipmentBackPartsInIdParam);

    /**
     * 获取设备-备品备件入库表详情
     *
     * @author zhangp
     * @date  2025/05/27 18:01
     **/
    EquipmentBackPartsIn queryEntity(String id);

    /** 入库单编码生成 **/
    String getInNumber(String prefix);

}
