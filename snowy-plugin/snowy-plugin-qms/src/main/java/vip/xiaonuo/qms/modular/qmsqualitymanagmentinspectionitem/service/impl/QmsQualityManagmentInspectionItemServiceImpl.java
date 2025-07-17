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
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.enums.CellExtraTypeEnum;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.entity.QmsQualityManagementInspectionDefModel;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.service.QmsQualityManagementInspectionDefModelService;
import vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.util.ParseExcelListener;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.entity.QmsQualityManagmentInspectionItem;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.mapper.QmsQualityManagmentInspectionItemMapper;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.param.QmsQualityManagmentInspectionItemAddParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.param.QmsQualityManagmentInspectionItemEditParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.param.QmsQualityManagmentInspectionItemIdParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.param.QmsQualityManagmentInspectionItemPageParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.service.QmsQualityManagmentInspectionItemService;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.constants.QmsQualityManagmentInspectionConstants;
import vip.xiaonuo.ten.api.TenApi;

import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 质检明细小项表Service接口实现类
 *
 * @author zhangp
 * @date  2025/03/25 14:03
 **/
@Service
public class QmsQualityManagmentInspectionItemServiceImpl extends ServiceImpl<QmsQualityManagmentInspectionItemMapper, QmsQualityManagmentInspectionItem> implements QmsQualityManagmentInspectionItemService {

    @Autowired
    private QmsQualityManagementInspectionDefModelService qmsQualityManagementInspectionDefModelService;

    @Autowired
    private TenApi tenApi;

