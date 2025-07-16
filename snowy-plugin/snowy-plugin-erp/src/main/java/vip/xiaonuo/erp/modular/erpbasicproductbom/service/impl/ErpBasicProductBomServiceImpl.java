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
package vip.xiaonuo.erp.modular.erpbasicproductbom.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.alibaba.excel.EasyExcel;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.erp.modular.erpbasicproduct.service.ErpBasicProductService;
import vip.xiaonuo.erp.modular.erpbasicproductbom.entity.ErpBasicProductBom;
import vip.xiaonuo.erp.modular.erpbasicproductbom.mapper.ErpBasicProductBomMapper;
import vip.xiaonuo.erp.modular.erpbasicproductbom.param.ErpBasicProductBomAddParam;
import vip.xiaonuo.erp.modular.erpbasicproductbom.param.ErpBasicProductBomEditParam;
import vip.xiaonuo.erp.modular.erpbasicproductbom.param.ErpBasicProductBomIdParam;
import vip.xiaonuo.erp.modular.erpbasicproductbom.param.ErpBasicProductBomPageParam;
import vip.xiaonuo.erp.modular.erpbasicproductbom.param.vo.BomNodeVO;
import vip.xiaonuo.erp.modular.erpbasicproductbom.service.ErpBasicProductBomService;
import vip.xiaonuo.erp.modular.erpbasicprojectdesign.service.ErpBasicProjectDesignService;
import vip.xiaonuo.erp.modular.erpbasicprojectproduct.entity.ErpBasicProjectProduct;
import vip.xiaonuo.erp.modular.erpbasicprojectproduct.service.ErpBasicProjectProductService;

import java.io.File;
import java.util.List;
import java.util.stream.Collectors;

/**
 * ERP基础数据产品BOM表Service接口实现类
 *
 * @author zhangp
 * @date  2025/04/28 17:16
 **/
@Service
public class ErpBasicProductBomServiceImpl extends ServiceImpl<ErpBasicProductBomMapper, ErpBasicProductBom> implements ErpBasicProductBomService {


    @Autowired
    private ErpBasicProjectDesignService designService;

    @Autowired
    private ErpBasicProductService productService;

    @Autowired
    private ErpBasicProjectProductService projectProductService;

