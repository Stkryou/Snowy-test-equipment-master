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
package vip.xiaonuo.qms.modular.qmscommoniqcinspection.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.bean.copier.CopyOptions;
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
import vip.xiaonuo.qms.modular.qmscommoniqcinspection.mapper.QmsCommonIqcInspectionMapper;
import vip.xiaonuo.qms.modular.qmscommoniqcinspection.param.*;
import vip.xiaonuo.qms.modular.qmscommoniqcinspection.service.QmsCommonIqcInspectionService;
import vip.xiaonuo.qms.modular.qmscommoniqcitem.entity.QmsCommonIqcItem;
import vip.xiaonuo.qms.modular.qmscommoniqcitem.param.QmsCommonIqcItemAddParam;
import vip.xiaonuo.qms.modular.qmscommoniqcitem.service.QmsCommonIqcItemService;
import vip.xiaonuo.qms.modular.qmscommonregistrationdetails.entity.QmsCommonRegistrationDetails;
import vip.xiaonuo.qms.modular.qmscommonregistrationdetails.param.QmsCommonRegistrationDetailsAddParam;
import vip.xiaonuo.qms.modular.qmsincomingmaterialinspection.param.QmsErpIncomingMaterialInspectionAddParam;
import vip.xiaonuo.qms.modular.qmsincomingmaterialinspection.param.QmsErpIncomingMaterialInspectionEditParam;
import vip.xiaonuo.qms.modular.qmsincomingmaterialinspection.service.QmsErpIncomingMaterialInspectionService;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * qms-IQC检验Service接口实现类
 *
 * @author zhangp
 * @date  2025/07/25 09:35
 **/
@Service
public class QmsCommonIqcInspectionServiceImpl extends ServiceImpl<QmsCommonIqcInspectionMapper, QmsCommonIqcInspection> implements QmsCommonIqcInspectionService {

    @Autowired
    private QmsCommonIqcItemService itemService;

    @Autowired
    private QmsErpIncomingMaterialInspectionService qmsErpIncomingMaterialInspectionService;

