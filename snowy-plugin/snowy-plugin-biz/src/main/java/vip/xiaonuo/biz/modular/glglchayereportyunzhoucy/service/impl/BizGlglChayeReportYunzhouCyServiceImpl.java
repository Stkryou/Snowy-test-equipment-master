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
package vip.xiaonuo.biz.modular.glglchayereportyunzhoucy.service.impl;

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
import vip.xiaonuo.biz.modular.glglchayereportyunzhoucy.entity.BizGlglChayeReportYunzhouCy;
import vip.xiaonuo.biz.modular.glglchayereportyunzhoucy.mapper.BizGlglChayeReportYunzhouCyMapper;
import vip.xiaonuo.biz.modular.glglchayereportyunzhoucy.param.BizGlglChayeReportYunzhouCyAddParam;
import vip.xiaonuo.biz.modular.glglchayereportyunzhoucy.param.BizGlglChayeReportYunzhouCyEditParam;
import vip.xiaonuo.biz.modular.glglchayereportyunzhoucy.param.BizGlglChayeReportYunzhouCyIdParam;
import vip.xiaonuo.biz.modular.glglchayereportyunzhoucy.param.BizGlglChayeReportYunzhouCyPageParam;
import vip.xiaonuo.biz.modular.glglchayereportyunzhoucy.service.BizGlglChayeReportYunzhouCyService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.common.util.CommonPdfExport;
import vip.xiaonuo.sys.api.SysUserApi;


import java.io.IOException;
import java.io.OutputStream;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 质量管理-云州茶业检验报告Service接口实现类
 *
 * @author gouyu
 * @date  2025/07/28 17:30
 **/
@Service
public class BizGlglChayeReportYunzhouCyServiceImpl extends ServiceImpl<BizGlglChayeReportYunzhouCyMapper, BizGlglChayeReportYunzhouCy> implements BizGlglChayeReportYunzhouCyService {

    @Autowired
    private SysUserApi sysUserApi;

    @Override
    public Page<BizGlglChayeReportYunzhouCy> page(BizGlglChayeReportYunzhouCyPageParam bizGlglChayeReportYunzhouCyPageParam) {
        QueryWrapper<BizGlglChayeReportYunzhouCy> queryWrapper = new QueryWrapper<BizGlglChayeReportYunzhouCy>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizGlglChayeReportYunzhouCyPageParam.getStartJyrq()) && ObjectUtil.isNotEmpty(bizGlglChayeReportYunzhouCyPageParam.getEndJyrq())) {
            queryWrapper.lambda().between(BizGlglChayeReportYunzhouCy::getJyrq, bizGlglChayeReportYunzhouCyPageParam.getStartJyrq(), bizGlglChayeReportYunzhouCyPageParam.getEndJyrq());
        }
        if(ObjectUtil.isNotEmpty(bizGlglChayeReportYunzhouCyPageParam.getStartScrq()) && ObjectUtil.isNotEmpty(bizGlglChayeReportYunzhouCyPageParam.getEndScrq())) {
            queryWrapper.lambda().between(BizGlglChayeReportYunzhouCy::getScrq, bizGlglChayeReportYunzhouCyPageParam.getStartScrq(), bizGlglChayeReportYunzhouCyPageParam.getEndScrq());
        }
        if(ObjectUtil.isNotEmpty(bizGlglChayeReportYunzhouCyPageParam.getZldj())) {
            queryWrapper.lambda().like(BizGlglChayeReportYunzhouCy::getZldj, bizGlglChayeReportYunzhouCyPageParam.getZldj());
        }
        if(ObjectUtil.isNotEmpty(bizGlglChayeReportYunzhouCyPageParam.getCpmc())) {
            queryWrapper.lambda().like(BizGlglChayeReportYunzhouCy::getCpmc, bizGlglChayeReportYunzhouCyPageParam.getCpmc());
        }
        if(ObjectUtil.isAllNotEmpty(bizGlglChayeReportYunzhouCyPageParam.getSortField(), bizGlglChayeReportYunzhouCyPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizGlglChayeReportYunzhouCyPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizGlglChayeReportYunzhouCyPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizGlglChayeReportYunzhouCyPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizGlglChayeReportYunzhouCy::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizGlglChayeReportYunzhouCyAddParam bizGlglChayeReportYunzhouCyAddParam) {
        BizGlglChayeReportYunzhouCy bizGlglChayeReportYunzhouCy = BeanUtil.toBean(bizGlglChayeReportYunzhouCyAddParam, BizGlglChayeReportYunzhouCy.class);
        this.save(bizGlglChayeReportYunzhouCy);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizGlglChayeReportYunzhouCyEditParam bizGlglChayeReportYunzhouCyEditParam) {
        BizGlglChayeReportYunzhouCy bizGlglChayeReportYunzhouCy = this.queryEntity(bizGlglChayeReportYunzhouCyEditParam.getId());
        BeanUtil.copyProperties(bizGlglChayeReportYunzhouCyEditParam, bizGlglChayeReportYunzhouCy);
        this.updateById(bizGlglChayeReportYunzhouCy);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizGlglChayeReportYunzhouCyIdParam> bizGlglChayeReportYunzhouCyIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizGlglChayeReportYunzhouCyIdParamList, BizGlglChayeReportYunzhouCyIdParam::getId));
    }

    @Override
    public BizGlglChayeReportYunzhouCy detail(BizGlglChayeReportYunzhouCyIdParam bizGlglChayeReportYunzhouCyIdParam) {
        return this.queryEntity(bizGlglChayeReportYunzhouCyIdParam.getId());
    }

    @Override
    public BizGlglChayeReportYunzhouCy queryEntity(String id) {
        BizGlglChayeReportYunzhouCy bizGlglChayeReportYunzhouCy = this.getById(id);
        if(ObjectUtil.isEmpty(bizGlglChayeReportYunzhouCy)) {
            throw new CommonException("质量管理-云州茶业检验报告不存在，id值为：{}", id);
        }
        return bizGlglChayeReportYunzhouCy;
    }

    @Override
    public void exportPdf(BizGlglChayeReportYunzhouCyIdParam idParam, HttpServletResponse response) throws IOException {
        if(ObjectUtil.isEmpty(idParam)){
            throw new CommonException("该报告不存在");
        }
        BizGlglChayeReportYunzhouCy report = this.getById(idParam.getId());

        // 转换为Map
        Map<String, Object> reportData = BeanUtil.beanToMap(report);
        // 可以添加额外数据
        reportData.put("currentDate", new Date());

        response.setContentType("application/pdf");
        // 使用产品名称作为文件名，如果没有则使用产品批号
        String fileName = report.getCpmc() != null ? report.getCpmc() : report.getCpph();
        response.setHeader("Content-Disposition", "inline; filename=inspection-report-" + fileName + ".pdf");

        String templateName = "inspection-report-yunzhou";
        byte[] pdfBytes = CommonPdfExport.generateInspectionReport(templateName, reportData);

        try (OutputStream out = response.getOutputStream()) {
            out.write(pdfBytes);
            out.flush();
        }
    }

}
