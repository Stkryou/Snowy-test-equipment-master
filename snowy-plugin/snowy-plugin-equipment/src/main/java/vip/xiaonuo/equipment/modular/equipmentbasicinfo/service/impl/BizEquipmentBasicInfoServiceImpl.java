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
package vip.xiaonuo.equipment.modular.equipmentbasicinfo.service.impl;

import cn.afterturn.easypoi.cache.manager.POICacheManager;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.IoUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.alibaba.excel.EasyExcel;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.google.zxing.WriterException;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.common.util.CommonDownloadUtil;
import vip.xiaonuo.common.util.CommonQrcodeUtil;
import vip.xiaonuo.common.util.CommonResponseUtil;
import vip.xiaonuo.equipment.modular.equipmentcategory.entity.BizEquipmentCategory;
import vip.xiaonuo.equipment.modular.equipmentcategory.param.BizEquipmentImportParam;
import vip.xiaonuo.equipment.modular.equipmentcategory.service.BizEquipmentCategoryService;
import vip.xiaonuo.equipment.modular.equipmentparameter.entity.BizEquipmentParameter;
import vip.xiaonuo.equipment.modular.equipmentparameter.service.BizEquipmentParameterService;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.entity.BizEquipmentPatrolInspectionPoint;
import vip.xiaonuo.equipment.modular.equipmentpatrolinspectionpoint.service.BizEquipmentPatrolInspectionPointService;
import vip.xiaonuo.equipment.modular.equipmentrelation.enums.BizEquipmentRelationCategoryEnum;
import vip.xiaonuo.equipment.modular.equipmentrelation.service.BizEquipmentRelationService;
import vip.xiaonuo.equipment.modular.equipmentstaff.service.BizEquipmentStaffService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.entity.BizEquipmentBasicInfo;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.mapper.BizEquipmentBasicInfoMapper;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.param.BizEquipmentBasicInfoAddParam;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.param.BizEquipmentBasicInfoEditParam;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.param.BizEquipmentBasicInfoIdParam;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.param.BizEquipmentBasicInfoPageParam;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.service.BizEquipmentBasicInfoService;
import vip.xiaonuo.ten.api.TenApi;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;

/**
 * 设备信息Service接口实现类
 *
 * @author wsx
 * @date 2024/12/27 14:12
 **/
@Service
public class BizEquipmentBasicInfoServiceImpl extends ServiceImpl<BizEquipmentBasicInfoMapper, BizEquipmentBasicInfo> implements BizEquipmentBasicInfoService {

    @Resource
    private BizEquipmentParameterService equipmentEquipmentParameterService;

    @Resource
    private BizEquipmentStaffService equipmentEquipmentStaffService;

    @Resource
    private BizEquipmentRelationService equipmentEquipmentRelationService;

    @Autowired
    private IService<BizEquipmentCategory> iService;

    @Resource
    private BizEquipmentCategoryService bizEquipmentCategoryService;

    @Autowired
    private TenApi tenApi;

    @Autowired
    private BizEquipmentPatrolInspectionPointService pointService;

