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
package vip.xiaonuo.qms.modular.qmsincomingmaterialinspection.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.qms.modular.qmsincomingmaterialinspection.entity.QmsErpIncomingMaterialInspection;
import vip.xiaonuo.qms.modular.qmsincomingmaterialinspection.mapper.QmsErpIncomingMaterialInspectionMapper;
import vip.xiaonuo.qms.modular.qmsincomingmaterialinspection.param.*;
import vip.xiaonuo.qms.modular.qmsincomingmaterialinspection.service.QmsErpIncomingMaterialInspectionService;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 来料检验良率Service接口实现类
 *
 * @author anran
 * @date  2025/08/16 17:10
 **/
@Service
public class QmsErpIncomingMaterialInspectionServiceImpl extends ServiceImpl<QmsErpIncomingMaterialInspectionMapper, QmsErpIncomingMaterialInspection> implements QmsErpIncomingMaterialInspectionService {


    @Override
    public Page<QmsErpIncomingMaterialInspection> page(QmsErpIncomingMaterialInspectionPageParam qmsErpIncomingMaterialInspectionPageParam) {
        QueryWrapper<QmsErpIncomingMaterialInspection> queryWrapper = new QueryWrapper<QmsErpIncomingMaterialInspection>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(qmsErpIncomingMaterialInspectionPageParam.getSortField(), qmsErpIncomingMaterialInspectionPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(qmsErpIncomingMaterialInspectionPageParam.getSortOrder());
            queryWrapper.orderBy(true, qmsErpIncomingMaterialInspectionPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(qmsErpIncomingMaterialInspectionPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(QmsErpIncomingMaterialInspection::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(QmsErpIncomingMaterialInspectionAddParam qmsErpIncomingMaterialInspectionAddParam) {
        // 使用 LocalDateTime 而不是 LocalDate 来处理包含时间的格式
        LocalDateTime dateTime = LocalDateTime.now();

        // 生成检验完成时间 (使用正确的 LocalDateTime)
        Date dateUtil = Date.from(dateTime.atZone(ZoneId.systemDefault()).toInstant());
        qmsErpIncomingMaterialInspectionAddParam.setCompletionDate(dateUtil);

        // 生成检验编号 (这里仍然可以使用 LocalDate)
        LocalDate date = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
        String formattedDate = date.format(formatter);
        String inspectionNumber = "IQC-" + formattedDate + String.format("%03d", this.count() + 1);
        qmsErpIncomingMaterialInspectionAddParam.setInspectionNumber(inspectionNumber);
        Double qualificationRate = 0.0;
        String acceptanceNumberStr = qmsErpIncomingMaterialInspectionAddParam.getAcceptanceNumber();
        String inspectionQuantityStr = qmsErpIncomingMaterialInspectionAddParam.getInspectionQuantity();
        Integer acceptanceNumber = Integer.valueOf(acceptanceNumberStr);
        Integer inspectionQuantity = Integer.valueOf(inspectionQuantityStr);
        qualificationRate = (double) acceptanceNumber / inspectionQuantity;
        // 保留两位小数
        qualificationRate = Math.round(qualificationRate * 100.0 * 100.0) / 100.0;
        String qualificationRatePercent = String.format("%.2f%%", qualificationRate);
        qmsErpIncomingMaterialInspectionAddParam.setYield(qualificationRatePercent);
        QmsErpIncomingMaterialInspection qmsErpIncomingMaterialInspection = BeanUtil.toBean(qmsErpIncomingMaterialInspectionAddParam, QmsErpIncomingMaterialInspection.class);
        this.save(qmsErpIncomingMaterialInspection);
    }


    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(QmsErpIncomingMaterialInspectionEditParam qmsErpIncomingMaterialInspectionEditParam) {
        QmsErpIncomingMaterialInspection qmsErpIncomingMaterialInspection = this.queryEntity(qmsErpIncomingMaterialInspectionEditParam.getId());
        BeanUtil.copyProperties(qmsErpIncomingMaterialInspectionEditParam, qmsErpIncomingMaterialInspection);
        this.updateById(qmsErpIncomingMaterialInspection);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<QmsErpIncomingMaterialInspectionIdParam> qmsErpIncomingMaterialInspectionIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(qmsErpIncomingMaterialInspectionIdParamList, QmsErpIncomingMaterialInspectionIdParam::getId));
    }


    @Override
    public QmsErpIncomingMaterialInspection detail(QmsErpIncomingMaterialInspectionIdParam qmsErpIncomingMaterialInspectionIdParam) {
        return this.queryEntity(qmsErpIncomingMaterialInspectionIdParam.getId());
    }

    @Override
    public QmsErpIncomingMaterialInspection queryEntity(String id) {
        QmsErpIncomingMaterialInspection qmsErpIncomingMaterialInspection = this.getById(id);
        if(ObjectUtil.isEmpty(qmsErpIncomingMaterialInspection)) {
            throw new CommonException("来料检验良率不存在，id值为：{}", id);
        }
        return qmsErpIncomingMaterialInspection;
    }

    @Override
    public Page<QmsErpIncomingMaterialInspectionAddParam> getAllIdByNumber(String incomingNumber) {
        QueryWrapper<QmsErpIncomingMaterialInspection> queryWrapper = new QueryWrapper<>();
        if (StrUtil.isNotEmpty(incomingNumber)) {
            queryWrapper.lambda().eq(QmsErpIncomingMaterialInspection::getInspectionNumber, incomingNumber);
        }

        // 获取分页数据
        Page<QmsErpIncomingMaterialInspection> recordPage = this.page(CommonPageRequest.defaultPage(), queryWrapper);

        Page<QmsErpIncomingMaterialInspectionAddParam> resultPage = new Page<>(
                recordPage.getCurrent(),
                recordPage.getSize(),
                recordPage.getTotal()
        );

        List<QmsErpIncomingMaterialInspectionAddParam> records = recordPage.getRecords().stream()
                .map(record -> BeanUtil.toBean(record, QmsErpIncomingMaterialInspectionAddParam.class))
                .toList();

        resultPage.setRecords(records);
        return resultPage;
    }

    @Override
    public Page<QmsErpIncomingMaterialInspection> getAllIdByInspection(QmsErpIncomingMaterialInspectionFindParam findParam) {
        QueryWrapper<QmsErpIncomingMaterialInspection> queryWrapper = new QueryWrapper<>();
        if(ObjectUtil.isNotEmpty(findParam.getSubmissiondate())){
            queryWrapper.lambda().eq(QmsErpIncomingMaterialInspection::getSubmissiondate, findParam.getSubmissiondate());
        }
        if(ObjectUtil.isNotEmpty(findParam.getSupplier())){
            queryWrapper.lambda().eq(QmsErpIncomingMaterialInspection::getSupplier, findParam.getSupplier());
        }
        if(ObjectUtil.isNotEmpty(findParam.getProcessingConclusion())){
            queryWrapper.lambda().eq(QmsErpIncomingMaterialInspection::getProcessingConclusion, findParam.getProcessingConclusion());
        }
        if(ObjectUtil.isNotEmpty(findParam.getInspector())){
            queryWrapper.lambda().eq(QmsErpIncomingMaterialInspection::getInspector, findParam.getInspector());
        }
        Page<QmsErpIncomingMaterialInspection> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);

        // 为每条数据添加序号
        List<QmsErpIncomingMaterialInspection> records = page.getRecords();
        for (int i = 0; i < records.size(); i++) {
            QmsErpIncomingMaterialInspection record = records.get(i);
            // 设置序号，从1开始
            record.setCode(String.valueOf((page.getCurrent() - 1) * page.getSize() + i + 1));
        }

        return page;
    }

    @Override
    public long count() {
        return this.count(new QueryWrapper<QmsErpIncomingMaterialInspection>());
    }

    @Override
    public List<QmsErpIncomingMaterialInspectionScreenParam> getAll() {
        QueryWrapper<QmsErpIncomingMaterialInspection> queryWrapper = new QueryWrapper<>();
        LocalDate today = LocalDate.now();
        LocalDateTime startOfDay = today.atStartOfDay();
        LocalDateTime endOfDay = today.atTime(23, 59, 59);
        queryWrapper.lambda()
                .ge(QmsErpIncomingMaterialInspection::getSubmissiondate, startOfDay)
                .le(QmsErpIncomingMaterialInspection::getSubmissiondate, endOfDay);
        List<QmsErpIncomingMaterialInspection> inspectionList = this.list(queryWrapper);

        // 转换为屏幕显示参数对象列表
        List<QmsErpIncomingMaterialInspectionScreenParam> resultList = new ArrayList<>();
        for (QmsErpIncomingMaterialInspection inspection : inspectionList) {
            QmsErpIncomingMaterialInspectionScreenParam screenParam = new QmsErpIncomingMaterialInspectionScreenParam();
            BeanUtil.copyProperties(inspection, screenParam);
            resultList.add(screenParam);
        }
        return resultList;
    }
}
