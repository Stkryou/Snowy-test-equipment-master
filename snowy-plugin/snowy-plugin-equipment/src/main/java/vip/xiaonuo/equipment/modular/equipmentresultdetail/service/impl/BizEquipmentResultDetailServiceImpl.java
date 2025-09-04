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
package vip.xiaonuo.equipment.modular.equipmentresultdetail.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.auth.core.pojo.SaBaseLoginUser;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.entity.BizEquipmentInspectionTask;
import vip.xiaonuo.equipment.modular.equipmentinspectiontask.service.BizEquipmentInspectionTaskService;
import vip.xiaonuo.equipment.modular.equipmentrectificationregister.entity.BizEquipmentRectificationRegister;
import vip.xiaonuo.equipment.modular.equipmentrectificationregister.service.BizEquipmentRectificationRegisterService;
import vip.xiaonuo.equipment.modular.equipmentrelation.entity.BizEquipmentRelation;
import vip.xiaonuo.equipment.modular.equipmentrelation.service.BizEquipmentRelationService;
import vip.xiaonuo.equipment.modular.equipmentresult.entity.BizEquipmentResult;
import vip.xiaonuo.equipment.modular.equipmentresult.service.BizEquipmentResultService;
import vip.xiaonuo.equipment.modular.equipmentresultdetail.entity.BizEquipmentResultDetail;
import vip.xiaonuo.equipment.modular.equipmentresultdetail.mapper.BizEquipmentResultDetailMapper;
import vip.xiaonuo.equipment.modular.equipmentresultdetail.param.*;
import vip.xiaonuo.equipment.modular.equipmentresultdetail.service.BizEquipmentResultDetailService;
import vip.xiaonuo.equipment.modular.equipmentspotinspectiontask.entity.EquipmentSpotInspectionTask;
import vip.xiaonuo.equipment.modular.equipmentspotinspectiontask.service.EquipmentSpotInspectionTaskService;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * 检查结果详情Service接口实现类
 *
 * @author wsx
 * @date  2024/12/28 13:53
 **/
@Service
public class BizEquipmentResultDetailServiceImpl extends ServiceImpl<BizEquipmentResultDetailMapper, BizEquipmentResultDetail> implements BizEquipmentResultDetailService {

    @Resource
    private BizEquipmentResultService bizEquipmentResultService;

    @Resource
    private BizEquipmentInspectionTaskService bizEquipmentInspectionTaskService;

    @Resource
    private EquipmentSpotInspectionTaskService equipmentSpotInspectionTaskService;

    @Resource
    private BizEquipmentRelationService bizEquipmentRelationService;

    @Resource
    private BizEquipmentRectificationRegisterService bizEquipmentRectificationRegisterService;

