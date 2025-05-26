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
package vip.xiaonuo.qms.modular.qualityipqcmodel.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.qms.modular.qualityipqcmodel.entity.QualityIpqcModel;
import vip.xiaonuo.qms.modular.qualityipqcmodel.mapper.QualityIpqcModelMapper;
import vip.xiaonuo.qms.modular.qualityipqcmodel.param.QualityIpqcModelAddParam;
import vip.xiaonuo.qms.modular.qualityipqcmodel.param.QualityIpqcModelEditParam;
import vip.xiaonuo.qms.modular.qualityipqcmodel.param.QualityIpqcModelIdParam;
import vip.xiaonuo.qms.modular.qualityipqcmodel.param.QualityIpqcModelPageParam;
import vip.xiaonuo.qms.modular.qualityipqcmodel.service.QualityIpqcModelService;

import java.util.ArrayList;
import java.util.List;

/**
 * 质检IPQC模版表Service接口实现类
 *
 * @author zhangp
 * @date  2025/05/24 10:00
 **/
@Service
public class QualityIpqcModelServiceImpl extends ServiceImpl<QualityIpqcModelMapper, QualityIpqcModel> implements QualityIpqcModelService {


    @Override
    public Page<QualityIpqcModel> page(QualityIpqcModelPageParam qualityIpqcModelPageParam) {
        QueryWrapper<QualityIpqcModel> queryWrapper = new QueryWrapper<QualityIpqcModel>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(qualityIpqcModelPageParam.getName())) {
            queryWrapper.lambda().like(QualityIpqcModel::getName, qualityIpqcModelPageParam.getName());
        }
        if(ObjectUtil.isAllNotEmpty(qualityIpqcModelPageParam.getSortField(), qualityIpqcModelPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(qualityIpqcModelPageParam.getSortOrder());
            queryWrapper.orderBy(true, qualityIpqcModelPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(qualityIpqcModelPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(QualityIpqcModel::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(QualityIpqcModelAddParam qualityIpqcModelAddParam) {
        QualityIpqcModel qualityIpqcModel = BeanUtil.toBean(qualityIpqcModelAddParam, QualityIpqcModel.class);
        this.save(qualityIpqcModel);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(QualityIpqcModelEditParam qualityIpqcModelEditParam) {
        QualityIpqcModel qualityIpqcModel = this.queryEntity(qualityIpqcModelEditParam.getId());
        BeanUtil.copyProperties(qualityIpqcModelEditParam, qualityIpqcModel);
        this.updateById(qualityIpqcModel);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<QualityIpqcModelIdParam> qualityIpqcModelIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(qualityIpqcModelIdParamList, QualityIpqcModelIdParam::getId));
    }

    @Override
    public QualityIpqcModel detail(QualityIpqcModelIdParam qualityIpqcModelIdParam) {
        return this.queryEntity(qualityIpqcModelIdParam.getId());
    }

    @Override
    public QualityIpqcModel queryEntity(String id) {
        QualityIpqcModel qualityIpqcModel = this.getById(id);
        if(ObjectUtil.isEmpty(qualityIpqcModel)) {
            throw new CommonException("质检IPQS模版表不存在，id值为：{}", id);
        }
        return qualityIpqcModel;
    }

    @Override
    public List<QualityIpqcModel> getModelList(){
        LambdaQueryWrapper<QualityIpqcModel> queryWrapper = new QueryWrapper<QualityIpqcModel>().checkSqlInjection()
                .lambda()
                .orderByAsc(QualityIpqcModel::getId);

        return this.list(queryWrapper);
    }

    @Override
    public List<QualityIpqcModel> getModesByIdList(List<String> modelIds){
        if(ObjectUtil.isEmpty(modelIds)){
            return new ArrayList<>();
        }
        LambdaQueryWrapper<QualityIpqcModel> queryWrapper = new QueryWrapper<QualityIpqcModel>()
                .checkSqlInjection()
                .lambda()
                .in(QualityIpqcModel::getId, modelIds);

        return this.list(queryWrapper);
    }

}
