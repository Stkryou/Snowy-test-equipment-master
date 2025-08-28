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
package vip.xiaonuo.equipment.modular.workwearoutrecord.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.equipment.modular.workwearoutrecord.entity.WorkwearOutRecord;
import vip.xiaonuo.equipment.modular.workwearoutrecord.param.WorkwearOutRecordAddParam;
import vip.xiaonuo.equipment.modular.workwearoutrecord.param.WorkwearOutRecordEditParam;
import vip.xiaonuo.equipment.modular.workwearoutrecord.param.WorkwearOutRecordIdParam;
import vip.xiaonuo.equipment.modular.workwearoutrecord.param.WorkwearOutRecordPageParam;

import java.util.List;

/**
 * 工装出库报表Service接口
 *
 * @author anran
 * @date  2025/08/26 10:31
 **/
public interface WorkwearOutRecordService extends IService<WorkwearOutRecord> {

    /**
     * 获取工装出库报表分页
     *
     * @author anran
     * @date  2025/08/26 10:31
     */
    Page<WorkwearOutRecord> page(WorkwearOutRecordPageParam workwearOutRecordPageParam);

    /**
     * 添加工装出库报表
     *
     * @author anran
     * @date  2025/08/26 10:31
     */
    void add(WorkwearOutRecordAddParam workwearOutRecordAddParam);

    /**
     * 编辑工装出库报表
     *
     * @author anran
     * @date  2025/08/26 10:31
     */
    void edit(WorkwearOutRecordEditParam workwearOutRecordEditParam);

    /**
     * 删除工装出库报表
     *
     * @author anran
     * @date  2025/08/26 10:31
     */
    void delete(List<WorkwearOutRecordIdParam> workwearOutRecordIdParamList);

    /**
     * 获取工装出库报表详情
     *
     * @author anran
     * @date  2025/08/26 10:31
     */
    WorkwearOutRecord detail(WorkwearOutRecordIdParam workwearOutRecordIdParam);

    /**
     * 获取工装出库报表详情
     *
     * @author anran
     * @date  2025/08/26 10:31
     **/
    WorkwearOutRecord queryEntity(String id);

}
