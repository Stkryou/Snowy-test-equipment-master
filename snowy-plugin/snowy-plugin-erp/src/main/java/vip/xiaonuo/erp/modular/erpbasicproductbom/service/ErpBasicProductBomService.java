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
package vip.xiaonuo.erp.modular.erpbasicproductbom.service;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.erp.modular.erpbasicproductbom.entity.ErpBasicProductBom;
import vip.xiaonuo.erp.modular.erpbasicproductbom.param.ErpBasicProductBomAddParam;
import vip.xiaonuo.erp.modular.erpbasicproductbom.param.ErpBasicProductBomEditParam;
import vip.xiaonuo.erp.modular.erpbasicproductbom.param.ErpBasicProductBomIdParam;
import vip.xiaonuo.erp.modular.erpbasicproductbom.param.ErpBasicProductBomPageParam;
import vip.xiaonuo.erp.modular.erpbasicproductbom.param.vo.BomNodeVO;

import java.util.List;

/**
 * ERP基础数据产品BOM表Service接口
 *
 * @author zhangp
 * @date  2025/04/28 17:16
 **/
public interface ErpBasicProductBomService extends IService<ErpBasicProductBom> {

    /**
     * 获取ERP基础数据产品BOM表分页
     *
     * @author zhangp
     * @date  2025/04/28 17:16
     */
    Page<ErpBasicProductBom> page(ErpBasicProductBomPageParam erpBasicProductBomPageParam);

    /**
     * 添加ERP基础数据产品BOM表
     *
     * @author zhangp
     * @date  2025/04/28 17:16
     */
    void add(ErpBasicProductBomAddParam erpBasicProductBomAddParam);

    /**
     * 编辑ERP基础数据产品BOM表
     *
     * @author zhangp
     * @date  2025/04/28 17:16
     */
    void edit(ErpBasicProductBomEditParam erpBasicProductBomEditParam);

    /**
     * 删除ERP基础数据产品BOM表
     *
     * @author zhangp
     * @date  2025/04/28 17:16
     */
    void delete(List<ErpBasicProductBomIdParam> erpBasicProductBomIdParamList);

    /**
     * 获取ERP基础数据产品BOM表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:16
     */
    ErpBasicProductBom detail(ErpBasicProductBomIdParam erpBasicProductBomIdParam);

    /**
     * 获取ERP基础数据产品BOM表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:16
     **/
    ErpBasicProductBom queryEntity(String id);

    JSONObject importBom(MultipartFile file);

    List<BomNodeVO> getBomTree(String productId);

    List<BomNodeVO> generateProjectBom(String projectId);
}
