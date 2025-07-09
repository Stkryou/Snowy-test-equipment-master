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
package vip.xiaonuo.erp.modular.erpfinancequotation.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.enums.CellExtraTypeEnum;
import com.alibaba.excel.event.AnalysisEventListener;
import com.alibaba.excel.metadata.CellExtra;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.camunda.bpm.engine.history.HistoricProcessInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.erp.modular.erpfinancequotation.constants.ErpFinaceQuatationConstants;
import vip.xiaonuo.erp.modular.erpfinancequotation.entity.ErpFinanceQuotation;
import vip.xiaonuo.erp.modular.erpfinancequotation.mapper.ErpFinanceQuotationMapper;
import vip.xiaonuo.erp.modular.erpfinancequotation.param.ErpFinanceQuotationAddParam;
import vip.xiaonuo.erp.modular.erpfinancequotation.param.ErpFinanceQuotationEditParam;
import vip.xiaonuo.erp.modular.erpfinancequotation.param.ErpFinanceQuotationIdParam;
import vip.xiaonuo.erp.modular.erpfinancequotation.param.ErpFinanceQuotationPageParam;
import vip.xiaonuo.erp.modular.erpfinancequotation.service.ErpFinanceQuotationService;
import vip.xiaonuo.erp.modular.erpsaleorder.entity.ErpSaleOrder;
import vip.xiaonuo.erp.modular.erpsaleorder.service.ErpSaleOrderService;
import vip.xiaonuo.erp.modular.flowquotationform.entity.FlowQuotationform;
import vip.xiaonuo.erp.modular.flowquotationform.service.FlowQuotationformService;
import vip.xiaonuo.flw.api.FlwProcessApi;
import vip.xiaonuo.flw.api.FlwTaskApi;

import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;

/**
 * ERP财务报价单表Service接口实现类
 *
 * @author zhangp
 * @date  2025/04/28 17:26
 **/
@Service
public class ErpFinanceQuotationServiceImpl extends ServiceImpl<ErpFinanceQuotationMapper, ErpFinanceQuotation> implements ErpFinanceQuotationService {


    @Autowired
    private FlwProcessApi flwProcessApi;

    @Autowired
    private FlwTaskApi flwTaskApi;

    @Autowired
    private FlowQuotationformService quotationformService;

    @Autowired
    private ErpSaleOrderService saleOrderService;

