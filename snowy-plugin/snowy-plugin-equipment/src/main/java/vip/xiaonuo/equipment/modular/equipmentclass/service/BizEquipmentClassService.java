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
package vip.xiaonuo.equipment.modular.equipmentclass.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.equipment.modular.equipmentclass.entity.BizEquipmentClass;
import vip.xiaonuo.equipment.modular.equipmentclass.param.BizEquipmentClassAddParam;
import vip.xiaonuo.equipment.modular.equipmentclass.param.BizEquipmentClassEditParam;
import vip.xiaonuo.equipment.modular.equipmentclass.param.BizEquipmentClassIdParam;
import vip.xiaonuo.equipment.modular.equipmentclass.param.BizEquipmentClassPageParam;
import vip.xiaonuo.equipment.modular.equipmentclass.vo.UserNameVO;

import java.util.HashMap;
import java.util.List;

/**
 * 班组管理Service接口
 *
 * @author wsx
 * @date  2024/12/28 15:58
 **/
public interface BizEquipmentClassService extends IService<BizEquipmentClass> {

    /**
     * 获取班组管理分页
     *
     * @author wsx
     * @date  2024/12/28 15:58
     */
    Page<BizEquipmentClass> page(BizEquipmentClassPageParam equipmentEquipmentClassPageParam);

    /**
     * 添加班组管理
     *
     * @author wsx
     * @date  2024/12/28 15:58
     */
    void add(BizEquipmentClassAddParam equipmentEquipmentClassAddParam);

    /**
     * 编辑班组管理
     *
     * @author wsx
     * @date  2024/12/28 15:58
     */
    void edit(BizEquipmentClassEditParam equipmentEquipmentClassEditParam);

    /**
     * 删除班组管理
     *
     * @author wsx
     * @date  2024/12/28 15:58
     */
    void delete(List<BizEquipmentClassIdParam> equipmentEquipmentClassIdParamList);

    /**
     * 获取班组管理详情
     *
     * @author wsx
     * @date  2024/12/28 15:58
     */
    BizEquipmentClass detail(BizEquipmentClassIdParam equipmentEquipmentClassIdParam);

    /**
     * 获取班组管理详情
     *
     * @author wsx
     * @date  2024/12/28 15:58
     **/
    BizEquipmentClass queryEntity(String id);


    HashMap<String,List<String>> getUserNameMapById(List<String> ids);

}