    @Override
    public Page<QmsQualityManagmentInspectionItem> page(QmsQualityManagmentInspectionItemPageParam qmsQualityManagmentInspectionItemPageParam) {
        QueryWrapper<QmsQualityManagmentInspectionItem> queryWrapper = new QueryWrapper<QmsQualityManagmentInspectionItem>().checkSqlInjection();
        //产品名称
        if(ObjectUtil.isNotEmpty(qmsQualityManagmentInspectionItemPageParam.getProductName())) {
            QueryWrapper<QmsQualityManagementInspectionDefModel> query = new QueryWrapper<QmsQualityManagementInspectionDefModel>().checkSqlInjection();
            QmsQualityManagementInspectionDefModel model = qmsQualityManagementInspectionDefModelService.getOne(query.lambda().eq(QmsQualityManagementInspectionDefModel::getProductName,
                    qmsQualityManagmentInspectionItemPageParam.getProductName()).eq(QmsQualityManagementInspectionDefModel::getId, qmsQualityManagmentInspectionItemPageParam.getModelId()));
            if(ObjectUtil.isNotEmpty(model)) {
                queryWrapper.lambda().eq(QmsQualityManagmentInspectionItem::getModelId, model.getId());
            }else{
                queryWrapper.lambda().eq(QmsQualityManagmentInspectionItem::getModelId, qmsQualityManagmentInspectionItemPageParam.getProductName());
            }
        }
        //产品编码
        if(ObjectUtil.isNotEmpty(qmsQualityManagmentInspectionItemPageParam.getProductNumber())) {
            QueryWrapper<QmsQualityManagementInspectionDefModel> query = new QueryWrapper<QmsQualityManagementInspectionDefModel>().checkSqlInjection();
            QmsQualityManagementInspectionDefModel model = null;
            if(ObjectUtil.isNotEmpty(qmsQualityManagmentInspectionItemPageParam.getModelId())){
                model = qmsQualityManagementInspectionDefModelService.getOne(query.lambda().eq(QmsQualityManagementInspectionDefModel::getProductNumber,
                        qmsQualityManagmentInspectionItemPageParam.getProductNumber()).eq(QmsQualityManagementInspectionDefModel::getId, qmsQualityManagmentInspectionItemPageParam.getModelId()));
            }else{
                model = qmsQualityManagementInspectionDefModelService.getOne(query.lambda().eq(QmsQualityManagementInspectionDefModel::getProductNumber,
                        qmsQualityManagmentInspectionItemPageParam.getProductNumber())
                        .orderByDesc(QmsQualityManagementInspectionDefModel::getCreateTime) // 按创建时间降序
                        .last("LIMIT 1"));
            }
            if(ObjectUtil.isNotEmpty(model)) {
                queryWrapper.lambda().eq(QmsQualityManagmentInspectionItem::getModelId, model.getId());
            }else{
                queryWrapper.lambda().eq(QmsQualityManagmentInspectionItem::getModelId, qmsQualityManagmentInspectionItemPageParam.getProductNumber());
            }
        }


        //质检类型
        if(ObjectUtil.isNotEmpty(qmsQualityManagmentInspectionItemPageParam.getCheckType())){
            String checkType = qmsQualityManagmentInspectionItemPageParam.getCheckType();
            if(checkType.equals(QmsQualityManagmentInspectionConstants.CHECK_TYPE_FIRST)){
                queryWrapper.lambda().isNotNull(QmsQualityManagmentInspectionItem::getFirstCheckNum)
                        .ne(QmsQualityManagmentInspectionItem::getFirstCheckNum, "0");
            }else if(checkType.equals(QmsQualityManagmentInspectionConstants.CHECK_TYPE_PATROL)){
                queryWrapper.lambda().isNotNull(QmsQualityManagmentInspectionItem::getPartRolCheckNum)
                        .ne(QmsQualityManagmentInspectionItem::getPartRolCheckNum, "0");
            }else if(checkType.equals(QmsQualityManagmentInspectionConstants.CHECK_TYPE_SELF)){
                queryWrapper.lambda().isNotNull(QmsQualityManagmentInspectionItem::getSelfCheckNum)
                        .ne(QmsQualityManagmentInspectionItem::getSelfCheckNum, "0");
            }else{
                queryWrapper.lambda().isNotNull(QmsQualityManagmentInspectionItem::getFinalCheckNum)
                        .ne(QmsQualityManagmentInspectionItem::getFinalCheckNum, "0");
            }
        }
        if(ObjectUtil.isNotEmpty(qmsQualityManagmentInspectionItemPageParam.getProjectName())) {
            queryWrapper.lambda().like(QmsQualityManagmentInspectionItem::getProjectName, qmsQualityManagmentInspectionItemPageParam.getProjectName());
        }

        //模板Id
        if(ObjectUtil.isNotEmpty(qmsQualityManagmentInspectionItemPageParam.getModelId())) {
            queryWrapper.lambda().eq(QmsQualityManagmentInspectionItem::getModelId, qmsQualityManagmentInspectionItemPageParam.getModelId());
        }
        if(ObjectUtil.isAllNotEmpty(qmsQualityManagmentInspectionItemPageParam.getSortField(), qmsQualityManagmentInspectionItemPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(qmsQualityManagmentInspectionItemPageParam.getSortOrder());
            queryWrapper.orderBy(true, qmsQualityManagmentInspectionItemPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(qmsQualityManagmentInspectionItemPageParam.getSortField()));
        }
        else {
            queryWrapper.lambda().orderByAsc(QmsQualityManagmentInspectionItem::getId);
        }

        //执行分页查询
        Page<QmsQualityManagmentInspectionItem>  pageResult= this.page(CommonPageRequest.defaultPage(), queryWrapper);

        List<QmsQualityManagmentInspectionItem> records = pageResult.getRecords();
        if(records.isEmpty()){
            return pageResult;
        }

        //提取所有modelId
        List<String> modelIdList = records.stream().map(QmsQualityManagmentInspectionItem::getModelId).collect(Collectors.toList());

        //批量查询模板表
        List<QmsQualityManagementInspectionDefModel>  models = qmsQualityManagementInspectionDefModelService.listByIds(modelIdList);
        Map<String, QmsQualityManagementInspectionDefModel> modelMap = models.stream().collect(Collectors.toMap(QmsQualityManagementInspectionDefModel::getId, Function.identity()));

        //将产品信息插入到明细
        records.forEach(item -> {
            QmsQualityManagementInspectionDefModel model = modelMap.get(item.getModelId());
            if(model != null){
                item.setProductName(model.getProductName());
                item.setProductNumber(model.getProductNumber());
                item.setProductSpecification(model.getProductSpecification());
            }
        });

        return pageResult;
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
        this.getBaseMapper().rfList(CollStreamUtil.toList(qmsQualityManagmentInspectionItemIdParamList, QmsQualityManagmentInspectionItemIdParam::getId));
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
    public JSONObject parseQmsItemModel(QmsQualityManagmentInspectionItemAddParam qmsQualityManagmentInspectionItemAddParam, int i, QmsQualityManagementInspectionDefModel qmsModel) {
        //工序名称
        String processName = qmsQualityManagmentInspectionItemAddParam.getProcessName();
        //质检计划名称
        String inspectionName = qmsQualityManagmentInspectionItemAddParam.getInspectionName();
        //质检项目名称
        String projectName = qmsQualityManagmentInspectionItemAddParam.getProjectName();

        // 校验必填参数
        if(ObjectUtil.hasEmpty(processName, inspectionName, projectName)) {
            return JSONUtil.createObj().set("index", i + 1).set("success", false).set("msg", "质检项必填字段存在空值，工序名称、质检计划名称、质检项目名称必填");
        } else {
            try {

                //生成的目标质检
                QmsQualityManagmentInspectionItem qmsQualityManagmentInspectionItem = new QmsQualityManagmentInspectionItem();

                qmsQualityManagmentInspectionItem.setProcessName(processName);
                qmsQualityManagmentInspectionItem.setInspectionName(inspectionName);
                qmsQualityManagmentInspectionItem.setProjectName(projectName);

                //标准值
                qmsQualityManagmentInspectionItem.setTargetValue(qmsQualityManagmentInspectionItemAddParam.getTargetValue());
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
                //首检数量
                qmsQualityManagmentInspectionItem.setFirstCheckNum(qmsQualityManagmentInspectionItemAddParam.getFirstCheckNum());
                //巡检数量
                qmsQualityManagmentInspectionItem.setPartRolCheckNum(qmsQualityManagmentInspectionItemAddParam.getPartRolCheckNum());
                //自检数量
                qmsQualityManagmentInspectionItem.setSelfCheckNum(qmsQualityManagmentInspectionItemAddParam.getSelfCheckNum());
                //末检数量
                qmsQualityManagmentInspectionItem.setFinalCheckNum(qmsQualityManagmentInspectionItemAddParam.getFinalCheckNum());
                //检测工具
                qmsQualityManagmentInspectionItem.setCheckTool(qmsQualityManagmentInspectionItemAddParam.getCheckTool());
                //显示SPC
                qmsQualityManagmentInspectionItem.setShowSpc(qmsQualityManagmentInspectionItemAddParam.getShowSpc());
                //模板ID
                qmsQualityManagmentInspectionItem.setModelId(qmsModel.getId());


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

    public JSONObject duplicateImport(MultipartFile file, String modelId){
        QueryWrapper<QmsQualityManagementInspectionDefModel> qw = new QueryWrapper<QmsQualityManagementInspectionDefModel>().eq("id", modelId);
        QmsQualityManagementInspectionDefModel qmsModel =  qmsQualityManagementInspectionDefModelService.getBaseMapper().selectOne(qw);
        int successCount = 0;
        int errorCount = 0;
        File tempFile = null;
        try{
            JSONArray errorDetail = JSONUtil.createArray();
            // 创建临时文件
            tempFile = FileUtil.writeBytes(file.getBytes(), FileUtil.file(FileUtil.getTmpDir() +
                    FileUtil.FILE_SEPARATOR + "qmsQualityManagmentInspectionItemTemplate.xlsx"));

            //删除原有的内容-假删
//            remove(new QueryWrapper<QmsQualityManagmentInspectionItem>().lambda().eq(QmsQualityManagmentInspectionItem::getModelId, modelId));
            //真删
            this.getBaseMapper().rf(new QueryWrapper<QmsQualityManagmentInspectionItem>().lambda().eq(QmsQualityManagmentInspectionItem::getModelId, modelId));

            // 读取excel
            List<QmsQualityManagmentInspectionItemAddParam>  qmsQualityManagmentInspectionItemAddParamList =  EasyExcel.read(tempFile).head(QmsQualityManagmentInspectionItemAddParam.class)
                    .registerReadListener(new ParseExcelListener()) //注册监听器
                    .extraRead(CellExtraTypeEnum.MERGE) //合并单元格的处理
                    .sheet(0)
                    .headRowNumber(1)
                    .doReadSync();
            for (int i = 0; i < qmsQualityManagmentInspectionItemAddParamList.size(); i++) {
                JSONObject jsonObject = parseQmsItemModel(qmsQualityManagmentInspectionItemAddParamList.get(i), i, qmsModel);
                if(jsonObject.getBool("success")) {
                    successCount += 1;
                } else {
                    errorCount += 1;
                    errorDetail.add(jsonObject);
                }
            }
            JSONObject jsonObject = JSONUtil.createObj()
                    .set("totalCount", qmsQualityManagmentInspectionItemAddParamList.size())
                    .set("successCount", successCount)
                    .set("errorCount", errorCount)
                    .set("errorDetail", errorDetail);

            return jsonObject;
        }catch(Exception e) {
            e.printStackTrace();
            throw new CommonException("质量管理模板导入失败");
        }finally {
            FileUtil.del(tempFile);
        }
    }
}
