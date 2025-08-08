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

import cn.afterturn.easypoi.cache.manager.POICacheManager;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.IoUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.enums.CellExtraTypeEnum;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.TableInfo;
import com.baomidou.mybatisplus.core.metadata.TableInfoHelper;
import com.baomidou.mybatisplus.core.toolkit.Assert;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.ss.formula.functions.T;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.common.util.CommonDownloadUtil;
import vip.xiaonuo.common.util.CommonResponseUtil;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.entity.QmsQualityManagementInspectionDefModel;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.service.QmsQualityManagementInspectionDefModelService;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.service.impl.QmsQualityManagementInspectionDefModelServiceImpl;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.util.ParseExcelListener;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.entity.QmsQualityManagmentInspectionItem;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.param.QmsQualityManagmentInspectionItemAddParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.service.QmsQualityManagmentInspectionItemService;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.service.impl.QmsQualityManagmentInspectionItemServiceImpl;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.entity.QmsQualityManagmentInspectionProductOrder;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.mapper.QmsQualityManagmentInspectionProductOrderMapper;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.param.QmsQualityManagmentInspectionProductOrderAddParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.param.QmsQualityManagmentInspectionProductOrderEditParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.param.QmsQualityManagmentInspectionProductOrderIdParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.param.QmsQualityManagmentInspectionProductOrderPageParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.service.QmsQualityManagmentInspectionProductOrderService;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.constants.QmsQualityManagmentInspectionConstants;
import vip.xiaonuo.qms.modular.qualitymanagmentinspectionaction.entity.QualityManagmentInspectionAction;
import vip.xiaonuo.qms.modular.qualitymanagmentinspectionaction.param.QualityManagmentInspectionActionIdParam;
import vip.xiaonuo.qms.modular.qualitymanagmentinspectionaction.service.QualityManagmentInspectionActionService;
import vip.xiaonuo.qms.modular.qualitymanagmentinspectionaction.service.impl.QualityManagmentInspectionActionServiceImpl;
import vip.xiaonuo.sys.api.SysUserApi;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;

/**
 * 质检产品工单Service接口实现类
 *
 * @author zhangp
 * @date  2025/03/26 14:35
 **/
@Service
public class QmsQmsQualityManagmentInspectionProductOrderServiceImpl extends ServiceImpl<QmsQualityManagmentInspectionProductOrderMapper, QmsQualityManagmentInspectionProductOrder> implements QmsQualityManagmentInspectionProductOrderService {

    @Autowired
    private SysUserApi sysUserApi;

    @Autowired
    private QmsQualityManagementInspectionDefModelServiceImpl qmsModelServiceImpl;

    @Autowired
    private QualityManagmentInspectionActionServiceImpl qmsActionImplService;

    @Autowired
    private QualityManagmentInspectionActionService qmsActionService;

    @Autowired
    private QmsQualityManagmentInspectionItemService qmsItemService;

    @Autowired
    private QmsQualityManagmentInspectionProductOrderService qmsProductService;



    @Override
    public Page<QmsQualityManagmentInspectionProductOrder> page(QmsQualityManagmentInspectionProductOrderPageParam qmsQualityManagmentInspectionProductOrderPageParam) {
        QueryWrapper<QmsQualityManagmentInspectionProductOrder> queryWrapper = new QueryWrapper<QmsQualityManagmentInspectionProductOrder>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(qmsQualityManagmentInspectionProductOrderPageParam.getTaskCode())) {
            queryWrapper.lambda().like(QmsQualityManagmentInspectionProductOrder::getTaskCode, qmsQualityManagmentInspectionProductOrderPageParam.getTaskCode());
        }
        if(ObjectUtil.isNotEmpty(qmsQualityManagmentInspectionProductOrderPageParam.getWorkshop())) {
            queryWrapper.lambda().eq(QmsQualityManagmentInspectionProductOrder::getWorkshop, qmsQualityManagmentInspectionProductOrderPageParam.getWorkshop());
        }
        if(ObjectUtil.isNotEmpty(qmsQualityManagmentInspectionProductOrderPageParam.getProductNumber())) {
            queryWrapper.lambda().like(QmsQualityManagmentInspectionProductOrder::getProductNumber, qmsQualityManagmentInspectionProductOrderPageParam.getProductNumber());
        }
        if(ObjectUtil.isNotEmpty(qmsQualityManagmentInspectionProductOrderPageParam.getProductName())) {
            queryWrapper.lambda().like(QmsQualityManagmentInspectionProductOrder::getProductName, qmsQualityManagmentInspectionProductOrderPageParam.getProductName());
        }

