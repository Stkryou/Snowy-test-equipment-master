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
package vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.service.impl;

import cn.afterturn.easypoi.cache.manager.POICacheManager;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.IoUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.enums.CellExtraTypeEnum;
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
import vip.xiaonuo.common.util.CommonResponseUtil;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.entity.QmsQualityManagementInspectionDefModel;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.param.*;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.util.ParseExcelListener;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.mapper.QmsQualityManagementInspectionDefModelMapper;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.service.QmsQualityManagementInspectionDefModelService;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.entity.QmsQualityManagmentInspectionItem;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.param.QmsQualityManagmentInspectionItemAddParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.service.QmsQualityManagmentInspectionItemService;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.service.impl.QmsQualityManagmentInspectionItemServiceImpl;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.service.QmsQualityManagmentInspectionProductOrderService;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.service.impl.QmsQmsQualityManagmentInspectionProductOrderServiceImpl;

/**
 * 质量管理_质检定义_模版Service接口实现类
 *
 * @author liyp
 * @date  2025/03/25 09:46
 **/
@Service
public class QmsQualityManagementInspectionDefModelServiceImpl extends ServiceImpl<QmsQualityManagementInspectionDefModelMapper, QmsQualityManagementInspectionDefModel> implements QmsQualityManagementInspectionDefModelService {

    @Autowired
    private QmsQualityManagmentInspectionItemServiceImpl qmsQualityManagmentInspectionItemService;

    @Autowired
    private QmsQualityManagmentInspectionProductOrderService qmsProductService;

