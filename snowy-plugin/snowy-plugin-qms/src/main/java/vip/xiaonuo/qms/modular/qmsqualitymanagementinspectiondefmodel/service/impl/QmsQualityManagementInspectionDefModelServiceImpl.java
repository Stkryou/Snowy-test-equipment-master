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
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.entity.QmsQualityManagementInspectionDefModel;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.mapper.QmsQualityManagementInspectionDefModelMapper;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.param.QmsQualityManagementInspectionDefModelAddParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.param.QmsQualityManagementInspectionDefModelEditParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.param.QmsQualityManagementInspectionDefModelIdParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.param.QmsQualityManagementInspectionDefModelPageParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.service.QmsQualityManagementInspectionDefModelService;

import java.util.List;

/**
 * 质量管理_质检定义_模版Service接口实现类
 *
 * @author liyp
 * @date  2025/03/25 09:46
 **/
@Service
public class QmsQualityManagementInspectionDefModelServiceImpl extends ServiceImpl<QmsQualityManagementInspectionDefModelMapper, QmsQualityManagementInspectionDefModel> implements QmsQualityManagementInspectionDefModelService {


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

}