        queryWrapper.lambda().orderByDesc(QmsQualityManagmentInspectionProductOrder::getId);
        //批量获取userId

        Page<QmsQualityManagmentInspectionProductOrder> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);

//        List<String> ids = page.getRecords().stream()
//                .map(QmsQualityManagmentInspectionProductOrder::getCreateUser)
//                .filter(ObjectUtil::isNotEmpty)
//                .distinct()
//                .collect(Collectors.toList());
//
//        //批量查询用户信息
//        List<JSONObject> jsonObjectList = sysUserApi.getUserListByIdListWithoutException(ids);
//        Map<Object, Object> userNameMap = jsonObjectList
//                .stream()
//                .collect(Collectors.toMap(jsonObject -> jsonObject.get("id"), jsonObject -> jsonObject.get("name")));
//
//        //填充数据
        page.getRecords().forEach(order ->
                order.setInspectionStatus(setInspectionStatus(order)));
        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(QmsQualityManagmentInspectionProductOrderAddParam qmsQualityManagmentInspectionProductOrderAddParam) {
        String modelId = qmsModelServiceImpl.getBaseMapper().getIdByProductNumber(qmsQualityManagmentInspectionProductOrderAddParam.getProductNumber());
        qmsQualityManagmentInspectionProductOrderAddParam.setModelId(modelId);
        QmsQualityManagmentInspectionProductOrder qmsQualityManagmentInspectionProductOrder = BeanUtil.toBean(qmsQualityManagmentInspectionProductOrderAddParam, QmsQualityManagmentInspectionProductOrder.class);
        this.save(qmsQualityManagmentInspectionProductOrder);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(QmsQualityManagmentInspectionProductOrderEditParam qmsQualityManagmentInspectionProductOrderEditParam) {
        String modelId = qmsModelServiceImpl.getBaseMapper().getIdByProductNumber(qmsQualityManagmentInspectionProductOrderEditParam.getProductNumber());
        qmsQualityManagmentInspectionProductOrderEditParam.setModelId(modelId);
        QmsQualityManagmentInspectionProductOrder qmsQualityManagmentInspectionProductOrder = this.queryEntity(qmsQualityManagmentInspectionProductOrderEditParam.getId());
        BeanUtil.copyProperties(qmsQualityManagmentInspectionProductOrderEditParam, qmsQualityManagmentInspectionProductOrder);
        this.updateById(qmsQualityManagmentInspectionProductOrder);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<QmsQualityManagmentInspectionProductOrderIdParam> qmsQualityManagmentInspectionProductOrderIdParamList) {
        // 执行删除
        for(QmsQualityManagmentInspectionProductOrderIdParam item: qmsQualityManagmentInspectionProductOrderIdParamList){
            QueryWrapper<QualityManagmentInspectionActionIdParam> queryWrapper = new QueryWrapper<QualityManagmentInspectionActionIdParam>().checkSqlInjection();
            List<QualityManagmentInspectionActionIdParam> itemIdList = qmsActionImplService.getBaseMapper().listByProductId(queryWrapper.eq("PRODUCT_ID", item.getId()));
            qmsActionService.delete(itemIdList);
        };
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

    @Override
    public void getQmsModTemplate(HttpServletResponse response) throws IOException {
        try {
            InputStream inputStream = POICacheManager.getFile("qmsqualitymanagementinspectiondefmodelTemplate.xlsx");
            byte[] bytes = IoUtil.readBytes(inputStream);
            CommonDownloadUtil.download("质检任务导入模板.xlsx", bytes, response);
        } catch (Exception e) {
            log.error(">>> 下载质检任务导入模板失败：", e);
            CommonResponseUtil.renderError(response, "下载质检任务导入模板失败");
        }
    }



    @Transactional(rollbackFor = Exception.class)
    @Override
    public JSONObject parseDefModel(MultipartFile file) {
        int successCount = 0;
        int errorCount = 0;
        JSONArray errorDetail = JSONUtil.createArray();
        File tempFile = null;
        try {
            QmsQualityManagmentInspectionProductOrder qmsQualityManagmentInspectionProductOrder = null;
            String modelName = file.getOriginalFilename().substring(0, file.getOriginalFilename().lastIndexOf("."));

            //模板是否存在
            QueryWrapper<QmsQualityManagmentInspectionProductOrder> qw = new QueryWrapper<QmsQualityManagmentInspectionProductOrder>().checkSqlInjection();
            qmsQualityManagmentInspectionProductOrder = this.getOne(qw.lambda().eq(QmsQualityManagmentInspectionProductOrder::getProductTaskName, modelName));
            if(qmsQualityManagmentInspectionProductOrder != null){
                return JSONUtil.createObj().set("success", false).set("msg", "模板已存在").set("modelID", qmsQualityManagmentInspectionProductOrder.getId());
            }
            // 创建临时文件
            tempFile = FileUtil.writeBytes(file.getBytes(), FileUtil.file(FileUtil.getTmpDir() +
                    FileUtil.FILE_SEPARATOR + "qmsQualityManagmentInspectionProductOrderTemplate.xlsx"));

            // 读取excel
            List<QmsQualityManagmentInspectionProductOrderAddParam>  qmsQualityManagmentInspectionProductOrderAddParamList =  EasyExcel.read(tempFile).head(QmsQualityManagmentInspectionProductOrderAddParam.class)
                    .registerReadListener(new ParseExcelListener()) //注册监听器
                    .extraRead(CellExtraTypeEnum.MERGE) //合并单元格的处理
                    .sheet(0)
                    .headRowNumber(1)
                    .doReadSync();

            QmsQualityManagmentInspectionProductOrderAddParam temp = qmsQualityManagmentInspectionProductOrderAddParamList.get(0);
            String productNumber = temp.getProductNumber();
            String prodcutName = temp.getProductName();
            String productSpecification = temp.getProductSpecification();
            String workshop= temp.getWorkshop();
            String productLine = temp.getProductLine();
            Double plannedQuantitiy = temp.getPlannedQuantity().doubleValue();
            String taskState = temp.getTaskState();
            Date createTime=temp.getPlanProductionTime();

            if(ObjectUtil.hasEmpty(prodcutName, productNumber, productSpecification, modelName,workshop)) {
                return JSONUtil.createObj().set("success", false).set("msg", "模板必填字段存在空值，生产任务、产品编码、产品名称为必填");
            }

            //生成模板
            qmsQualityManagmentInspectionProductOrder = new QmsQualityManagmentInspectionProductOrder();
            qmsQualityManagmentInspectionProductOrder.setProductTaskName(modelName);
            qmsQualityManagmentInspectionProductOrder.setProductNumber(productNumber);
            qmsQualityManagmentInspectionProductOrder.setProductName(prodcutName);
            qmsQualityManagmentInspectionProductOrder.setProductSpecification(productSpecification);
            qmsQualityManagmentInspectionProductOrder.setWorkshop(workshop);
            qmsQualityManagmentInspectionProductOrder.setProductLine(productLine);
            qmsQualityManagmentInspectionProductOrder.setPlannedQuantity(plannedQuantitiy);
            qmsQualityManagmentInspectionProductOrder.setTaskState(taskState);
            qmsQualityManagmentInspectionProductOrder.setPlanProductionTime(createTime);


            this.saveOrUpdate(qmsQualityManagmentInspectionProductOrder);

            //生成任务明细
//            for (int i = 0; i < qmsQualityManagmentInspectionProductOrderAddParamList.size(); i++) {
//                JSONObject jsonObject = qmsQualityManagmentInspectionItemService.parseQmsItemModel(qmsQualityManagmentInspectionProductOrderAddParamList.get(i), i, qmsQualityManagmentInspectionProductOrder);
//                if(jsonObject.getBool("success")) {
//                    successCount += 1;
//                } else {
//                    errorCount += 1;
//                    errorDetail.add(jsonObject);
//                }
//            }

            //更新生产生任务绑定的ModelId
            qmsProductService.updateModeId();

            return JSONUtil.createObj()
                    .set("totalCount", qmsQualityManagmentInspectionProductOrderAddParamList.size())
                    .set("successCount", successCount)
                    .set("errorCount", errorCount)
                    .set("errorDetail", errorDetail)
                    .set("success", true)
                    .set("msg", "导入完成");

        } catch (Exception e) {
            e.printStackTrace();
            log.error(">>> 质量管理模板导入失败：", e);
            throw new CommonException("质量管理模板导入失败: " + e.getMessage());
        }finally {
            FileUtil.del(tempFile);
        }
    }

    //获取检查情况
    /** 质检状态
     * {
     *     "CHECK_TYPE_FIRST":true,
     *     "CHECK_TYPE_PATROL":true,
     *     "CHECK_TYPE_SELF": 0,
     *     "CHECK_TYPE_FINAL":true,
     * }
     * */
    public JSONObject setInspectionStatus(QmsQualityManagmentInspectionProductOrder productOrder){
        JSONObject result = new JSONObject();
        result.set("CHECK_TYPE_FIRST", false);
        result.set("CHECK_TYPE_PATROL", false);
        result.set("CHECK_TYPE_FINAL", false);
        result.set("CHECK_TYPE_SELF", 0);

        result.set("CHECK_TYPE_SELF_TOTAL", 0);

        //获取当天时间
        LocalDate today = LocalDate.now();

        //首检
        QueryWrapper<QualityManagmentInspectionAction> qwFirst = new QueryWrapper<QualityManagmentInspectionAction>().checkSqlInjection();
        qwFirst.lambda().eq(QualityManagmentInspectionAction::getProductId, productOrder.getTaskCode());
        qwFirst.lambda().eq(QualityManagmentInspectionAction::getActionType, QmsQualityManagmentInspectionConstants.CHECK_TYPE_FIRST)
                .ge(QualityManagmentInspectionAction::getCreateTime, today.atStartOfDay())  // 当天开始时间
                .lt(QualityManagmentInspectionAction::getCreateTime, today.plusDays(1).atStartOfDay());

        //首检、巡检、末检一天一个工单只能生成一条
        if(qmsActionService.exists(qwFirst)){
            result.set("CHECK_TYPE_FIRST",true);
        }

        //巡检
        QueryWrapper<QualityManagmentInspectionAction> qwPtrol = new QueryWrapper<QualityManagmentInspectionAction>().checkSqlInjection();
        qwPtrol.lambda().eq(QualityManagmentInspectionAction::getProductId, productOrder.getTaskCode());
        qwPtrol.lambda().eq(QualityManagmentInspectionAction::getActionType, QmsQualityManagmentInspectionConstants.CHECK_TYPE_PATROL)
                .ge(QualityManagmentInspectionAction::getCreateTime, today.atStartOfDay())  // 当天开始时间
                .lt(QualityManagmentInspectionAction::getCreateTime, today.plusDays(1).atStartOfDay());
        if(qmsActionService.exists(qwPtrol)){
            result.set("CHECK_TYPE_PATROL",true);
        }

        //末检
        QueryWrapper<QualityManagmentInspectionAction> qwFinal = new QueryWrapper<QualityManagmentInspectionAction>().checkSqlInjection();
        qwFinal.lambda().eq(QualityManagmentInspectionAction::getProductId, productOrder.getTaskCode());
        qwFinal.lambda().eq(QualityManagmentInspectionAction::getActionType, QmsQualityManagmentInspectionConstants.CHECK_TYPE_FINAL)
                .ge(QualityManagmentInspectionAction::getCreateTime, today.atStartOfDay())  // 当天开始时间
                .lt(QualityManagmentInspectionAction::getCreateTime, today.plusDays(1).atStartOfDay());
        if(qmsActionService.exists(qwFinal)){
            result.set("CHECK_TYPE_FINAL",true);
        }

        //自检
        QueryWrapper<QualityManagmentInspectionAction> qwSelf = new QueryWrapper<QualityManagmentInspectionAction>().checkSqlInjection();
        qwSelf.lambda().eq(QualityManagmentInspectionAction::getProductId, productOrder.getTaskCode());
        qwSelf.lambda().eq(QualityManagmentInspectionAction::getActionType, QmsQualityManagmentInspectionConstants.CHECK_TYPE_SELF);
        if(qmsActionService.exists(qwSelf)){
            result.set("CHECK_TYPE_SELF",qmsActionService.count(qwSelf));
        }

        //自检
        QueryWrapper<QmsQualityManagmentInspectionItem> qwSelfTotal = new QueryWrapper<QmsQualityManagmentInspectionItem>().checkSqlInjection();
        qwSelfTotal.lambda().eq(QmsQualityManagmentInspectionItem::getModelId, productOrder.getModelId());
        qwSelfTotal.lambda().isNotNull(QmsQualityManagmentInspectionItem::getSelfCheckNum);
        if(qmsItemService.exists(qwSelfTotal)){
            result.set("CHECK_TYPE_SELF_TOTAL",qmsItemService.count(qwSelfTotal));
        }

        return result;
    }

    public boolean saveOrUpdate(QmsQualityManagmentInspectionProductOrder entity) {
        if (null == entity) {
            return false;
        } else {
            TableInfo tableInfo = TableInfoHelper.getTableInfo(this.entityClass);
            Assert.notNull(tableInfo, "error: can not execute. because can not find cache of TableInfo for entity!", new Object[0]);
            String keyProperty = tableInfo.getKeyProperty();
            Assert.notEmpty(keyProperty, "error: can not execute. because can not find column for id from entity!", new Object[0]);
            Object idVal = tableInfo.getPropertyValue(entity, tableInfo.getKeyProperty());
            //是否存在
//            QueryWrapper<QmsQualityManagmentInspectionProductOrder> queryWrapper = new QueryWrapper<QmsQualityManagmentInspectionProductOrder>().checkSqlInjection();
//            queryWrapper.lambda().eq(QmsQualityManagmentInspectionProductOrder::getTaskCode, entity.getTaskCode());
//            boolean exists = this.getBaseMapper().selectCount(queryWrapper) > 0;
            //写死源国
            boolean exists = this.getBaseMapper().existsOrder(entity.getTaskCode());
            return exists ? this.update(entity,new UpdateWrapper<QmsQualityManagmentInspectionProductOrder>().lambda().eq(QmsQualityManagmentInspectionProductOrder::getTaskCode, entity.getTaskCode())):
                    this.save(entity);
//            return !StringUtils.checkValNull(idVal) && !Objects.isNull(this.getById((Serializable)idVal)) ?
//                    this.update(entity,new UpdateWrapper<QmsQualityManagmentInspectionProductOrder>().lambda().eq(QmsQualityManagmentInspectionProductOrder::getTaskCode, entity.getTaskCode())):
//                    this.save(entity);
        }
    }

    public void updateModeId(){
        QueryWrapper<QmsQualityManagmentInspectionProductOrder> queryWrapper = new QueryWrapper<QmsQualityManagmentInspectionProductOrder>().checkSqlInjection();
        queryWrapper.lambda().orderByAsc(QmsQualityManagmentInspectionProductOrder::getId);

        List<QmsQualityManagmentInspectionProductOrder> productOrderList = this.list(queryWrapper);

        productOrderList.stream().forEach(item ->{
            //模板ID-通过产品编码即产品id获取，因为产品id和模板是一对一关系
            String modelId = qmsModelServiceImpl.getBaseMapper().getIdByProductNumber(item.getProductNumber());
            item.setModelId(modelId);
        });

        this.updateBatchById(productOrderList);
    }

}
