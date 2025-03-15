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
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.common.util.CommonDownloadUtil;
import vip.xiaonuo.common.util.CommonResponseUtil;
import vip.xiaonuo.equipment.modular.equipmentcategory.param.BizEquipmentImportParam;
import vip.xiaonuo.equipment.modular.equipmentparameter.entity.BizEquipmentParameter;
import vip.xiaonuo.equipment.modular.equipmentparameter.service.BizEquipmentParameterService;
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

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;

/**
 * 设备信息Service接口实现类
 *
 * @author wsx
 * @date  2024/12/27 14:12
 **/
@Service
public class BizEquipmentBasicInfoServiceImpl extends ServiceImpl<BizEquipmentBasicInfoMapper, BizEquipmentBasicInfo> implements BizEquipmentBasicInfoService {

    @Resource
    private BizEquipmentParameterService equipmentEquipmentParameterService;

    @Resource
    private BizEquipmentStaffService equipmentEquipmentStaffService;

    @Resource
    private BizEquipmentRelationService equipmentEquipmentRelationService;

    @Override
    public Page<BizEquipmentBasicInfo> page(BizEquipmentBasicInfoPageParam equipmentEquipmentBasicInfoPageParam) {
        QueryWrapper<BizEquipmentBasicInfo> queryWrapper = new QueryWrapper<BizEquipmentBasicInfo>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(equipmentEquipmentBasicInfoPageParam.getSortField(), equipmentEquipmentBasicInfoPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(equipmentEquipmentBasicInfoPageParam.getSortOrder());
            queryWrapper.orderBy(true, equipmentEquipmentBasicInfoPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(equipmentEquipmentBasicInfoPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizEquipmentBasicInfo::getId);
        }
        if (ObjectUtil.isNotEmpty(equipmentEquipmentBasicInfoPageParam.getPointId())){
            List<String> equipmentInfoIdList = equipmentEquipmentRelationService.getRelationTargetIdListByObjectIdAndCategory(equipmentEquipmentBasicInfoPageParam.getPointId(), BizEquipmentRelationCategoryEnum.POINT_TO_EQUIPMENT.getValue());
            queryWrapper.lambda().in(BizEquipmentBasicInfo::getId,equipmentInfoIdList);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizEquipmentBasicInfoAddParam equipmentEquipmentBasicInfoAddParam) {
        BizEquipmentBasicInfo equipmentEquipmentBasicInfo = BeanUtil.toBean(equipmentEquipmentBasicInfoAddParam, BizEquipmentBasicInfo.class);
        equipmentEquipmentBasicInfo.setEquipmentNumber(this.getBaseMapper().getNewEquipmentNumber());
        this.save(equipmentEquipmentBasicInfo);
        if (CollUtil.isNotEmpty(equipmentEquipmentBasicInfoAddParam.getBizEquipmentParameterList())){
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
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(equipmentEquipmentBasicInfoIdParamList, BizEquipmentBasicInfoIdParam::getId));
    }

    @Override
    public BizEquipmentBasicInfo detail(BizEquipmentBasicInfoIdParam equipmentEquipmentBasicInfoIdParam) {
        return this.queryEntity(equipmentEquipmentBasicInfoIdParam.getId());
    }

    @Override
    public BizEquipmentBasicInfo queryEntity(String id) {
        BizEquipmentBasicInfo equipmentEquipmentBasicInfo = this.getById(id);
        if(ObjectUtil.isEmpty(equipmentEquipmentBasicInfo)) {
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
        if (CollUtil.isNotEmpty(bizEquipmentBasicInfos)){
            for (BizEquipmentBasicInfo bizEquipmentBasicInfo : bizEquipmentBasicInfos) {
                equipmentIdNameMap.put(bizEquipmentBasicInfo.getId(),bizEquipmentBasicInfo.getEquipmentName());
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
            List<BizEquipmentBasicInfo> allEquipmentList = this.list();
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

    private JSONObject doImport(List<BizEquipmentBasicInfo> allEquipmentList, BizEquipmentImportParam bizEquipmentImportParam, int i) {
        String equipmentName = bizEquipmentImportParam.getEquipment_name();
        // 校验必填参数
        if(ObjectUtil.hasEmpty(equipmentName)) {
            return JSONUtil.createObj().set("index", i + 1).set("success", false).set("msg", "必填字段存在空值");
        } else {
            try {

                BizEquipmentBasicInfo bizEquipmentBasicInfo = new BizEquipmentBasicInfo();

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
                this.saveOrUpdate(bizEquipmentBasicInfo);

                // 返回成功
                return JSONUtil.createObj().set("success", true);
            } catch (Exception e) {
                log.error(">>> 数据导入异常：", e);
                return JSONUtil.createObj().set("success", false).set("index", i + 1).set("msg", "数据导入异常");
            }
        }
    }

}
