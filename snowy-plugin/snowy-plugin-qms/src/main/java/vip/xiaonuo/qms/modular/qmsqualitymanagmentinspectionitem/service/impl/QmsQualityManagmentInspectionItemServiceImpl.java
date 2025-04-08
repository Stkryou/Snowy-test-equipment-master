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
package vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.entity.QmsQualityManagmentInspectionItem;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.mapper.QmsQualityManagmentInspectionItemMapper;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.param.QmsQualityManagmentInspectionItemAddParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.param.QmsQualityManagmentInspectionItemEditParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.param.QmsQualityManagmentInspectionItemIdParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.param.QmsQualityManagmentInspectionItemPageParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.service.QmsQualityManagmentInspectionItemService;

import java.util.List;

/**
 * 质检明细小项表Service接口实现类
 *
 * @author zhangp
 * @date  2025/03/25 14:03
 **/
@Service
public class QmsQualityManagmentInspectionItemServiceImpl extends ServiceImpl<QmsQualityManagmentInspectionItemMapper, QmsQualityManagmentInspectionItem> implements QmsQualityManagmentInspectionItemService {


    @Override
    public Page<QmsQualityManagmentInspectionItem> page(QmsQualityManagmentInspectionItemPageParam qmsQualityManagmentInspectionItemPageParam) {
        QueryWrapper<QmsQualityManagmentInspectionItem> queryWrapper = new QueryWrapper<QmsQualityManagmentInspectionItem>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(qmsQualityManagmentInspectionItemPageParam.getProcessName())) {
            queryWrapper.lambda().like(QmsQualityManagmentInspectionItem::getProcessName, qmsQualityManagmentInspectionItemPageParam.getProcessName());
        }
        if(ObjectUtil.isNotEmpty(qmsQualityManagmentInspectionItemPageParam.getInspectionName())) {
            queryWrapper.lambda().like(QmsQualityManagmentInspectionItem::getInspectionName, qmsQualityManagmentInspectionItemPageParam.getInspectionName());
        }
        if(ObjectUtil.isNotEmpty(qmsQualityManagmentInspectionItemPageParam.getProjectName())) {
            queryWrapper.lambda().like(QmsQualityManagmentInspectionItem::getProjectName, qmsQualityManagmentInspectionItemPageParam.getProjectName());
        }
        if(ObjectUtil.isNotEmpty(qmsQualityManagmentInspectionItemPageParam.getJudgmentResult())) {
            queryWrapper.lambda().eq(QmsQualityManagmentInspectionItem::getJudgmentResult, qmsQualityManagmentInspectionItemPageParam.getJudgmentResult());
        }
        if(ObjectUtil.isNotEmpty(qmsQualityManagmentInspectionItemPageParam.getIsImageUpload())) {
            queryWrapper.lambda().eq(QmsQualityManagmentInspectionItem::getIsImageUpload, qmsQualityManagmentInspectionItemPageParam.getIsImageUpload());
        }
        if(ObjectUtil.isNotEmpty(qmsQualityManagmentInspectionItemPageParam.getModelId())) {
            queryWrapper.lambda().eq(QmsQualityManagmentInspectionItem::getModelId, qmsQualityManagmentInspectionItemPageParam.getModelId());
        }
        if(ObjectUtil.isAllNotEmpty(qmsQualityManagmentInspectionItemPageParam.getSortField(), qmsQualityManagmentInspectionItemPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(qmsQualityManagmentInspectionItemPageParam.getSortOrder());
            queryWrapper.orderBy(true, qmsQualityManagmentInspectionItemPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(qmsQualityManagmentInspectionItemPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(QmsQualityManagmentInspectionItem::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(QmsQualityManagmentInspectionItemAddParam qmsQualityManagmentInspectionItemAddParam) {
        QmsQualityManagmentInspectionItem qmsQualityManagmentInspectionItem = BeanUtil.toBean(qmsQualityManagmentInspectionItemAddParam, QmsQualityManagmentInspectionItem.class);
        this.save(qmsQualityManagmentInspectionItem);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(QmsQualityManagmentInspectionItemEditParam qualityManagmentInspectionItemEditParam) {
        QmsQualityManagmentInspectionItem qmsQualityManagmentInspectionItem = this.queryEntity(qualityManagmentInspectionItemEditParam.getId());
        BeanUtil.copyProperties(qualityManagmentInspectionItemEditParam, qmsQualityManagmentInspectionItem);
        this.updateById(qmsQualityManagmentInspectionItem);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<QmsQualityManagmentInspectionItemIdParam> qmsQualityManagmentInspectionItemIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(qmsQualityManagmentInspectionItemIdParamList, QmsQualityManagmentInspectionItemIdParam::getId));
    }

    @Override
    public QmsQualityManagmentInspectionItem detail(QmsQualityManagmentInspectionItemIdParam qmsQualityManagmentInspectionItemIdParam) {
        return this.queryEntity(qmsQualityManagmentInspectionItemIdParam.getId());
    }

    @Override
    public QmsQualityManagmentInspectionItem queryEntity(String id) {
        QmsQualityManagmentInspectionItem qmsQualityManagmentInspectionItem = this.getById(id);
        if(ObjectUtil.isEmpty(qmsQualityManagmentInspectionItem)) {
            throw new CommonException("质检明细小项表不存在，id值为：{}", id);
        }
        return qmsQualityManagmentInspectionItem;
    }

    @Override
    public JSONObject parseQmsItemModel(QmsQualityManagmentInspectionItemAddParam qmsQualityManagmentInspectionItemAddParam, int i, String modelId) {
        //工序名称
        String processName = qmsQualityManagmentInspectionItemAddParam.getProcessName();
        //质检计划名称
        String inspectionName = qmsQualityManagmentInspectionItemAddParam.getInspectionName();
        //质检项目名称
        String projectName = qmsQualityManagmentInspectionItemAddParam.getProjectName();

        // 校验必填参数
        if(ObjectUtil.hasEmpty(processName, inspectionName, projectName)) {
            return JSONUtil.createObj().set("index", i + 1).set("success", false).set("msg", "必填字段存在空值");
        } else {
            try {

                //生成的目标质检
                QmsQualityManagmentInspectionItem qmsQualityManagmentInspectionItem = new QmsQualityManagmentInspectionItem();

                qmsQualityManagmentInspectionItem.setProcessName(processName);
                qmsQualityManagmentInspectionItem.setInspectionName(inspectionName);
                qmsQualityManagmentInspectionItem.setProjectName(projectName);

                //上控制限
                qmsQualityManagmentInspectionItem.setLimitUp(qmsQualityManagmentInspectionItemAddParam.getLimitUp());
                //下控制限
                qmsQualityManagmentInspectionItem.setLimitDown(qmsQualityManagmentInspectionItemAddParam.getLimitDown());
                //单位
                qmsQualityManagmentInspectionItem.setAbbreviation(qmsQualityManagmentInspectionItemAddParam.getAbbreviation());
                //判定结果
                qmsQualityManagmentInspectionItem.setJudgmentResult(qmsQualityManagmentInspectionItemAddParam.getJudgmentResult());
                //图片是否上传
                qmsQualityManagmentInspectionItem.setIsImageUpload(qmsQualityManagmentInspectionItemAddParam.getIsImageUpload());
                //检测工具
                qmsQualityManagmentInspectionItem.setCheckTool(qmsQualityManagmentInspectionItemAddParam.getCheckTool());
                //显示SPC
                qmsQualityManagmentInspectionItem.setShowSpc(qmsQualityManagmentInspectionItemAddParam.getShowSpc());
                //模板ID
                qmsQualityManagmentInspectionItem.setModelId(modelId);


                this.saveOrUpdate(qmsQualityManagmentInspectionItem);

                // 返回成功
                return JSONUtil.createObj().set("success", true);
            } catch (Exception e) {
                log.error(">>> 数据导入异常：", e);
                return JSONUtil.createObj().set("success", false).set("index", i + 1).set("msg", "数据导入异常");
            }
        }
    }

    public List<QmsQualityManagmentInspectionItem> getList(Wrapper<QmsQualityManagmentInspectionItem> queryWrapper){
        return this.getBaseMapper().getList(queryWrapper);
    }
}
