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
package vip.xiaonuo.erp.modular.erpbasicproduct.service;

import cn.hutool.json.JSONObject;
//import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.erp.modular.erpbasicproduct.entity.ErpBasicProduct;
import vip.xiaonuo.erp.modular.erpbasicproduct.param.ErpBasicProductAddParam;
import vip.xiaonuo.erp.modular.erpbasicproduct.param.ErpBasicProductEditParam;
import vip.xiaonuo.erp.modular.erpbasicproduct.param.ErpBasicProductIdParam;
import vip.xiaonuo.erp.modular.erpbasicproduct.param.ErpBasicProductPageParam;

import java.io.IOException;
import java.util.List;

/**
 * ERP基础数据产品表Service接口
 *
 * @author zhangp
 * @date  2025/04/28 17:13
 **/
public interface ErpBasicProductService extends IService<ErpBasicProduct> {

    /**
     * 获取ERP基础数据产品表分页
     *
     * @author zhangp
     * @date  2025/04/28 17:13
     */
    Page<ErpBasicProduct> page(ErpBasicProductPageParam erpBasicProductPageParam);

    /**
     * 添加ERP基础数据产品表
     *
     * @author zhangp
     * @date  2025/04/28 17:13
     */
    void add(ErpBasicProductAddParam erpBasicProductAddParam);

    /**
     * 编辑ERP基础数据产品表
     *
     * @author zhangp
     * @date  2025/04/28 17:13
     */
    void edit(ErpBasicProductEditParam erpBasicProductEditParam);

    /**
     * 删除ERP基础数据产品表
     *
     * @author zhangp
     * @date  2025/04/28 17:13
     */
    void delete(List<ErpBasicProductIdParam> erpBasicProductIdParamList);

    /**
     * 获取ERP基础数据产品表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:13
     */
    ErpBasicProduct detail(ErpBasicProductIdParam erpBasicProductIdParam);

    /**
     * 获取ERP基础数据产品表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:13
     **/
    ErpBasicProduct queryEntity(String id);

    /**
     *
     * 导入产品信息
     * @param file
     * @return
     */
    JSONObject importProduct(MultipartFile file);

    //导出产品信息
    void exportProduct(HttpServletResponse response) throws IOException;

    //导出分类信息
    JSONObject getProductCategories();

}
