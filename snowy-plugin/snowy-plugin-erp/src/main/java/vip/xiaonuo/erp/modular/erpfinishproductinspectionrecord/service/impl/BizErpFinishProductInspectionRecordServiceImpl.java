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
package vip.xiaonuo.erp.modular.erpfinishproductinspectionrecord.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.checkerframework.checker.units.qual.C;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.erp.modular.erpfinishproductinspectionrecord.entity.BizErpFinishProductInspectionRecord;
import vip.xiaonuo.erp.modular.erpfinishproductinspectionrecord.mapper.BizErpFinishProductInspectionRecordMapper;
import vip.xiaonuo.erp.modular.erpfinishproductinspectionrecord.param.*;
import vip.xiaonuo.erp.modular.erpfinishproductinspectionrecord.service.BizErpFinishProductInspectionRecordService;
import vip.xiaonuo.erp.modular.erpproductproductorder.entity.ErpProductProductOrder;
import vip.xiaonuo.erp.modular.erpproductproductorder.service.ErpProductProductOrderService;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 成品检验记录Service接口实现类
 *
 * @author anran
 * @date  2025/08/15 15:40
 **/
@Service
public class BizErpFinishProductInspectionRecordServiceImpl extends ServiceImpl<BizErpFinishProductInspectionRecordMapper, BizErpFinishProductInspectionRecord> implements BizErpFinishProductInspectionRecordService {


    @Resource
    private ErpProductProductOrderService erpProductProductOrderService;
    @Autowired
    private BizErpFinishProductInspectionRecordService bizErpFinishProductInspectionRecordService;

