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
package vip.xiaonuo.equipment.modular.equipmentcategory.service.impl;

import cn.afterturn.easypoi.cache.manager.POICacheManager;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.IoUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.alibaba.excel.EasyExcel;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.listener.CommonDataChangeEventCenter;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.common.util.CommonAvatarUtil;
import vip.xiaonuo.common.util.CommonCryptogramUtil;
import vip.xiaonuo.common.util.CommonDownloadUtil;
import vip.xiaonuo.common.util.CommonResponseUtil;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.entity.BizEquipmentBasicInfo;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.service.BizEquipmentBasicInfoService;
import vip.xiaonuo.equipment.modular.equipmentcategory.entity.BizEquipmentCategory;
import vip.xiaonuo.equipment.modular.equipmentcategory.mapper.BizEquipmentCategoryMapper;
import vip.xiaonuo.equipment.modular.equipmentcategory.param.*;
import vip.xiaonuo.equipment.modular.equipmentcategory.service.BizEquipmentCategoryService;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/**
 * 设备分类Service接口实现类
 *
 * @author wsx
 * @date  2024/12/27 14:13
 **/
@Service
public class BizEquipmentCategoryServiceImpl extends ServiceImpl<BizEquipmentCategoryMapper, BizEquipmentCategory> implements BizEquipmentCategoryService {

    @Resource
    private BizEquipmentBasicInfoService bizEquipmentBasicInfoService;

