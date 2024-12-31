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
package vip.xiaonuo.biz.modular.equipmentresult.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.biz.modular.equipmentresult.entity.BizEquipmentResult;
import vip.xiaonuo.biz.modular.equipmentresult.param.BizEquipmentResultAddParam;
import vip.xiaonuo.biz.modular.equipmentresult.param.BizEquipmentResultEditParam;
import vip.xiaonuo.biz.modular.equipmentresult.param.BizEquipmentResultIdParam;
import vip.xiaonuo.biz.modular.equipmentresult.param.BizEquipmentResultPageParam;

import java.util.List;

/**
 * 检查结果Service接口
 *
 * @author wsx
 * @date  2024/12/28 13:53
 **/
public interface BizEquipmentResultService extends IService<BizEquipmentResult> {

    /**
     * 获取检查结果分页
     *
     * @author wsx
     * @date  2024/12/28 13:53
     */
    Page<BizEquipmentResult> page(BizEquipmentResultPageParam bizEquipmentResultPageParam);

    /**
     * 添加检查结果
     *
     * @author wsx
     * @date  2024/12/28 13:53
     */
    void add(BizEquipmentResultAddParam bizEquipmentResultAddParam);

    /**
     * 编辑检查结果
     *
     * @author wsx
     * @date  2024/12/28 13:53
     */
    void edit(BizEquipmentResultEditParam bizEquipmentResultEditParam);

    /**
     * 删除检查结果
     *
     * @author wsx
     * @date  2024/12/28 13:53
     */
    void delete(List<BizEquipmentResultIdParam> bizEquipmentResultIdParamList);

    /**
     * 获取检查结果详情
     *
     * @author wsx
     * @date  2024/12/28 13:53
     */
    BizEquipmentResult detail(BizEquipmentResultIdParam bizEquipmentResultIdParam);

    /**
     * 获取检查结果详情
     *
     * @author wsx
     * @date  2024/12/28 13:53
     **/
    BizEquipmentResult queryEntity(String id);

}
