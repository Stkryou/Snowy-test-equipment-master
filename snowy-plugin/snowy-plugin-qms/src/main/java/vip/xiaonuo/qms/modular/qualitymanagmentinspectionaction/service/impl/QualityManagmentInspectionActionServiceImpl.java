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
package vip.xiaonuo.qms.modular.qualitymanagmentinspectionaction.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.entity.QmsQualityManagmentInspectionItem;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.service.QmsQualityManagmentInspectionItemService;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.entity.QmsQualityManagmentInspectionProductOrder;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.service.QmsQualityManagmentInspectionProductOrderService;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.constants.QmsQualityManagmentInspectionConstants;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.entity.QmsQualityManagmentInspectionTask;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.param.QmsQualityManagmentInspectionTaskIdParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.service.QmsQualityManagmentInspectionTaskService;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.service.impl.QmsQualityManagmentInspectionTaskServiceImpl;
import vip.xiaonuo.qms.modular.qualitymanagmentinspectionaction.entity.QualityManagmentInspectionAction;
import vip.xiaonuo.qms.modular.qualitymanagmentinspectionaction.mapper.QualityManagmentInspectionActionMapper;
import vip.xiaonuo.qms.modular.qualitymanagmentinspectionaction.param.QualityManagmentInspectionActionAddParam;
import vip.xiaonuo.qms.modular.qualitymanagmentinspectionaction.param.QualityManagmentInspectionActionEditParam;
import vip.xiaonuo.qms.modular.qualitymanagmentinspectionaction.param.QualityManagmentInspectionActionIdParam;
import vip.xiaonuo.qms.modular.qualitymanagmentinspectionaction.param.QualityManagmentInspectionActionPageParam;
import vip.xiaonuo.qms.modular.qualitymanagmentinspectionaction.service.QualityManagmentInspectionActionService;
import vip.xiaonuo.sys.api.SysUserApi;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 质检任务清单Service接口实现类
 *
 * @author zhangp
 * @date  2025/04/15 11:13
 **/
@Service
public class QualityManagmentInspectionActionServiceImpl extends ServiceImpl<QualityManagmentInspectionActionMapper, QualityManagmentInspectionAction> implements QualityManagmentInspectionActionService {

    @Autowired
    private QmsQualityManagmentInspectionTaskService qmsTaskService;

    @Autowired
    private QmsQualityManagmentInspectionItemService qmsItemService;

    @Autowired
    private QmsQualityManagmentInspectionProductOrderService qmsProductService;

    @Autowired
    private SysUserApi sysUserApi;

    @Autowired
    private QmsQualityManagmentInspectionTaskServiceImpl qmsTaskImplService;

