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
package vip.xiaonuo.erp.modular.erpbasicproduct.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.common.util.CommonDownloadUtil;
import vip.xiaonuo.common.util.CommonExcelUtil;
import vip.xiaonuo.common.util.CommonResponseUtil;
import vip.xiaonuo.common.util.FieldHandler;
import vip.xiaonuo.erp.modular.erpbasicproduct.entity.ErpBasicProduct;
import vip.xiaonuo.erp.modular.erpbasicproduct.mapper.ErpBasicProductMapper;
import vip.xiaonuo.erp.modular.erpbasicproduct.param.ErpBasicProductAddParam;
import vip.xiaonuo.erp.modular.erpbasicproduct.param.ErpBasicProductEditParam;
import vip.xiaonuo.erp.modular.erpbasicproduct.param.ErpBasicProductIdParam;
import vip.xiaonuo.erp.modular.erpbasicproduct.param.ErpBasicProductPageParam;
import vip.xiaonuo.erp.modular.erpbasicproduct.service.ErpBasicProductService;
import vip.xiaonuo.erp.modular.erpbasicprojectdesign.service.ErpBasicProjectDesignService;

import java.io.File;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * ERP基础数据产品表Service接口实现类
 *
 * @author zhangp
 * @date  2025/04/28 17:13
 **/
@Service
public class ErpBasicProductServiceImpl extends ServiceImpl<ErpBasicProductMapper, ErpBasicProduct> implements ErpBasicProductService {

    @Autowired
    private ErpBasicProjectDesignService designService;

    @Override
    public Page<ErpBasicProduct> page(ErpBasicProductPageParam erpBasicProductPageParam) {
        QueryWrapper<ErpBasicProduct> queryWrapper = new QueryWrapper<ErpBasicProduct>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(erpBasicProductPageParam.getNumber())) {
            queryWrapper.lambda().eq(ErpBasicProduct::getNumber, erpBasicProductPageParam.getNumber());
        }
        if(ObjectUtil.isNotEmpty(erpBasicProductPageParam.getType())) {
            queryWrapper.lambda().eq(ErpBasicProduct::getType, erpBasicProductPageParam.getType());
        }
        if(ObjectUtil.isNotEmpty(erpBasicProductPageParam.getName())) {
            queryWrapper.lambda().like(ErpBasicProduct::getName, erpBasicProductPageParam.getName());
        }
        if(ObjectUtil.isNotEmpty(erpBasicProductPageParam.getProjectDesignId())){
            queryWrapper.lambda().like(ErpBasicProduct::getProjectDesignId, erpBasicProductPageParam.getProjectDesignId());
        }
        if(ObjectUtil.isAllNotEmpty(erpBasicProductPageParam.getSortField(), erpBasicProductPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(erpBasicProductPageParam.getSortOrder());
            queryWrapper.orderBy(true, erpBasicProductPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(erpBasicProductPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ErpBasicProduct::getId);
        }
        Page<ErpBasicProduct> productPage = this.page(CommonPageRequest.defaultPage(), queryWrapper);

        return productPage;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ErpBasicProductAddParam erpBasicProductAddParam) {
        ErpBasicProduct erpBasicProduct = BeanUtil.toBean(erpBasicProductAddParam, ErpBasicProduct.class);
        this.save(erpBasicProduct);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ErpBasicProductEditParam erpBasicProductEditParam) {
        ErpBasicProduct erpBasicProduct = this.queryEntity(erpBasicProductEditParam.getId());
        BeanUtil.copyProperties(erpBasicProductEditParam, erpBasicProduct);
        this.updateById(erpBasicProduct);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ErpBasicProductIdParam> erpBasicProductIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(erpBasicProductIdParamList, ErpBasicProductIdParam::getId));
    }

    @Override
    public ErpBasicProduct detail(ErpBasicProductIdParam erpBasicProductIdParam) {
        return this.queryEntity(erpBasicProductIdParam.getId());
    }

    @Override
    public ErpBasicProduct queryEntity(String id) {
        ErpBasicProduct erpBasicProduct = this.getById(id);
        if(ObjectUtil.isEmpty(erpBasicProduct)) {
            throw new CommonException("ERP基础数据产品表不存在，id值为：{}", id);
        }
        return erpBasicProduct;
    }