    @Override
    public Page<BizEquipmentResultDetail> page(BizEquipmentResultDetailPageParam equipmentEquipmentResultDetailPageParam) {
        QueryWrapper<BizEquipmentResultDetail> queryWrapper = new QueryWrapper<BizEquipmentResultDetail>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(equipmentEquipmentResultDetailPageParam.getSortField(), equipmentEquipmentResultDetailPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(equipmentEquipmentResultDetailPageParam.getSortOrder());
            queryWrapper.orderBy(true, equipmentEquipmentResultDetailPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(equipmentEquipmentResultDetailPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizEquipmentResultDetail::getId);
        }
        if (ObjectUtil.isNotEmpty(equipmentEquipmentResultDetailPageParam.getResultId())){
            queryWrapper.lambda().eq(BizEquipmentResultDetail::getResultId, equipmentEquipmentResultDetailPageParam.getResultId());
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizEquipmentResultDetailAddParam equipmentEquipmentResultDetailAddParam) {
        BizEquipmentResultDetail equipmentEquipmentResultDetail = BeanUtil.toBean(equipmentEquipmentResultDetailAddParam, BizEquipmentResultDetail.class);
        this.save(equipmentEquipmentResultDetail);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizEquipmentResultDetailEditParam equipmentEquipmentResultDetailEditParam) {
        BizEquipmentResultDetail equipmentEquipmentResultDetail = this.queryEntity(equipmentEquipmentResultDetailEditParam.getId());
        BeanUtil.copyProperties(equipmentEquipmentResultDetailEditParam, equipmentEquipmentResultDetail);
        this.updateById(equipmentEquipmentResultDetail);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizEquipmentResultDetailIdParam> equipmentEquipmentResultDetailIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(equipmentEquipmentResultDetailIdParamList, BizEquipmentResultDetailIdParam::getId));
    }

    @Override
    public BizEquipmentResultDetail detail(BizEquipmentResultDetailIdParam equipmentEquipmentResultDetailIdParam) {
        return this.queryEntity(equipmentEquipmentResultDetailIdParam.getId());
    }

    @Override
    public BizEquipmentResultDetail queryEntity(String id) {
        BizEquipmentResultDetail equipmentEquipmentResultDetail = this.getById(id);
        if(ObjectUtil.isEmpty(equipmentEquipmentResultDetail)) {
            throw new CommonException("检查结果详情不存在，id值为：{}", id);
        }
        return equipmentEquipmentResultDetail;
    }

    @Override
    public List<BizEquipmentResultDetail> list(BizEquipmentResultDetailListParam equipmentEquipmentResultDetailListParam) {
        QueryWrapper<BizEquipmentResultDetail> bizEquipmentResultDetailQueryWrapper = new QueryWrapper<>();
        if (ObjectUtil.isNotEmpty(equipmentEquipmentResultDetailListParam.getPointId())){
            bizEquipmentResultDetailQueryWrapper.lambda().eq(BizEquipmentResultDetail::getPointId, equipmentEquipmentResultDetailListParam.getPointId());
        }
        if (ObjectUtil.isNotEmpty(equipmentEquipmentResultDetailListParam.getResultId())){
            bizEquipmentResultDetailQueryWrapper.lambda().eq(BizEquipmentResultDetail::getResultId, equipmentEquipmentResultDetailListParam.getResultId());
        }
        List<BizEquipmentResultDetail> list = this.list(bizEquipmentResultDetailQueryWrapper);
        if (CollUtil.isNotEmpty(list)){
            list.forEach(item -> {
                if (ObjectUtil.isNotEmpty(item.getExtJson())){
                    item.setPhotoList(JSONUtil.toList(JSONUtil.parseArray(item.getExtJson()), String.class));
                }
            });
        }
        return list;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void submit(List<BizEquipmentResultDetailSubmitParam> equipmentResultDetailSubmitParamList) {
        if (CollUtil.isEmpty(equipmentResultDetailSubmitParamList)){
            throw new CommonException("请选择检查结果详情");
        }
        ArrayList<BizEquipmentResultDetail> saveResultDetail = new ArrayList<>();
        ArrayList<BizEquipmentResultDetail> updateResultDetail = new ArrayList<>();
        for (BizEquipmentResultDetailSubmitParam bizEquipmentResultDetailSubmitParam : equipmentResultDetailSubmitParamList) {
            BizEquipmentResultDetail bizEquipmentResultDetail = BeanUtil.toBean(bizEquipmentResultDetailSubmitParam, BizEquipmentResultDetail.class);
            if (ObjectUtil.isEmpty(bizEquipmentResultDetailSubmitParam.getId())){
                bizEquipmentResultDetail.setId(IdUtil.getSnowflakeNextIdStr());
                saveResultDetail.add(bizEquipmentResultDetail);
            }else {
                updateResultDetail.add(bizEquipmentResultDetail);
            }
            if (CollUtil.isNotEmpty(bizEquipmentResultDetailSubmitParam.getResultPhotoList())){
                bizEquipmentResultDetail.setExtJson(JSONUtil.toJsonStr(bizEquipmentResultDetailSubmitParam.getResultPhotoList()));
            }
        }
        BizEquipmentResultDetailSubmitParam bizEquipmentResultDetailSubmitParam = equipmentResultDetailSubmitParamList.get(0);
        if (ObjectUtil.isEmpty(bizEquipmentResultDetailSubmitParam.getResultId())){
            throw new CommonException("请选择检查结果");
        }
        BizEquipmentResult bizEquipmentResult = bizEquipmentResultService.getById(bizEquipmentResultDetailSubmitParam.getResultId());
        BizEquipmentInspectionTask task = bizEquipmentInspectionTaskService.getById(bizEquipmentResult.getTaskId());
        if (ObjectUtil.isEmpty(task)){
            throw new CommonException("任务不存在");
        }
        if (task.getTaskStatus() == 2 ){
            throw new CommonException("任务已完成，无法提交检查结果");
        }
        if (task.getTaskStatus() == 3){
            throw new CommonException("任务已作废，无法提交检查结果");
        }
        long abnormalNum = equipmentResultDetailSubmitParamList.stream()
                .filter(detail -> detail.getPointDetailResult() == 0)
                .count();
        SaBaseLoginUser loginUser = StpLoginUserUtil.getLoginUser();
        bizEquipmentResult.setUserId(loginUser.getId());
        bizEquipmentResult.setInspectionTime(new Date());
        bizEquipmentResult.setPointResult(abnormalNum > 0 ? (int) abnormalNum : 0);
        bizEquipmentResultService.updateById(bizEquipmentResult);
        if (CollUtil.isNotEmpty(saveResultDetail)){
            this.saveBatch(saveResultDetail);
        }
        if (CollUtil.isNotEmpty(updateResultDetail)){
            this.updateBatchById(updateResultDetail);
        }
        ArrayList<BizEquipmentRectificationRegister> bizEquipmentRectificationRegisters = new ArrayList<>();
        for (BizEquipmentResultDetailSubmitParam equipmentResultDetailSubmitParam : equipmentResultDetailSubmitParamList) {
            if (ObjectUtil.isNotEmpty(equipmentResultDetailSubmitParam.getPointDetailResult())){
                if (equipmentResultDetailSubmitParam.getPointDetailResult() == 0){
                    BizEquipmentRectificationRegister bizEquipmentRectificationRegister = new BizEquipmentRectificationRegister();
                    bizEquipmentRectificationRegister.setTitle(bizEquipmentResultDetailSubmitParam.getPointDetailName());
                    bizEquipmentRectificationRegister.setRectificationStatus(0);
//                    bizEquipmentRectificationRegister.setEquipmentResultId(bizEquipmentResultDetailSubmitParam.getResultId());
                    bizEquipmentRectificationRegister.setType("点位");
                    bizEquipmentRectificationRegister.setLevel("一级");
                    bizEquipmentRectificationRegisters.add(bizEquipmentRectificationRegister);
                }
            }
        }
        if (CollUtil.isNotEmpty(bizEquipmentRectificationRegisters)){
            bizEquipmentRectificationRegisterService.saveBatch(bizEquipmentRectificationRegisters);
        }

    }

    @Override
    public void submitSpot(List<BizEquipmentResultDetailSubmitParam> equipmentResultDetailSubmitParamList) {
        if (CollUtil.isEmpty(equipmentResultDetailSubmitParamList)){
            throw new CommonException("请选择检查结果详情");
        }
        ArrayList<BizEquipmentResultDetail> saveResultDetail = new ArrayList<>();
        ArrayList<BizEquipmentResultDetail> updateResultDetail = new ArrayList<>();
        for (BizEquipmentResultDetailSubmitParam bizEquipmentResultDetailSubmitParam : equipmentResultDetailSubmitParamList) {
            BizEquipmentResultDetail bizEquipmentResultDetail = BeanUtil.toBean(bizEquipmentResultDetailSubmitParam, BizEquipmentResultDetail.class);
            if (ObjectUtil.isEmpty(bizEquipmentResultDetailSubmitParam.getId())){
                bizEquipmentResultDetail.setId(IdUtil.getSnowflakeNextIdStr());
                saveResultDetail.add(bizEquipmentResultDetail);
            }else {
                updateResultDetail.add(bizEquipmentResultDetail);
            }
            if (CollUtil.isNotEmpty(bizEquipmentResultDetailSubmitParam.getResultPhotoList())){
                bizEquipmentResultDetail.setExtJson(JSONUtil.toJsonStr(bizEquipmentResultDetailSubmitParam.getResultPhotoList()));
            }
        }
        BizEquipmentResultDetailSubmitParam bizEquipmentResultDetailSubmitParam = equipmentResultDetailSubmitParamList.get(0);
        if (ObjectUtil.isEmpty(bizEquipmentResultDetailSubmitParam.getResultId())){
            throw new CommonException("请选择检查结果");
        }
        BizEquipmentResult bizEquipmentResult = bizEquipmentResultService.getById(bizEquipmentResultDetailSubmitParam.getResultId());
        EquipmentSpotInspectionTask task = equipmentSpotInspectionTaskService.getById(bizEquipmentResult.getTaskId());
        if (ObjectUtil.isEmpty(task)){
            throw new CommonException("任务不存在");
        }
        if (task.getTaskStatus() == 2 ){
            throw new CommonException("任务已完成，无法提交检查结果");
        }
        if (task.getTaskStatus() == 3){
            throw new CommonException("任务已作废，无法提交检查结果");
        }
        long abnormalNum = equipmentResultDetailSubmitParamList.stream()
                .filter(detail -> detail.getPointDetailResult() == 0)
                .count();
        SaBaseLoginUser loginUser = StpLoginUserUtil.getLoginUser();
        bizEquipmentResult.setUserId(loginUser.getId());
        bizEquipmentResult.setInspectionTime(new Date());
        bizEquipmentResult.setPointResult(abnormalNum > 0 ? (int) abnormalNum : 0);
        bizEquipmentResultService.updateById(bizEquipmentResult);
        if (CollUtil.isNotEmpty(saveResultDetail)){
            this.saveBatch(saveResultDetail);
        }
        if (CollUtil.isNotEmpty(updateResultDetail)){
            this.updateBatchById(updateResultDetail);
        }
        ArrayList<BizEquipmentRectificationRegister> bizEquipmentRectificationRegisters = new ArrayList<>();
        for (BizEquipmentResultDetailSubmitParam equipmentResultDetailSubmitParam : equipmentResultDetailSubmitParamList) {
            if (ObjectUtil.isNotEmpty(equipmentResultDetailSubmitParam.getPointDetailResult())){
                if (equipmentResultDetailSubmitParam.getPointDetailResult() == 0){
                    BizEquipmentRectificationRegister bizEquipmentRectificationRegister = new BizEquipmentRectificationRegister();
                    bizEquipmentRectificationRegister.setTitle(bizEquipmentResultDetailSubmitParam.getPointDetailName());
                    bizEquipmentRectificationRegister.setRectificationStatus(0);
//                    bizEquipmentRectificationRegister.setEquipmentResultId(bizEquipmentResultDetailSubmitParam.getResultId());
                    bizEquipmentRectificationRegister.setType("点位");
                    bizEquipmentRectificationRegister.setLevel("一级");
                    bizEquipmentRectificationRegisters.add(bizEquipmentRectificationRegister);
                }
            }
        }
        if (CollUtil.isNotEmpty(bizEquipmentRectificationRegisters)){
            bizEquipmentRectificationRegisterService.saveBatch(bizEquipmentRectificationRegisters);
        }
    }

}
