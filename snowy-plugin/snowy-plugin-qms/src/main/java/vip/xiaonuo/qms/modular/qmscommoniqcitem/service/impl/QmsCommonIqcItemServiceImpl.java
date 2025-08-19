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
package vip.xiaonuo.qms.modular.qmscommoniqcitem.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.qms.modular.qmscommoniqcinspection.entity.QmsCommonIqcInspection;
import vip.xiaonuo.qms.modular.qmscommoniqcinspection.service.QmsCommonIqcInspectionService;
import vip.xiaonuo.qms.modular.qmscommoniqcitem.entity.QmsCommonIqcItem;
import vip.xiaonuo.qms.modular.qmscommoniqcitem.mapper.QmsCommonIqcItemMapper;
import vip.xiaonuo.qms.modular.qmscommoniqcitem.param.QmsCommonIqcItemAddParam;
import vip.xiaonuo.qms.modular.qmscommoniqcitem.param.QmsCommonIqcItemEditParam;
import vip.xiaonuo.qms.modular.qmscommoniqcitem.param.QmsCommonIqcItemIdParam;
import vip.xiaonuo.qms.modular.qmscommoniqcitem.param.QmsCommonIqcItemPageParam;
import vip.xiaonuo.qms.modular.qmscommoniqcitem.service.QmsCommonIqcItemService;
import vip.xiaonuo.qms.modular.qmsincomingmaterialinspection.entity.QmsErpIncomingMaterialInspection;
import vip.xiaonuo.qms.modular.qmsincomingmaterialinspection.param.QmsErpIncomingMaterialInspectionAddParam;
import vip.xiaonuo.qms.modular.qmsincomingmaterialinspection.param.QmsErpIncomingMaterialInspectionEditParam;
import vip.xiaonuo.qms.modular.qmsincomingmaterialinspection.param.QmsErpIncomingMaterialInspectionIdParam;
import vip.xiaonuo.qms.modular.qmsincomingmaterialinspection.service.QmsErpIncomingMaterialInspectionService;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * qms-IQC质检明细Service接口实现类
 *
 * @author zhangp
 * @date  2025/07/25 09:38
 **/
@Service
public class QmsCommonIqcItemServiceImpl extends ServiceImpl<QmsCommonIqcItemMapper, QmsCommonIqcItem> implements QmsCommonIqcItemService {


    @Autowired
    private QmsErpIncomingMaterialInspectionService qmsErpIncomingMaterialInspectionService;

    @Autowired
    private QmsCommonIqcInspectionService qmsCommonIqcInspectionService;