    @Override
    public Page<QmsCommonIqcInspection> page(QmsCommonIqcInspectionPageParam qmsCommonIqcInspectionPageParam) {
        QueryWrapper<QmsCommonIqcInspection> queryWrapper = new QueryWrapper<QmsCommonIqcInspection>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(qmsCommonIqcInspectionPageParam.getPurchaseOrderNubmer())) {
            queryWrapper.lambda().like(QmsCommonIqcInspection::getPurchaseOrderNubmer, qmsCommonIqcInspectionPageParam.getPurchaseOrderNubmer());
        }
        if(ObjectUtil.isNotEmpty(qmsCommonIqcInspectionPageParam.getMaterialCode())) {
            queryWrapper.lambda().like(QmsCommonIqcInspection::getMaterialCode, qmsCommonIqcInspectionPageParam.getMaterialCode());
        }
        if(ObjectUtil.isNotEmpty(qmsCommonIqcInspectionPageParam.getMaterialName())) {
            queryWrapper.lambda().like(QmsCommonIqcInspection::getMaterialName, qmsCommonIqcInspectionPageParam.getMaterialName());
        }
        if(ObjectUtil.isAllNotEmpty(qmsCommonIqcInspectionPageParam.getSortField(), qmsCommonIqcInspectionPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(qmsCommonIqcInspectionPageParam.getSortOrder());
            queryWrapper.orderBy(true, qmsCommonIqcInspectionPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(qmsCommonIqcInspectionPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(QmsCommonIqcInspection::getId);
        }
        Page<QmsCommonIqcInspection> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);

        // 遍历分页结果，查询每个检验单的明细
        page.getRecords().forEach(inspection -> {
            List<QmsCommonIqcItem> details = itemService.lambdaQuery()
                    .eq(QmsCommonIqcItem::getInspectionId, inspection.getId())
                    .list();
            inspection.setDetailsList(details);
        });

        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(QmsCommonIqcInspectionAddParam qmsCommonIqcInspectionAddParam) {
        QmsCommonIqcInspection qmsCommonIqcInspection = BeanUtil.toBean(qmsCommonIqcInspectionAddParam, QmsCommonIqcInspection.class);
        this.save(qmsCommonIqcInspection);

        //更新明细
        if(ObjectUtil.isNotEmpty(qmsCommonIqcInspectionAddParam.getDetailsList())){
            List<QmsCommonIqcItemAddParam> items = qmsCommonIqcInspectionAddParam.getDetailsList();
            for(QmsCommonIqcItemAddParam item : items){
                item.setInspectionId(qmsCommonIqcInspection.getId());
                itemService.add(item);
            }
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(QmsCommonIqcInspectionEditParam qmsCommonIqcInspectionEditParam) {
        QmsCommonIqcInspection qmsCommonIqcInspection = this.queryEntity(qmsCommonIqcInspectionEditParam.getId());
        BeanUtil.copyProperties(qmsCommonIqcInspectionEditParam, qmsCommonIqcInspection, CopyOptions.create().ignoreNullValue());
        this.updateById(qmsCommonIqcInspection);

        // 获取当前数据库中已有的明细项
        List<QmsCommonIqcItem> existingItems = itemService.lambdaQuery()
                .eq(QmsCommonIqcItem::getInspectionId, qmsCommonIqcInspection.getId())
                .list();

        // 获取编辑参数中的明细项
        List<QmsCommonIqcItemAddParam> newItemParams = qmsCommonIqcInspectionEditParam.getDetailsList();

        if (ObjectUtil.isNotEmpty(newItemParams)) {
            // 提取已有明细项的ID列表
            List<String> existingItemIds = existingItems.stream()
                    .map(QmsCommonIqcItem::getId)
                    .collect(Collectors.toList());

            // 提取编辑参数中的明细项ID列表
            List<String> newItemIds = newItemParams.stream()
                    .filter(param -> StrUtil.isNotEmpty(param.getId()))
                    .map(QmsCommonIqcItemAddParam::getId)
                    .collect(Collectors.toList());

            List<String> itemsToDelete = existingItemIds.stream()
                    .filter(id -> !newItemIds.contains(id))
                    .collect(Collectors.toList());
            if (!itemsToDelete.isEmpty()) {
                itemService.removeByIds(itemsToDelete);
            }

            // 更新或新增明细项
            for (QmsCommonIqcItemAddParam itemParam : newItemParams) {
                itemParam.setInspectionId(qmsCommonIqcInspection.getId());
                if (StrUtil.isNotEmpty(itemParam.getId())) {
                    // 更新已有项
                    QmsCommonIqcItem item = BeanUtil.toBean(itemParam, QmsCommonIqcItem.class);
                    itemService.updateById(item);
                } else {
                    // 新增项
                    itemService.add(itemParam);
                }
            }
        } else {
            // 如果没有新的明细项，则删除所有已有的明细项
            if (!existingItems.isEmpty()) {
                List<String> existingItemIds = existingItems.stream()
                        .map(QmsCommonIqcItem::getId)
                        .collect(Collectors.toList());
                itemService.removeByIds(existingItemIds);
            }
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<QmsCommonIqcInspectionIdParam> qmsCommonIqcInspectionIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(qmsCommonIqcInspectionIdParamList, QmsCommonIqcInspectionIdParam::getId));
    }

    @Override
    public QmsCommonIqcInspection detail(QmsCommonIqcInspectionIdParam qmsCommonIqcInspectionIdParam) {
        return this.queryEntity(qmsCommonIqcInspectionIdParam.getId());
    }

    @Override
    public QmsCommonIqcInspection queryEntity(String id) {
        QmsCommonIqcInspection qmsCommonIqcInspection = this.getById(id);
        if(ObjectUtil.isEmpty(qmsCommonIqcInspection)) {
            throw new CommonException("qms-IQC检验不存在，id值为：{}", id);
        }
        return qmsCommonIqcInspection;
    }

    @Override
    public Page<QmsCommonIqcInspectionAndItemParam> getInspectionAndItem(String id) {
        // 查询主表信息
        QmsCommonIqcInspection inspection = this.queryEntity(id);

        // 查询明细表信息
        List<QmsCommonIqcItem> itemList = itemService.lambdaQuery()
                .eq(QmsCommonIqcItem::getInspectionId, id)
                .list();

        // 创建参数对象列表
        List<QmsCommonIqcInspectionAndItemParam> paramList;

        if (ObjectUtil.isNotEmpty(itemList)) {
            // 如果存在明细项，为每个明细项创建一个参数对象，并添加递增序号
            paramList = itemList.stream().map(item -> {
                QmsCommonIqcInspectionAndItemParam param = new QmsCommonIqcInspectionAndItemParam();
                // 拷贝主表属性到参数对象
                BeanUtil.copyProperties(inspection, param, CopyOptions.create().ignoreNullValue());
                // 拷贝明细属性到参数对象
                BeanUtil.copyProperties(item, param, CopyOptions.create().ignoreNullValue());
                return param;
            }).collect(Collectors.toList());

            // 为每个参数对象添加递增序号
            for (int i = 0; i < paramList.size(); i++) {
                paramList.get(i).setCode(i + 1);
            }
        } else {
            // 如果没有明细项，只创建一个包含主表信息的参数对象
            QmsCommonIqcInspectionAndItemParam param = new QmsCommonIqcInspectionAndItemParam();
            BeanUtil.copyProperties(inspection, param, CopyOptions.create().ignoreNullValue());
            param.setCode(1); // 单个数据序号为1
            paramList = List.of(param);
        }

        // 构造分页对象
        Page<QmsCommonIqcInspectionAndItemParam> page = new Page<>();
        page.setCurrent(1L);
        page.setSize(paramList.size());
        page.setTotal(paramList.size());
        page.setRecords(paramList);

        return page;
    }

}
