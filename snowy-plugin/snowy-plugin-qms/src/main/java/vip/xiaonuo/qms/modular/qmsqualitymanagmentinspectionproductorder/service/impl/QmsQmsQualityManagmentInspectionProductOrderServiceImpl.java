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
package vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.service.impl;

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
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.entity.QmsQualityManagmentInspectionProductOrder;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.mapper.QmsQualityManagmentInspectionProductOrderMapper;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.param.QmsQualityManagmentInspectionProductOrderAddParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.param.QmsQualityManagmentInspectionProductOrderEditParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.param.QmsQualityManagmentInspectionProductOrderIdParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.param.QmsQualityManagmentInspectionProductOrderPageParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.service.QmsQualityManagmentInspectionProductOrderService;

import java.util.List;

/**
 * 质检产品工单Service接口实现类
 *
 * @author zhangp
 * @date  2025/03/26 14:35
 **/
@Service
public class QmsQmsQualityManagmentInspectionProductOrderServiceImpl extends ServiceImpl<QmsQualityManagmentInspectionProductOrderMapper, QmsQualityManagmentInspectionProductOrder> implements QmsQualityManagmentInspectionProductOrderService {


    @Override
    public Page<QmsQualityManagmentInspectionProductOrder> page(QmsQualityManagmentInspectionProductOrderPageParam qmsQualityManagmentInspectionProductOrderPageParam) {
        QueryWrapper<QmsQualityManagmentInspectionProductOrder> queryWrapper = new QueryWrapper<QmsQualityManagmentInspectionProductOrder>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(qmsQualityManagmentInspectionProductOrderPageParam.getProductNumber())) {
            queryWrapper.lambda().eq(QmsQualityManagmentInspectionProductOrder::getProductNumber, qmsQualityManagmentInspectionProductOrderPageParam.getProductNumber());
        }
        if(ObjectUtil.isNotEmpty(qmsQualityManagmentInspectionProductOrderPageParam.getProductName())) {
            queryWrapper.lambda().like(QmsQualityManagmentInspectionProductOrder::getProductName, qmsQualityManagmentInspectionProductOrderPageParam.getProductName());
        }
        if(ObjectUtil.isAllNotEmpty(qmsQualityManagmentInspectionProductOrderPageParam.getSortField(), qmsQualityManagmentInspectionProductOrderPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(qmsQualityManagmentInspectionProductOrderPageParam.getSortOrder());
            queryWrapper.orderBy(true, qmsQualityManagmentInspectionProductOrderPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(qmsQualityManagmentInspectionProductOrderPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(QmsQualityManagmentInspectionProductOrder::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(QmsQualityManagmentInspectionProductOrderAddParam qmsQualityManagmentInspectionProductOrderAddParam) {
        QmsQualityManagmentInspectionProductOrder qmsQualityManagmentInspectionProductOrder = BeanUtil.toBean(qmsQualityManagmentInspectionProductOrderAddParam, QmsQualityManagmentInspectionProductOrder.class);
        this.save(qmsQualityManagmentInspectionProductOrder);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(QmsQualityManagmentInspectionProductOrderEditParam qmsQualityManagmentInspectionProductOrderEditParam) {
        QmsQualityManagmentInspectionProductOrder qmsQualityManagmentInspectionProductOrder = this.queryEntity(qmsQualityManagmentInspectionProductOrderEditParam.getId());
        BeanUtil.copyProperties(qmsQualityManagmentInspectionProductOrderEditParam, qmsQualityManagmentInspectionProductOrder);
        this.updateById(qmsQualityManagmentInspectionProductOrder);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<QmsQualityManagmentInspectionProductOrderIdParam> qmsQualityManagmentInspectionProductOrderIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(qmsQualityManagmentInspectionProductOrderIdParamList, QmsQualityManagmentInspectionProductOrderIdParam::getId));
    }

    @Override
    public QmsQualityManagmentInspectionProductOrder detail(QmsQualityManagmentInspectionProductOrderIdParam qmsQualityManagmentInspectionProductOrderIdParam) {
        return this.queryEntity(qmsQualityManagmentInspectionProductOrderIdParam.getId());
    }

    @Override
    public QmsQualityManagmentInspectionProductOrder queryEntity(String id) {
        QmsQualityManagmentInspectionProductOrder qmsQualityManagmentInspectionProductOrder = this.getById(id);
        if(ObjectUtil.isEmpty(qmsQualityManagmentInspectionProductOrder)) {
            throw new CommonException("质检产品工单不存在，id值为：{}", id);
        }
        return qmsQualityManagmentInspectionProductOrder;
    }

}
