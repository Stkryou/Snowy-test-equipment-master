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

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.enums.CellExtraTypeEnum;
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
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.entity.QmsQualityManagementInspectionDefModel;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.util.ParseExcelListener;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.mapper.QmsQualityManagementInspectionDefModelMapper;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.param.QmsQualityManagementInspectionDefModelAddParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.param.QmsQualityManagementInspectionDefModelEditParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.param.QmsQualityManagementInspectionDefModelIdParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.param.QmsQualityManagementInspectionDefModelPageParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.service.QmsQualityManagementInspectionDefModelService;

import java.io.File;
import java.util.List;

import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.param.QmsQualityManagmentInspectionItemAddParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.service.QmsQualityManagmentInspectionItemService;

/**
 * 质量管理_质检定义_模版Service接口实现类
 *
 * @author liyp
 * @date  2025/03/25 09:46
 **/
@Service
public class QmsQualityManagementInspectionDefModelServiceImpl extends ServiceImpl<QmsQualityManagementInspectionDefModelMapper, QmsQualityManagementInspectionDefModel> implements QmsQualityManagementInspectionDefModelService {

    @Autowired
    private QmsQualityManagmentInspectionItemService qmsQualityManagmentInspectionItemService;

    @Override
    public Page<QmsQualityManagementInspectionDefModel> page(QmsQualityManagementInspectionDefModelPageParam qmsQualityManagementInspectionDefModelPageParam) {
        QueryWrapper<QmsQualityManagementInspectionDefModel> queryWrapper = new QueryWrapper<QmsQualityManagementInspectionDefModel>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(qmsQualityManagementInspectionDefModelPageParam.getMoudleName())) {
            queryWrapper.lambda().like(QmsQualityManagementInspectionDefModel::getMoudleName, qmsQualityManagementInspectionDefModelPageParam.getMoudleName());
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
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(qmsQualityManagementInspectionDefModelIdParamList, QmsQualityManagementInspectionDefModelIdParam::getId));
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
        File tempFile = null;
        try {
            //生成模板
            QmsQualityManagementInspectionDefModel qmsQualityManagementInspectionDefModel = new QmsQualityManagementInspectionDefModel();
            qmsQualityManagementInspectionDefModel.setMoudleName(file.getOriginalFilename().substring(0, file.getOriginalFilename().lastIndexOf(".")));
            this.saveOrUpdate(qmsQualityManagementInspectionDefModel);

            JSONArray errorDetail = JSONUtil.createArray();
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
            for (int i = 0; i < qmsQualityManagmentInspectionItemAddParamList.size(); i++) {
                JSONObject jsonObject = qmsQualityManagmentInspectionItemService.parseQmsItemModel(qmsQualityManagmentInspectionItemAddParamList.get(i), i, qmsQualityManagementInspectionDefModel.getId());
                if(jsonObject.getBool("success")) {
                    successCount += 1;
                } else {
                    errorCount += 1;
                    errorDetail.add(jsonObject);
                }
            }
            return JSONUtil.createObj()
                    .set("totalCount", qmsQualityManagmentInspectionItemAddParamList.size())
                    .set("successCount", successCount)
                    .set("errorCount", errorCount)
                    .set("errorDetail", errorDetail);
        } catch (Exception e) {
            e.printStackTrace();
            log.error(">>> 质量管理模板失败：", e);
            throw new CommonException("质量管理模板失败");
        }finally {
            FileUtil.del(tempFile);
        }
    }

}