    @Override
    public Page<QualityManagmentInspectionAction> page(QualityManagmentInspectionActionPageParam qualityManagmentInspectionActionPageParam) {
        QueryWrapper<QualityManagmentInspectionAction> queryWrapper = new QueryWrapper<QualityManagmentInspectionAction>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(qualityManagmentInspectionActionPageParam.getActionName())) {
            queryWrapper.lambda().like(QualityManagmentInspectionAction::getActionName, qualityManagmentInspectionActionPageParam.getActionName());
        }
        if(ObjectUtil.isNotEmpty(qualityManagmentInspectionActionPageParam.getActionType())) {
            queryWrapper.lambda().eq(QualityManagmentInspectionAction::getActionType, qualityManagmentInspectionActionPageParam.getActionType());
        }
        if(ObjectUtil.isAllNotEmpty(qualityManagmentInspectionActionPageParam.getSortField(), qualityManagmentInspectionActionPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(qualityManagmentInspectionActionPageParam.getSortOrder());
            queryWrapper.orderBy(true, qualityManagmentInspectionActionPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(qualityManagmentInspectionActionPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(QualityManagmentInspectionAction::getId);
        }
        //批量获取userId

        Page<QualityManagmentInspectionAction> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);

        List<String> ids = page.getRecords().stream()
                .map(QualityManagmentInspectionAction::getCreateUser)
                .filter(ObjectUtil::isNotEmpty)
                .distinct()
                .collect(Collectors.toList());

        //批量查询用户信息
        if(ObjectUtil.isNotEmpty(ids)){
            List<JSONObject> jsonObjectList = sysUserApi.getUserListByIdListWithoutException(ids);
            Map<Object, Object> userNameMap = jsonObjectList
                    .stream()
                    .collect(Collectors.toMap(jsonObject -> jsonObject.get("id"), jsonObject -> jsonObject.get("name")));

            //填充数据
            page.getRecords().forEach(order ->
                    order.setCreateUserName((String)(Optional.ofNullable(userNameMap.get(order.getCreateUser())).orElse("未知用户"))));

            //检验是否合格，并填充数据
            page.getRecords().forEach(order ->{
                QueryWrapper<QmsQualityManagmentInspectionTask> qw = new QueryWrapper<QmsQualityManagmentInspectionTask>().checkSqlInjection().eq("ACTION_ID", order.getId());
                List<QmsQualityManagmentInspectionTask> taskList = qmsTaskService.getBaseMapper().selectList(qw);
                //默认合格
                boolean isQualified = true;
                for(QmsQualityManagmentInspectionTask item: taskList){
                    if((item.getQualityCheckResult() == null  && item.getQualityCheckResultValue() == null) || item.getQualityCheckResult().equals("未检验")){
                        order.setResult("未检验完成");
                        isQualified = false;
                        break;
                    }else if(item.getQualityCheckResult().equals("不合格")){
                        order.setResult("不合格");
                        isQualified = false;
                        break;
                    }
                }
                if(isQualified){
                    order.setResult("合格");
                }

            });

        }

        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(QualityManagmentInspectionActionAddParam qualityManagmentInspectionActionAddParam) {
        QualityManagmentInspectionAction qualityManagmentInspectionAction = BeanUtil.toBean(qualityManagmentInspectionActionAddParam, QualityManagmentInspectionAction.class);
        this.save(qualityManagmentInspectionAction);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(QualityManagmentInspectionActionEditParam qualityManagmentInspectionActionEditParam) {
        QualityManagmentInspectionAction qualityManagmentInspectionAction = this.queryEntity(qualityManagmentInspectionActionEditParam.getId());
        BeanUtil.copyProperties(qualityManagmentInspectionActionEditParam, qualityManagmentInspectionAction);
        this.updateById(qualityManagmentInspectionAction);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<QualityManagmentInspectionActionIdParam> qualityManagmentInspectionActionIdParamList) {
        // 执行删除
        for(QualityManagmentInspectionActionIdParam item: qualityManagmentInspectionActionIdParamList){
            QueryWrapper<QmsQualityManagmentInspectionTaskIdParam> queryWrapper = new QueryWrapper<QmsQualityManagmentInspectionTaskIdParam>().checkSqlInjection();
            List<QmsQualityManagmentInspectionTaskIdParam> itemIdList = qmsTaskImplService.getBaseMapper().listByActionID(queryWrapper.eq("ACTION_ID", item.getId()));
             qmsTaskService.delete(itemIdList);
        }
        this.removeByIds(CollStreamUtil.toList(qualityManagmentInspectionActionIdParamList, QualityManagmentInspectionActionIdParam::getId));
    }

    @Override
    public QualityManagmentInspectionAction detail(QualityManagmentInspectionActionIdParam qualityManagmentInspectionActionIdParam) {
        return this.queryEntity(qualityManagmentInspectionActionIdParam.getId());
    }

    @Override
    public QualityManagmentInspectionAction queryEntity(String id) {
        QualityManagmentInspectionAction qualityManagmentInspectionAction = this.getById(id);
        if(ObjectUtil.isEmpty(qualityManagmentInspectionAction)) {
            throw new CommonException("质检任务清单不存在，id值为：{}", id);
        }
        return qualityManagmentInspectionAction;
    }

    @Transactional
    public CommonResult<String> generateTask(JSONObject params){


        //工单号与模板号
        String productOrderId = params.getStr("taskCode");
        if(!params.containsKey("modelId")){
            return CommonResult.error("请传入modelId");
        }
        String modelId = params.getStr("modelId");
        String checkType = params.getStr("checkType");
        String productName = params.getStr("productName");
        String itemIdArr[] = null;
        if(ObjectUtil.isNotEmpty(params.getJSONArray("selectedRowKeys"))){
            itemIdArr= params.getJSONArray("selectedRowKeys").toArray(new String[0]);
        }
        if(ObjectUtil.isAllNotEmpty(productOrderId, checkType, modelId)){

        }else{
            //有参数值为空
            return CommonResult.error("工单ID、质检模板ID不能为空");
        }

        try {
            //获取质检定义明细
            List<QmsQualityManagmentInspectionItem> qmsItemList = null;
            if (checkType.equals(QmsQualityManagmentInspectionConstants.CHECK_TYPE_SELF) && itemIdArr.length != 0) {
                QueryWrapper<QmsQualityManagmentInspectionItem> queryWrapper = new QueryWrapper<QmsQualityManagmentInspectionItem>().checkSqlInjection();
                queryWrapper.in("id", itemIdArr);
                qmsItemList = qmsItemService.getBaseMapper().selectList(queryWrapper);
            }else{
                QueryWrapper<QmsQualityManagmentInspectionItem> queryWrapper = new QueryWrapper<QmsQualityManagmentInspectionItem>().checkSqlInjection();
                queryWrapper.lambda().eq(QmsQualityManagmentInspectionItem::getModelId, modelId);
                qmsItemList = qmsItemService.getBaseMapper().selectList(queryWrapper);
            }


            //获取产品工单详情
            QueryWrapper<QmsQualityManagmentInspectionProductOrder> qw = new QueryWrapper<QmsQualityManagmentInspectionProductOrder>().eq("TASK_CODE", productOrderId);
            QmsQualityManagmentInspectionProductOrder productOrder = qmsProductService.getOne(qw);

            if (ObjectUtil.isEmpty(qmsItemList)) {
                return CommonResult.error("该质检定义模块不存在，请导入后再试");
            }
            if (ObjectUtil.isEmpty(productOrder)) {
                return CommonResult.error("该工单不存在，请检查后再试");
            }

            //获取质检清单
            QueryWrapper<QualityManagmentInspectionAction> actionQw = new QueryWrapper<QualityManagmentInspectionAction>().eq("PRODUCT_ID", productOrderId).eq("ACTION_TYPE", checkType);
            if(ObjectUtil.isNotEmpty(this.getOne(actionQw.last("LIMIT 1"))) && !checkType.equals(QmsQualityManagmentInspectionConstants.CHECK_TYPE_SELF)){
                return CommonResult.error("该生产任务的质检清单已经生成，请不要重复点击");
            }

            QualityManagmentInspectionAction action = new QualityManagmentInspectionAction();

            //清单名称
            String actionName = productName + checkType;
            if(checkType.equals(QmsQualityManagmentInspectionConstants.CHECK_TYPE_SELF)){

                QueryWrapper<QmsQualityManagmentInspectionItem> queryWrapper = new QueryWrapper<QmsQualityManagmentInspectionItem>().checkSqlInjection();
                List<String> idList = Arrays.stream(itemIdArr).toList();
                queryWrapper.lambda().in(QmsQualityManagmentInspectionItem::getId, idList);
                List<QmsQualityManagmentInspectionItem> taskList = qmsItemService.getBaseMapper().selectList(queryWrapper);
                int i = 0;
                for(QmsQualityManagmentInspectionItem item: taskList) {
                    actionName += item.getProjectName();
                    i++;
                    if(i > 3){
                        break;
                    }
                }
            }
            action.setActionName(actionName + "清单");
            //生产任务工单
            action.setProductId(params.getStr("taskCode"));
            //产品编码
            action.setProductNumber(params.getStr("productNumber"));
            //清单类型
            action.setActionType(checkType);

            this.save(action);

            qmsTaskService.generateTask(qmsItemList, productOrder, checkType, action.getId());

            return CommonResult.ok("生成质检任务成功");

        }catch (Exception e) {
            log.error(e.getMessage());
            return CommonResult.error("生成质检任务失败");
        }

    }

}
