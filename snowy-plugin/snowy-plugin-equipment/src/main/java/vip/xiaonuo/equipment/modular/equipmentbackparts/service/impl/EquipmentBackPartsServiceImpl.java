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
package vip.xiaonuo.equipment.modular.equipmentbackparts.service.impl;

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
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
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
import vip.xiaonuo.equipment.modular.equipmentbackparts.mapper.EquipmentBackPartsMapper;
import vip.xiaonuo.equipment.modular.equipmentbackparts.param.EquipmentBackPartsAddParam;
import vip.xiaonuo.equipment.modular.equipmentbackparts.param.EquipmentBackPartsEditParam;
import vip.xiaonuo.equipment.modular.equipmentbackparts.param.EquipmentBackPartsIdParam;
import vip.xiaonuo.equipment.modular.equipmentbackparts.param.EquipmentBackPartsPageParam;
import vip.xiaonuo.equipment.modular.equipmentbackparts.service.EquipmentBackPartsService;
import vip.xiaonuo.equipment.modular.equipmentbackpartsin.entity.EquipmentBackPartsIn;
import vip.xiaonuo.equipment.modular.equipmentbackpartsin.param.EquipmentBackPartsInAddParam;
import vip.xiaonuo.equipment.modular.equipmentbackpartsin.service.EquipmentBackPartsInService;
import vip.xiaonuo.equipment.modular.equipmentbackpartsout.param.EquipmentBackPartsOutAddParam;
import vip.xiaonuo.equipment.modular.equipmentbackpartsout.service.EquipmentBackPartsOutService;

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
 * 设备-备品备件表Service接口实现类
 *
 * @author zhangp
 * @date  2025/05/27 16:56
 **/
@Service
public class EquipmentBackPartsServiceImpl extends ServiceImpl<EquipmentBackPartsMapper, EquipmentBackParts> implements EquipmentBackPartsService {

    @Autowired
    private EquipmentBackPartsInService backPartsInService;

    @Autowired
    private EquipmentBackPartsOutService backPartsOutService;

