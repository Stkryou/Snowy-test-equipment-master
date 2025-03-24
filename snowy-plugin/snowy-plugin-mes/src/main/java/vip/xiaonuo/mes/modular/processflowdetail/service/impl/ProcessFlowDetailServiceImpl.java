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
package vip.xiaonuo.mes.modular.processflowdetail.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.mes.modular.mesfile.entity.BizMesFile;
import vip.xiaonuo.mes.modular.mesfile.service.BizMesFileService;
import vip.xiaonuo.mes.modular.mesrelation.enums.BizMesRelationCategoryEnum;
import vip.xiaonuo.mes.modular.mesrelation.service.BizMesRelationService;
import vip.xiaonuo.mes.modular.processflow.entity.ProcessFlow;
import vip.xiaonuo.mes.modular.processflow.service.ProcessFlowService;
import vip.xiaonuo.mes.modular.processflowdetail.entity.ProcessFlowDetail;
import vip.xiaonuo.mes.modular.processflowdetail.mapper.ProcessFlowDetailMapper;
import vip.xiaonuo.mes.modular.processflowdetail.param.*;
import vip.xiaonuo.mes.modular.processflowdetail.service.ProcessFlowDetailService;

import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * 工艺流程明细表Service接口实现类
 *
 * @author yong
 * @date  2025/02/12 17:08
 **/
@Service
public class ProcessFlowDetailServiceImpl extends ServiceImpl<ProcessFlowDetailMapper, ProcessFlowDetail> implements ProcessFlowDetailService {

    @Resource
    BizMesFileService bizMesFileService;

    @Resource
    BizMesRelationService bizMesRelationService;

    @Resource
    ProcessFlowService processFlowService;

