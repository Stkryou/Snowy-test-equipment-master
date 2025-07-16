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
package vip.xiaonuo.erp.modular.erpbasicprojectdesign.service;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.erp.modular.erpbasicprojectdesign.entity.ErpBasicProjectDesign;
import vip.xiaonuo.erp.modular.erpbasicprojectdesign.param.ErpBasicProjectDesignAddParam;
import vip.xiaonuo.erp.modular.erpbasicprojectdesign.param.ErpBasicProjectDesignEditParam;
import vip.xiaonuo.erp.modular.erpbasicprojectdesign.param.ErpBasicProjectDesignIdParam;
import vip.xiaonuo.erp.modular.erpbasicprojectdesign.param.ErpBasicProjectDesignPageParam;

import java.math.BigDecimal;
import java.util.List;

/**
 * ERP基础数据方案设计表Service接口
 *
 * @author zhangp
 * @date  2025/04/28 17:18
 **/
public interface ErpBasicProjectDesignService extends IService<ErpBasicProjectDesign> {

    /**
     * 获取ERP基础数据方案设计表分页
     *
     * @author zhangp
     * @date  2025/04/28 17:18
     */
    Page<ErpBasicProjectDesign> page(ErpBasicProjectDesignPageParam erpBasicProjectDesignPageParam);

    /**
     * 添加ERP基础数据方案设计表
     *
     * @author zhangp
     * @date  2025/04/28 17:18
     */
    void add(ErpBasicProjectDesignAddParam erpBasicProjectDesignAddParam);

    /**
     * 编辑ERP基础数据方案设计表
     *
     * @author zhangp
     * @date  2025/04/28 17:18
     */
    void edit(ErpBasicProjectDesignEditParam erpBasicProjectDesignEditParam);

    /**
     * 删除ERP基础数据方案设计表
     *
     * @author zhangp
     * @date  2025/04/28 17:18
     */
    void delete(List<ErpBasicProjectDesignIdParam> erpBasicProjectDesignIdParamList);

    /**
     * 获取ERP基础数据方案设计表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:18
     */
    ErpBasicProjectDesign detail(ErpBasicProjectDesignIdParam erpBasicProjectDesignIdParam);

    /**
     * 获取ERP基础数据方案设计表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:18
     **/
    ErpBasicProjectDesign queryEntity(String id);

    JSONObject importProjectDesign(MultipartFile file);

    void addProductToProject(String projectId, String productId, BigDecimal quantity);
}
