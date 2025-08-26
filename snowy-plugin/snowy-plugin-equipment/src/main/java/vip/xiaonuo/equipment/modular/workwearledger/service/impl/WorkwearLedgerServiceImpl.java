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
package vip.xiaonuo.equipment.modular.workwearledger.service.impl;

import cn.afterturn.easypoi.cache.manager.POICacheManager;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.IoUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.alibaba.excel.EasyExcel;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.common.util.CommonDownloadUtil;
import vip.xiaonuo.common.util.CommonExcelUtil;
import vip.xiaonuo.common.util.CommonResponseUtil;
import vip.xiaonuo.common.util.FieldHandler;
import vip.xiaonuo.equipment.modular.equipmentbackparts.constants.EquipmentBackPartsConstants;
import vip.xiaonuo.equipment.modular.equipmentbackparts.entity.EquipmentBackParts;
import vip.xiaonuo.equipment.modular.equipmentbackparts.param.EquipmentBackPartsAddParam;
import vip.xiaonuo.equipment.modular.equipmentbackpartsin.param.EquipmentBackPartsInAddParam;
import vip.xiaonuo.equipment.modular.equipmentbackpartsout.param.EquipmentBackPartsOutAddParam;
import vip.xiaonuo.equipment.modular.workwearin.entity.WorkwearIn;
import vip.xiaonuo.equipment.modular.workwearin.param.WorkwearInAddParam;
import vip.xiaonuo.equipment.modular.workwearin.service.WorkwearInService;
import vip.xiaonuo.equipment.modular.workwearledger.constants.WorkwearLedgerConstants;
import vip.xiaonuo.equipment.modular.workwearledger.entity.WorkwearLedger;
import vip.xiaonuo.equipment.modular.workwearledger.mapper.WorkwearLedgerMapper;
import vip.xiaonuo.equipment.modular.workwearledger.param.WorkwearLedgerAddParam;
import vip.xiaonuo.equipment.modular.workwearledger.param.WorkwearLedgerEditParam;
import vip.xiaonuo.equipment.modular.workwearledger.param.WorkwearLedgerIdParam;
import vip.xiaonuo.equipment.modular.workwearledger.param.WorkwearLedgerPageParam;
import vip.xiaonuo.equipment.modular.workwearledger.service.WorkwearLedgerService;
import vip.xiaonuo.equipment.modular.workwearnotreturned.entity.WorkwearNotReturned;
import vip.xiaonuo.equipment.modular.workwearnotreturned.param.WorkwearNotReturnedAddParam;
import vip.xiaonuo.equipment.modular.workwearnotreturned.service.WorkwearNotReturnedService;
import vip.xiaonuo.equipment.modular.workwearout.entity.WorkwearOut;
import vip.xiaonuo.equipment.modular.workwearout.param.WorkwearOutAddParam;
import vip.xiaonuo.equipment.modular.workwearout.service.WorkwearOutService;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 工作台账Service接口实现类
 *
 * @author anran
 * @date  2025/08/26 09:14
 **/
@Service
public class WorkwearLedgerServiceImpl extends ServiceImpl<WorkwearLedgerMapper, WorkwearLedger> implements WorkwearLedgerService {


    @Resource
    private WorkwearInService workwearInService;

    @Resource
    private WorkwearOutService workwearOutService;

    @Resource
    private WorkwearNotReturnedService  workwearNotReturnedService;