    @Override
    public Page<ProcessFlowDetail> page(ProcessFlowDetailPageParam processFlowDetailPageParam) {
        QueryWrapper<ProcessFlowDetail> queryWrapper = new QueryWrapper<ProcessFlowDetail>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(processFlowDetailPageParam.getFlowCode())) {
            queryWrapper.lambda().like(ProcessFlowDetail::getFlowCode, processFlowDetailPageParam.getFlowCode());
        }
        if(ObjectUtil.isNotEmpty(processFlowDetailPageParam.getProcessCode())) {
            queryWrapper.lambda().like(ProcessFlowDetail::getProcessCode, processFlowDetailPageParam.getProcessCode());
        }
        if(ObjectUtil.isAllNotEmpty(processFlowDetailPageParam.getSortField(), processFlowDetailPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(processFlowDetailPageParam.getSortOrder());
            queryWrapper.orderBy(true, processFlowDetailPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(processFlowDetailPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ProcessFlowDetail::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ProcessFlowDetailAddParam processFlowDetailAddParam) {
        ProcessFlowDetail processFlowDetail = BeanUtil.toBean(processFlowDetailAddParam, ProcessFlowDetail.class);
        this.save(processFlowDetail);
        if (CollUtil.isNotEmpty(processFlowDetailAddParam.getSopUrl())){
            List<String> sopUrl = processFlowDetailAddParam.getSopUrl();
            List<BizMesFile> bizMesFiles = sopUrl.stream().map(sop -> {
                BizMesFile bizMesFile = new BizMesFile();
                bizMesFile.setParentId(processFlowDetail.getId());
                bizMesFile.setFileTitle("电子作业指导书");
                bizMesFile.setFileUrl(sop);
                bizMesFile.setFileType(2);
                try {
                    String[] split = sop.split(Pattern.quote(StrUtil.DOT), 2);
                    if (ObjectUtil.isNotEmpty(split[1])){
                        bizMesFile.setFileSuffix(split[1]);
                    }
                }finally {
                    bizMesFile.setFileSuffix("Undefined");
                }
                return bizMesFile;
            }).toList();
            bizMesFileService.saveBatch(bizMesFiles);
        }
    }


    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ProcessFlowDetailEditParam processFlowDetailEditParam) {
        ProcessFlowDetail processFlowDetail = this.queryEntity(processFlowDetailEditParam.getId());
        BeanUtil.copyProperties(processFlowDetailEditParam, processFlowDetail);
        this.updateById(processFlowDetail);
        if (CollUtil.isNotEmpty(processFlowDetailEditParam.getSopUrl())){
            List<String> sopUrl = processFlowDetailEditParam.getSopUrl();
            QueryWrapper<BizMesFile> bizMesFileQueryWrapper = new QueryWrapper<>();
            bizMesFileQueryWrapper.lambda().eq(BizMesFile::getParentId, processFlowDetail.getId());
            bizMesFileService.remove(bizMesFileQueryWrapper);

            List<BizMesFile> bizMesFiles = sopUrl.stream().map(sop -> {
                BizMesFile bizMesFile = new BizMesFile();
                bizMesFile.setParentId(processFlowDetail.getId());
                bizMesFile.setFileTitle("电子作业指导书");
                bizMesFile.setFileUrl(sop);
                bizMesFile.setFileType(2);
                try {
                    String[] split = sop.split(Pattern.quote(StrUtil.DOT), 2);
                    if (ObjectUtil.isNotEmpty(split[1])){
                        bizMesFile.setFileSuffix(split[1]);
                    }
                }finally {
                    bizMesFile.setFileSuffix("Undefined");
                }
                return bizMesFile;
            }).toList();
            bizMesFileService.saveBatch(bizMesFiles);
        }

    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ProcessFlowDetailIdParam> processFlowDetailIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(processFlowDetailIdParamList, ProcessFlowDetailIdParam::getId));
    }

    @Override
    public ProcessFlowDetail detail(ProcessFlowDetailIdParam processFlowDetailIdParam) {
        return this.queryEntity(processFlowDetailIdParam.getId());
    }

    @Override
    public ProcessFlowDetail queryEntity(String id) {
        ProcessFlowDetail processFlowDetail = this.getById(id);
        if(ObjectUtil.isEmpty(processFlowDetail)) {
            throw new CommonException("工艺流程明细表不存在，id值为：{}", id);
        }
        return processFlowDetail;
    }

    @Override
    public List<BizMesFile> getEsopByProcessDetailId(String id) {
        return bizMesFileService.list(new QueryWrapper<BizMesFile>().lambda().in(BizMesFile::getParentId,id));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveOrUpdate(ProcessFlowDetailSaveOrUpdateParam saveOrUpdateParam) {
        ProcessFlow processFlow = processFlowService.queryEntity(saveOrUpdateParam.getId());
        processFlow.setCells(saveOrUpdateParam.getCells());
        processFlowService.saveOrUpdate(processFlow);
        this.remove(new QueryWrapper<ProcessFlowDetail>().lambda().in(ProcessFlowDetail::getFlowCode,processFlow.getFlowCode()));
        List<ProcessFlowDetailAddParam> details = saveOrUpdateParam.getDetails();
        if(CollUtil.isNotEmpty(details)) {
            List<ProcessFlowDetail> processFlowDetails = BeanUtil.copyToList(details, ProcessFlowDetail.class);
            processFlowDetails.forEach(y->y.setFlowCode(processFlow.getFlowCode()));
            this.saveOrUpdateBatch(processFlowDetails);
            processFlowDetails.stream().forEach(x->{
                if (CollUtil.isNotEmpty(x.getSopUrl())){
                    List<String> sopUrl = x.getSopUrl();
                    List<BizMesFile> bizMesFiles = sopUrl.stream().map(sop -> {
                        BizMesFile bizMesFile = new BizMesFile();
                        bizMesFile.setParentId(x.getId());
                        bizMesFile.setFileTitle("电子作业指导书");
                        bizMesFile.setFileUrl(sop);
                        bizMesFile.setFileType(2);
                        bizMesFile.setFileSuffix("PDF");
                        return bizMesFile;
                    }).toList();
                    bizMesFileService.saveBatch(bizMesFiles);
                }
            });
        }
    }
}