    @Override
    public Page<ErpFinanceQuotation> page(ErpFinanceQuotationPageParam erpFinanceQuotationPageParam) {
        QueryWrapper<ErpFinanceQuotation> queryWrapper = new QueryWrapper<ErpFinanceQuotation>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(erpFinanceQuotationPageParam.getNumber())) {
            queryWrapper.lambda().eq(ErpFinanceQuotation::getNumber, erpFinanceQuotationPageParam.getNumber());
        }
        if(ObjectUtil.isNotEmpty(erpFinanceQuotationPageParam.getOutboundWarehouse())) {
            queryWrapper.lambda().eq(ErpFinanceQuotation::getOutboundWarehouse, erpFinanceQuotationPageParam.getOutboundWarehouse());
        }
        if(ObjectUtil.isAllNotEmpty(erpFinanceQuotationPageParam.getSortField(), erpFinanceQuotationPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(erpFinanceQuotationPageParam.getSortOrder());
            queryWrapper.orderBy(true, erpFinanceQuotationPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(erpFinanceQuotationPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ErpFinanceQuotation::getId);
        }
        Page<ErpFinanceQuotation> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);

        //查询每条报价单的流程进度
        page.getRecords().forEach(item ->{
            JSONObject jsonObject = getFlwByActionId(item.getNumber());
            if(ObjectUtil.isEmpty(jsonObject)){
                item.setFlwState(ErpFinaceQuatationConstants.STATE_NOT_EXIST);

            }else{
                String stateCode = jsonObject.getStr("stateCode");
                if(stateCode.equals(HistoricProcessInstance.STATE_ACTIVE)){
                    item.setFlwState(ErpFinaceQuatationConstants.STATE_ACTIVE);
//                return JSONUtil.createObj().set("msg", "流程待审核");
                }else if(stateCode.equals(HistoricProcessInstance.STATE_SUSPENDED)){
                    item.setFlwState(ErpFinaceQuatationConstants.STATE_SUSPENDED);
//                return JSONUtil.createObj().set("msg", "审批不通过，请重新发起审批");
                }else if(stateCode.equals(HistoricProcessInstance.STATE_COMPLETED)){
                    item.setFlwState(ErpFinaceQuatationConstants.STATE_COMPLETED);
//            System.out.println("执行");
                }
            }

        });

        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ErpFinanceQuotationAddParam erpFinanceQuotationAddParam) {
        ErpFinanceQuotation erpFinanceQuotation = BeanUtil.toBean(erpFinanceQuotationAddParam, ErpFinanceQuotation.class);
        this.save(erpFinanceQuotation);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ErpFinanceQuotationEditParam erpFinanceQuotationEditParam) {
        ErpFinanceQuotation erpFinanceQuotation = this.queryEntity(erpFinanceQuotationEditParam.getId());
        BeanUtil.copyProperties(erpFinanceQuotationEditParam, erpFinanceQuotation);
        this.updateById(erpFinanceQuotation);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ErpFinanceQuotationIdParam> erpFinanceQuotationIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(erpFinanceQuotationIdParamList, ErpFinanceQuotationIdParam::getId));
    }

    @Override
    public ErpFinanceQuotation detail(ErpFinanceQuotationIdParam erpFinanceQuotationIdParam) {
        return this.queryEntity(erpFinanceQuotationIdParam.getId());
    }

    @Override
    public ErpFinanceQuotation queryEntity(String id) {
        ErpFinanceQuotation erpFinanceQuotation = this.getById(id);
        if(ObjectUtil.isEmpty(erpFinanceQuotation)) {
            throw new CommonException("ERP财务报价单表不存在，id值为：{}", id);
        }
        return erpFinanceQuotation;
    }

    @Override
    public JSONObject importQuotation(MultipartFile file){
        //成功数
        int successCount = 0;
        //失败数
        int errorCount = 0;
        //错误详情
        JSONArray errorDetail = JSONUtil.createArray();
        //临时文件
        File tempFile = null;
        try{
            // 创建临时文件
            tempFile = FileUtil.writeBytes(file.getBytes(), FileUtil.file(FileUtil.getTmpDir() +
                    FileUtil.FILE_SEPARATOR + "erpFinanceQuatationTemplate.xlsx"));

            // 读取excel
            List<ErpFinanceQuotationAddParam>  quotationList =  EasyExcel.read(tempFile).head(ErpFinanceQuotationAddParam.class)
                    .sheet(0)
                    .headRowNumber(1)
                    .doReadSync();

            //导入数据
            for (int i = 0; i < quotationList.size(); i++) {
                JSONObject jsonObject = parseFile(quotationList.get(i), i);
                if(jsonObject.getBool("success")) {
                    successCount += 1;
                } else {
                    errorCount += 1;
                    errorDetail.add(jsonObject);
                }
            }

            return JSONUtil.createObj()
                    .set("totalCount", quotationList.size())
                    .set("successCount", successCount)
                    .set("errorCount", errorCount)
                    .set("errorDetail", errorDetail);

        }catch (Exception e){
            e.printStackTrace();
            log.error(">>> 导入报价表失败");
            throw new CommonException("导入报价表失败");
        }finally {
            FileUtil.del(tempFile);
        }
    }

    private JSONObject parseFile(ErpFinanceQuotationAddParam quotationParam, int i){
        try{
            ErpFinanceQuotation quotation = new ErpFinanceQuotation();

            //客户
            quotation.setCustomNumber(quotationParam.getCustomNumber());
            //出口仓库
            quotation.setOutboundWarehouse(quotationParam.getOutboundWarehouse());
            //报价单编码
            quotation.setNumber(quotationParam.getNumber());
            //报价日期
            quotation.setQuatationDate(quotationParam.getQuatationDate());
            //销售原价总额不含税
            quotation.setTotalOriginalPrice(quotationParam.getTotalOriginalPrice());
            //优惠金额
            quotation.setDiscountAmount(quotationParam.getDiscountAmount());
            //整单折扣率
            quotation.setDiscountRate(quotationParam.getDiscountRate());
            //销售订单原价总额不含税
            quotation.setAgreedTotalPrice(quotationParam.getAgreedTotalPrice());
            //报价毛利率
            quotation.setQuotationGrossMargin(quotationParam.getQuotationGrossMargin());
            //成本总价
            quotation.setTotalCost(quotationParam.getTotalCost());

            this.saveOrUpdate(quotation);

            return JSONUtil.createObj().set("success", true);
        }catch (Exception e){
            e.printStackTrace();
            log.error(">>> 数据导入异常：", e);
            return JSONUtil.createObj().set("success", false).set("index", i + 1).set("msg", "数据导入异常");
        }
    }

    @Override
    public List<ErpFinanceQuotation> quotationList(){
        QueryWrapper<ErpFinanceQuotation> queryWrapper = new QueryWrapper<ErpFinanceQuotation>().checkSqlInjection();
        queryWrapper.lambda().orderByAsc(ErpFinanceQuotation::getId);

        return this.list(queryWrapper);
    }

    @Override
    public JSONObject pushDown(ErpFinanceQuotation quotation){
        //number列表
        List<ErpSaleOrder> orderList = saleOrderService.list(new QueryWrapper<ErpSaleOrder>()
                .checkSqlInjection()
                .lambda()
                .isNotNull(ErpSaleOrder::getQuotationId));
        List<String> numberList = new ArrayList<>();

        //检查是否已经生成
        boolean isExists[] = {false};
        orderList.stream().forEach(order ->{
            numberList.add(order.getNumber());
            if(order.getQuotationId().equals(quotation.getId())){
                isExists[0] = true;
            }
        });

        if(isExists[0]){
            return JSONUtil.createObj().set("error", "该报价单已经下推完成，销售订单已生成，不要重复生成");
        }

        //生成销售订单
        ErpSaleOrder order = new ErpSaleOrder();

        //销售订单编码
        String number = "XSDD" + String.valueOf(ThreadLocalRandom.current().nextInt(10000000, 99999999 + 1));
        while(numberList.size() != 0 && numberList.contains(number)){
            number = "XSDD" + String.valueOf(ThreadLocalRandom.current().nextInt(10000000, 99999999 + 1));
        }
        order.setNumber(number);
        //报价单Id
        order.setQuotationId(quotation.getId());
        //客户编码
        order.setCustomNumber(quotation.getCustomNumber());
        //出口仓库
        order.setOutboundWarehouse(quotation.getOutboundWarehouse());
        //定单签订时间
        order.setOrderSigningDate(new Date());
        //产品成本总价
        order.setProductTotalCost(quotation.getTotalCost());
        //销售原价总额（不含税）
        order.setTotalOriginalPrice(quotation.getTotalOriginalPrice());
        //优惠金额
        order.setDiscountAmount(quotation.getDiscountAmount());
        //整单折扣率
        order.setDiscountRate(quotation.getDiscountRate());
        //订单毛利率
        order.setOrderGrossProfitMargin(quotation.getQuotationGrossMargin());
        //销售订单金额
        order.setAgreedTotalPrice(quotation.getAgreedTotalPrice());

        // TODO: 2025/7/8 通过客户编码查询送货地址，结算期限信息


        saleOrderService.saveOrUpdate(order);

        return JSONUtil.createObj().set("sucess", "报价单下推完成");
    }

    private JSONObject getFlwByActionId(String number){
        //获取最新发起的一条流程-根据报价单
        FlowQuotationform quotationform = quotationformService.getOne(new QueryWrapper<FlowQuotationform>()
                .lambda()
                .eq(FlowQuotationform::getQuotationId, number)
                .orderByDesc(FlowQuotationform::getCreateTime)
                .last("limit 1"));

        if(ObjectUtil.isEmpty(quotationform)){
            return null;        //无流程
        }

        List<JSONObject> processList = flwProcessApi.getCommentListByProcessInstanceIdOrBusinessId(quotationform.getId());

        if(processList.size() == 0){
            return null;        //无流程
        }
        //获取最新的一条流程实例
        String instanceId = getLatestRecord(processList).getStr("taskId");
        JSONObject jsonObject = flwTaskApi.getFlwInstanceDetail(instanceId);

        return jsonObject;
    }

    public JSONObject getLatestRecord(List<JSONObject> JSONList){
        // 初始化最新对象记录器
        JSONObject latestObject = null;

        for (JSONObject jsonObject : JSONList) {
            // 时间比较逻辑
            Date currentDate = jsonObject.getDate("initiatorTime");
            Date latestDate = latestObject != null ? latestObject.getDate("initiatorTime") : null;

            // 更新最新对象
            if (latestDate == null || currentDate.after(latestDate)) {
                latestObject = jsonObject;
            }
        }

        return latestObject;
    }

    @Override
    public Boolean existProductOrder(ErpFinanceQuotation quotation){
        List<ErpSaleOrder> saleOrderList = saleOrderService.list(new QueryWrapper<ErpSaleOrder>()
                .checkSqlInjection()
                .lambda()
                .eq(ErpSaleOrder::getQuotationId, quotation.getId()));

        if(saleOrderList.size() > 0){
            return true;
        }
        return false;
    }

}