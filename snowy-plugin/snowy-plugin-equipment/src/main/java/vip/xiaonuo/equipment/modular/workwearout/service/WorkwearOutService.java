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
package vip.xiaonuo.equipment.modular.workwearout.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.equipment.modular.workwearout.entity.WorkwearOut;
import vip.xiaonuo.equipment.modular.workwearout.param.*;

import java.util.List;
import java.util.Map;

/**
 * 工装出库Service接口
 *
 * @author anran
 * @date  2025/08/26 10:29
 **/
public interface WorkwearOutService extends IService<WorkwearOut> {

    /**
     * 获取工装出库分页
     *
     * @author anran
     * @date  2025/08/26 10:29
     */
    Page<WorkwearOut> page(WorkwearOutPageParam workwearOutPageParam);

    /**
     * 添加工装出库
     *
     * @author anran
     * @date  2025/08/26 10:29
     */
    void add(WorkwearOutAddParam workwearOutAddParam);

    /**
     * 编辑工装出库
     *
     * @author anran
     * @date  2025/08/26 10:29
     */
    void edit(WorkwearOutEditParam workwearOutEditParam);

    /**
     * 删除工装出库
     *
     * @author anran
     * @date  2025/08/26 10:29
     */
    void delete(List<WorkwearOutIdParam> workwearOutIdParamList);

    /**
     * 获取工装出库详情
     *
     * @author anran
     * @date  2025/08/26 10:29
     */
    WorkwearOut detail(WorkwearOutIdParam workwearOutIdParam);

    /**
     * 获取工装出库详情
     *
     * @author anran
     * @date  2025/08/26 10:29
     **/
    WorkwearOut queryEntity(String id);

    String getOutNumber(String prefix);

    String getWorkwearNameByWearId(String wearId);

    List<Map<String, Object>>getWorkwearNameAndCount();

    List<Map<String, Object>>getWorkwearNameAndCountByMonth();

    List<WorkwearOutCollectionParam> getWorkwearOutCollectionParam();

}
