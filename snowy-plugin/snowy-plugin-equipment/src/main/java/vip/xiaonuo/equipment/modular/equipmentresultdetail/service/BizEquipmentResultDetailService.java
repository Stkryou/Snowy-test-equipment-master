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
package vip.xiaonuo.equipment.modular.equipmentresultdetail.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.equipment.modular.equipmentresultdetail.entity.BizEquipmentResultDetail;
import vip.xiaonuo.equipment.modular.equipmentresultdetail.param.BizEquipmentResultDetailAddParam;
import vip.xiaonuo.equipment.modular.equipmentresultdetail.param.BizEquipmentResultDetailEditParam;
import vip.xiaonuo.equipment.modular.equipmentresultdetail.param.BizEquipmentResultDetailIdParam;
import vip.xiaonuo.equipment.modular.equipmentresultdetail.param.BizEquipmentResultDetailPageParam;

import java.util.List;

/**
 * 检查结果详情Service接口
 *
 * @author wsx
 * @date  2024/12/28 13:53
 **/
public interface BizEquipmentResultDetailService extends IService<BizEquipmentResultDetail> {

    /**
     * 获取检查结果详情分页
     *
     * @author wsx
     * @date  2024/12/28 13:53
     */
    Page<BizEquipmentResultDetail> page(BizEquipmentResultDetailPageParam equipmentEquipmentResultDetailPageParam);

    /**
     * 添加检查结果详情
     *
     * @author wsx
     * @date  2024/12/28 13:53
     */
    void add(BizEquipmentResultDetailAddParam equipmentEquipmentResultDetailAddParam);

    /**
     * 编辑检查结果详情
     *
     * @author wsx
     * @date  2024/12/28 13:53
     */
    void edit(BizEquipmentResultDetailEditParam equipmentEquipmentResultDetailEditParam);

    /**
     * 删除检查结果详情
     *
     * @author wsx
     * @date  2024/12/28 13:53
     */
    void delete(List<BizEquipmentResultDetailIdParam> equipmentEquipmentResultDetailIdParamList);

    /**
     * 获取检查结果详情详情
     *
     * @author wsx
     * @date  2024/12/28 13:53
     */
    BizEquipmentResultDetail detail(BizEquipmentResultDetailIdParam equipmentEquipmentResultDetailIdParam);

    /**
     * 获取检查结果详情详情
     *
     * @author wsx
     * @date  2024/12/28 13:53
     **/
    BizEquipmentResultDetail queryEntity(String id);

}
