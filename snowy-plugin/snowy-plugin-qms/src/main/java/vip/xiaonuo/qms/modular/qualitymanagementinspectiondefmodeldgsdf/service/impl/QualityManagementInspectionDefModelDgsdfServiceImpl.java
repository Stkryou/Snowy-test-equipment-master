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
package vip.xiaonuo.qms.modular.qualitymanagementinspectiondefmodeldgsdf.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.common.util.CommonPdfExport;
import vip.xiaonuo.qms.modular.glglinspectionreport.entity.QmsGlglInspectionReport;
import vip.xiaonuo.qms.modular.glglinspectionreport.param.QmsGlglInspectionReportIdParam;
import vip.xiaonuo.qms.modular.qualitymanagementinspectiondefmodeldgsdf.entity.QualityManagementInspectionDefModelDgsdf;
import vip.xiaonuo.qms.modular.qualitymanagementinspectiondefmodeldgsdf.mapper.QualityManagementInspectionDefModelDgsdfMapper;
import vip.xiaonuo.qms.modular.qualitymanagementinspectiondefmodeldgsdf.param.QualityManagementInspectionDefModelDgsdfAddParam;
import vip.xiaonuo.qms.modular.qualitymanagementinspectiondefmodeldgsdf.param.QualityManagementInspectionDefModelDgsdfEditParam;
import vip.xiaonuo.qms.modular.qualitymanagementinspectiondefmodeldgsdf.param.QualityManagementInspectionDefModelDgsdfIdParam;
import vip.xiaonuo.qms.modular.qualitymanagementinspectiondefmodeldgsdf.param.QualityManagementInspectionDefModelDgsdfPageParam;
import vip.xiaonuo.qms.modular.qualitymanagementinspectiondefmodeldgsdf.service.QualityManagementInspectionDefModelDgsdfService;
import vip.xiaonuo.sys.api.SysUserApi;

import java.io.IOException;
import java.io.OutputStream;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 质量管理-顶古山淀粉检验报告Service接口实现类
 *
 * @author zhangp
 * @date  2025/06/03 15:29
 **/
@Service
public class QualityManagementInspectionDefModelDgsdfServiceImpl extends ServiceImpl<QualityManagementInspectionDefModelDgsdfMapper, QualityManagementInspectionDefModelDgsdf> implements QualityManagementInspectionDefModelDgsdfService {

    @Autowired
    private SysUserApi sysUserApi;