    @Override
    public Page<ErpBasicProductBom> page(ErpBasicProductBomPageParam erpBasicProductBomPageParam) {
        QueryWrapper<ErpBasicProductBom> queryWrapper = new QueryWrapper<ErpBasicProductBom>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(erpBasicProductBomPageParam.getNumber())) {
            queryWrapper.lambda().eq(ErpBasicProductBom::getNumber, erpBasicProductBomPageParam.getNumber());
        }
        if(ObjectUtil.isNotEmpty(erpBasicProductBomPageParam.getProjectDesignId())){
            queryWrapper.lambda().eq(ErpBasicProductBom::getProjectDesignId, erpBasicProductBomPageParam.getProjectDesignId());
        }
        if(ObjectUtil.isAllNotEmpty(erpBasicProductBomPageParam.getSortField(), erpBasicProductBomPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(erpBasicProductBomPageParam.getSortOrder());
            queryWrapper.orderBy(true, erpBasicProductBomPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(erpBasicProductBomPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ErpBasicProductBom::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ErpBasicProductBomAddParam erpBasicProductBomAddParam) {
        ErpBasicProductBom erpBasicProductBom = BeanUtil.toBean(erpBasicProductBomAddParam, ErpBasicProductBom.class);
        this.save(erpBasicProductBom);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ErpBasicProductBomEditParam erpBasicProductBomEditParam) {
        ErpBasicProductBom erpBasicProductBom = this.queryEntity(erpBasicProductBomEditParam.getId());
        BeanUtil.copyProperties(erpBasicProductBomEditParam, erpBasicProductBom);
        this.updateById(erpBasicProductBom);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ErpBasicProductBomIdParam> erpBasicProductBomIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(erpBasicProductBomIdParamList, ErpBasicProductBomIdParam::getId));
    }

    @Override
    public ErpBasicProductBom detail(ErpBasicProductBomIdParam erpBasicProductBomIdParam) {
        return this.queryEntity(erpBasicProductBomIdParam.getId());
    }

    @Override
    public ErpBasicProductBom queryEntity(String id) {
        ErpBasicProductBom erpBasicProductBom = this.getById(id);
        if(ObjectUtil.isEmpty(erpBasicProductBom)) {
            throw new CommonException("ERP基础数据产品BOM表不存在，id值为：{}", id);
        }
        return erpBasicProductBom;
    }

    @Override
    public JSONObject importBom(MultipartFile file){
        //成功数
        int successCount = 0;
        //失败数
        int errorCount = 0;
        //错误详情
        JSONArray errorDetail = JSONUtil.createArray();
        //临时文件
        File tempFile = null;
        try{
            // 创建临时文件
            tempFile = FileUtil.writeBytes(file.getBytes(), FileUtil.file(FileUtil.getTmpDir() +
                    FileUtil.FILE_SEPARATOR + "erpBomTemplate.xlsx"));

            // 读取excel
            List<ErpBasicProductBomAddParam>  bomList =  EasyExcel.read(tempFile).head(ErpBasicProductBomAddParam.class)
                    .sheet(0)
                    .headRowNumber(1)
                    .doReadSync();

            //导入数据
            for (int i = 0; i < bomList.size(); i++) {
                JSONObject jsonObject = parseFile(bomList.get(i), i);
                if(jsonObject.getBool("success")) {
                    successCount += 1;
                } else {
                    errorCount += 1;
                    errorDetail.add(jsonObject);
                }
            }

            return JSONUtil.createObj()
                    .set("totalCount", bomList.size())
                    .set("successCount", successCount)
                    .set("errorCount", errorCount)
                    .set("errorDetail", errorDetail);

        }catch (Exception e){
            e.printStackTrace();
            log.error(">>> 导入BOM表失败");
            throw new CommonException("导入BOM表失败");
        }finally {
            FileUtil.del(tempFile);
        }
    }

    private JSONObject parseFile(ErpBasicProductBomAddParam bomAddParam, int i){
        try{
            ErpBasicProductBom bom = new ErpBasicProductBom();

            //方案设计
            bom.setProjectDesignName(bomAddParam.getProjectDesignName());
            //产品
            bom.setProductId(bomAddParam.getProductId());
            //BOM编码
            bom.setNumber(bomAddParam.getNumber());
            //生产工序
            bom.setSelectedProcess(bomAddParam.getSelectedProcess());
            //工序编码
            bom.setProcessNumber(bomAddParam.getProcessNumber());
            //工序名称
            bom.setProcessName(bomAddParam.getProcessName());
            //生产班组
            bom.setTeam(bomAddParam.getTeam());
            //产品名称
            bom.setProductName(bomAddParam.getProductName());
            //产品编码
            bom.setProductNumber(bomAddParam.getProductNumber());
            //客户名称
            bom.setCustomeName(bomAddParam.getCustomeName());
            //客户编码
            bom.setCustomeNumber(bomAddParam.getCustomeNumber());
            //报价单编码
            bom.setQuotationId(bomAddParam.getQuotationId());

            this.saveOrUpdate(bom);

            return JSONUtil.createObj().set("success", true);
        }catch (Exception e){
            e.printStackTrace();
            log.error(">>> 数据导入异常：", e);
            return JSONUtil.createObj().set("success", false).set("index", i + 1).set("msg", "数据导入异常");
        }
    }

    @Override
    public List<BomNodeVO> getBomTree(String productId) {
        List<ErpBasicProductBom> childBoms = this.findByParentProductId(productId);
        return childBoms.stream()
                .map(bom -> {
                    BomNodeVO node = new BomNodeVO();
                    node.setProduct(productService.getById(bom.getComponentProductId()));
                    node.setQuantity(bom.getQuantity());
                    node.setChildren(getBomTree(bom.getComponentProductId())); // 递归调用
                    return node;
                })
                .collect(Collectors.toList());
    }

    private List<ErpBasicProductBom> findByParentProductId(String productId){
        QueryWrapper<ErpBasicProductBom> queryWrapper = new QueryWrapper<ErpBasicProductBom>().checkSqlInjection();
        queryWrapper.lambda().eq(ErpBasicProductBom::getParentProductId, productId);

        return this.list(queryWrapper);
    }

    @Override
    public List<BomNodeVO> generateProjectBom(String projectId) {
        List<ErpBasicProjectProduct> projectProducts = projectProductService.list(
                new QueryWrapper<ErpBasicProjectProduct>().lambda().eq(ErpBasicProjectProduct::getProjectId, projectId)
        );
        return projectProducts.stream()
                .map(pp -> {
                    BomNodeVO root = new BomNodeVO();
                    root.setProduct(productService.getById(pp.getProductId()));
                    root.setQuantity(pp.getQuantity());
                    root.setChildren(this.getBomTree(pp.getProductId())); // 调用BomService
                    return root;
                })
                .collect(Collectors.toList());
    }

}
