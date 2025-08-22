package vip.xiaonuo.crm.modular.crmbusiness.provider;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.Month;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import vip.xiaonuo.crm.api.CrmBigScreenApi;
import vip.xiaonuo.crm.modular.clue.service.BizClueService;
import vip.xiaonuo.crm.modular.crmbusiness.entity.CrmBusiness;
import vip.xiaonuo.crm.modular.crmbusiness.enums.CrmBusinessEnum;
import vip.xiaonuo.crm.modular.crmbusiness.service.CrmBusinessService;
import vip.xiaonuo.crm.modular.crmcontract.entity.CrmContract;
import vip.xiaonuo.crm.modular.crmcontract.service.CrmContractService;
import vip.xiaonuo.crm.modular.crmcustomer.service.BizCrmCustomerService;
import vip.xiaonuo.crm.modular.project.service.OaProjectService;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class CrmBigScreenProvider implements CrmBigScreenApi {

    @Resource
    private BizCrmCustomerService bizCrmCustomerService;
    @Resource
    private CrmBusinessService crmBusinessService;
    @Resource
    private CrmContractService crmContractService;
    @Resource
    private OaProjectService oaProjectService;

    @Resource
    private BizClueService bizClueService;
    @Override
    public Map<String,Object> getBigScreenData() {
        HashMap<String, Object> result = new HashMap<>();

        // 客户数量
        result.put("customerCount", bizCrmCustomerService.count());

        // 商机数量
        result.put("businessCount", crmBusinessService.count());

        // 合同数量
        result.put("contractCount", crmContractService.count());

        // 项目数量
        result.put("projectCount", oaProjectService.count());

        // 合同金额总和
        List<CrmContract> contracts = crmContractService.list(new QueryWrapper<>());
        BigDecimal totalContractAmount = contracts.stream()
                .map(CrmContract::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        result.put("totalContractAmount", totalContractAmount);

        //月度签约总额对比
        result.put("monthlySigningAmount", getMonthlySigningAmount());

        //季度签约总额对比
        result.put("quarterlySigningAmount", getQuarterlySigningAmount());

        //年度签约总额对比
        result.put("annualSigningAmount", getAnnualSigningAmount());

        //商机转化率
        result.put("businessConversionRate", getBusinessConversionRate());

        //合同签订列表
        result.put("contractList", getContractList());

        //线索数量
        result.put("clueCount", bizClueService.count());

        return result;
    }

    private List<CrmContract> getContractList() {
        QueryWrapper<CrmContract> crmContractQueryWrapper = new QueryWrapper<>();
        crmContractQueryWrapper.lambda().orderByDesc(CrmContract::getCreateTime);
        crmContractQueryWrapper.lambda().last("limit 10");
        return crmContractService.list(crmContractQueryWrapper);
    }

    private List<HashMap<String,Object>> getBusinessConversionRate() {
        List<CrmBusiness> list = crmBusinessService.list();
        Map<Integer, List<CrmBusiness>> collect = list.stream().collect(Collectors.groupingBy(CrmBusiness::getBusinessStatus));
        List<HashMap<String, Object>> resultList = new ArrayList<>();
        for (int i =0 ; i< 5; i++){
            String businessStatus = getBusinessStatus(i);
            HashMap<String, Object> result = new HashMap<>();
            if (collect.containsKey(i)) {
                List<CrmBusiness> crmBusinesses = collect.get(i);
                result.put("name",businessStatus);
                result.put("value",crmBusinesses.size());
            }else {
                result.put("name",businessStatus);
                result.put("value",0);
            }
            resultList.add(result);
        }
        return resultList;
    }

    //月度签约总额对比
    private List<HashMap<String,Object>> getMonthlySigningAmount(){
        List<HashMap<String, Object>> nowYearAmount = getNowYearAmount(1);
        List<HashMap<String, Object>> lastYearAmount = getLastYearAmount(1);
        HashMap<String, Object> nowYearResult = new HashMap<>();
        HashMap<String, Object> lastYearResult = new HashMap<>();
        String nowYear = DateUtil.format(new Date(), "yyyy");
        String lastYear = DateUtil.format(DateUtil.offset(new Date(), DateField.YEAR,-1), "yyyy");
        nowYearResult.put("name", nowYear+"年");
        nowYearResult.put("value", nowYearAmount);
        lastYearResult.put("name",lastYear+"年");
        lastYearResult.put("value",lastYearAmount);
        ArrayList<HashMap<String, Object>> resultList = new ArrayList<>();
        resultList.add(lastYearResult);
        resultList.add(nowYearResult);
        return resultList;
    }

    //季度签约总额对比
    private List<HashMap<String,Object>> getQuarterlySigningAmount(){
        List<HashMap<String, Object>> nowYearAmount = getNowYearAmount(2);
        List<HashMap<String, Object>> lastYearAmount = getLastYearAmount(2);
        HashMap<String, Object> nowYearResult = new HashMap<>();
        HashMap<String, Object> lastYearResult = new HashMap<>();
        String nowYear = DateUtil.format(new Date(), "yyyy");
        String lastYear = DateUtil.format(DateUtil.offset(new Date(), DateField.YEAR,-1), "yyyy");
        nowYearResult.put("name", nowYear+"年");
        nowYearResult.put("value", nowYearAmount);
        lastYearResult.put("name",lastYear+"年");
        lastYearResult.put("value",lastYearAmount);
        ArrayList<HashMap<String, Object>> resultList = new ArrayList<>();
        resultList.add(lastYearResult);
        resultList.add(nowYearResult);
        //按照季度统计
        return resultList;
    }

    //年度签约总额对比
    private List<HashMap<String,Object>> getAnnualSigningAmount(){
        List<HashMap<String, Object>> nowYearAmount = getNowYearAmount(1);
        List<HashMap<String, Object>> lastYearAmount = getLastYearAmount(1);
        String nowYear = DateUtil.format(new Date(), "yyyy");
        String lastYear = DateUtil.format(DateUtil.offset(new Date(), DateField.YEAR,-1), "yyyy");

        BigDecimal nowYearAllAmount = new BigDecimal(BigInteger.ONE);
        BigDecimal lastYearAllAmount = new BigDecimal(BigInteger.ONE);

        if (CollUtil.isNotEmpty(nowYearAmount)){
            for (HashMap<String, Object> stringObjectHashMap : nowYearAmount) {
                nowYearAllAmount = nowYearAllAmount.add(new BigDecimal(stringObjectHashMap.get("amount").toString()));
            }
        }
        if (CollUtil.isNotEmpty(lastYearAmount)){
            for (HashMap<String, Object> stringObjectHashMap : lastYearAmount) {
                lastYearAllAmount = lastYearAllAmount.add(new BigDecimal(stringObjectHashMap.get("amount").toString()));
            }
        }
        ArrayList<HashMap<String, Object>> resultList = new ArrayList<>();
        HashMap<String, Object> nowYearResult = new HashMap<>();
        HashMap<String, Object> lastYearResult = new HashMap<>();

        nowYearResult.put("name", nowYear+"年");
        nowYearResult.put("value", nowYearAllAmount);
        lastYearResult.put("name",lastYear+"年");
        lastYearResult.put("value",lastYearAllAmount);
        resultList.add(lastYearResult);
        resultList.add(nowYearResult);
        return resultList;

    }

    public List<Integer> getAllMonthsFromStartOfYear() {
        List<Integer> months = new ArrayList<>();
        // 获取今年第一天
        DateTime yearStart = DateUtil.beginOfYear(DateUtil.date());
        // 获取当前日期
        DateTime now = DateUtil.date();
        // 逐月增加直到当前月
        DateTime current = (DateTime) yearStart.clone();
        while (!current.isAfter(now)) {
            months.add(current.monthStartFromOne());
            current = DateUtil.beginOfMonth(DateUtil.endOfMonth(current).offset(DateField.MONTH,1));
        }
        return months;
    }

    List<HashMap<String,Object>> getNowYearAmount(Integer type){
        List<Integer> allMonthsFromStartOfYear = getAllMonthsFromStartOfYear();
        QueryWrapper<CrmContract> crmContractQueryWrapper = new QueryWrapper<>();
        crmContractQueryWrapper.lambda().gt(CrmContract::getSigningTime, DateUtil.beginOfYear(new Date()));
        List<CrmContract> nowYearContracts = crmContractService.list(crmContractQueryWrapper);

        if (CollUtil.isNotEmpty(nowYearContracts)){
            if (type == 1){
            //按照月份统计
                Map<Integer, List<CrmContract>> map = nowYearContracts.stream()
                        .collect(Collectors.groupingBy(crmContract -> DateUtil.date(crmContract.getSigningTime()).monthStartFromOne()));
                //添加缺失的月份
                allMonthsFromStartOfYear.stream().forEach(x->{
                   if(!map.containsKey(x)) map.put(x, new ArrayList<>());
                });
                return map
                    .entrySet()
                    .stream()
                    .map(entry -> {
                        HashMap<String, Object> result = new HashMap<>();
                        result.put("month", entry.getKey());
                        result.put("amount", entry.getValue().stream().map(CrmContract::getTotalAmount).reduce(BigDecimal.ZERO, BigDecimal::add));
                        return result.entrySet().stream().sorted(Map.Entry.comparingByKey()).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue,(e1,e2)-> e1,LinkedHashMap::new));
                    })
                    .collect(Collectors.toList());
        }else if (type == 2){
            //按照季度统计
            return nowYearContracts.stream()
                    .collect(Collectors.groupingBy(crmContract -> DateUtil.quarter(crmContract.getSigningTime())))
                    .entrySet()
                    .stream()
                    .map(entry -> {
                        HashMap<String, Object> result = new HashMap<>();
                        result.put("quarter", entry.getKey()+"季度");
                        result.put("amount",entry.getValue().stream().map(CrmContract::getTotalAmount).reduce(BigDecimal.ZERO, BigDecimal::add));
                        return result;
                    }).collect(Collectors.toList());
        }else {
            return new ArrayList<>();
        }}else {
            return new ArrayList<>();
        }
        }

    List<HashMap<String,Object>> getLastYearAmount(Integer type){
        QueryWrapper<CrmContract> crmContractQueryWrapper = new QueryWrapper<>();
        crmContractQueryWrapper.lambda().between(CrmContract::getSigningTime, DateUtil.beginOfYear(DateUtil.offset(new Date(), DateField.YEAR,-1)), DateUtil.endOfYear(DateUtil.offset(new Date(), DateField.YEAR,-1)));
        List<CrmContract> lastYearContracts = crmContractService.list(crmContractQueryWrapper);
        if (CollUtil.isNotEmpty(lastYearContracts)){
            if (type == 1){
                //按照月份统计
                return lastYearContracts.stream()
                        .collect(Collectors.groupingBy(crmContract -> DateUtil.month(crmContract.getSigningTime())))
                        .entrySet()
                        .stream()
                        .map(entry -> {
                            HashMap<String, Object> result = new HashMap<>();
                            result.put("month", entry.getKey());
                            result.put("amount", entry.getValue().stream().map(CrmContract::getTotalAmount).reduce(BigDecimal.ZERO, BigDecimal::add));
                            return result;
                        })
                        .collect(Collectors.toList());
            }else if (type == 2){
                //按照季度统计
                return lastYearContracts.stream()
                        .collect(Collectors.groupingBy(crmContract -> DateUtil.quarter(crmContract.getSigningTime())))
                        .entrySet()
                        .stream()
                        .map(entry -> {
                            HashMap<String, Object> result = new HashMap<>();
                            result.put("quarter", entry.getKey()+"季度");
                            result.put("amount",entry.getValue().stream().map(CrmContract::getTotalAmount).reduce(BigDecimal.ZERO, BigDecimal::add));
                            return result;
                        }).collect(Collectors.toList());
            }else {
                return new ArrayList<>();
            }}else {
            return new ArrayList<>();
        }
    }

    private String getBusinessStatus(Integer businessStatus){
        return switch (businessStatus) {
            case 0 -> CrmBusinessEnum.DEMAND_CONFIRM.getValue();
            case 1 -> CrmBusinessEnum.SCHEME_CONFIRM.getValue();
            case 2 -> CrmBusinessEnum.PRICE_CONFIRM.getValue();
            case 3 -> CrmBusinessEnum.SIGN_ORDER.getValue();
            case 4 -> CrmBusinessEnum.LOSE_ORDER.getValue();
            default -> "未定义";
        };
    }
}
