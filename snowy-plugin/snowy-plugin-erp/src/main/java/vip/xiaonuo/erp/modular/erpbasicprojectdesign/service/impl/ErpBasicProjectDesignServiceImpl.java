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
package vip.xiaonuo.erp.modular.erpbasicprojectdesign.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.alibaba.excel.EasyExcel;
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
import vip.xiaonuo.erp.modular.erpbasicprojectdesign.entity.ErpBasicProjectDesign;
import vip.xiaonuo.erp.modular.erpbasicprojectdesign.mapper.ErpBasicProjectDesignMapper;
import vip.xiaonuo.erp.modular.erpbasicprojectdesign.param.ErpBasicProjectDesignAddParam;
import vip.xiaonuo.erp.modular.erpbasicprojectdesign.param.ErpBasicProjectDesignEditParam;
import vip.xiaonuo.erp.modular.erpbasicprojectdesign.param.ErpBasicProjectDesignIdParam;
import vip.xiaonuo.erp.modular.erpbasicprojectdesign.param.ErpBasicProjectDesignPageParam;
import vip.xiaonuo.erp.modular.erpbasicprojectdesign.service.ErpBasicProjectDesignService;
import vip.xiaonuo.erp.modular.erpbasicprojectproduct.entity.ErpBasicProjectProduct;
import vip.xiaonuo.erp.modular.erpbasicprojectproduct.param.ErpBasicProjectProductAddParam;
import vip.xiaonuo.erp.modular.erpbasicprojectproduct.service.ErpBasicProjectProductService;
import vip.xiaonuo.erp.modular.erpfinancequotation.service.ErpFinanceQuotationService;

import java.io.File;
import java.math.BigDecimal;
import java.util.List;

/**
 * ERP基础数据方案设计表Service接口实现类
 *
 * @author zhangp
 * @date  2025/04/28 17:18
 **/
@Service
public class ErpBasicProjectDesignServiceImpl extends ServiceImpl<ErpBasicProjectDesignMapper, ErpBasicProjectDesign> implements ErpBasicProjectDesignService {

    @Autowired
    private ErpFinanceQuotationService financeQuotationService;

    @Autowired
    private ErpBasicProjectProductService projectProductService;

