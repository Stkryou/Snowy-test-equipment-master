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
package vip.xiaonuo.qms.modular.meserpinspectionsheet.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSONArray;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.cache.CommonCacheOperator;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.qms.modular.meserpinspectionsheet.entity.BizMesErpInspectionSheet;
import vip.xiaonuo.qms.modular.meserpinspectionsheet.mapper.BizMesErpInspectionSheetMapper;
import vip.xiaonuo.qms.modular.meserpinspectionsheet.param.BizMesErpInspectionSheetAddParam;
import vip.xiaonuo.qms.modular.meserpinspectionsheet.param.BizMesErpInspectionSheetEditParam;
import vip.xiaonuo.qms.modular.meserpinspectionsheet.param.BizMesErpInspectionSheetIdParam;
import vip.xiaonuo.qms.modular.meserpinspectionsheet.param.BizMesErpInspectionSheetPageParam;
import vip.xiaonuo.qms.modular.meserpinspectionsheet.service.BizMesErpInspectionSheetService;
import vip.xiaonuo.qms.modular.meserpinspectionsheet.vo.BizMesErpInspectionSheetDetailVO;
import vip.xiaonuo.ten.api.TenApi;
import vip.xiaonuo.ten.core.context.TenContextHolder;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;

/**
 * 待检单_金元纸业Service接口实现类
 *
 * @author wsx
 * @date 2025/07/30 14:25
 **/
@Service
public class BizMesErpInspectionSheetServiceImpl extends ServiceImpl<BizMesErpInspectionSheetMapper, BizMesErpInspectionSheet> implements BizMesErpInspectionSheetService {

    /**
     * 默认租户ID
     */
    private static final String DEFAULT_TENANT_ID = "1938788979860103170";

    @Resource
    private CommonCacheOperator commonCacheOperator;

    @Resource
    private TenApi tenApi;

    @Override
    public Page<BizMesErpInspectionSheet> page(BizMesErpInspectionSheetPageParam bizMesErpInspectionSheetPageParam) {
        // 设置默认租户ID
        TenContextHolder.put(DEFAULT_TENANT_ID);

        QueryWrapper<BizMesErpInspectionSheet> queryWrapper = new QueryWrapper<BizMesErpInspectionSheet>().checkSqlInjection();
        if (ObjectUtil.isAllNotEmpty(bizMesErpInspectionSheetPageParam.getSortField(), bizMesErpInspectionSheetPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizMesErpInspectionSheetPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizMesErpInspectionSheetPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizMesErpInspectionSheetPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizMesErpInspectionSheet::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizMesErpInspectionSheetAddParam bizMesErpInspectionSheetAddParam) {
        // 设置默认租户ID
        TenContextHolder.put(DEFAULT_TENANT_ID);

        BizMesErpInspectionSheet bizMesErpInspectionSheet = BeanUtil.toBean(bizMesErpInspectionSheetAddParam, BizMesErpInspectionSheet.class);
        this.save(bizMesErpInspectionSheet);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizMesErpInspectionSheetEditParam bizMesErpInspectionSheetEditParam) {
        // 设置默认租户ID
        TenContextHolder.put(DEFAULT_TENANT_ID);

        BizMesErpInspectionSheet bizMesErpInspectionSheet = this.queryEntity(bizMesErpInspectionSheetEditParam.getId());
        BeanUtil.copyProperties(bizMesErpInspectionSheetEditParam, bizMesErpInspectionSheet);
        this.updateById(bizMesErpInspectionSheet);
        // 构建完整请求体
       audit(bizMesErpInspectionSheetEditParam);

    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizMesErpInspectionSheetIdParam> bizMesErpInspectionSheetIdParamList) {
        // 设置默认租户ID
        TenContextHolder.put(DEFAULT_TENANT_ID);

        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizMesErpInspectionSheetIdParamList, BizMesErpInspectionSheetIdParam::getId));
    }

    @Override
    public BizMesErpInspectionSheetDetailVO detail(BizMesErpInspectionSheetIdParam bizMesErpInspectionSheetIdParam) {
        // 设置默认租户ID
        TenContextHolder.put(DEFAULT_TENANT_ID);

        BizMesErpInspectionSheet bizMesErpInspectionSheet = this.queryEntity(bizMesErpInspectionSheetIdParam.getId());
        
        // 转换为VO对象
        BizMesErpInspectionSheetDetailVO detailVO = BeanUtil.toBean(bizMesErpInspectionSheet, BizMesErpInspectionSheetDetailVO.class);
        
        // 设置8个虚拟字段的技术指标值
        detailVO.setWhitenessTechnicalIndicator(new BigDecimal("90.00"));
        detailVO.setThicknessTechnicalIndicator(new BigDecimal("1.0"));
        detailVO.setSoftnessTechnicalIndicator(new BigDecimal("420.0"));
        detailVO.setElongationTechnicalIndicator(new BigDecimal("20.0"));
        detailVO.setLongitudinalWetResistanceTechnicalIndicator(new BigDecimal("20.0"));
        detailVO.setTransverseWetResistanceTechnicalIndicator(new BigDecimal("20.0"));
        detailVO.setLongitudinalTensileIndexTechnicalIndicator(new BigDecimal("2.8"));
        detailVO.setTransverseTensileIndexTechnicalIndicator(new BigDecimal("1.8"));
        
        return detailVO;
    }