    @Override
    public Page<QmsQualityManagementInspectionDefModel> page(QmsQualityManagementInspectionDefModelPageParam qmsQualityManagementInspectionDefModelPageParam) {
        QueryWrapper<QmsQualityManagementInspectionDefModel> queryWrapper = new QueryWrapper<QmsQualityManagementInspectionDefModel>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(qmsQualityManagementInspectionDefModelPageParam.getMoudleName())) {
            queryWrapper.lambda().eq(QmsQualityManagementInspectionDefModel::getMoudleName, qmsQualityManagementInspectionDefModelPageParam.getMoudleName());
        }
        if(ObjectUtil.isAllNotEmpty(qmsQualityManagementInspectionDefModelPageParam.getSortField(), qmsQualityManagementInspectionDefModelPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(qmsQualityManagementInspectionDefModelPageParam.getSortOrder());
            queryWrapper.orderBy(true, qmsQualityManagementInspectionDefModelPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(qmsQualityManagementInspectionDefModelPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(QmsQualityManagementInspectionDefModel::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(QmsQualityManagementInspectionDefModelAddParam qmsQualityManagementInspectionDefModelAddParam) {
        QmsQualityManagementInspectionDefModel qmsQualityManagementInspectionDefModel = BeanUtil.toBean(qmsQualityManagementInspectionDefModelAddParam, QmsQualityManagementInspectionDefModel.class);
        this.save(qmsQualityManagementInspectionDefModel);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(QmsQualityManagementInspectionDefModelEditParam qmsQualityManagementInspectionDefModelEditParam) {
        QmsQualityManagementInspectionDefModel qmsQualityManagementInspectionDefModel = this.queryEntity(qmsQualityManagementInspectionDefModelEditParam.getId());
        BeanUtil.copyProperties(qmsQualityManagementInspectionDefModelEditParam, qmsQualityManagementInspectionDefModel);
        this.updateById(qmsQualityManagementInspectionDefModel);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<QmsQualityManagementInspectionDefModelIdParam> qmsQualityManagementInspectionDefModelIdParamList) {
        // 执行删除先删除明细-然后模板
        for(QmsQualityManagementInspectionDefModelIdParam list: qmsQualityManagementInspectionDefModelIdParamList){
            qmsQualityManagmentInspectionItemService.getBaseMapper().rf(new QueryWrapper<QmsQualityManagmentInspectionItem>().lambda().eq(QmsQualityManagmentInspectionItem::getModelId, list.getId()));
        }
        this.getBaseMapper().rfList(CollStreamUtil.toList(qmsQualityManagementInspectionDefModelIdParamList, QmsQualityManagementInspectionDefModelIdParam::getId));
    }

    @Override
    public QmsQualityManagementInspectionDefModel detail(QmsQualityManagementInspectionDefModelIdParam qmsQualityManagementInspectionDefModelIdParam) {
        return this.queryEntity(qmsQualityManagementInspectionDefModelIdParam.getId());
    }

    @Override
    public QmsQualityManagementInspectionDefModel queryEntity(String id) {
        QmsQualityManagementInspectionDefModel qmsQualityManagementInspectionDefModel = this.getById(id);
        if(ObjectUtil.isEmpty(qmsQualityManagementInspectionDefModel)) {
            throw new CommonException("质量管理_质检定义_模版不存在，id值为：{}", id);
        }
        return qmsQualityManagementInspectionDefModel;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public JSONObject parseDefModel(MultipartFile file) {
        int successCount = 0;
        int errorCount = 0;
        JSONArray errorDetail = JSONUtil.createArray();
        File tempFile = null;
        try {
            QmsQualityManagementInspectionDefModel qmsQualityManagementInspectionDefModel = null;
            String modelName = file.getOriginalFilename().substring(0, file.getOriginalFilename().lastIndexOf("."));

            //模板是否存在
            QueryWrapper<QmsQualityManagementInspectionDefModel> qw = new QueryWrapper<QmsQualityManagementInspectionDefModel>().checkSqlInjection();
            qmsQualityManagementInspectionDefModel = this.getOne(qw.lambda().eq(QmsQualityManagementInspectionDefModel::getMoudleName, modelName));
            if(qmsQualityManagementInspectionDefModel != null){
                return JSONUtil.createObj().set("success", false).set("msg", "模板已存在").set("modelID", qmsQualityManagementInspectionDefModel.getId());
            }
            // 创建临时文件
            tempFile = FileUtil.writeBytes(file.getBytes(), FileUtil.file(FileUtil.getTmpDir() +
                    FileUtil.FILE_SEPARATOR + "qmsQualityManagmentInspectionItemTemplate.xlsx"));

            // 读取excel
            List<QmsQualityManagmentInspectionItemAddParam>  qmsQualityManagmentInspectionItemAddParamList =  EasyExcel.read(tempFile).head(QmsQualityManagmentInspectionItemAddParam.class)
                    .registerReadListener(new ParseExcelListener()) //注册监听器
                    .extraRead(CellExtraTypeEnum.MERGE) //合并单元格的处理
                    .sheet(0)
                    .headRowNumber(1)
                    .doReadSync();


            QmsQualityManagmentInspectionItemAddParam temp = qmsQualityManagmentInspectionItemAddParamList.get(0);
            String productNumber = temp.getProdectNumber();
            String prodcutName = temp.getProductName();
            String productSpecification = temp.getProductSpecification();

            if(ObjectUtil.hasEmpty(prodcutName, productNumber, productSpecification, modelName)) {
                return JSONUtil.createObj().set("success", false).set("msg", "模板必填字段存在空值，产品名称、产品编码、规格型号为必填");
            }

            //生成模板
            qmsQualityManagementInspectionDefModel = new QmsQualityManagementInspectionDefModel();
            qmsQualityManagementInspectionDefModel.setMoudleName(modelName);
            qmsQualityManagementInspectionDefModel.setProductNumber(productNumber);
            qmsQualityManagementInspectionDefModel.setProductName(prodcutName);
            qmsQualityManagementInspectionDefModel.setProductSpecification(productSpecification);

            this.saveOrUpdate(qmsQualityManagementInspectionDefModel);

            //生成质检明细
            for (int i = 0; i < qmsQualityManagmentInspectionItemAddParamList.size(); i++) {
                JSONObject jsonObject = qmsQualityManagmentInspectionItemService.parseQmsItemModel(qmsQualityManagmentInspectionItemAddParamList.get(i), i, qmsQualityManagementInspectionDefModel);
                if(jsonObject.getBool("success")) {
                    successCount += 1;
                } else {
                    errorCount += 1;
                    errorDetail.add(jsonObject);
                }
            }

            //更新生产生任务绑定的ModelId
            qmsProductService.updateModeId();

            return JSONUtil.createObj()
                    .set("totalCount", qmsQualityManagmentInspectionItemAddParamList.size())
                    .set("successCount", successCount)
                    .set("errorCount", errorCount)
                    .set("errorDetail", errorDetail);

        } catch (Exception e) {
            e.printStackTrace();
            log.error(">>> 质量管理模板导入失败：", e);
            throw new CommonException("质量管理模板导入失败");
        }finally {
            FileUtil.del(tempFile);
        }
    }

    public void getQmsModTemplate(HttpServletResponse response) throws IOException {
        try {
            InputStream inputStream = POICacheManager.getFile("qmsQualityManagmentInspectionItemTemplate.xlsx");
            byte[] bytes = IoUtil.readBytes(inputStream);
            CommonDownloadUtil.download("质检定义导入模板.xlsx", bytes, response);
        } catch (Exception e) {
            log.error(">>> 下载质检定义导入模板失败：", e);
            CommonResponseUtil.renderError(response, "下载质检定义导入模板失败");
        }
    }

    @Override
    public void exportModel(String[] ids, HttpServletResponse response) throws IOException {
        //获取选中的质检模版
        QueryWrapper<QmsQualityManagementInspectionDefModel> qw = new QueryWrapper<QmsQualityManagementInspectionDefModel>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(ids)){
            qw.lambda().in(QmsQualityManagementInspectionDefModel::getId, Arrays.stream(ids).collect(Collectors.toList()));
        }

        List<QmsQualityManagementInspectionDefModel> modelList = this.list(qw);

        if(ObjectUtil.isNotEmpty(modelList)){
            try {
                // 设置响应头
                String fileName = URLEncoder.encode("质检模板数据", "UTF-8").replaceAll("\\+", "%20");
                response.setContentType("application/zip");
                response.setCharacterEncoding("utf-8");
                response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + fileName + ".zip");

                // 创建ZIP输出流
                ZipOutputStream zipOut = new ZipOutputStream(response.getOutputStream());

                // 为每个model创建单独的Excel文件
                for (QmsQualityManagementInspectionDefModel model : modelList) {
                    QueryWrapper<QmsQualityManagmentInspectionItem> itemQW = new QueryWrapper<QmsQualityManagmentInspectionItem>().checkSqlInjection();
                    itemQW.lambda().eq(QmsQualityManagmentInspectionItem::getModelId, model.getId());
                    List<QmsQualityManagmentInspectionItem> itemList = qmsQualityManagmentInspectionItemService.list(itemQW);
                    List<QmsQualityManagementInspectionDefModelExportParam> exportList = new ArrayList<>();

                    if (ObjectUtil.isNotEmpty(itemList)) {
                        for (QmsQualityManagmentInspectionItem item : itemList) {
                            QmsQualityManagementInspectionDefModelExportParam exportParam = new QmsQualityManagementInspectionDefModelExportParam();
                            BeanUtil.copyProperties(item, exportParam);
                            exportParam.setProductNumber(model.getProductNumber());
                            exportParam.setProductName(model.getProductName());
                            exportParam.setProductSpecification(model.getProductSpecification());
                            exportList.add(exportParam);
                        }
                    }

                    // 创建Excel文件到内存
                    ByteArrayOutputStream excelOut = new ByteArrayOutputStream();
                    ExcelWriter excelWriter = EasyExcel.write(excelOut)
                            .head(QmsQualityManagementInspectionDefModelExportParam.class)
                            .build();

                    WriteSheet writeSheet = EasyExcel.writerSheet("Sheet1")
                            .head(QmsQualityManagementInspectionDefModelExportParam.class)
                            .build();

                    excelWriter.write(exportList, writeSheet);
                    excelWriter.close();

                    // 将Excel文件添加到ZIP
                    String safeSheetName = model.getMoudleName().replaceAll("[\\\\/:*?\"<>|]", "_");
                    if (safeSheetName.length() > 31) {
                        safeSheetName = safeSheetName.substring(0, 31); // 限制文件名长度
                    }
                    ZipEntry zipEntry = new ZipEntry(safeSheetName + ".xlsx");
                    zipOut.putNextEntry(zipEntry);
                    zipOut.write(excelOut.toByteArray());
                    zipOut.closeEntry();
                    excelOut.close();
                }

                // 完成ZIP打包
                zipOut.finish();
                zipOut.close();
            } catch (IOException e) {
                throw new RuntimeException("导出Excel失败", e);
            }

        }
    }

}
