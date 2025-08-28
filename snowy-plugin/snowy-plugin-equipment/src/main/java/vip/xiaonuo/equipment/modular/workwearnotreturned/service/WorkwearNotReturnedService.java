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
package vip.xiaonuo.equipment.modular.workwearnotreturned.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.equipment.modular.workwearnotreturned.entity.WorkwearNotReturned;
import vip.xiaonuo.equipment.modular.workwearnotreturned.param.WorkwearNotReturnedAddParam;
import vip.xiaonuo.equipment.modular.workwearnotreturned.param.WorkwearNotReturnedEditParam;
import vip.xiaonuo.equipment.modular.workwearnotreturned.param.WorkwearNotReturnedIdParam;
import vip.xiaonuo.equipment.modular.workwearnotreturned.param.WorkwearNotReturnedPageParam;

import java.util.List;

/**
 * 工装出库未归还Service接口
 *
 * @author anran
 * @date  2025/08/26 10:32
 **/
public interface WorkwearNotReturnedService extends IService<WorkwearNotReturned> {

    /**
     * 获取工装出库未归还分页
     *
     * @author anran
     * @date  2025/08/26 10:32
     */
    Page<WorkwearNotReturned> page(WorkwearNotReturnedPageParam workwearNotReturnedPageParam);

    /**
     * 添加工装出库未归还
     *
     * @author anran
     * @date  2025/08/26 10:32
     */
    void add(WorkwearNotReturnedAddParam workwearNotReturnedAddParam);

    /**
     * 编辑工装出库未归还
     *
     * @author anran
     * @date  2025/08/26 10:32
     */
    void edit(WorkwearNotReturnedEditParam workwearNotReturnedEditParam);

    /**
     * 删除工装出库未归还
     *
     * @author anran
     * @date  2025/08/26 10:32
     */
    void delete(List<WorkwearNotReturnedIdParam> workwearNotReturnedIdParamList);

    /**
     * 获取工装出库未归还详情
     *
     * @author anran
     * @date  2025/08/26 10:32
     */
    WorkwearNotReturned detail(WorkwearNotReturnedIdParam workwearNotReturnedIdParam);

    /**
     * 获取工装出库未归还详情
     *
     * @author anran
     * @date  2025/08/26 10:32
     **/
    WorkwearNotReturned queryEntity(String id);

}