    @Override
    public Page<ErpBasicProjectDesign> page(ErpBasicProjectDesignPageParam erpBasicProjectDesignPageParam) {
        QueryWrapper<ErpBasicProjectDesign> queryWrapper = new QueryWrapper<ErpBasicProjectDesign>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(erpBasicProjectDesignPageParam.getName())) {
            queryWrapper.lambda().like(ErpBasicProjectDesign::getName, erpBasicProjectDesignPageParam.getName());
        }
        if(ObjectUtil.isNotEmpty(erpBasicProjectDesignPageParam.getNumber())) {
            queryWrapper.lambda().like(ErpBasicProjectDesign::getNumber, erpBasicProjectDesignPageParam.getNumber());
        }
        if(ObjectUtil.isAllNotEmpty(erpBasicProjectDesignPageParam.getSortField(), erpBasicProjectDesignPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(erpBasicProjectDesignPageParam.getSortOrder());
            queryWrapper.orderBy(true, erpBasicProjectDesignPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(erpBasicProjectDesignPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ErpBasicProjectDesign::getId);
        }
        Page<ErpBasicProjectDesign> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);
        //获取报价单信息
        page.getRecords().stream().forEach(item ->{
            if(ObjectUtil.isNotEmpty(erpBasicProjectDesignPageParam.getQuotationId())){
                item.setQuotation(financeQuotationService.getById(item.getQuotationId()));
            }

        });

        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ErpBasicProjectDesignAddParam erpBasicProjectDesignAddParam) {
        ErpBasicProjectDesign erpBasicProjectDesign = BeanUtil.toBean(erpBasicProjectDesignAddParam, ErpBasicProjectDesign.class);
        this.save(erpBasicProjectDesign);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ErpBasicProjectDesignEditParam erpBasicProjectDesignEditParam) {
        ErpBasicProjectDesign erpBasicProjectDesign = this.queryEntity(erpBasicProjectDesignEditParam.getId());
        BeanUtil.copyProperties(erpBasicProjectDesignEditParam, erpBasicProjectDesign);
        this.updateById(erpBasicProjectDesign);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ErpBasicProjectDesignIdParam> erpBasicProjectDesignIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(erpBasicProjectDesignIdParamList, ErpBasicProjectDesignIdParam::getId));
    }

    @Override
    public ErpBasicProjectDesign detail(ErpBasicProjectDesignIdParam erpBasicProjectDesignIdParam) {
        return this.queryEntity(erpBasicProjectDesignIdParam.getId());
    }

    @Override
    public ErpBasicProjectDesign queryEntity(String id) {
        ErpBasicProjectDesign erpBasicProjectDesign = this.getById(id);
        if(ObjectUtil.isEmpty(erpBasicProjectDesign)) {
            throw new CommonException("ERP基础数据方案设计表不存在，id值为：{}", id);
        }
        return erpBasicProjectDesign;
    }

    @Override
    public JSONObject importProjectDesign(MultipartFile file){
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
                    FileUtil.FILE_SEPARATOR + "erpProjectDesignTemplate.xlsx"));

            // 读取excel
            List<ErpBasicProjectDesignAddParam>  designList =  EasyExcel.read(tempFile).head(ErpBasicProjectDesignAddParam.class)
                    .sheet(0)
                    .headRowNumber(1)
                    .doReadSync();

            //导入数据
            for (int i = 0; i < designList.size(); i++) {
                JSONObject jsonObject = parseFile(designList.get(i), i);
                if(jsonObject.getBool("success")) {
                    successCount += 1;
                } else {
                    errorCount += 1;
                    errorDetail.add(jsonObject);
                }
            }

            return JSONUtil.createObj()
                    .set("totalCount", designList.size())
                    .set("successCount", successCount)
                    .set("errorCount", errorCount)
                    .set("errorDetail", errorDetail);

        }catch (Exception e){
            e.printStackTrace();
            log.error(">>> 导入方案设计表失败");
            throw new CommonException("导入方案设计表失败");
        }finally {
            FileUtil.del(tempFile);
        }
    }

    private JSONObject parseFile(ErpBasicProjectDesignAddParam designAddParam, int i){
        try{
            ErpBasicProjectDesign design = new ErpBasicProjectDesign();

            //方案名称
            design.setName(designAddParam.getName());
            //选择报价单
            design.setQuotationId(designAddParam.getQuotationId());
            //设计需求完工时间
            design.setDesignCompletionDate(designAddParam.getDesignCompletionDate());
            //创建时间
            design.setCreateTime(designAddParam.getCreateTime());
            //创建用户
            design.setCreateUser(designAddParam.getCreateUser());
            //所属部门
            design.setDepartment(designAddParam.getDepartment());


            this.saveOrUpdate(design);

            return JSONUtil.createObj().set("success", true);
        }catch (Exception e){
            e.printStackTrace();
            log.error(">>> 数据导入异常：", e);
            return JSONUtil.createObj().set("success", false).set("index", i + 1).set("msg", "数据导入异常");
        }
    }

    @Override
    public void addProductToProject(String projectId, String productId, BigDecimal quantity) {
        // 业务校验
        QueryWrapper<ErpBasicProjectProduct> queryWrapper = new QueryWrapper<ErpBasicProjectProduct>().checkSqlInjection();
        queryWrapper.lambda().eq(ErpBasicProjectProduct::getProjectId, projectId).eq(ErpBasicProjectProduct::getProductId, productId);
        if (projectProductService.exists(queryWrapper)) {
            throw new CommonException("该产品已存在于当前方案中");
        }

        // 创建关联
        ErpBasicProjectProductAddParam rel = new ErpBasicProjectProductAddParam();
        rel.setProjectId(projectId);
        rel.setProductId(productId);
        rel.setQuantity(quantity);
        projectProductService.add(rel);
    }


}