    @Override
    public Page<BizEquipmentCategory> page(BizEquipmentCategoryPageParam equipmentEquipmentCategoryPageParam) {
        QueryWrapper<BizEquipmentCategory> queryWrapper = new QueryWrapper<BizEquipmentCategory>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(equipmentEquipmentCategoryPageParam.getSortField(), equipmentEquipmentCategoryPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(equipmentEquipmentCategoryPageParam.getSortOrder());
            queryWrapper.orderBy(true, equipmentEquipmentCategoryPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(equipmentEquipmentCategoryPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizEquipmentCategory::getSortCode);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizEquipmentCategoryAddParam equipmentEquipmentCategoryAddParam) {
        BizEquipmentCategory equipmentEquipmentCategory = BeanUtil.toBean(equipmentEquipmentCategoryAddParam, BizEquipmentCategory.class);
        this.save(equipmentEquipmentCategory);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizEquipmentCategoryEditParam equipmentEquipmentCategoryEditParam) {
        BizEquipmentCategory equipmentEquipmentCategory = this.queryEntity(equipmentEquipmentCategoryEditParam.getId());
        BeanUtil.copyProperties(equipmentEquipmentCategoryEditParam, equipmentEquipmentCategory);
        this.updateById(equipmentEquipmentCategory);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizEquipmentCategoryIdParam> equipmentEquipmentCategoryIdParamList) {
        checkDelete(equipmentEquipmentCategoryIdParamList);
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(equipmentEquipmentCategoryIdParamList, BizEquipmentCategoryIdParam::getId));
    }

    @Override
    public BizEquipmentCategory detail(BizEquipmentCategoryIdParam equipmentEquipmentCategoryIdParam) {
        return this.queryEntity(equipmentEquipmentCategoryIdParam.getId());
    }

    @Override
    public BizEquipmentCategory queryEntity(String id) {
        BizEquipmentCategory equipmentEquipmentCategory = this.getById(id);
        if(ObjectUtil.isEmpty(equipmentEquipmentCategory)) {
            throw new CommonException("设备分类不存在，id值为：{}", id);
        }
        return equipmentEquipmentCategory;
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
        try {
            int successCount = 0;
            int errorCount = 0;
            JSONArray errorDetail = JSONUtil.createArray();
            // 创建临时文件
            File tempFile = FileUtil.writeBytes(file.getBytes(), FileUtil.file(FileUtil.getTmpDir() +
                    FileUtil.FILE_SEPARATOR + "equipmentImportTemplate.xlsx"));
            // 读取excel
            List<BizEquipmentImportParam> bizEquipmentImportParamList =  EasyExcel.read(tempFile).head(BizEquipmentImportParam.class).sheet()
                    .headRowNumber(2).doReadSync();
            List<BizEquipmentCategory> allEquipmentList = this.list();
            for (int i = 0; i < bizEquipmentImportParamList.size(); i++) {
                JSONObject jsonObject = this.doImport(allEquipmentList, bizEquipmentImportParamList.get(i), i);
                if(jsonObject.getBool("success")) {
                    successCount += 1;
                } else {
                    errorCount += 1;
                    errorDetail.add(jsonObject);
                }
            }
            return JSONUtil.createObj()
                    .set("totalCount", bizEquipmentImportParamList.size())
                    .set("successCount", successCount)
                    .set("errorCount", errorCount)
                    .set("errorDetail", errorDetail);
        } catch (Exception e) {
            log.error(">>> 设备台账导入失败：", e);
            throw new CommonException("设备台账导入失败");
        }
    }

    private JSONObject doImport(List<BizEquipmentCategory> allEquipmentList, BizEquipmentImportParam bizEquipmentImportParam, int i) {
        String equipmentName = bizEquipmentImportParam.getEquipment_name();
        String equipmentNumber = bizEquipmentImportParam.getEquipment_number();
        // 校验必填参数
        if(ObjectUtil.hasEmpty(equipmentName, equipmentNumber)) {
            return JSONUtil.createObj().set("index", i + 1).set("success", false).set("msg", "必填字段存在空值");
        } else {
            try {
                // 设备名称
                String orgName = CollectionUtil.getLast(StrUtil.split(equipmentName, StrUtil.DASHED));
                // 设别编码
                String positionName = CollectionUtil.getLast(StrUtil.split(equipmentNumber, StrUtil.DASHED));

                BizEquipmentCategory bizEquipmentCategory = new BizEquipmentCategory();
//
//                // 查找账号对应索引
//                int index = CollStreamUtil.toList(allEquipmentList, BizEquipmentImportParam::getEquipment_name).indexOf(account);
//                SysUser sysUser = new SysUser();
//                boolean isAdd = false;
//                if(index == -1) {
//                    isAdd = true;
//                } else {
//                    sysUser = allUserList.get(index);
//                }
//
//                // 获取手机号和邮箱
//                String phone = sysUserImportParam.getPhone();
//                String email = sysUserImportParam.getEmail();
//
//                // 判断手机号是否跟系统现有的重复
//                if(ObjectUtil.isNotEmpty(phone)) {
//                    if(isAdd) {
//                        boolean repeatPhone = allUserList.stream().anyMatch(tempSysUser -> ObjectUtil
//                                .isNotEmpty(tempSysUser.getPhone()) && tempSysUser.getPhone().equals(phone));
//                        if(repeatPhone) {
//                            // 新增用户手机号重复则不导入该手机号
//                            sysUserImportParam.setPhone(null);
//                        }
//                    } else {
//                        String finalExistUserId = sysUser.getId();
//                        boolean repeatPhone = allUserList.stream().anyMatch(tempSysUser -> ObjectUtil
//                                .isNotEmpty(tempSysUser.getPhone()) && tempSysUser.getPhone()
//                                .equals(phone) && !tempSysUser.getId().equals(finalExistUserId));
//                        if(repeatPhone) {
//                            // 更新用户手机号重复则使用原手机号
//                            sysUser.setPhone(sysUser.getPhone());
//                        }
//                    }
//                }
//                // 判断邮箱是否跟系统现有的重复
//                if(ObjectUtil.isNotEmpty(email)) {
//                    if(isAdd) {
//                        boolean repeatEmail = allUserList.stream().anyMatch(tempSysUser -> ObjectUtil
//                                .isNotEmpty(tempSysUser.getEmail()) && tempSysUser.getEmail().equals(email));
//                        if(repeatEmail) {
//                            // 新增邮箱重复则不导入该邮箱
//                            sysUserImportParam.setEmail(null);
//                        }
//                    } else {
//                        String finalExistUserId = sysUser.getId();
//                        boolean repeatEmail = allUserList.stream().anyMatch(tempSysUser -> ObjectUtil
//                                .isNotEmpty(tempSysUser.getEmail()) && tempSysUser.getEmail()
//                                .equals(email) && !tempSysUser.getId().equals(finalExistUserId));
//                        if(repeatEmail) {
//                            // 更新用户手机号重复则使用原邮箱
//                            sysUser.setEmail(sysUser.getEmail());
//                        }
//                    }
//                }
                // 拷贝属性
//                BeanUtil.copyProperties(sysUserImportParam, sysUser);
//
//                // 设置机构id和职位id
//                sysUser.setOrgId(orgId);
//                sysUser.setPositionId(positionId);
//
//                // 设置机构名称和职位名称（暂时无作用）
//                sysUser.setOrgName(orgName);
//                sysUser.setPositionName(positionName);
//
//                // 发布事件
//                if(isAdd) {
//                    // 设置id
//                    sysUser.setId(IdWorker.getIdStr());
//                    // 设置默认头像
//                    sysUser.setAvatar(CommonAvatarUtil.generateImg(sysUser.getName()));
//                    // 设置默认密码
//                    sysUser.setPassword(CommonCryptogramUtil.doHashValue(devConfigApi.getValueByKey(SNOWY_SYS_DEFAULT_PASSWORD_KEY)));
//                    // 设置排序码
//                    sysUser.setSortCode(99);
//                    // 设置状态
//                    sysUser.setUserStatus(SysUserStatusEnum.ENABLE.getValue());
//                    // 发布增加事件
//                    CommonDataChangeEventCenter.doAddWithData(SysDataTypeEnum.USER.getValue(), JSONUtil.createArray().put(sysUser));
//                    // 更新全部用户
//                    allUserList.add(sysUser);
//                } else {
//                    // 发布更新事件
//                    CommonDataChangeEventCenter.doUpdateWithData(SysDataTypeEnum.USER.getValue(), JSONUtil.createArray().put(sysUser));
//                    // 删除指定索引元素
//                    allUserList.remove(index);
//                    // 插入指定索引元素
//                    allUserList.add(index, sysUser);
//                }

                // 保存或更新
                this.saveOrUpdate(bizEquipmentCategory);

                // 返回成功
                return JSONUtil.createObj().set("success", true);
            } catch (Exception e) {
                log.error(">>> 数据导入异常：", e);
                return JSONUtil.createObj().set("success", false).set("index", i + 1).set("msg", "数据导入异常");
            }
        }
    }

    void checkDelete(List<BizEquipmentCategoryIdParam> equipmentEquipmentCategoryIdParamList){
        QueryWrapper<BizEquipmentBasicInfo> bizEquipmentBasicInfoQueryWrapper = new QueryWrapper<>();
        bizEquipmentBasicInfoQueryWrapper.lambda().in(BizEquipmentBasicInfo::getEquipmentCategoryId, CollStreamUtil.toList(equipmentEquipmentCategoryIdParamList, BizEquipmentCategoryIdParam::getId));
        if(bizEquipmentBasicInfoService.count(bizEquipmentBasicInfoQueryWrapper) > 0){
            throw new CommonException("设备分类下存在设备，请先删除设备");
        }
    }
}