    @Override
    public Page<EquipmentBackParts> page(EquipmentBackPartsPageParam equipmentBackPartsPageParam) {
        QueryWrapper<EquipmentBackParts> queryWrapper = new QueryWrapper<EquipmentBackParts>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(equipmentBackPartsPageParam.getNumber())) {
            queryWrapper.lambda().like(EquipmentBackParts::getNumber, equipmentBackPartsPageParam.getNumber());
        }
        if(ObjectUtil.isNotEmpty(equipmentBackPartsPageParam.getName())) {
            queryWrapper.lambda().like(EquipmentBackParts::getName, equipmentBackPartsPageParam.getName());
        }
        if(ObjectUtil.isNotEmpty(equipmentBackPartsPageParam.getSpecification())) {
            queryWrapper.lambda().like(EquipmentBackParts::getSpecification, equipmentBackPartsPageParam.getSpecification());
        }
        if(ObjectUtil.isAllNotEmpty(equipmentBackPartsPageParam.getSortField(), equipmentBackPartsPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(equipmentBackPartsPageParam.getSortOrder());
            queryWrapper.orderBy(true, equipmentBackPartsPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(equipmentBackPartsPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(EquipmentBackParts::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(EquipmentBackPartsAddParam equipmentBackPartsAddParam) {
        EquipmentBackParts equipmentBackParts = BeanUtil.toBean(equipmentBackPartsAddParam, EquipmentBackParts.class);
        this.save(equipmentBackParts);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(EquipmentBackPartsEditParam equipmentBackPartsEditParam) {
        EquipmentBackParts equipmentBackParts = this.queryEntity(equipmentBackPartsEditParam.getId());
        BeanUtil.copyProperties(equipmentBackPartsEditParam, equipmentBackParts);
        this.updateById(equipmentBackParts);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<EquipmentBackPartsIdParam> equipmentBackPartsIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(equipmentBackPartsIdParamList, EquipmentBackPartsIdParam::getId));
    }

    @Override
    public EquipmentBackParts detail(EquipmentBackPartsIdParam equipmentBackPartsIdParam) {
        return this.queryEntity(equipmentBackPartsIdParam.getId());
    }

    @Override
    public EquipmentBackParts queryEntity(String id) {
        EquipmentBackParts equipmentBackParts = this.getById(id);
        if(ObjectUtil.isEmpty(equipmentBackParts)) {
            throw new CommonException("设备-备品备件表不存在，id值为：{}", id);
        }
        return equipmentBackParts;
    }

    @Override
    public void exportBackParts(EquipmentBackPartsPageParam equipmentBackPartsPageParam, String exportType, HttpServletResponse response) throws IOException {
        QueryWrapper<EquipmentBackParts> queryWrapper = new QueryWrapper<EquipmentBackParts>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(equipmentBackPartsPageParam.getNumber())) {
            queryWrapper.lambda().like(EquipmentBackParts::getNumber, equipmentBackPartsPageParam.getNumber());
        }
        if(ObjectUtil.isNotEmpty(equipmentBackPartsPageParam.getName())) {
            queryWrapper.lambda().like(EquipmentBackParts::getName, equipmentBackPartsPageParam.getName());
        }
        if(ObjectUtil.isNotEmpty(equipmentBackPartsPageParam.getSpecification())) {
            queryWrapper.lambda().like(EquipmentBackParts::getSpecification, equipmentBackPartsPageParam.getSpecification());
        }
        if(ObjectUtil.isAllNotEmpty(equipmentBackPartsPageParam.getSortField(), equipmentBackPartsPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(equipmentBackPartsPageParam.getSortOrder());
            queryWrapper.orderBy(true, equipmentBackPartsPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(equipmentBackPartsPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(EquipmentBackParts::getId);
        }
        //当页还是全部
        List<EquipmentBackParts> backPartsList = new ArrayList<>();
        if(exportType.equals(EquipmentBackPartsConstants.CURRENT)){
            backPartsList = this.page(CommonPageRequest.defaultPage(), queryWrapper).getRecords();
        }else if(exportType.equals(EquipmentBackPartsConstants.ALL_PAGES)){
            backPartsList = this.list(queryWrapper);
        }else{
            backPartsList = this.list(queryWrapper);
        }

        //获取日期后缀生成文件名称
        String str = LocalDateTimeUtil.now().toString();
        String suffix = str.replaceAll("[^0-9]", "").substring(0, 14);
        String fileName = "备品备件导出信息" + suffix + ".xlsx";
        String encodeFileName = URLEncoder.encode(fileName, StandardCharsets.UTF_8);
        try{
            List<FieldHandler<?>> fieldHandlers = Arrays.asList(
                    new FieldHandler<>("编号", backPart -> ((EquipmentBackParts) backPart).getNumber()),
                    new FieldHandler<>("备品备件名称", backPart -> ((EquipmentBackParts) backPart).getName()),
                    new FieldHandler<>("规格型号", backPart -> ((EquipmentBackParts) backPart).getSpecification()),
                    new FieldHandler<>("备品备件数量", backPart -> ((EquipmentBackParts) backPart).getCount()),
                    new FieldHandler<>("备品备件单位", backPart -> ((EquipmentBackParts) backPart).getUnit()),
                    new FieldHandler<>("生产厂家", backPart -> ((EquipmentBackParts) backPart).getManufacturer())
            );
            CommonExcelUtil excelUtil = new CommonExcelUtil();
            excelUtil.exportToExcel(backPartsList, encodeFileName, response, fieldHandlers);
        }catch (Exception e){
            log.error(">>> 导出失败：", e);
            CommonResponseUtil.renderError(response, "导出失败");
        }
    }

    @Override
    public void downBackPartTemplate(HttpServletResponse response) throws IOException {
        try {
            InputStream inputStream = POICacheManager.getFile("equipmentBackPartsTemplate.xlsx");
            byte[] bytes = IoUtil.readBytes(inputStream);
            CommonDownloadUtil.download("备品备件导入模板.xlsx", bytes, response);
        } catch (Exception e) {
            log.error(">>> 下载备品备件台账导入模板失败：", e);
            CommonResponseUtil.renderError(response, "下载备品备件台账导入模板失败");
        }
    }

    @Override
    public JSONObject importBackParts(MultipartFile file){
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
                    FileUtil.FILE_SEPARATOR + "equipmentBackPartsTemplate.xlsx"));

            // 读取excel
            List<EquipmentBackPartsAddParam>  backPartList =  EasyExcel.read(tempFile).head(EquipmentBackPartsAddParam.class)
                    .sheet(0)
                    .headRowNumber(1)
                    .doReadSync();
            //找到数据库存在的备品备件
            List<String> numberList = backPartList.stream().map(EquipmentBackPartsAddParam::getNumber).collect(Collectors.toList());
            List<EquipmentBackParts> backPartExistList = this.list(new QueryWrapper<EquipmentBackParts>()
                    .lambda()
                    .in(EquipmentBackParts::getNumber, numberList));
            HashMap<String, EquipmentBackParts> backPartMap = new HashMap<>();
            //编码与备件映射
            for(EquipmentBackParts backPart : backPartExistList){
                String number = backPart.getNumber();
                if(!backPartMap.containsKey(number)){
                    backPartMap.put(number, backPart);
                }
            }

            //导入数据
            for (int i = 0; i < backPartList.size(); i++) {
                JSONObject jsonObject = parseFile(backPartList.get(i), i, backPartMap);
                if(jsonObject.getBool("success")) {
                    successCount += 1;
                } else {
                    errorCount += 1;
                    errorDetail.add(jsonObject);
                }
            }

            return JSONUtil.createObj()
                    .set("totalCount", backPartList.size())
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

    private JSONObject parseFile(EquipmentBackPartsAddParam backPartsAddParam, int i, HashMap<String, EquipmentBackParts> backPartsMap){
        try{
            EquipmentBackParts backParts = null;
            String number = backPartsAddParam.getNumber();
            //供生成默认编码
            int index = 0;

            if(backPartsMap.containsKey(number)){
                backParts = backPartsMap.get(number);
            }else{
                backParts = new EquipmentBackParts();
                number = number.startsWith("BP") ? number : convertToBPNumber(number, backPartsMap.size(), index);
                //备件编码
                backParts.setNumber(number);
                index ++;
            }

            //备件名称
            backParts.setName(backPartsAddParam.getName());
            //规格型号
            backParts.setSpecification(backPartsAddParam.getSpecification());
            //单位
            backParts.setUnit(backPartsAddParam.getUnit());
            //数量
            backParts.setCount(backPartsAddParam.getCount());
            //生成厂家
            backParts.setManufacturer(backPartsAddParam.getManufacturer());
            //是否易损件
            backParts.setIsWear(backParts.getIsWear());

            this.saveOrUpdate(backParts);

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
    @Transactional
    public void backPartsPush(EquipmentBackPartsInAddParam pushParam){
        try{
            EquipmentBackParts backParts = this.getById(pushParam.getBackId());
            if(ObjectUtil.isEmpty(backParts)){
                throw new CommonException("备品备件不存在");
            }
            //入库
            int count = backParts.getCount();
            count += pushParam.getInCount();
            //入库单编码
            pushParam.setNumber(backPartsInService.getInNumber("RK"));

            backPartsInService.add(BeanUtil.copyProperties(pushParam, EquipmentBackPartsInAddParam.class));
            backParts.setCount(count);

            this.updateById(backParts);
        }catch (Exception e){
            e.printStackTrace();
        }

    }

    @Override
    public void backPartsPop(EquipmentBackPartsOutAddParam popParam){
        try{
            EquipmentBackParts backParts = this.getById(popParam.getBackId());
            if(ObjectUtil.isEmpty(backParts)){
                throw new CommonException("备品备件不存在");
            }
            //出库
            int count = backParts.getCount();
            if(count < popParam.getOutCount()){
                throw new CommonException("库存不足，无法出库，请补充库存后在进行操作");
            }
            count -= popParam.getOutCount();
            //出库单编码
            popParam.setNumber(backPartsOutService.getOutNumber("CK"));

            backPartsOutService.add(BeanUtil.copyProperties(popParam, EquipmentBackPartsOutAddParam.class));
            backParts.setCount(count);

            this.updateById(backParts);
        }catch (Exception e){
            e.printStackTrace();
        }
    }

}