    @Override
    public Page<QmsCommonIqcItem> page(QmsCommonIqcItemPageParam qmsCommonIqcItemPageParam) {
        QueryWrapper<QmsCommonIqcItem> queryWrapper = new QueryWrapper<QmsCommonIqcItem>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(qmsCommonIqcItemPageParam.getProductId())) {
            queryWrapper.lambda().like(QmsCommonIqcItem::getProductId, qmsCommonIqcItemPageParam.getProductId());
        }
        if(ObjectUtil.isAllNotEmpty(qmsCommonIqcItemPageParam.getSortField(), qmsCommonIqcItemPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(qmsCommonIqcItemPageParam.getSortOrder());
            queryWrapper.orderBy(true, qmsCommonIqcItemPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(qmsCommonIqcItemPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(QmsCommonIqcItem::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(QmsCommonIqcItemAddParam qmsCommonIqcItemAddParam) {
        QmsCommonIqcItem qmsCommonIqcItem = BeanUtil.toBean(qmsCommonIqcItemAddParam, QmsCommonIqcItem.class);
        this.save(qmsCommonIqcItem);

        QmsErpIncomingMaterialInspectionAddParam incomingMaterialInspectionAddParam = new QmsErpIncomingMaterialInspectionAddParam();
        Date date = new Date();
        incomingMaterialInspectionAddParam.setSubmissiondate(date);
        incomingMaterialInspectionAddParam.setIncomingNumber(qmsCommonIqcItemAddParam.getInspectionId());
        incomingMaterialInspectionAddParam.setIqcItemNumber(qmsCommonIqcItem.getId());

         long count =qmsErpIncomingMaterialInspectionService.count();
        //填入数据
        if (ObjectUtil.isNotEmpty(qmsCommonIqcItemAddParam.getInspectionId())) {
            QmsCommonIqcInspection qmsCommonIqcInspection = qmsCommonIqcInspectionService.getById(qmsCommonIqcItemAddParam.getInspectionId());
            if (ObjectUtil.isNotEmpty(qmsCommonIqcInspection)) {
                BeanUtil.copyProperties(qmsCommonIqcInspection, incomingMaterialInspectionAddParam);
                incomingMaterialInspectionAddParam.setCode(String.valueOf(count+1));
                incomingMaterialInspectionAddParam.setSubmissiondate(qmsCommonIqcInspection.getCreateTime());
                incomingMaterialInspectionAddParam.setCompletionDate(qmsCommonIqcInspection.getUpdateTime());
                incomingMaterialInspectionAddParam.setSupplier(qmsCommonIqcInspection.getSupplier());
                incomingMaterialInspectionAddParam.setMaterialCode(qmsCommonIqcInspection.getMaterialCode());
                incomingMaterialInspectionAddParam.setMaterialName(qmsCommonIqcInspection.getMaterialName());
                incomingMaterialInspectionAddParam.setSpecificationsMouduels(qmsCommonIqcInspection.getSpecifications());
                incomingMaterialInspectionAddParam.setInspectionQuantity(String.valueOf(qmsCommonIqcInspection.getMaterialCount()));
                incomingMaterialInspectionAddParam.setRandomInspectionsNumber(String.valueOf(qmsCommonIqcInspection.getCheckQuantity()));
                incomingMaterialInspectionAddParam.setDefectQuantity(String.valueOf(qmsCommonIqcInspection.getDenyQauntity()));
                incomingMaterialInspectionAddParam.setInspectionMethod(qmsCommonIqcItem.getInspectionMethod());
                incomingMaterialInspectionAddParam.setInspectionItem(qmsCommonIqcItem.getVisualInspection());
                incomingMaterialInspectionAddParam.setInspector(qmsCommonIqcInspection.getCreateUser());
                incomingMaterialInspectionAddParam.setAcceptanceNumber(String.valueOf(qmsCommonIqcInspection.getPassQuantity()));
                incomingMaterialInspectionAddParam.setDefectCause(qmsCommonIqcItemAddParam.getDefectCause());
                qmsErpIncomingMaterialInspectionService.add(incomingMaterialInspectionAddParam);
            }
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(QmsCommonIqcItemEditParam qmsCommonIqcItemEditParam) {
        QmsCommonIqcItem qmsCommonIqcItem = this.queryEntity(qmsCommonIqcItemEditParam.getId());
        BeanUtil.copyProperties(qmsCommonIqcItemEditParam, qmsCommonIqcItem);
        this.updateById(qmsCommonIqcItem);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<QmsCommonIqcItemIdParam> qmsCommonIqcItemIdParamList) {
        this.removeByIds(CollStreamUtil.toList(qmsCommonIqcItemIdParamList, QmsCommonIqcItemIdParam::getId));
    }

    @Override
    public QmsCommonIqcItem detail(QmsCommonIqcItemIdParam qmsCommonIqcItemIdParam) {
        return this.queryEntity(qmsCommonIqcItemIdParam.getId());
    }

    @Override
    public QmsCommonIqcItem queryEntity(String id) {
        QmsCommonIqcItem qmsCommonIqcItem = this.getById(id);
        if(ObjectUtil.isEmpty(qmsCommonIqcItem)) {
            throw new CommonException("qms-IQC质检明细不存在，id值为：{}", id);
        }
        return qmsCommonIqcItem;
    }

}
