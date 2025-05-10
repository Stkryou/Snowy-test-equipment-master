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
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.erp.modular.erpfinancequotation.entity.ErpFinanceQuotation;
import vip.xiaonuo.erp.modular.erpfinancequotation.mapper.ErpFinanceQuotationMapper;
import vip.xiaonuo.erp.modular.erpfinancequotation.param.ErpFinanceQuotationAddParam;
import vip.xiaonuo.erp.modular.erpfinancequotation.param.ErpFinanceQuotationEditParam;
import vip.xiaonuo.erp.modular.erpfinancequotation.param.ErpFinanceQuotationIdParam;
import vip.xiaonuo.erp.modular.erpfinancequotation.param.ErpFinanceQuotationPageParam;
import vip.xiaonuo.erp.modular.erpfinancequotation.service.ErpFinanceQuotationService;

import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * ERP财务报价单表Service接口实现类
 *
 * @author zhangp
 * @date  2025/04/28 17:26
 **/
@Service
public class ErpFinanceQuotationServiceImpl extends ServiceImpl<ErpFinanceQuotationMapper, ErpFinanceQuotation> implements ErpFinanceQuotationService {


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
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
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

}