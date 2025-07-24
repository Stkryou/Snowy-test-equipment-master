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
package vip.xiaonuo.qms.modular.qmscommonfirtstfinalinspection.service.impl;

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
import vip.xiaonuo.qms.modular.qmscommonfirtstfinalinspection.entity.QmsCommonFirtstFinalInspection;
import vip.xiaonuo.qms.modular.qmscommonfirtstfinalinspection.mapper.QmsCommonFirtstFinalInspectionMapper;
import vip.xiaonuo.qms.modular.qmscommonfirtstfinalinspection.param.QmsCommonFirtstFinalInspectionAddParam;
import vip.xiaonuo.qms.modular.qmscommonfirtstfinalinspection.param.QmsCommonFirtstFinalInspectionEditParam;
import vip.xiaonuo.qms.modular.qmscommonfirtstfinalinspection.param.QmsCommonFirtstFinalInspectionIdParam;
import vip.xiaonuo.qms.modular.qmscommonfirtstfinalinspection.param.QmsCommonFirtstFinalInspectionPageParam;
import vip.xiaonuo.qms.modular.qmscommonfirtstfinalinspection.service.QmsCommonFirtstFinalInspectionService;

import java.util.List;

/**
 * qms首末检验表Service接口实现类
 *
 * @author zhangp
 * @date  2025/07/24 10:55
 **/
@Service
public class QmsCommonFirtstFinalInspectionServiceImpl extends ServiceImpl<QmsCommonFirtstFinalInspectionMapper, QmsCommonFirtstFinalInspection> implements QmsCommonFirtstFinalInspectionService {


    @Override
    public Page<QmsCommonFirtstFinalInspection> page(QmsCommonFirtstFinalInspectionPageParam qmsCommonFirtstFinalInspectionPageParam) {
        QueryWrapper<QmsCommonFirtstFinalInspection> queryWrapper = new QueryWrapper<QmsCommonFirtstFinalInspection>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(qmsCommonFirtstFinalInspectionPageParam.getTaskNumber())) {
            queryWrapper.lambda().like(QmsCommonFirtstFinalInspection::getTaskNumber, qmsCommonFirtstFinalInspectionPageParam.getTaskNumber());
        }
        if(ObjectUtil.isNotEmpty(qmsCommonFirtstFinalInspectionPageParam.getProductNumber())) {
            queryWrapper.lambda().like(QmsCommonFirtstFinalInspection::getProductNumber, qmsCommonFirtstFinalInspectionPageParam.getProductNumber());
        }
        if(ObjectUtil.isAllNotEmpty(qmsCommonFirtstFinalInspectionPageParam.getSortField(), qmsCommonFirtstFinalInspectionPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(qmsCommonFirtstFinalInspectionPageParam.getSortOrder());
            queryWrapper.orderBy(true, qmsCommonFirtstFinalInspectionPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(qmsCommonFirtstFinalInspectionPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(QmsCommonFirtstFinalInspection::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(QmsCommonFirtstFinalInspectionAddParam qmsCommonFirtstFinalInspectionAddParam) {
        QmsCommonFirtstFinalInspection qmsCommonFirtstFinalInspection = BeanUtil.toBean(qmsCommonFirtstFinalInspectionAddParam, QmsCommonFirtstFinalInspection.class);
        this.save(qmsCommonFirtstFinalInspection);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(QmsCommonFirtstFinalInspectionEditParam qmsCommonFirtstFinalInspectionEditParam) {
        QmsCommonFirtstFinalInspection qmsCommonFirtstFinalInspection = this.queryEntity(qmsCommonFirtstFinalInspectionEditParam.getId());
        BeanUtil.copyProperties(qmsCommonFirtstFinalInspectionEditParam, qmsCommonFirtstFinalInspection);
        this.updateById(qmsCommonFirtstFinalInspection);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<QmsCommonFirtstFinalInspectionIdParam> qmsCommonFirtstFinalInspectionIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(qmsCommonFirtstFinalInspectionIdParamList, QmsCommonFirtstFinalInspectionIdParam::getId));
    }

    @Override
    public QmsCommonFirtstFinalInspection detail(QmsCommonFirtstFinalInspectionIdParam qmsCommonFirtstFinalInspectionIdParam) {
        return this.queryEntity(qmsCommonFirtstFinalInspectionIdParam.getId());
    }

    @Override
    public QmsCommonFirtstFinalInspection queryEntity(String id) {
        QmsCommonFirtstFinalInspection qmsCommonFirtstFinalInspection = this.getById(id);
        if(ObjectUtil.isEmpty(qmsCommonFirtstFinalInspection)) {
            throw new CommonException("qms首末检验表不存在，id值为：{}", id);
        }
        return qmsCommonFirtstFinalInspection;
    }

}
