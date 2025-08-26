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
package vip.xiaonuo.equipment.modular.workwearledger.service;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.equipment.modular.equipmentbackparts.param.EquipmentBackPartsPageParam;
import vip.xiaonuo.equipment.modular.workwearin.entity.WorkwearIn;
import vip.xiaonuo.equipment.modular.workwearin.param.WorkwearInAddParam;
import vip.xiaonuo.equipment.modular.workwearledger.entity.WorkwearLedger;
import vip.xiaonuo.equipment.modular.workwearledger.param.WorkwearLedgerAddParam;
import vip.xiaonuo.equipment.modular.workwearledger.param.WorkwearLedgerEditParam;
import vip.xiaonuo.equipment.modular.workwearledger.param.WorkwearLedgerIdParam;
import vip.xiaonuo.equipment.modular.workwearledger.param.WorkwearLedgerPageParam;
import vip.xiaonuo.equipment.modular.workwearout.entity.WorkwearOut;
import vip.xiaonuo.equipment.modular.workwearout.param.WorkwearOutAddParam;

import java.io.IOException;
import java.util.List;

/**
 * 工作台账Service接口
 *
 * @author anran
 * @date  2025/08/26 09:14
 **/
public interface WorkwearLedgerService extends IService<WorkwearLedger> {

    /**
     * 获取工作台账分页
     *
     * @author anran
     * @date  2025/08/26 09:14
     */
    Page<WorkwearLedger> page(WorkwearLedgerPageParam workwearLedgerPageParam);

    /**
     * 添加工作台账
     *
     * @author anran
     * @date  2025/08/26 09:14
     */
    void add(WorkwearLedgerAddParam workwearLedgerAddParam);

    /**
     * 编辑工作台账
     *
     * @author anran
     * @date  2025/08/26 09:14
     */
    void edit(WorkwearLedgerEditParam workwearLedgerEditParam);

    /**
     * 删除工作台账
     *
     * @author anran
     * @date  2025/08/26 09:14
     */
    void delete(List<WorkwearLedgerIdParam> workwearLedgerIdParamList);

    /**
     * 获取工作台账详情
     *
     * @author anran
     * @date  2025/08/26 09:14
     */
    WorkwearLedger detail(WorkwearLedgerIdParam workwearLedgerIdParam);

    /**
     * 获取工作台账详情
     *
     * @author anran
     * @date  2025/08/26 09:14
     **/
    WorkwearLedger queryEntity(String id);

    /**
     * 入库
     *
     * @author anran
     * @date  2025/08/26 09:14
     */

    void workWearPush(WorkwearInAddParam pushParam);

    /**
     * 出库
     *
     * @author anran
     * @date  2025/08/26 09:14
     */
    void workWearPop(WorkwearOutAddParam popParam);

    /**
     * 导出台账
     */
    void exportWorkwear(WorkwearLedgerPageParam pageParam, String exportType , HttpServletResponse response) throws IOException;

    /**
     * 导入
     */
    JSONObject importWorkwear(MultipartFile file);

    /**
     * 获取备品备件导入模版
     */
    void downWorkWearTemplate(HttpServletResponse response) throws IOException;

    /**
     * 归还
     */
    void handleNotReturnedAfterIn(WorkwearIn workwearIn);
}