    @Override
    public Page<WorkwearLedger> page(WorkwearLedgerPageParam workwearLedgerPageParam) {
        QueryWrapper<WorkwearLedger> queryWrapper = new QueryWrapper<WorkwearLedger>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(workwearLedgerPageParam.getNumber())) {
            queryWrapper.lambda().like(WorkwearLedger::getNumber, workwearLedgerPageParam.getNumber());
        }
        if(ObjectUtil.isNotEmpty(workwearLedgerPageParam.getName())) {
            queryWrapper.lambda().like(WorkwearLedger::getName, workwearLedgerPageParam.getName());
        }
        if(ObjectUtil.isNotEmpty(workwearLedgerPageParam.getSpecification())) {
            queryWrapper.lambda().like(WorkwearLedger::getSpecification, workwearLedgerPageParam.getSpecification());
        }
        if(ObjectUtil.isAllNotEmpty(workwearLedgerPageParam.getSortField(), workwearLedgerPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(workwearLedgerPageParam.getSortOrder());
            queryWrapper.orderBy(true, workwearLedgerPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(workwearLedgerPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(WorkwearLedger::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(WorkwearLedgerAddParam workwearLedgerAddParam) {
        WorkwearLedger workwearLedger = BeanUtil.toBean(workwearLedgerAddParam, WorkwearLedger.class);
        this.save(workwearLedger);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(WorkwearLedgerEditParam workwearLedgerEditParam) {
        WorkwearLedger workwearLedger = this.queryEntity(workwearLedgerEditParam.getId());
        BeanUtil.copyProperties(workwearLedgerEditParam, workwearLedger);
        this.updateById(workwearLedger);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<WorkwearLedgerIdParam> workwearLedgerIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(workwearLedgerIdParamList, WorkwearLedgerIdParam::getId));
    }

    @Override
    public WorkwearLedger detail(WorkwearLedgerIdParam workwearLedgerIdParam) {
        return this.queryEntity(workwearLedgerIdParam.getId());
    }

    @Override
    public WorkwearLedger queryEntity(String id) {
        WorkwearLedger workwearLedger = this.getById(id);
        if(ObjectUtil.isEmpty(workwearLedger)) {
            throw new CommonException("工作台账不存在，id值为：{}", id);
        }
        return workwearLedger;
    }

    @Override
    public void workWearPush(WorkwearInAddParam pushParam) {
        try{
            // 添加调试日志
            log.debug("查询工装台账，工装ID: {}"+pushParam.getWorkwearId());
            WorkwearLedger workwearLedger = this.getById(pushParam.getWorkwearId());
            // 添加调试日志
            log.debug("查询结果: {}"+workwearLedger);
            if(ObjectUtil.isEmpty(workwearLedger)){
                throw new CommonException("工装台账不存在");
            }
            //入库
            int count = workwearLedger.getCount();
            count += pushParam.getInCount();
            //入库单编码
            pushParam.setNumber(workwearInService.getInNumber("RK"));

            workwearInService.add(BeanUtil.copyProperties(pushParam, WorkwearInAddParam.class));
            // 保存入库记录
            WorkwearIn workwearIn = BeanUtil.copyProperties(pushParam, WorkwearIn.class);
            // 处理未归还记录
            this.handleNotReturnedAfterIn(workwearIn);
            workwearLedger.setCount(count);

            this.updateById(workwearLedger);
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    @Override
    public void workWearPop(WorkwearOutAddParam popParam) {
        try{
            WorkwearLedger workwearLedger = this.getById(popParam.getWorkwearId());
            if(ObjectUtil.isEmpty(workwearLedger)){
                throw new CommonException("工装不存在");
            }
            //出库
            int count = workwearLedger.getCount();
            if(count < popParam.getOutCount()){
                throw new CommonException("库存不足，无法出库，请补充库存后在进行操作");
            }
            count -= popParam.getOutCount();
            //出库单编码
            popParam.setNumber(workwearOutService.getOutNumber("CK"));

            workwearOutService.add(BeanUtil.copyProperties(popParam, WorkwearOutAddParam.class));
            workwearNotReturnedService.add(BeanUtil.copyProperties(popParam, WorkwearNotReturnedAddParam.class));
            workwearLedger.setCount(count);

            this.updateById(workwearLedger);
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    @Override
    public void exportWorkwear(WorkwearLedgerPageParam pageParam, String exportType, HttpServletResponse response) throws IOException {
        QueryWrapper<WorkwearLedger> queryWrapper = new QueryWrapper<WorkwearLedger>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(pageParam.getNumber())) {
            queryWrapper.lambda().like(WorkwearLedger::getNumber, pageParam.getNumber());
        }
        if(ObjectUtil.isNotEmpty(pageParam.getName())) {
            queryWrapper.lambda().like(WorkwearLedger::getName, pageParam.getName());
        }
        if(ObjectUtil.isNotEmpty(pageParam.getSpecification())) {
            queryWrapper.lambda().like(WorkwearLedger::getSpecification, pageParam.getSpecification());
        }
        if(ObjectUtil.isAllNotEmpty(pageParam.getSortField(), pageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(pageParam.getSortOrder());
            queryWrapper.orderBy(true, pageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(pageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(WorkwearLedger::getId);
        }
        //当页还是全部
        List<WorkwearLedger> workwearList = new ArrayList<>();
        if(exportType.equals(WorkwearLedgerConstants.CURRENT)){
            workwearList = this.page(CommonPageRequest.defaultPage(), queryWrapper).getRecords();
        }else if(exportType.equals(WorkwearLedgerConstants.ALL_PAGES)){
            workwearList = this.list(queryWrapper);
        }else{
            workwearList = this.list(queryWrapper);
        }

        //获取日期后缀生成文件名称
        String str = LocalDateTimeUtil.now().toString();
        String suffix = str.replaceAll("[^0-9]", "").substring(0, 14);
        String fileName = "工装台账导出信息" + suffix + ".xlsx";
        String encodeFileName = URLEncoder.encode(fileName, StandardCharsets.UTF_8);
        try{
            List<FieldHandler<?>> fieldHandlers = Arrays.asList(
                    new FieldHandler<>("编号", workwear -> ((WorkwearLedger) workwear).getNumber()),
                    new FieldHandler<>("工装名称", workwear -> ((WorkwearLedger) workwear).getName()),
                    new FieldHandler<>("尺码规格", workwear -> ((WorkwearLedger) workwear).getSpecification()),
                    new FieldHandler<>("工装数量", workwear -> ((WorkwearLedger) workwear).getCount()),
                    new FieldHandler<>("工装单位", workwear -> ((WorkwearLedger) workwear).getUnit()),
                    new FieldHandler<>("生产厂家", workwear -> ((WorkwearLedger) workwear).getManufacturer())
            );
            CommonExcelUtil excelUtil = new CommonExcelUtil();
            excelUtil.exportToExcel(workwearList, encodeFileName, response, fieldHandlers);
        }catch (Exception e){
            log.error(">>> 导出失败：", e);
            CommonResponseUtil.renderError(response, "导出失败");
        }
    }

    @Override
    public JSONObject importWorkwear(MultipartFile file) {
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
                    FileUtil.FILE_SEPARATOR + "workWearLedgerTemplate.xlsx"));

            // 读取excel
            List<WorkwearLedgerAddParam>  workWearList =  EasyExcel.read(tempFile).head(WorkwearLedgerAddParam.class)
                    .sheet(0)
                    .headRowNumber(1)
                    .doReadSync();
            //找到数据库存在的备品备件
            List<String> numberList = workWearList.stream().map(WorkwearLedgerAddParam::getNumber).collect(Collectors.toList());
            List<WorkwearLedger> workWearExistList = this.list(new QueryWrapper<WorkwearLedger>()
                    .lambda()
                    .in(WorkwearLedger::getNumber, numberList));
            HashMap<String, WorkwearLedger> workWearMap = new HashMap<>();
            //编码与备件映射
            for(WorkwearLedger werkwear : workWearExistList){
                String number = werkwear.getNumber();
                if(!workWearMap.containsKey(number)){
                    workWearMap.put(number, werkwear);
                }
            }

            //导入数据
            for (int i = 0; i < workWearList.size(); i++) {
                JSONObject jsonObject = parseFile(workWearList.get(i), i, workWearMap);
                if(jsonObject.getBool("success")) {
                    successCount += 1;
                } else {
                    errorCount += 1;
                    errorDetail.add(jsonObject);
                }
            }

            return JSONUtil.createObj()
                    .set("totalCount", workWearList.size())
                    .set("successCount", successCount)
                    .set("errorCount", errorCount)
                    .set("errorDetail", errorDetail);

        }catch (Exception e){
            e.printStackTrace();
            log.error(">>> 导入备品备件表失败");
            throw new CommonException("导入备品备件表失败");
        }finally {
            FileUtil.del(tempFile);
        }
    }


    private JSONObject parseFile(WorkwearLedgerAddParam workwearLedgerAddParamAddParam, int i, HashMap<String, WorkwearLedger> workWearMap){
        try{
            WorkwearLedger workwearLedger = null;
            String number = workwearLedgerAddParamAddParam.getNumber();
            //供生成默认编码
            int index = 0;

            if(workWearMap.containsKey(number)){
                workwearLedger = workWearMap.get(number);
            }else{
                workwearLedger = new WorkwearLedger();
                number = number.startsWith("BP") ? number : convertToBPNumber(number, workWearMap.size(), index);
                //备件编码
                workwearLedger.setNumber(number);
                index ++;
            }

            //备件名称
            workwearLedger.setName(workwearLedgerAddParamAddParam.getName());
            //规格型号
            workwearLedger.setSpecification(workwearLedgerAddParamAddParam.getSpecification());
            //单位
            workwearLedger.setUnit(workwearLedgerAddParamAddParam.getUnit());
            //数量
            workwearLedger.setCount(workwearLedgerAddParamAddParam.getCount());
            //生成厂家
            workwearLedger.setManufacturer(workwearLedgerAddParamAddParam.getManufacturer());

            this.saveOrUpdate(workwearLedger);

            return JSONUtil.createObj().set("success", true);
        }catch (Exception e){
            e.printStackTrace();
            log.error(">>> 数据导入异常：", e);
            return JSONUtil.createObj().set("success", false).set("index", i + 1).set("msg", "数据导入异常");
        }
    }

    private String convertToBPNumber(String num, int size, int index) {
        if (num == null || num.isEmpty()) {
            return new StringBuffer("BP").append(size + index).toString();
        }

        // 使用正则表达式提取数字部分
        java.util.regex.Pattern pattern = java.util.regex.Pattern.compile("\\d+");
        java.util.regex.Matcher matcher = pattern.matcher(num);

        if (matcher.find()) {
            String digits = matcher.group();
            return "BP" + digits;
        } else {
            // 如果没有找到数字，返回默认值
            return new StringBuffer("BP").append(size + index).toString();
        }
    }

    @Override
    public void downWorkWearTemplate(HttpServletResponse response) throws IOException {
        try {
            InputStream inputStream = POICacheManager.getFile("workWearLedgerTemplate.xlsx");
            byte[] bytes = IoUtil.readBytes(inputStream);
            CommonDownloadUtil.download("工装台账导入模板.xlsx", bytes, response);
        } catch (Exception e) {
            log.error(">>> 下载工装台账导入模板失败：", e);
            CommonResponseUtil.renderError(response, "下载工装台账导入模板失败");
        }
    }

    @Override
    public void handleNotReturnedAfterIn(WorkwearIn workwearIn) {
        try {
            // 根据工装ID查找对应的未归还记录
            QueryWrapper<WorkwearNotReturned> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("workwear_id", workwearIn.getWorkwearId());

            List<WorkwearNotReturned> notReturnedList = workwearNotReturnedService.list(queryWrapper);

            int remainingInCount = workwearIn.getInCount();

            // 遍历未归还记录，依次减少数量
            for (WorkwearNotReturned notReturned : notReturnedList) {
                if (remainingInCount <= 0) {
                    break;
                }

                int currentOutCount = notReturned.getOutCount();

                if (remainingInCount >= currentOutCount) {
                    // 入库数量大于等于未归还数量，删除该未归还记录
                    workwearNotReturnedService.removeById(notReturned.getId());
                    remainingInCount -= currentOutCount;
                } else {
                    // 入库数量小于未归还数量，减少未归还数量
                    notReturned.setOutCount(currentOutCount - remainingInCount);
                    workwearNotReturnedService.updateById(notReturned);
                    remainingInCount = 0;
                }
            }

            // 如果还有剩余的入库数量，可以做其他处理（如增加库存等）
            if (remainingInCount > 0) {
                // 这里可以根据业务需求处理剩余数量
                log.debug("入库后仍有 {} 数量未处理"+remainingInCount);
            }

        } catch (Exception e) {
            log.error("处理入库后未归还记录异常: ", e);
            throw new CommonException("处理入库后未归还记录失败: " + e.getMessage());
        }
    }

}