    @Override
    public JSONObject importProduct(MultipartFile file){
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
                    FileUtil.FILE_SEPARATOR + "erpProductTemplate.xlsx"));

            // 读取excel
            List<ErpBasicProductAddParam>  productList =  EasyExcel.read(tempFile).head(ErpBasicProductAddParam.class)
                    .sheet(0)
                    .headRowNumber(1)
                    .doReadSync();

            //导入数据
            for (int i = 0; i < productList.size(); i++) {
                JSONObject jsonObject = parseFile(productList.get(i), i);
                if(jsonObject.getBool("success")) {
                    successCount += 1;
                } else {
                    errorCount += 1;
                    errorDetail.add(jsonObject);
                }
            }

            return JSONUtil.createObj()
                    .set("totalCount", productList.size())
                    .set("successCount", successCount)
                    .set("errorCount", errorCount)
                    .set("errorDetail", errorDetail);

        }catch (Exception e){
            e.printStackTrace();
            log.error(">>> 导入客户表失败");
            throw new CommonException("导入客户表失败");
        }finally {
            FileUtil.del(tempFile);
        }
    }

    private JSONObject parseFile(ErpBasicProductAddParam productAddParam, int i){
        try{
            ErpBasicProduct product = new ErpBasicProduct();

            //产品编码
            product.setNumber(productAddParam.getNumber());
            //产品属性
            product.setType(productAddParam.getType());
            //产品类型
            product.setAttribute(productAddParam.getAttribute());
            //产品名称
            product.setName(productAddParam.getName());
            //品牌
            product.setBrand(productAddParam.getBrand());
            //规格型号
            product.setSpecification(productAddParam.getSpecification());
            //单位
            product.setUnit(productAddParam.getUnit());
            //选择方案设计
            product.setProjectDesignName(productAddParam.getProjectDesignName());
            //获取方式
            product.setGainWay(productAddParam.getGainWay());
            //成本
            product.setCost(productAddParam.getCost());
            //标准售价
            product.setPrice(productAddParam.getPrice());
            //产品权限
            product.setProductPermission(productAddParam.getProductPermission());
            //当前库存数
            product.setQuantity(productAddParam.getQuantity());
            //可用库存数
            product.setEnableQuantity(productAddParam.getEnableQuantity());

            this.saveOrUpdate(product);

            return JSONUtil.createObj().set("success", true);
        }catch (Exception e){
            e.printStackTrace();
            log.error(">>> 数据导入异常：", e);
            return JSONUtil.createObj().set("success", false).set("index", i + 1).set("msg", "数据导入异常");
        }
    }

    @Override
    public void exportProduct(HttpServletResponse response) throws IOException {
        QueryWrapper<ErpBasicProduct> queryWrapper = new QueryWrapper<ErpBasicProduct>().checkSqlInjection();
        queryWrapper.lambda().orderByAsc(ErpBasicProduct::getId);
        List<ErpBasicProduct> productList = this.list(queryWrapper);

        File resultFile = null;
        //获取日期后缀生成文件名称
        String str = LocalDateTimeUtil.now().toString();
        String suffix = str.replaceAll("[^0-9]", "").substring(0, 14);
        String fileName = "产品信息" + suffix + ".xlsx";
        String encodeFileName = URLEncoder.encode(fileName, StandardCharsets.UTF_8);
        try{
            // 生成临时导出文件
//            resultFile = FileUtil.file(FileUtil.getTmpDir() + FileUtil.FILE_SEPARATOR + "产品信息"+ suffix +".xlsx");
//            if(productList != null){
//                try (ExcelWriter excelWriter = EasyExcel.write(resultFile, ErpBasicProduct.class).build()) {
//                    WriteSheet writeSheet = EasyExcel.writerSheet("检验信息").build();
//                    excelWriter.write(productList, writeSheet);
//                }
//                CommonDownloadUtil.download(resultFile, response);
//            }
            List<FieldHandler<?>> fieldHandlers = Arrays.asList(
                    new FieldHandler<>("产品编码", product -> ((ErpBasicProduct) product).getNumber()),
                    new FieldHandler<>("产品属性", product -> ((ErpBasicProduct) product).getAttribute()),
                    new FieldHandler<>("产品类型", product -> ((ErpBasicProduct) product).getType()),
                    new FieldHandler<>("产品名称", product -> ((ErpBasicProduct) product).getName()),
                    new FieldHandler<>("品牌", product -> ((ErpBasicProduct) product).getBrand()),
                    new FieldHandler<>("规格型号", product -> ((ErpBasicProduct) product).getSpecification()),
                    new FieldHandler<>("单位", product -> ((ErpBasicProduct) product).getUnit()),
                    new FieldHandler<>("方案设计ID", product -> ((ErpBasicProduct) product).getProjectDesignId()),
                    new FieldHandler<>("选择方案设计", product -> ((ErpBasicProduct) product).getProjectDesignName()),
                    new FieldHandler<>("获取方式", product -> ((ErpBasicProduct) product).getGainWay()),
                    new FieldHandler<>("成本(单价/元)", product -> ((ErpBasicProduct) product).getCost()),
                    new FieldHandler<>("标准售价(含税)/元", product -> ((ErpBasicProduct) product).getPrice()),
                    new FieldHandler<>("产品权限", product -> ((ErpBasicProduct) product).getProductPermission()),
                    new FieldHandler<>("当前库存数", product -> ((ErpBasicProduct) product).getQuantity()),
                    new FieldHandler<>("可用库存数", product -> ((ErpBasicProduct) product).getEnableQuantity())
            );
            CommonExcelUtil excelUtil = new CommonExcelUtil();
            excelUtil.exportToExcel(this.list(queryWrapper), encodeFileName, response, fieldHandlers);
        }catch (Exception e){
            log.error(">>> 导出失败：", e);
            CommonResponseUtil.renderError(response, "导出失败");
        }finally {
            // 删除临时文件
            if(ObjectUtil.isNotEmpty(resultFile)) {
                FileUtil.del(resultFile);
            }
        }
    }

}
