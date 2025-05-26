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
package vip.xiaonuo.qms.modular.qualityipqcaction.service.impl;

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
import vip.xiaonuo.qms.modular.qualityipqcaction.entity.QualityIpqcAction;
import vip.xiaonuo.qms.modular.qualityipqcaction.mapper.QualityIpqcActionMapper;
import vip.xiaonuo.qms.modular.qualityipqcaction.param.QualityIpqcActionAddParam;
import vip.xiaonuo.qms.modular.qualityipqcaction.param.QualityIpqcActionEditParam;
import vip.xiaonuo.qms.modular.qualityipqcaction.param.QualityIpqcActionIdParam;
import vip.xiaonuo.qms.modular.qualityipqcaction.param.QualityIpqcActionPageParam;
import vip.xiaonuo.qms.modular.qualityipqcaction.service.QualityIpqcActionService;
import vip.xiaonuo.qms.modular.qualityipqcmodel.entity.QualityIpqcModel;
import vip.xiaonuo.qms.modular.qualityipqcmodel.service.QualityIpqcModelService;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 质检IPQC执行Service接口实现类
 *
 * @author zhangp
 * @date  2025/05/23 16:33
 **/
@Service
public class QualityIpqcActionServiceImpl extends ServiceImpl<QualityIpqcActionMapper, QualityIpqcAction> implements QualityIpqcActionService {

    @Autowired
    private QualityIpqcModelService ipqcModelService;

    @Override
    public Page<QualityIpqcAction> page(QualityIpqcActionPageParam qualityIpqcActionPageParam) {
        QueryWrapper<QualityIpqcAction> queryWrapper = new QueryWrapper<QualityIpqcAction>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(qualityIpqcActionPageParam.getModelId())) {
            queryWrapper.lambda().like(QualityIpqcAction::getModelId, qualityIpqcActionPageParam.getModelId());
        }
        if(ObjectUtil.isAllNotEmpty(qualityIpqcActionPageParam.getSortField(), qualityIpqcActionPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(qualityIpqcActionPageParam.getSortOrder());
            queryWrapper.orderBy(true, qualityIpqcActionPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(qualityIpqcActionPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(QualityIpqcAction::getId);
        }
        Page<QualityIpqcAction> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);

        //获取modeldIdList
        List<String> modelIdList = new ArrayList<>();
        page.getRecords().forEach(action ->{
            modelIdList.add(action.getModelId());
        });
        //获取modelList
        List<QualityIpqcModel> ipqcModelList = ipqcModelService.getModesByIdList(modelIdList);
        // 构建modelId到QualityIpqcModel的映射，提高查找效率
        Map<String, QualityIpqcModel> modelMap = ipqcModelList.stream()
                .collect(Collectors.toMap(QualityIpqcModel::getId, model -> model));
        page.getRecords().forEach(action ->{
            QualityIpqcModel matchedModel = modelMap.get(action.getModelId());
            if (matchedModel != null) {
                action.setModelName(matchedModel.getName());
            } else {
                // 如果没有匹配的model，可以设置默认值或记录日志
                action.setModelName("未知模板");
                log.warn(String.format("未找到匹配的QualityIpqcModel，modelId: {}", action.getModelId()));
            }
        });


        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(QualityIpqcActionAddParam qualityIpqcActionAddParam) {
        QualityIpqcAction qualityIpqcAction = BeanUtil.toBean(qualityIpqcActionAddParam, QualityIpqcAction.class);
        this.save(qualityIpqcAction);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(QualityIpqcActionEditParam qualityIpqcActionEditParam) {
        QualityIpqcAction qualityIpqcAction = this.queryEntity(qualityIpqcActionEditParam.getId());
        BeanUtil.copyProperties(qualityIpqcActionEditParam, qualityIpqcAction);
        this.updateById(qualityIpqcAction);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<QualityIpqcActionIdParam> qualityIpqcActionIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(qualityIpqcActionIdParamList, QualityIpqcActionIdParam::getId));
    }

    @Override
    public QualityIpqcAction detail(QualityIpqcActionIdParam qualityIpqcActionIdParam) {
        return this.queryEntity(qualityIpqcActionIdParam.getId());
    }

    @Override
    public QualityIpqcAction queryEntity(String id) {
        QualityIpqcAction qualityIpqcAction = this.getById(id);
        if(ObjectUtil.isEmpty(qualityIpqcAction)) {
            throw new CommonException("质检IPQC执行不存在，id值为：{}", id);
        }
        return qualityIpqcAction;
    }

}
