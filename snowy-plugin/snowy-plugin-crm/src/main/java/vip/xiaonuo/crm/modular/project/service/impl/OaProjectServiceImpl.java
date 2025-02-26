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
package vip.xiaonuo.crm.modular.project.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.api.BizAutoinsApi;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.crm.modular.crmrelation.enums.CRMRelationCategoryEnum;
import vip.xiaonuo.crm.modular.crmrelation.service.CrmRelationService;
import vip.xiaonuo.crm.modular.oafile.entity.BizOAFile;
import vip.xiaonuo.crm.modular.oafile.service.CrmOAFileService;
import vip.xiaonuo.crm.modular.project.entity.OaProject;
import vip.xiaonuo.crm.modular.project.mapper.OaProjectMapper;
import vip.xiaonuo.crm.modular.project.param.OaProjectAddParam;
import vip.xiaonuo.crm.modular.project.param.OaProjectEditParam;
import vip.xiaonuo.crm.modular.project.param.OaProjectIdParam;
import vip.xiaonuo.crm.modular.project.param.OaProjectPageParam;
import vip.xiaonuo.crm.modular.project.service.OaProjectService;

import java.util.List;

/**
 * 项目信息表Service接口实现类
 *
 * @author yong
 * @date  2025/02/26 09:43
 **/
@Service
public class OaProjectServiceImpl extends ServiceImpl<OaProjectMapper, OaProject> implements OaProjectService {

    @Resource
    CrmRelationService crmRelationService;

    @Resource
    BizAutoinsApi bizAutoinsApi;

    @Resource
    CrmOAFileService crmOAFileService;

    @Override
    public Page<OaProject> page(OaProjectPageParam oaProjectPageParam) {
        QueryWrapper<OaProject> queryWrapper = new QueryWrapper<OaProject>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(oaProjectPageParam.getProjectName())) {
            queryWrapper.lambda().like(OaProject::getProjectName, oaProjectPageParam.getProjectName());
        }
        if(ObjectUtil.isNotEmpty(oaProjectPageParam.getProjectCode())) {
            queryWrapper.lambda().like(OaProject::getProjectCode, oaProjectPageParam.getProjectCode());
        }
        if(ObjectUtil.isNotEmpty(oaProjectPageParam.getProjectType())) {
            queryWrapper.lambda().like(OaProject::getProjectType, oaProjectPageParam.getProjectType());
        }
        if(ObjectUtil.isNotEmpty(oaProjectPageParam.getProjectStatus())) {
            queryWrapper.lambda().like(OaProject::getProjectStatus, oaProjectPageParam.getProjectStatus());
        }
        if(ObjectUtil.isAllNotEmpty(oaProjectPageParam.getSortField(), oaProjectPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(oaProjectPageParam.getSortOrder());
            queryWrapper.orderBy(true, oaProjectPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(oaProjectPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(OaProject::getId);
        }
        Page<OaProject> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);
        page.getRecords().stream().forEach(x->{
            x.setAttchment(crmOAFileService.listByParentId(x.getId()));
            x.setMembers(crmRelationService.getRelationTargetIdListByObjectIdAndCategory(x.getId(),CRMRelationCategoryEnum.BIZ_PROJECT_MEMBERS.getValue()));
        });
        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(OaProjectAddParam oaProjectAddParam) {
        String idStr = IdWorker.getIdStr();
        OaProject oaProject = BeanUtil.toBean(oaProjectAddParam, OaProject.class);
        oaProject.setId(idStr);
        oaProject.setProjectCode(bizAutoinsApi.getAutoIns("PO",true));
        this.save(oaProject);
        for (BizOAFile oaFile : oaProjectAddParam.getAttchment()) {
            oaFile.setParentId(idStr);
        }
        crmOAFileService.saveBatch(oaProjectAddParam.getAttchment());
        if(CollUtil.isNotEmpty(oaProjectAddParam.getMembers())){
            crmRelationService.saveRelationBatchWithAppend(idStr,oaProjectAddParam.getMembers(), CRMRelationCategoryEnum.BIZ_PROJECT_MEMBERS.getValue());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(OaProjectEditParam oaProjectEditParam) {
        OaProject oaProject = this.queryEntity(oaProjectEditParam.getId());
        BeanUtil.copyProperties(oaProjectEditParam, oaProject);
        this.updateById(oaProject);
        if (CollUtil.isNotEmpty(oaProjectEditParam.getAttchment())){
            crmOAFileService.removeByParentId(oaProject.getId());
            for (BizOAFile oaFile : oaProjectEditParam.getAttchment()) {
                oaFile.setParentId(oaProject.getId());
                oaFile.setId(null);
            }
            crmOAFileService.saveBatch(oaProjectEditParam.getAttchment());
        }
        if(CollUtil.isNotEmpty(oaProjectEditParam.getMembers())){
            crmRelationService.saveRelationBatchWithClear(oaProject.getId(),oaProjectEditParam.getMembers(), CRMRelationCategoryEnum.BIZ_PROJECT_MEMBERS.getValue());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<OaProjectIdParam> oaProjectIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(oaProjectIdParamList, OaProjectIdParam::getId));
    }

    @Override
    public OaProject detail(OaProjectIdParam oaProjectIdParam) {
        return this.queryEntity(oaProjectIdParam.getId());
    }

    @Override
    public OaProject queryEntity(String id) {
        OaProject oaProject = this.getById(id);
        if(ObjectUtil.isEmpty(oaProject)) {
            throw new CommonException("项目信息表不存在，id值为：{}", id);
        }
        return oaProject;
    }
}
