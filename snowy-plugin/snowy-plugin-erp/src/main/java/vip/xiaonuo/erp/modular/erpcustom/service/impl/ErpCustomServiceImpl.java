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
package vip.xiaonuo.erp.modular.erpcustom.service.impl;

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
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.erp.modular.erpcustom.entity.ErpCustom;
import vip.xiaonuo.erp.modular.erpcustom.mapper.ErpCustomMapper;
import vip.xiaonuo.erp.modular.erpcustom.param.ErpCustomAddParam;
import vip.xiaonuo.erp.modular.erpcustom.param.ErpCustomEditParam;
import vip.xiaonuo.erp.modular.erpcustom.param.ErpCustomIdParam;
import vip.xiaonuo.erp.modular.erpcustom.param.ErpCustomPageParam;
import vip.xiaonuo.erp.modular.erpcustom.service.ErpCustomService;
import vip.xiaonuo.erp.modular.erpfinancequotation.entity.ErpFinanceQuotation;
import vip.xiaonuo.erp.modular.erpfinancequotation.param.ErpFinanceQuotationAddParam;

import java.io.File;
import java.util.List;

/**
 * ERP客户表Service接口实现类
 *
 * @author zhangp
 * @date  2025/04/28 17:19
 **/
@Service
public class ErpCustomServiceImpl extends ServiceImpl<ErpCustomMapper, ErpCustom> implements ErpCustomService {


    @Override
    public Page<ErpCustom> page(ErpCustomPageParam erpCustomPageParam) {
        QueryWrapper<ErpCustom> queryWrapper = new QueryWrapper<ErpCustom>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(erpCustomPageParam.getCustomName())) {
            queryWrapper.lambda().like(ErpCustom::getCustomName, erpCustomPageParam.getCustomName());
        }
        if(ObjectUtil.isNotEmpty(erpCustomPageParam.getType())) {
            queryWrapper.lambda().eq(ErpCustom::getType, erpCustomPageParam.getType());
        }
        if(ObjectUtil.isNotEmpty(erpCustomPageParam.getCustomResource())) {
            queryWrapper.lambda().eq(ErpCustom::getCustomResource, erpCustomPageParam.getCustomResource());
        }
        if(ObjectUtil.isAllNotEmpty(erpCustomPageParam.getSortField(), erpCustomPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(erpCustomPageParam.getSortOrder());
            queryWrapper.orderBy(true, erpCustomPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(erpCustomPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ErpCustom::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ErpCustomAddParam erpCustomAddParam) {
        ErpCustom erpCustom = BeanUtil.toBean(erpCustomAddParam, ErpCustom.class);
        this.save(erpCustom);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ErpCustomEditParam erpCustomEditParam) {
        ErpCustom erpCustom = this.queryEntity(erpCustomEditParam.getId());
        BeanUtil.copyProperties(erpCustomEditParam, erpCustom);
        this.updateById(erpCustom);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ErpCustomIdParam> erpCustomIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(erpCustomIdParamList, ErpCustomIdParam::getId));
    }

    @Override
    public ErpCustom detail(ErpCustomIdParam erpCustomIdParam) {
        return this.queryEntity(erpCustomIdParam.getId());
    }

    @Override
    public ErpCustom queryEntity(String id) {
        ErpCustom erpCustom = this.getById(id);
        if(ObjectUtil.isEmpty(erpCustom)) {
            throw new CommonException("ERP客户表不存在，id值为：{}", id);
        }
        return erpCustom;
    }

    @Override
    public JSONObject importCustom(MultipartFile file){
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
                    FileUtil.FILE_SEPARATOR + "erpCustomTemplate.xlsx"));

            // 读取excel
            List<ErpCustomAddParam>  customList =  EasyExcel.read(tempFile).head(ErpCustomAddParam.class)
                    .sheet(0)
                    .headRowNumber(1)
                    .doReadSync();

            //导入数据
            for (int i = 0; i < customList.size(); i++) {
                JSONObject jsonObject = parseFile(customList.get(i), i);
                if(jsonObject.getBool("success")) {
                    successCount += 1;
                } else {
                    errorCount += 1;
                    errorDetail.add(jsonObject);
                }
            }

            return JSONUtil.createObj()
                    .set("totalCount", customList.size())
                    .set("successCount", successCount)
                    .set("errorCount", errorCount)
                    .set("errorDetail", errorDetail);

        }catch (Exception e){
            e.printStackTrace();
            log.error(">>> 导入客户表失败");
            throw new CommonException("导入客户表失败");
        }finally {
            FileUtil.del(tempFile);
        }
    }

    private JSONObject parseFile(ErpCustomAddParam customAddParam, int i){
        try{
            ErpCustom custom = new ErpCustom();

            //客户名称
            custom.setCustomName(customAddParam.getCustomName());
            //客户分类
            custom.setType(customAddParam.getType());
            //客户来源
            custom.setCustomResource(customAddParam.getCustomResource());
            //价格等级
            custom.setPriveLevel(customAddParam.getPriveLevel());
            //结算周期
            custom.setSettlementCycle(customAddParam.getSettlementCycle());
            //客户标签
            custom.setCustomLable(customAddParam.getCustomLable());
            //客户所在地区
            custom.setLocation(customAddParam.getLocation());
            //具体地址
            custom.setLocarionDetail(customAddParam.getLocarionDetail());
            //发票抬头
            custom.setInvoiceHeader(customAddParam.getInvoiceHeader());
            //发票税号
            custom.setTaxpayerIdentificationNumber(customAddParam.getTaxpayerIdentificationNumber());
            //税种
            custom.setDutyType(customAddParam.getDutyType());
            //增值税税率
            custom.setVatRate(customAddParam.getVatRate());
            //开户电话
            custom.setBankPhone(customAddParam.getBankPhone());
            //收票邮箱
            custom.setEmail(customAddParam.getEmail());
            //开户行名称
            custom.setBankName(customAddParam.getBankName());

            this.saveOrUpdate(custom);

            return JSONUtil.createObj().set("success", true);
        }catch (Exception e){
            e.printStackTrace();
            log.error(">>> 数据导入异常：", e);
            return JSONUtil.createObj().set("success", false).set("index", i + 1).set("msg", "数据导入异常");
        }
    }

}
