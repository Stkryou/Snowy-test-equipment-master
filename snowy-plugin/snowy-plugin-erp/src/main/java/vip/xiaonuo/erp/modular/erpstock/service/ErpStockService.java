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
package vip.xiaonuo.erp.modular.erpstock.service;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.erp.modular.erpstock.entity.ErpStock;
import vip.xiaonuo.erp.modular.erpstock.param.ErpStockAddParam;
import vip.xiaonuo.erp.modular.erpstock.param.ErpStockEditParam;
import vip.xiaonuo.erp.modular.erpstock.param.ErpStockIdParam;
import vip.xiaonuo.erp.modular.erpstock.param.ErpStockPageParam;

import java.util.List;

/**
 * ERP产品库存表Service接口
 *
 * @author zhangp
 * @date  2025/04/28 17:49
 **/
public interface ErpStockService extends IService<ErpStock> {

    /**
     * 获取ERP产品库存表分页
     *
     * @author zhangp
     * @date  2025/04/28 17:49
     */
    Page<ErpStock> page(ErpStockPageParam erpStockPageParam);

    /**
     * 添加ERP产品库存表
     *
     * @author zhangp
     * @date  2025/04/28 17:49
     */
    void add(ErpStockAddParam erpStockAddParam);

    /**
     * 编辑ERP产品库存表
     *
     * @author zhangp
     * @date  2025/04/28 17:49
     */
    void edit(ErpStockEditParam erpStockEditParam);

    /**
     * 删除ERP产品库存表
     *
     * @author zhangp
     * @date  2025/04/28 17:49
     */
    void delete(List<ErpStockIdParam> erpStockIdParamList);

    /**
     * 获取ERP产品库存表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:49
     */
    ErpStock detail(ErpStockIdParam erpStockIdParam);

    /**
     * 获取ERP产品库存表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:49
     **/
    ErpStock queryEntity(String id);

    /**
     * 导入仓库表
     */
    JSONObject importStock(MultipartFile file);

    /**
     * 仓库列表
     * @return
     */
    List<ErpStock> erpStockList();

}