    @Override
    public Page<BizEquipmentBasicInfo> page(BizEquipmentBasicInfoPageParam equipmentEquipmentBasicInfoPageParam) {
        QueryWrapper<BizEquipmentBasicInfo> queryWrapper = new QueryWrapper<BizEquipmentBasicInfo>().checkSqlInjection();
        //排序
        if (ObjectUtil.isAllNotEmpty(equipmentEquipmentBasicInfoPageParam.getSortField(), equipmentEquipmentBasicInfoPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(equipmentEquipmentBasicInfoPageParam.getSortOrder());
            queryWrapper.orderBy(true, equipmentEquipmentBasicInfoPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()), StrUtil.toUnderlineCase(equipmentEquipmentBasicInfoPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizEquipmentBasicInfo::getId);
        }
        //排序 end
        //search
        if (ObjectUtil.isNotEmpty(equipmentEquipmentBasicInfoPageParam.getEquipmentName())) {
            queryWrapper.lambda().like(BizEquipmentBasicInfo::getEquipmentName, equipmentEquipmentBasicInfoPageParam.getEquipmentName());
        }
        if (ObjectUtil.isNotEmpty(equipmentEquipmentBasicInfoPageParam.getEquipmentNumber())) {
            queryWrapper.lambda().like(BizEquipmentBasicInfo::getEquipmentNumber, equipmentEquipmentBasicInfoPageParam.getEquipmentNumber());
        }
        if (ObjectUtil.isNotEmpty(equipmentEquipmentBasicInfoPageParam.getEquipmentCategoryId())) {
            queryWrapper.lambda().eq(BizEquipmentBasicInfo::getEquipmentCategoryId, equipmentEquipmentBasicInfoPageParam.getEquipmentCategoryId());
        }
        if (ObjectUtil.isNotEmpty(equipmentEquipmentBasicInfoPageParam.getStatus())) {
            queryWrapper.lambda().eq(BizEquipmentBasicInfo::getStatus, equipmentEquipmentBasicInfoPageParam.getStatus());
        }
        if (ObjectUtil.isNotEmpty(equipmentEquipmentBasicInfoPageParam.getPointId())) {
            List<String> equipmentInfoIdList = equipmentEquipmentRelationService.getRelationTargetIdListByObjectIdAndCategory(equipmentEquipmentBasicInfoPageParam.getPointId(), BizEquipmentRelationCategoryEnum.POINT_TO_EQUIPMENT.getValue());
            queryWrapper.lambda().in(BizEquipmentBasicInfo::getId, equipmentInfoIdList);
        }
        //search end
        Page<BizEquipmentBasicInfo> page = this.page(new Page<>(
                equipmentEquipmentBasicInfoPageParam.getCurrent(), // 当前页
                equipmentEquipmentBasicInfoPageParam.getSize()    // 每页条数（前端传入的 size）
        ), queryWrapper);

        page.getRecords().forEach(item -> {
            //设备二维码
            try {
                //减少传输数据
                JSONObject jsObject = new JSONObject();
                jsObject.set("id", item.getId());
                jsObject.set("equipmentNumber", item.getEquipmentNumber());
                jsObject.set("equipmentName", item.getEquipmentName());
                jsObject.set("equipmentCategoryId", item.getEquipmentCategoryId());
                jsObject.set("equipmentBillCode", item.getEquipmentBillCode());

                BizEquipmentCategory category = bizEquipmentCategoryService.getById(jsObject.getStr("equipmentCategoryId"));
                jsObject.set("equipmentCategoryName", category.getCategoryName());
                item.setEquipmentQrCode(CommonQrcodeUtil.generateQRCodeBase64(jsObject, 200, 200));
            } catch (IOException e) {
                e.printStackTrace();
            } catch (WriterException e) {
                e.printStackTrace();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        return page;

    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizEquipmentBasicInfoAddParam equipmentEquipmentBasicInfoAddParam) {
        BizEquipmentBasicInfo equipmentEquipmentBasicInfo = BeanUtil.toBean(equipmentEquipmentBasicInfoAddParam, BizEquipmentBasicInfo.class);
        equipmentEquipmentBasicInfo.setEquipmentNumber(this.getBaseMapper().getNewEquipmentNumber());
        this.save(equipmentEquipmentBasicInfo);
        if (CollUtil.isNotEmpty(equipmentEquipmentBasicInfoAddParam.getBizEquipmentParameterList())) {
            List<BizEquipmentParameter> equipmentEquipmentParameterList = equipmentEquipmentBasicInfoAddParam.getBizEquipmentParameterList();
            for (BizEquipmentParameter equipmentEquipmentParameter : equipmentEquipmentParameterList) {
                equipmentEquipmentParameter.setEquipmentInfoId(equipmentEquipmentBasicInfo.getId());
            }
            equipmentEquipmentParameterService.saveBatch(equipmentEquipmentParameterList);
        }
        //        if (CollUtil.isNotEmpty(equipmentEquipmentBasicInfoAddParam.getBizEquipmentStaffList())){
        //            List<BizEquipmentStaff> equipmentEquipmentStaffList = equipmentEquipmentBasicInfoAddParam.getBizEquipmentStaffList();
        //            equipmentEquipmentStaffList.forEach(equipmentEquipmentStaff -> {
        //                equipmentEquipmentStaff.setEquipmentInfoId(equipmentEquipmentBasicInfo.getId());
        //            });
        //            equipmentEquipmentStaffService.saveBatch(equipmentEquipmentStaffList);
        //        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizEquipmentBasicInfoEditParam equipmentEquipmentBasicInfoEditParam) {
        BizEquipmentBasicInfo equipmentEquipmentBasicInfo = this.queryEntity(equipmentEquipmentBasicInfoEditParam.getId());
        BeanUtil.copyProperties(equipmentEquipmentBasicInfoEditParam, equipmentEquipmentBasicInfo);
        this.updateById(equipmentEquipmentBasicInfo);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizEquipmentBasicInfoIdParam> equipmentEquipmentBasicInfoIdParamList) {
        List<String> relationObjectIdListByTargetIdListAndCategory = equipmentEquipmentRelationService.getRelationObjectIdListByTargetIdListAndCategory(CollStreamUtil.toList(equipmentEquipmentBasicInfoIdParamList, BizEquipmentBasicInfoIdParam::getId), BizEquipmentRelationCategoryEnum.STAFF_TO_EQUIPMENT.getValue());
        if (CollUtil.isNotEmpty(relationObjectIdListByTargetIdListAndCategory)) {
            throw new CommonException("设备信息存在关联人员，无法删除");
        }
        // 执行删除
        List<String> ids = CollStreamUtil.toList(equipmentEquipmentBasicInfoIdParamList, BizEquipmentBasicInfoIdParam::getId);
        this.getBaseMapper().deleteBatchIdList(ids);
        //        this.removeByIds(CollStreamUtil.toList(equipmentEquipmentBasicInfoIdParamList, BizEquipmentBasicInfoIdParam::getId));
    }

    @Override
    public BizEquipmentBasicInfo detail(BizEquipmentBasicInfoIdParam equipmentEquipmentBasicInfoIdParam) {
        return this.queryEntity(equipmentEquipmentBasicInfoIdParam.getId());
    }

    @Override
    public BizEquipmentBasicInfo queryEntity(String id) {
        BizEquipmentBasicInfo equipmentEquipmentBasicInfo = this.getById(id);
        if (ObjectUtil.isEmpty(equipmentEquipmentBasicInfo)) {
            throw new CommonException("设备信息不存在，id值为：{}", id);
        }
        return equipmentEquipmentBasicInfo;
    }

    @Override
    public List<BizEquipmentBasicInfo> getEquipmentBasicInfoVOList(List<String> ids) {
        QueryWrapper<BizEquipmentBasicInfo> equipmentBasicInfoVOQueryWrapper = new QueryWrapper<>();
        equipmentBasicInfoVOQueryWrapper.lambda().in(BizEquipmentBasicInfo::getId, ids);
        equipmentBasicInfoVOQueryWrapper.lambda().select(BizEquipmentBasicInfo::getId, BizEquipmentBasicInfo::getEquipmentName);
        equipmentBasicInfoVOQueryWrapper.lambda().select(BizEquipmentBasicInfo::getEquipmentNumber, BizEquipmentBasicInfo::getEquipmentNumber);
        equipmentBasicInfoVOQueryWrapper.lambda().select(BizEquipmentBasicInfo::getEquipmentName, BizEquipmentBasicInfo::getEquipmentName);
        return this.list(equipmentBasicInfoVOQueryWrapper);
    }

    @Override
    public HashMap<String, String> getEquipmentIdNameMap() {
        List<BizEquipmentBasicInfo> bizEquipmentBasicInfos = this.list();
        HashMap<String, String> equipmentIdNameMap = new HashMap<>();
        if (CollUtil.isNotEmpty(bizEquipmentBasicInfos)) {
            for (BizEquipmentBasicInfo bizEquipmentBasicInfo : bizEquipmentBasicInfos) {
                equipmentIdNameMap.put(bizEquipmentBasicInfo.getId(), bizEquipmentBasicInfo.getEquipmentName());
            }
            return equipmentIdNameMap;
        }
        return equipmentIdNameMap;
    }

    @Override
    public void downloadImportEquipmentTemplate(HttpServletResponse response) throws IOException {
        try {
            InputStream inputStream = POICacheManager.getFile("equipmentImportTemplate.xlsx");
            byte[] bytes = IoUtil.readBytes(inputStream);
            CommonDownloadUtil.download("设备台账导入模板.xlsx", bytes, response);
        } catch (Exception e) {
            log.error(">>> 下载设备台账导入模板失败：", e);
            CommonResponseUtil.renderError(response, "下载设备台账导入模板失败");
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public JSONObject importEquipment(MultipartFile file) {
        int successCount = 0;
        int errorCount = 0;
        File tempFile = null;
        try {
            JSONArray errorDetail = JSONUtil.createArray();
            // 创建临时文件
            tempFile = FileUtil.writeBytes(file.getBytes(), FileUtil.file(FileUtil.getTmpDir() + FileUtil.FILE_SEPARATOR + "equipmentImportTemplate.xlsx"));
            // 读取excel
            List<BizEquipmentImportParam> bizEquipmentImportParamList = EasyExcel.read(tempFile).head(BizEquipmentImportParam.class).sheet().headRowNumber(2).doReadSync();
            for (int i = 0; i < bizEquipmentImportParamList.size(); i++) {
                JSONObject jsonObject = this.doImport(bizEquipmentImportParamList.get(i), i);
                if (jsonObject.getBool("success")) {
                    successCount += 1;
                } else {
                    errorCount += 1;
                    errorDetail.add(jsonObject);
                }
            }
            return JSONUtil.createObj().set("totalCount", bizEquipmentImportParamList.size()).set("successCount", successCount).set("errorCount", errorCount).set("errorDetail", errorDetail);
        } catch (Exception e) {
            log.error(">>> 设备台账导入失败：", e);
            throw new CommonException("设备台账导入失败");
        } finally {
            FileUtil.del(tempFile);
        }
    }

    private JSONObject doImport(BizEquipmentImportParam bizEquipmentImportParam, int i) {

        String equipmentName = bizEquipmentImportParam.getEquipmentName();
        String equipmentCategoryName = bizEquipmentImportParam.getEquipmentCategoryName();
        String ascription = bizEquipmentImportParam.getAscription();
        String billCode = bizEquipmentImportParam.getEquipmentBillCode();

        // 校验必填参数
        if (ObjectUtil.hasEmpty(equipmentName, equipmentCategoryName, ascription)) {
            return JSONUtil.createObj().set("index", i + 1).set("success", false).set("msg", "必填字段存在空值");
        } else {
            try {

                BizEquipmentBasicInfo bizEquipmentBasicInfo = new BizEquipmentBasicInfo();

                //设备编号
                bizEquipmentBasicInfo.setEquipmentNumber(this.getBaseMapper().getNewEquipmentNumber());
                //设备名称
                bizEquipmentBasicInfo.setEquipmentName(equipmentName);
                //设备条码
                bizEquipmentBasicInfo.setEquipmentBillCode(billCode);
                //归属部门
                bizEquipmentBasicInfo.setAscription(ascription);
                // 查询设备分类
                LambdaQueryWrapper<BizEquipmentCategory> queryWrapper = new LambdaQueryWrapper<>();
                queryWrapper.eq(BizEquipmentCategory::getCategoryName, equipmentCategoryName);
                BizEquipmentCategory category = iService.getOne(queryWrapper);

                if (category != null) {
                    bizEquipmentBasicInfo.setEquipmentCategoryId(category.getId());
                } else {
                    /**
                     * 设备分类名称增加
                     */
                    bizEquipmentCategoryService.importExcelCategory(bizEquipmentImportParam);
                }
                //设备规格
                bizEquipmentBasicInfo.setEquipmentSpecification(bizEquipmentImportParam.getEquipmentSpecification());
                //设备状态
                bizEquipmentBasicInfo.setStatus(bizEquipmentImportParam.getStatus());
                //责任人
                bizEquipmentBasicInfo.setEquipmentLaibel(bizEquipmentImportParam.getEquipmentLaibel());
                //责任部门
                bizEquipmentBasicInfo.setEquipmentLaibelDept(bizEquipmentImportParam.getEquipmentLaibelDept());
                //设备供应商
                bizEquipmentBasicInfo.setEquipmentSupplier(bizEquipmentImportParam.getEquipmentSupplier());
                //设备制造商
                bizEquipmentBasicInfo.setEquipmentManufacturer(bizEquipmentImportParam.getEquipmentManufacturer());
                //位置
                //                bizEquipmentBasicInfo.setPosition(bizEquipmentImportParam.getPosition());
                //启用时间
                bizEquipmentBasicInfo.setEnableTime(bizEquipmentImportParam.getEnableTime());
                //使用年限
                bizEquipmentBasicInfo.setUsefulLife(bizEquipmentImportParam.getUsefulLife());
                //购买时间
                bizEquipmentBasicInfo.setBuyTime(bizEquipmentImportParam.getBuyTime());
                //出厂时间
                bizEquipmentBasicInfo.setOutFactoryTime(bizEquipmentImportParam.getOutFactoryTime());
                //管理等级
                bizEquipmentBasicInfo.setManagementLevel(bizEquipmentImportParam.getManagementLevel());
                //备注
                bizEquipmentBasicInfo.setEquipmentRemark(bizEquipmentImportParam.getEquipmentRemark());

                // 保存或更新
                this.saveOrUpdate(bizEquipmentBasicInfo);

                // 返回成功
                return JSONUtil.createObj().set("success", true);
            } catch (Exception e) {
                log.error(">>> 数据导入异常：", e);
                return JSONUtil.createObj().set("success", false).set("index", i + 1).set("msg", "数据导入异常");
            }
        }
    }

    @Override
    public BizEquipmentBasicInfo getEquipmentByBillCode(String billCode, String doMain) {
        try {
            if (ObjectUtil.isEmpty(doMain)) {
                tenApi.put("1899294321018982401");
            } else {
                String tenId = tenApi.getTenIdByDoMain(doMain);
                tenApi.put(tenId);
            }

            LambdaQueryWrapper<BizEquipmentBasicInfo> queryWarpper = new LambdaQueryWrapper<BizEquipmentBasicInfo>();
            queryWarpper.eq(BizEquipmentBasicInfo::getEquipmentBillCode, billCode);
            BizEquipmentBasicInfo equipmentBasicInfo = this.getOne(queryWarpper);

            // 根据 equipmentCategoryId 查询并设置 equipmentCategoryName
            if (equipmentBasicInfo != null && ObjectUtil.isNotEmpty(equipmentBasicInfo.getEquipmentCategoryId())) {
                BizEquipmentCategory category = bizEquipmentCategoryService.getById(equipmentBasicInfo.getEquipmentCategoryId());
                if (category != null) {
                    equipmentBasicInfo.setEquipmentCategoryName(category.getCategoryName());
                }
            }

            return equipmentBasicInfo;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("外部访问失败");
        } finally {
            tenApi.remove();
        }
    }

    @Override
    public void pushEquipmentData(BizEquipmentBasicInfo equipmentBasicInfo) {
        // 先查询是否已存在相同ID的记录
        BizEquipmentBasicInfo existing = this.queryEntity(equipmentBasicInfo.getId());

        if (existing != null) {
            // 更新操作：将新数据合并到已有对象
            BeanUtils.copyProperties(equipmentBasicInfo, existing); // 使用Spring工具类拷贝属性
            this.updateById(existing); // 或 saveOrUpdate(existing)
        } else {
            // 插入操作
            this.save(equipmentBasicInfo);
        }
    }

}
