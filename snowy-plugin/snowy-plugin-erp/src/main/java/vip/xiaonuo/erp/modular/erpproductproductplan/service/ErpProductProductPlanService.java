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
package vip.xiaonuo.erp.modular.erpproductproductplan.service;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.erp.modular.erpproductproductplan.entity.ErpProductProductPlan;
import vip.xiaonuo.erp.modular.erpproductproductplan.param.ErpProductProductPlanAddParam;
import vip.xiaonuo.erp.modular.erpproductproductplan.param.ErpProductProductPlanEditParam;
import vip.xiaonuo.erp.modular.erpproductproductplan.param.ErpProductProductPlanIdParam;
import vip.xiaonuo.erp.modular.erpproductproductplan.param.ErpProductProductPlanPageParam;

import java.io.IOException;
import java.util.List;

/**
 * ERP生产管理成产计划表Service接口
 *
 * @author zhangp
 * @date  2025/04/28 17:38
 **/
public interface ErpProductProductPlanService extends IService<ErpProductProductPlan> {

    /**
     * 获取ERP生产管理成产计划表分页
     *
     * @author zhangp
     * @date  2025/04/28 17:38
     */
    Page<ErpProductProductPlan> page(ErpProductProductPlanPageParam erpProductProductPlanPageParam);

    /**
     * 添加ERP生产管理成产计划表
     *
     * @author zhangp
     * @date  2025/04/28 17:38
     */
    void add(ErpProductProductPlanAddParam erpProductProductPlanAddParam);

    /**
     * 编辑ERP生产管理成产计划表
     *
     * @author zhangp
     * @date  2025/04/28 17:38
     */
    void edit(ErpProductProductPlanEditParam erpProductProductPlanEditParam);

    /**
     * 删除ERP生产管理成产计划表
     *
     * @author zhangp
     * @date  2025/04/28 17:38
     */
    void delete(List<ErpProductProductPlanIdParam> erpProductProductPlanIdParamList);

    /**
     * 获取ERP生产管理成产计划表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:38
     */
    ErpProductProductPlan detail(ErpProductProductPlanIdParam erpProductProductPlanIdParam);

    /**
     * 获取ERP生产管理成产计划表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:38
     **/
    ErpProductProductPlan queryEntity(String id);

    /**
     * 生成计划执行
     */

    JSONObject action(ErpProductProductPlan productPlan);

    /**
     * 生产工单是否已经生成
     */
    Boolean existProductOrder(String id);

    /**
     * 导入功能
     *
     * @author anran
     * @date  2025/08/15 08:51
     **/
    JSONObject parseDefModel(MultipartFile file);

    /**
     * 获取模版
     *
     * @author anran
     * @date  2025/08/15 08:51
     **/
    void getErpProductProductPlanTemplate(HttpServletResponse response) throws IOException;

}
