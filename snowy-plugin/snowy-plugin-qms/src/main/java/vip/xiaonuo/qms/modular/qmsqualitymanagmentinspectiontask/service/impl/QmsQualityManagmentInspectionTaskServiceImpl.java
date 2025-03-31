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
package vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSON;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fhs.common.utils.JsonUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.entity.QmsQualityManagmentInspectionItem;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.param.QmsQualityManagmentInspectionItemAddParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.service.QmsQualityManagmentInspectionItemService;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.entity.QmsQualityManagmentInspectionProductOrder;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.service.QmsQualityManagmentInspectionProductOrderService;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.constants.QmsQualityManagmentInspectionConstants;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.entity.QmsQualityManagmentInspectionTask;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.mapper.QmsQualityManagmentInspectionTaskMapper;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.param.QmsQualityManagmentInspectionTaskAddParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.param.QmsQualityManagmentInspectionTaskEditParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.param.QmsQualityManagmentInspectionTaskIdParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.param.QmsQualityManagmentInspectionTaskPageParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.service.QmsQualityManagmentInspectionTaskService;

import java.util.List;

/**
 * 质量管理_任务执行_模块管理Service接口实现类
 *
 * @author zhangp
 * @date  2025/03/26 14:51
 **/
@Service
public class QmsQualityManagmentInspectionTaskServiceImpl extends ServiceImpl<QmsQualityManagmentInspectionTaskMapper, QmsQualityManagmentInspectionTask> implements QmsQualityManagmentInspectionTaskService {

    @Autowired
    public QmsQualityManagmentInspectionItemService qmsQualityManagmentInspectionItemService;

    @Autowired
    public QmsQualityManagmentInspectionProductOrderService qmsQualityManagmentInspectionProductOrderService;

