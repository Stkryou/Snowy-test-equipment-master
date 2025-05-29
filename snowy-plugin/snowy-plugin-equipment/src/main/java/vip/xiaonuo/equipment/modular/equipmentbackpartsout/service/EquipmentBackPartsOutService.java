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
package vip.xiaonuo.equipment.modular.equipmentbackpartsout.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.equipment.modular.equipmentbackpartsout.entity.EquipmentBackPartsOut;
import vip.xiaonuo.equipment.modular.equipmentbackpartsout.param.EquipmentBackPartsOutAddParam;
import vip.xiaonuo.equipment.modular.equipmentbackpartsout.param.EquipmentBackPartsOutEditParam;
import vip.xiaonuo.equipment.modular.equipmentbackpartsout.param.EquipmentBackPartsOutIdParam;
import vip.xiaonuo.equipment.modular.equipmentbackpartsout.param.EquipmentBackPartsOutPageParam;

import java.util.List;

/**
 * 设备-备品备件出库表Service接口
 *
 * @author zhangp
 * @date  2025/05/27 18:05
 **/
public interface EquipmentBackPartsOutService extends IService<EquipmentBackPartsOut> {

    /**
     * 获取设备-备品备件出库表分页
     *
     * @author zhangp
     * @date  2025/05/27 18:05
     */
    Page<EquipmentBackPartsOut> page(EquipmentBackPartsOutPageParam equipmentBackPartsOutPageParam);

    /**
     * 添加设备-备品备件出库表
     *
     * @author zhangp
     * @date  2025/05/27 18:05
     */
    void add(EquipmentBackPartsOutAddParam equipmentBackPartsOutAddParam);

    /**
     * 编辑设备-备品备件出库表
     *
     * @author zhangp
     * @date  2025/05/27 18:05
     */
    void edit(EquipmentBackPartsOutEditParam equipmentBackPartsOutEditParam);

    /**
     * 删除设备-备品备件出库表
     *
     * @author zhangp
     * @date  2025/05/27 18:05
     */
    void delete(List<EquipmentBackPartsOutIdParam> equipmentBackPartsOutIdParamList);

    /**
     * 获取设备-备品备件出库表详情
     *
     * @author zhangp
     * @date  2025/05/27 18:05
     */
    EquipmentBackPartsOut detail(EquipmentBackPartsOutIdParam equipmentBackPartsOutIdParam);

    /**
     * 获取设备-备品备件出库表详情
     *
     * @author zhangp
     * @date  2025/05/27 18:05
     **/
    EquipmentBackPartsOut queryEntity(String id);

    /** 出库单编码生成 **/
    String getOutNumber(String prefix);

}