    @Override
    public BizMesErpInspectionSheet queryEntity(String id) {
        // 设置默认租户ID
        TenContextHolder.put(DEFAULT_TENANT_ID);

        BizMesErpInspectionSheet bizMesErpInspectionSheet = this.getById(id);
        if (ObjectUtil.isEmpty(bizMesErpInspectionSheet)) {
            throw new CommonException("待检单_金元纸业不存在，id值为：{}", id);
        }
        return bizMesErpInspectionSheet;
    }

    @Override
    public com.alibaba.fastjson.JSONObject getErpInspectionSheetDetail(String id) {
        HashMap<String,String>  info = (HashMap<String, String>) commonCacheOperator.get("kingdee_Info" + DEFAULT_TENANT_ID);
//        HashMap<String,String>  info = (HashMap<String, String>) commonCacheOperator.get("kingdee_Info" + tenApi.getCurrentTenId());

        String url = "https://api.kingdee.com/mxocminimes/mxoc_qm/inspect_query?access_token=" + info.get("accessToken");

        com.alibaba.fastjson.JSONObject requestBody = new com.alibaba.fastjson.JSONObject();
        requestBody.put("unpage", 0);
        requestBody.put("pageSize", 10);
        requestBody.put("pageIndex", 1);
        requestBody.put("search", "");
        requestBody.put("dateSearch", "B");
        requestBody.put("billstatus", "all");
        requestBody.put("mxoc_inspecttype", "all");
        requestBody.put("oldnew", "new");
        requestBody.put("id", id);

        HttpRequest httpRequest = HttpRequest.post(url)
                .header("groupName", info.get("groupName"))
                .header("accountid", info.get("accountid"))
                .header("X-GW-Router-Addr", info.get("domain"))
                .header("Content-Type", "application/json")
                .body(requestBody.toString());
        HttpResponse response = httpRequest.execute();
        com.alibaba.fastjson.JSONObject bean = JSONUtil.toBean(response.body(), com.alibaba.fastjson.JSONObject.class);
        return bean;
    }


    private void audit(BizMesErpInspectionSheetEditParam bizMesErpInspectionSheetEditParam) {
        HashMap<String,String>  info = (HashMap<String, String>) commonCacheOperator.get("kingdee_Info" + DEFAULT_TENANT_ID);
        // 构建请求URL
        String url = "https://api.kingdee.com/mxocminimes/mxoc_pom/pomsaveandaudit?access_token=" + info.get("accessToken");

        // 构建请求体数据
        JSONObject billData = JSONUtil.createObj();
        billData.set("id", bizMesErpInspectionSheetEditParam.getId());
        JSONObject requestBody = JSONUtil.createObj();

        com.alibaba.fastjson.JSONObject erpInspectionSheetDetail = getErpInspectionSheetDetail(bizMesErpInspectionSheetEditParam.getId());
        com.alibaba.fastjson.JSONObject data = erpInspectionSheetDetail.getJSONObject("data");
        for (Object o : data.getJSONArray("mxoc_inspectentry")) {
            JSONObject obj = (JSONObject) o;
            obj.set("mxoc_unqualifiedsnum", bizMesErpInspectionSheetEditParam.getUnQualifiedNum());
            obj.set("mxco_inspectamount", bizMesErpInspectionSheetEditParam.getSubmissionNum());
            obj.set("mxoc_qualifiedsnum", bizMesErpInspectionSheetEditParam.getQualifiedNum());
            obj.set("mxoc_enrtycheckstate", bizMesErpInspectionSheetEditParam.getTestinfoTestingResult() ?"1":"2");
        }


        requestBody.set("operation", "save");
        requestBody.set("formid", "mxoc_qm_inspect");
        requestBody.set("billdata", data);
        // 发送HTTP请求
        HttpRequest httpRequest = HttpRequest.post(url)
                .header("groupName", info.get("groupName"))
                .header("accountid", info.get("accountid"))
                .header("X-GW-Router-Addr", info.get("domain"))
                .header("Content-Type", "application/json")
                .body(requestBody.toString());

        HttpResponse response = httpRequest.execute();
        JSONObject bean = JSONUtil.toBean(response.body(), JSONObject.class);
        if (!ObjectUtil.equal(bean.get("status"),true)){
            throw new CommonException((String) bean.get("message"));
        }
    }


}
