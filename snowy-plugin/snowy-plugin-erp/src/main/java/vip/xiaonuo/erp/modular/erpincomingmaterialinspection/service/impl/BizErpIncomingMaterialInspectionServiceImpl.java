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
package vip.xiaonuo.erp.modular.erpincomingmaterialinspection.service.impl;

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
import vip.xiaonuo.erp.modular.erpfinishproductinspectionrecord.entity.BizErpFinishProductInspectionRecord;
import vip.xiaonuo.erp.modular.erpfinishproductinspectionrecord.param.BizErpFinishProductInspectionRecordAddParam;
import vip.xiaonuo.erp.modular.erpfinishproductinspectionrecord.param.BizErpFinishProductInspectionRecordFindParam;
import vip.xiaonuo.erp.modular.erpincomingmaterialinspection.entity.BizErpIncomingMaterialInspection;
import vip.xiaonuo.erp.modular.erpincomingmaterialinspection.mapper.BizErpIncomingMaterialInspectionMapper;
import vip.xiaonuo.erp.modular.erpincomingmaterialinspection.param.*;
import vip.xiaonuo.erp.modular.erpincomingmaterialinspection.service.BizErpIncomingMaterialInspectionService;

import java.util.List;

/**
 * 来料检验良率Service接口实现类
 *
 * @author anran
 * @date  2025/08/16 12:10
 **/
@Service
public class BizErpIncomingMaterialInspectionServiceImpl extends ServiceImpl<BizErpIncomingMaterialInspectionMapper, BizErpIncomingMaterialInspection> implements BizErpIncomingMaterialInspectionService {


    @Override
    public Page<BizErpIncomingMaterialInspection> page(BizErpIncomingMaterialInspectionPageParam bizErpIncomingMaterialInspectionPageParam) {
        QueryWrapper<BizErpIncomingMaterialInspection> queryWrapper = new QueryWrapper<BizErpIncomingMaterialInspection>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizErpIncomingMaterialInspectionPageParam.getSortField(), bizErpIncomingMaterialInspectionPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizErpIncomingMaterialInspectionPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizErpIncomingMaterialInspectionPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizErpIncomingMaterialInspectionPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizErpIncomingMaterialInspection::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizErpIncomingMaterialInspectionAddParam bizErpIncomingMaterialInspectionAddParam) {
        BizErpIncomingMaterialInspection bizErpIncomingMaterialInspection = BeanUtil.toBean(bizErpIncomingMaterialInspectionAddParam, BizErpIncomingMaterialInspection.class);
        this.save(bizErpIncomingMaterialInspection);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizErpIncomingMaterialInspectionEditParam bizErpIncomingMaterialInspectionEditParam) {
        BizErpIncomingMaterialInspection bizErpIncomingMaterialInspection = this.queryEntity(bizErpIncomingMaterialInspectionEditParam.getId());
        BeanUtil.copyProperties(bizErpIncomingMaterialInspectionEditParam, bizErpIncomingMaterialInspection);
        this.updateById(bizErpIncomingMaterialInspection);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizErpIncomingMaterialInspectionIdParam> bizErpIncomingMaterialInspectionIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizErpIncomingMaterialInspectionIdParamList, BizErpIncomingMaterialInspectionIdParam::getId));
    }

    @Override
    public BizErpIncomingMaterialInspection detail(BizErpIncomingMaterialInspectionIdParam bizErpIncomingMaterialInspectionIdParam) {
        return this.queryEntity(bizErpIncomingMaterialInspectionIdParam.getId());
    }

    @Override
    public BizErpIncomingMaterialInspection queryEntity(String id) {
        BizErpIncomingMaterialInspection bizErpIncomingMaterialInspection = this.getById(id);
        if(ObjectUtil.isEmpty(bizErpIncomingMaterialInspection)) {
            throw new CommonException("来料检验良率不存在，id值为：{}", id);
        }
        return bizErpIncomingMaterialInspection;
    }

    @Override
    public Page<BizErpIncomingMaterialInspectionAddParam> getAllIdByNumber(String incomingNumber) {
        QueryWrapper<BizErpIncomingMaterialInspection> queryWrapper = new QueryWrapper<>();
        if (StrUtil.isNotEmpty(incomingNumber)) {
            queryWrapper.lambda().eq(BizErpIncomingMaterialInspection::getInspectionNumber, incomingNumber);
        }

        // 获取分页数据
        Page<BizErpIncomingMaterialInspection> recordPage = this.page(CommonPageRequest.defaultPage(), queryWrapper);

        Page<BizErpIncomingMaterialInspectionAddParam> resultPage = new Page<>(
                recordPage.getCurrent(),
                recordPage.getSize(),
                recordPage.getTotal()
        );

        List<BizErpIncomingMaterialInspectionAddParam> records = recordPage.getRecords().stream()
                .map(record -> BeanUtil.toBean(record, BizErpIncomingMaterialInspectionAddParam.class))
                .toList();

        resultPage.setRecords(records);
        return resultPage;
    }

    @Override
    public Page<BizErpIncomingMaterialInspection> getAllIdByInspection(BizErpIncomingMaterialInspectionFindParam findParam) {
        QueryWrapper<BizErpIncomingMaterialInspection> queryWrapper = new QueryWrapper<>();
        if(ObjectUtil.isNotEmpty(findParam.getSubmissiondate())){
            queryWrapper.lambda().eq(BizErpIncomingMaterialInspection::getSubmissiondate, findParam.getSubmissiondate());
        }
        if(ObjectUtil.isNotEmpty(findParam.getSupplier())){
            queryWrapper.lambda().eq(BizErpIncomingMaterialInspection::getSupplier, findParam.getSupplier());
        }
        if(ObjectUtil.isNotEmpty(findParam.getProcessingConclusion())){
            queryWrapper.lambda().eq(BizErpIncomingMaterialInspection::getProcessingConclusion, findParam.getProcessingConclusion());
        }
        if(ObjectUtil.isNotEmpty(findParam.getInspector())){
            queryWrapper.lambda().eq(BizErpIncomingMaterialInspection::getInspector, findParam.getInspector());
        }
        Page<BizErpIncomingMaterialInspection> page=this.page(CommonPageRequest.defaultPage(), queryWrapper);
        return page;
    }

}