    @Override
    public Page<QualityManagementInspectionDefModelDgsdf> page(QualityManagementInspectionDefModelDgsdfPageParam qualityManagementInspectionDefModelDgsdfPageParam) {
        QueryWrapper<QualityManagementInspectionDefModelDgsdf> queryWrapper = new QueryWrapper<QualityManagementInspectionDefModelDgsdf>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(qualityManagementInspectionDefModelDgsdfPageParam.getSampleNumber())) {
            queryWrapper.lambda().like(QualityManagementInspectionDefModelDgsdf::getSampleNumber, qualityManagementInspectionDefModelDgsdfPageParam.getSampleNumber());
        }
        if(ObjectUtil.isNotEmpty(qualityManagementInspectionDefModelDgsdfPageParam.getJcJl())) {
            queryWrapper.lambda().like(QualityManagementInspectionDefModelDgsdf::getJcJl, qualityManagementInspectionDefModelDgsdfPageParam.getJcJl());
        }
        if(ObjectUtil.isNotEmpty(qualityManagementInspectionDefModelDgsdfPageParam.getName())) {
            queryWrapper.lambda().like(QualityManagementInspectionDefModelDgsdf::getName, qualityManagementInspectionDefModelDgsdfPageParam.getName());
        }
        if(ObjectUtil.isAllNotEmpty(qualityManagementInspectionDefModelDgsdfPageParam.getSortField(), qualityManagementInspectionDefModelDgsdfPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(qualityManagementInspectionDefModelDgsdfPageParam.getSortOrder());
            queryWrapper.orderBy(true, qualityManagementInspectionDefModelDgsdfPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(qualityManagementInspectionDefModelDgsdfPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(QualityManagementInspectionDefModelDgsdf::getId);
        }
        Page<QualityManagementInspectionDefModelDgsdf> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);
        try{
            // 1. 直接收集 userId -> record 的映射，方便后续处理
            Map<String, QualityManagementInspectionDefModelDgsdf> recordMap = page.getRecords().stream()
                    .collect(Collectors.toMap(
                            record -> Objects.toString(record.getInspector(), "").replaceAll("\\D", ""), // userId
                            record -> record,
                            (existing, replacement) -> existing // 有重复key时保留第一个
                    ));

            // 2. 查询用户列表
            List<JSONObject> userList = sysUserApi.getUserListByIdListWithoutException(new ArrayList<>(recordMap.keySet()));

            // 3. 直接赋值
            userList.forEach(user -> {
                String userId = user.getStr("id");
                String name = user.getStr("name");
                QualityManagementInspectionDefModelDgsdf record = recordMap.get(userId);
                if (record != null) {
                    record.setClerkName(name);
                }
            });
        }catch (Exception e){
            e.printStackTrace();
            throw new CommonException("查询失败");
        }

        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(QualityManagementInspectionDefModelDgsdfAddParam qualityManagementInspectionDefModelDgsdfAddParam) {
        QualityManagementInspectionDefModelDgsdf qualityManagementInspectionDefModelDgsdf = BeanUtil.toBean(qualityManagementInspectionDefModelDgsdfAddParam, QualityManagementInspectionDefModelDgsdf.class);
        this.save(qualityManagementInspectionDefModelDgsdf);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(QualityManagementInspectionDefModelDgsdfEditParam qualityManagementInspectionDefModelDgsdfEditParam) {
        QualityManagementInspectionDefModelDgsdf qualityManagementInspectionDefModelDgsdf = this.queryEntity(qualityManagementInspectionDefModelDgsdfEditParam.getId());
        BeanUtil.copyProperties(qualityManagementInspectionDefModelDgsdfEditParam, qualityManagementInspectionDefModelDgsdf);
        this.updateById(qualityManagementInspectionDefModelDgsdf);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<QualityManagementInspectionDefModelDgsdfIdParam> qualityManagementInspectionDefModelDgsdfIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(qualityManagementInspectionDefModelDgsdfIdParamList, QualityManagementInspectionDefModelDgsdfIdParam::getId));
    }

    @Override
    public QualityManagementInspectionDefModelDgsdf detail(QualityManagementInspectionDefModelDgsdfIdParam qualityManagementInspectionDefModelDgsdfIdParam) {
        return this.queryEntity(qualityManagementInspectionDefModelDgsdfIdParam.getId());
    }

    @Override
    public QualityManagementInspectionDefModelDgsdf queryEntity(String id) {
        QualityManagementInspectionDefModelDgsdf qualityManagementInspectionDefModelDgsdf = this.getById(id);
        if(ObjectUtil.isEmpty(qualityManagementInspectionDefModelDgsdf)) {
            throw new CommonException("质量管理-顶古山淀粉检验报告不存在，id值为：{}", id);
        }
        return qualityManagementInspectionDefModelDgsdf;
    }

    @Override
    public void exportPdf(QualityManagementInspectionDefModelDgsdfIdParam idParam, HttpServletResponse response) throws IOException {
        if(ObjectUtil.isEmpty(idParam)){
            throw new CommonException("该报告不存在");
        }
        QualityManagementInspectionDefModelDgsdf report = this.getById(idParam.getId());
        if(ObjectUtil.isNotEmpty(report.getInspector())){
            JSONObject user = sysUserApi.getUserByIdWithException(report.getInspector().replaceAll("\\D", ""));
            if(ObjectUtil.isNotEmpty(user)){
                report.setClerkName(user.getStr("name"));
            }
        }
        // 转换为Map
        Map<String, Object> reportData = BeanUtil.beanToMap(report);
        // 可以添加额外数据
        reportData.put("currentDate", new Date());

        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "inline; filename=inspection-report-" + reportData.get("name") + ".pdf");

        String templateName = "inspection-report-dianfen";
        byte[] pdfBytes = CommonPdfExport.generateInspectionReport(templateName, reportData);

        try (OutputStream out = response.getOutputStream()) {
            out.write(pdfBytes);
            out.flush();
        }
    }

}