    @Override
    public Page<BizErpFinishProductInspectionRecord> page(BizErpFinishProductInspectionRecordPageParam bizErpFinishProductInspectionRecordPageParam) {
        QueryWrapper<BizErpFinishProductInspectionRecord> queryWrapper = new QueryWrapper<BizErpFinishProductInspectionRecord>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizErpFinishProductInspectionRecordPageParam.getSortField(), bizErpFinishProductInspectionRecordPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizErpFinishProductInspectionRecordPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizErpFinishProductInspectionRecordPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizErpFinishProductInspectionRecordPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizErpFinishProductInspectionRecord::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizErpFinishProductInspectionRecordAddParam bizErpFinishProductInspectionRecordAddParam) {
        Integer inspectionNumber = Integer.valueOf(bizErpFinishProductInspectionRecordAddParam.getInspectionNumber());
        Integer defectQuantity = Integer.valueOf(bizErpFinishProductInspectionRecordAddParam.getDefectQuantity());
        double qualificationRate = (double) (inspectionNumber - defectQuantity) / inspectionNumber;
        String yield = String.format("%.2f%%", qualificationRate * 100);
        bizErpFinishProductInspectionRecordAddParam.setYield(yield);

        long count =bizErpFinishProductInspectionRecordService.count();
        bizErpFinishProductInspectionRecordAddParam.setCode(String.valueOf(count + 1));

        BizErpFinishProductInspectionRecord bizErpFinishProductInspectionRecord = BeanUtil.toBean(bizErpFinishProductInspectionRecordAddParam, BizErpFinishProductInspectionRecord.class);
        QueryWrapper<ErpProductProductOrder> queryWrapperOrder = new QueryWrapper<>();
        queryWrapperOrder.lambda().eq(ErpProductProductOrder::getId, bizErpFinishProductInspectionRecord.getProductOrderNumber());
        bizErpFinishProductInspectionRecord.setProductOrderCode(erpProductProductOrderService.getOne(queryWrapperOrder).getName());
        this.save(bizErpFinishProductInspectionRecord);
        if (ObjectUtil.isNotEmpty(bizErpFinishProductInspectionRecord.getProductOrderNumber())) {
            QueryWrapper<ErpProductProductOrder> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().eq(ErpProductProductOrder::getId, bizErpFinishProductInspectionRecord.getProductOrderNumber());
            ErpProductProductOrder productOrder = erpProductProductOrderService.getOne(queryWrapper);

            if (ObjectUtil.isNotEmpty(productOrder)) {
                productOrder.setState("已完成");
                erpProductProductOrderService.updateById(productOrder);
            }
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizErpFinishProductInspectionRecordEditParam bizErpFinishProductInspectionRecordEditParam) {
        BizErpFinishProductInspectionRecord bizErpFinishProductInspectionRecord = this.queryEntity(bizErpFinishProductInspectionRecordEditParam.getId());
        BeanUtil.copyProperties(bizErpFinishProductInspectionRecordEditParam, bizErpFinishProductInspectionRecord);
        this.updateById(bizErpFinishProductInspectionRecord);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizErpFinishProductInspectionRecordIdParam> bizErpFinishProductInspectionRecordIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizErpFinishProductInspectionRecordIdParamList, BizErpFinishProductInspectionRecordIdParam::getId));
    }

    @Override
    public BizErpFinishProductInspectionRecord detail(BizErpFinishProductInspectionRecordIdParam bizErpFinishProductInspectionRecordIdParam) {
        return this.queryEntity(bizErpFinishProductInspectionRecordIdParam.getId());
    }

    @Override
    public BizErpFinishProductInspectionRecord queryEntity(String id) {
        BizErpFinishProductInspectionRecord bizErpFinishProductInspectionRecord = this.getById(id);
        if(ObjectUtil.isEmpty(bizErpFinishProductInspectionRecord)) {
            throw new CommonException("成品检验记录不存在，id值为：{}", id);
        }
        return bizErpFinishProductInspectionRecord;
    }

    @Override
    public Page<BizErpFinishProductInspectionRecordAddParam> getAllIdByProductOrderNumber(String productOrderNumber) {
        QueryWrapper<BizErpFinishProductInspectionRecord> queryWrapper = new QueryWrapper<>();
        if (StrUtil.isNotEmpty(productOrderNumber)) {
            queryWrapper.lambda().eq(BizErpFinishProductInspectionRecord::getProductOrderNumber, productOrderNumber);
        }

        // 获取分页数据
        Page<BizErpFinishProductInspectionRecord> recordPage = this.page(CommonPageRequest.defaultPage(), queryWrapper);

        // 为每条数据动态添加code值（序号）
        List<BizErpFinishProductInspectionRecord> records = recordPage.getRecords();
        for (int i = 0; i < records.size(); i++) {
            BizErpFinishProductInspectionRecord record = records.get(i);
            // 设置序号，基于分页的全局序号
            record.setCode(String.valueOf((recordPage.getCurrent() - 1) * recordPage.getSize() + i + 1));
        }

        // 转换为 BizErpFinishProductInspectionRecordAddParam 类型的分页数据
        Page<BizErpFinishProductInspectionRecordAddParam> resultPage = new Page<>(
                recordPage.getCurrent(),
                recordPage.getSize(),
                recordPage.getTotal()
        );

        List<BizErpFinishProductInspectionRecordAddParam> resultRecords = new ArrayList<>();
        for (int i = 0; i < records.size(); i++) {
            BizErpFinishProductInspectionRecord record = records.get(i);
            BizErpFinishProductInspectionRecordAddParam param = BeanUtil.toBean(record, BizErpFinishProductInspectionRecordAddParam.class);
            // 确保param中也包含code值
            param.setCode(record.getCode());
            resultRecords.add(param);
        }

        resultPage.setRecords(resultRecords);
        return resultPage;
    }



    @Override
    public Page<BizErpFinishProductInspectionRecord> getAllIdByProduct(BizErpFinishProductInspectionRecordFindParam findParam) {
        QueryWrapper<BizErpFinishProductInspectionRecord> queryWrapper = new QueryWrapper<>();
        if(ObjectUtil.isNotEmpty(findParam.getSubmissionDate())){
            queryWrapper.lambda().eq(BizErpFinishProductInspectionRecord::getSubmissionDate, findParam.getSubmissionDate());
        }
        if(ObjectUtil.isNotEmpty(findParam.getProductCode())){
            queryWrapper.lambda().eq(BizErpFinishProductInspectionRecord::getProductCode, findParam.getProductCode());
        }
        if(ObjectUtil.isNotEmpty(findParam.getProcessingConclusion())){
            queryWrapper.lambda().eq(BizErpFinishProductInspectionRecord::getProcessingConclusion, findParam.getProcessingConclusion());
        }
        if(ObjectUtil.isNotEmpty(findParam.getInspector())){
            queryWrapper.lambda().eq(BizErpFinishProductInspectionRecord::getInspector, findParam.getInspector());
        }
        Page<BizErpFinishProductInspectionRecord> recordPage = this.page(CommonPageRequest.defaultPage(), queryWrapper);

        // 为每条数据动态添加code值（序号）
        List<BizErpFinishProductInspectionRecord> records = recordPage.getRecords();
        for (int i = 0; i < records.size(); i++) {
            BizErpFinishProductInspectionRecord record = records.get(i);
            // 设置序号，基于分页的全局序号
            record.setCode(String.valueOf((recordPage.getCurrent() - 1) * recordPage.getSize() + i + 1));
        }

        return recordPage;
    }

    @Override
    public long count() {
        return this.count(new QueryWrapper<BizErpFinishProductInspectionRecord>());
    }

    @Override
    public List<BizErpFinishProductInspectionRecordScreenParam> getAll() {
        QueryWrapper<BizErpFinishProductInspectionRecord> queryWrapper = new QueryWrapper<>();
        LocalDate today = LocalDate.now();
        LocalDateTime startOfDay = today.atStartOfDay();
        LocalDateTime endOfDay = today.atTime(23, 59, 59);
        queryWrapper.lambda()
                .ge(BizErpFinishProductInspectionRecord::getSubmissionDate, startOfDay)
                .le(BizErpFinishProductInspectionRecord::getSubmissionDate, endOfDay);
        List<BizErpFinishProductInspectionRecord> inspectionList = this.list(queryWrapper);

        // 转换为屏幕显示参数对象列表
        List<BizErpFinishProductInspectionRecordScreenParam> resultList = new ArrayList<>();
        for (int i = 0; i < inspectionList.size(); i++) {
            BizErpFinishProductInspectionRecord inspection = inspectionList.get(i);
            QueryWrapper<ErpProductProductOrder> queryWrapperOrder = new QueryWrapper<>();
            queryWrapperOrder.lambda().eq(ErpProductProductOrder::getId, inspection.getProductOrderNumber());
            ErpProductProductOrder order = erpProductProductOrderService.getOne(queryWrapperOrder);
            BizErpFinishProductInspectionRecordScreenParam screenParam = new BizErpFinishProductInspectionRecordScreenParam();
            BeanUtil.copyProperties(inspection, screenParam);
            screenParam.setTeam(order.getTeam());
            screenParam.setCode(String.valueOf(i + 1));
            resultList.add(screenParam);
        }

        return resultList;
    }
}