    @Override
    public Page<QmsQualityManagmentInspectionTask> page(QmsQualityManagmentInspectionTaskPageParam qmsQualityManagmentInspectionTaskPageParam) {
        QueryWrapper<QmsQualityManagmentInspectionTask> queryWrapper = new QueryWrapper<QmsQualityManagmentInspectionTask>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(qmsQualityManagmentInspectionTaskPageParam.getProcessOrderId())) {
            queryWrapper.lambda().eq(QmsQualityManagmentInspectionTask::getProcessOrderId, qmsQualityManagmentInspectionTaskPageParam.getProcessOrderId());
        }
        if(ObjectUtil.isNotEmpty(qmsQualityManagmentInspectionTaskPageParam.getProductName())) {
            queryWrapper.lambda().like(QmsQualityManagmentInspectionTask::getProductName, qmsQualityManagmentInspectionTaskPageParam.getProductName());
        }
        if(ObjectUtil.isNotEmpty(qmsQualityManagmentInspectionTaskPageParam.getModelId())) {
            queryWrapper.lambda().eq(QmsQualityManagmentInspectionTask::getModelId, qmsQualityManagmentInspectionTaskPageParam.getModelId());
        }
        if(ObjectUtil.isAllNotEmpty(qmsQualityManagmentInspectionTaskPageParam.getSortField(), qmsQualityManagmentInspectionTaskPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(qmsQualityManagmentInspectionTaskPageParam.getSortOrder());
            queryWrapper.orderBy(true, qmsQualityManagmentInspectionTaskPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(qmsQualityManagmentInspectionTaskPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(QmsQualityManagmentInspectionTask::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(QmsQualityManagmentInspectionTaskAddParam qmsQualityManagmentInspectionTaskAddParam) {
        QmsQualityManagmentInspectionTask qmsQualityManagmentInspectionTask = BeanUtil.toBean(qmsQualityManagmentInspectionTaskAddParam, QmsQualityManagmentInspectionTask.class);
        this.save(qmsQualityManagmentInspectionTask);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(QmsQualityManagmentInspectionTaskEditParam qmsQualityManagmentInspectionTaskEditParam) {
        QmsQualityManagmentInspectionTask qmsQualityManagmentInspectionTask = this.queryEntity(qmsQualityManagmentInspectionTaskEditParam.getId());
        BeanUtil.copyProperties(qmsQualityManagmentInspectionTaskEditParam, qmsQualityManagmentInspectionTask);
        this.updateById(qmsQualityManagmentInspectionTask);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<QmsQualityManagmentInspectionTaskIdParam> qmsQualityManagmentInspectionTaskIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(qmsQualityManagmentInspectionTaskIdParamList, QmsQualityManagmentInspectionTaskIdParam::getId));
    }

    @Override
    public QmsQualityManagmentInspectionTask detail(QmsQualityManagmentInspectionTaskIdParam qmsQualityManagmentInspectionTaskIdParam) {
        return this.queryEntity(qmsQualityManagmentInspectionTaskIdParam.getId());
    }

    @Override
    public QmsQualityManagmentInspectionTask queryEntity(String id) {
        QmsQualityManagmentInspectionTask qmsQualityManagmentInspectionTask = this.getById(id);
        if(ObjectUtil.isEmpty(qmsQualityManagmentInspectionTask)) {
            throw new CommonException("质量管理_任务执行_模块管理不存在，id值为：{}", id);
        }
        return qmsQualityManagmentInspectionTask;
    }

    @Override
    public CommonResult<String> generateTask(JSONObject params) {
        //工单号与模板号
        String processOrderId = params.getStr("processOrderId");
        String modelId = params.getStr("modelId");
        String checkType = params.getStr("checkType");

        if(ObjectUtil.isAllNotEmpty(processOrderId, modelId)){

        }else{
            //有参数值为空
            return CommonResult.error("参数不能为空");
        }
        //生成质检任务
        try{
            //获取质检定义明细
            QueryWrapper<QmsQualityManagmentInspectionItem> queryWrapper = new QueryWrapper<QmsQualityManagmentInspectionItem>().checkSqlInjection();
            queryWrapper.lambda().eq(QmsQualityManagmentInspectionItem::getModelId, modelId);
            System.out.println(queryWrapper.getSqlSegment());
            System.out.println(queryWrapper.getParamNameValuePairs());
            List<QmsQualityManagmentInspectionItem> qmsQualityManagmentInspectionItemList = qmsQualityManagmentInspectionItemService.getBaseMapper().selectList(queryWrapper);

            //获取产品工单详情
            QueryWrapper<QmsQualityManagmentInspectionProductOrder> qw = new QueryWrapper<QmsQualityManagmentInspectionProductOrder>().checkSqlInjection();
            qw.lambda().eq(QmsQualityManagmentInspectionProductOrder::getProcessId, processOrderId);
            QmsQualityManagmentInspectionProductOrder productOrder = qmsQualityManagmentInspectionProductOrderService.getOne(qw);
            System.out.println(qw.getSqlSegment());

            if(ObjectUtil.isEmpty(qmsQualityManagmentInspectionItemList)){
                return CommonResult.error("该质检定义模块不存在，请导入后再试");
            }
            if(ObjectUtil.isEmpty(productOrder)){
                return CommonResult.error("该工单不存在，请检查后再试");
            }

            //遍历item,生成执行任务
            qmsQualityManagmentInspectionItemList.forEach(item -> {
                QmsQualityManagmentInspectionTask qmsQualityManagmentInspectionTask = new QmsQualityManagmentInspectionTask();

                //模板ID
                qmsQualityManagmentInspectionTask.setModelId(modelId);
                //生产工单ID
                qmsQualityManagmentInspectionTask.setProcessOrderId(processOrderId);
                //产品名称
                qmsQualityManagmentInspectionTask.setProductName(productOrder.getProcessName());
                //产品规格
                qmsQualityManagmentInspectionTask.setProductSpecification(productOrder.getProductSpecification());
                //产品编码
                qmsQualityManagmentInspectionTask.setProductNumber(productOrder.getProductNumber());

                //工序名称
                qmsQualityManagmentInspectionTask.setProcessName(item.getProcessName());
                //质检计划名称
                qmsQualityManagmentInspectionTask.setInspectionName(item.getInspectionName());
                //质检项目名称
                qmsQualityManagmentInspectionTask.setProjectName(item.getProjectName());
                //上控制限
                qmsQualityManagmentInspectionTask.setLimitUp(item.getLimitUp());
                //下控制限
                qmsQualityManagmentInspectionTask.setLimitDown(item.getLimitDown());
                //单位
                qmsQualityManagmentInspectionTask.setAbbreviation(item.getAbbreviation());
                //判定结果
                qmsQualityManagmentInspectionTask.setJudgmentResult(item.getJudgmentResult());
                //图片是否上传
                qmsQualityManagmentInspectionTask.setIsImageUpload(item.getIsImageUpload());
                //检测工具
                qmsQualityManagmentInspectionTask.setCheckTool(item.getCheckTool());
                //显示SPC
                qmsQualityManagmentInspectionTask.setShowSpc(item.getShowSpc());

                //首检-质检类型
                if(checkType.equals(QmsQualityManagmentInspectionConstants.CHECK_TYPE_FIRST)){
                    qmsQualityManagmentInspectionTask.setQualityCheckTypeFirst((checkType));
                    qmsQualityManagmentInspectionTask.setIsRequiredFirst(params.getStr("isRequired"));
                    qmsQualityManagmentInspectionTask.setSampleQuanityFirst(params.getStr("sampleQuanity"));
                    qmsQualityManagmentInspectionTask.setTriggerTypeFirst(params.getStr("triggerType"));
                    qmsQualityManagmentInspectionTask.setIntervalTimeFirst(params.getStr("intervalTime"));
                }else if(checkType.equals(QmsQualityManagmentInspectionConstants.CHECK_TYPE_PATROL)){
                    qmsQualityManagmentInspectionTask.setQualityCheckTypePatrol((checkType));
                    qmsQualityManagmentInspectionTask.setIsRequiredPatrol(params.getStr("isRequired"));
                    qmsQualityManagmentInspectionTask.setSampleQuanityPatrol(params.getStr("sampleQuanity"));
                    qmsQualityManagmentInspectionTask.setTriggerTypePatrol(params.getStr("triggerType"));
                    qmsQualityManagmentInspectionTask.setIntervalTimePatrol(params.getStr("intervalTime"));
                }else if(checkType.equals(QmsQualityManagmentInspectionConstants.CHECK_TYPE_SELF)){
                    qmsQualityManagmentInspectionTask.setQualityCheckTypeSelf((checkType));
                    qmsQualityManagmentInspectionTask.setIsRequiredSelf(params.getStr("isRequired"));
                    qmsQualityManagmentInspectionTask.setSampleQuanitySelf(params.getStr("sampleQuanity"));
                    qmsQualityManagmentInspectionTask.setTriggerTypeSelf(params.getStr("triggerType"));
                    qmsQualityManagmentInspectionTask.setIntervalTimeSelf(params.getStr("intervalTime"));
                }else if(checkType.equals(QmsQualityManagmentInspectionConstants.CHECK_TYPE_FINAL)) {
                    qmsQualityManagmentInspectionTask.setQualityCheckTypeFinal((checkType));
                    qmsQualityManagmentInspectionTask.setIsRequiredFinal(params.getStr("isRequired"));
                    qmsQualityManagmentInspectionTask.setSampleQuanityFinal(params.getStr("sampleQuanity"));
                    qmsQualityManagmentInspectionTask.setTriggerTypeFinal(params.getStr("triggerType"));
                    qmsQualityManagmentInspectionTask.setIntervalTimeFinal(params.getStr("intervalTime"));
                }

              this.saveOrUpdate(qmsQualityManagmentInspectionTask);
            });
        }catch (Exception e){
            e.printStackTrace();
        }
        return CommonResult.ok("质检任务生成成功");
    }
}
