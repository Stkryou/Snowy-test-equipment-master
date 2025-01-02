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
package vip.xiaonuo.equipment.modular.equipmentparameter.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.equipment.modular.equipmentparameter.entity.BizEquipmentParameter;
import vip.xiaonuo.equipment.modular.equipmentparameter.param.BizEquipmentParameterAddParam;
import vip.xiaonuo.equipment.modular.equipmentparameter.param.BizEquipmentParameterEditParam;
import vip.xiaonuo.equipment.modular.equipmentparameter.param.BizEquipmentParameterIdParam;
import vip.xiaonuo.equipment.modular.equipmentparameter.param.BizEquipmentParameterPageParam;

import java.util.List;

/**
 * 设备参数Service接口
 *
 * @author wsx
 * @date  2024/12/27 14:14
 **/
public interface BizEquipmentParameterService extends IService<BizEquipmentParameter> {

    /**
     * 获取设备参数分页
     *
     * @author wsx
     * @date  2024/12/27 14:14
     */
    Page<BizEquipmentParameter> page(BizEquipmentParameterPageParam equipmentEquipmentParameterPageParam);

    /**
     * 添加设备参数
     *
     * @author wsx
     * @date  2024/12/27 14:14
     */
    void add(BizEquipmentParameterAddParam equipmentEquipmentParameterAddParam);

    /**
     * 编辑设备参数
     *
     * @author wsx
     * @date  2024/12/27 14:14
     */
    void edit(BizEquipmentParameterEditParam equipmentEquipmentParameterEditParam);

    /**
     * 删除设备参数
     *
     * @author wsx
     * @date  2024/12/27 14:14
     */
    void delete(List<BizEquipmentParameterIdParam> equipmentEquipmentParameterIdParamList);

    /**
     * 获取设备参数详情
     *
     * @author wsx
     * @date  2024/12/27 14:14
     */
    BizEquipmentParameter detail(BizEquipmentParameterIdParam equipmentEquipmentParameterIdParam);

    /**
     * 获取设备参数详情
     *
     * @author wsx
     * @date  2024/12/27 14:14
     **/
    BizEquipmentParameter queryEntity(String id);

}
