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
package vip.xiaonuo.equipment.modular.equipmentrectificationregister.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.equipment.modular.equipmentrectificationregister.entity.BizEquipmentRectificationRegister;
import vip.xiaonuo.equipment.modular.equipmentrectificationregister.param.BizEquipmentRectificationRegisterAddParam;
import vip.xiaonuo.equipment.modular.equipmentrectificationregister.param.BizEquipmentRectificationRegisterEditParam;
import vip.xiaonuo.equipment.modular.equipmentrectificationregister.param.BizEquipmentRectificationRegisterIdParam;
import vip.xiaonuo.equipment.modular.equipmentrectificationregister.param.BizEquipmentRectificationRegisterPageParam;

import java.util.List;

/**
 * 整改登记Service接口
 *
 * @author wsx
 * @date  2025/01/02 15:54
 **/
public interface BizEquipmentRectificationRegisterService extends IService<BizEquipmentRectificationRegister> {

    /**
     * 获取整改登记分页
     *
     * @author wsx
     * @date  2025/01/02 15:54
     */
    Page<BizEquipmentRectificationRegister> page(BizEquipmentRectificationRegisterPageParam bizEquipmentRectificationRegisterPageParam);

    /**
     * 添加整改登记
     *
     * @author wsx
     * @date  2025/01/02 15:54
     */
    void add(BizEquipmentRectificationRegisterAddParam bizEquipmentRectificationRegisterAddParam);

    /**
     * 编辑整改登记
     *
     * @author wsx
     * @date  2025/01/02 15:54
     */
    void edit(BizEquipmentRectificationRegisterEditParam bizEquipmentRectificationRegisterEditParam);

    /**
     * 删除整改登记
     *
     * @author wsx
     * @date  2025/01/02 15:54
     */
    void delete(List<BizEquipmentRectificationRegisterIdParam> bizEquipmentRectificationRegisterIdParamList);

    /**
     * 获取整改登记详情
     *
     * @author wsx
     * @date  2025/01/02 15:54
     */
    BizEquipmentRectificationRegister detail(BizEquipmentRectificationRegisterIdParam bizEquipmentRectificationRegisterIdParam);

    /**
     * 获取整改登记详情
     *
     * @author wsx
     * @date  2025/01/02 15:54
     **/
    BizEquipmentRectificationRegister queryEntity(String id);

}
