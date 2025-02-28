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
package vip.xiaonuo.biz.modular.certificate.service.impl;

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
import vip.xiaonuo.biz.modular.oafile.entity.BizOAFile;
import vip.xiaonuo.biz.modular.oafile.service.BizOAFileService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.certificate.entity.BizCertificate;
import vip.xiaonuo.biz.modular.certificate.mapper.BizCertificateMapper;
import vip.xiaonuo.biz.modular.certificate.param.BizCertificateAddParam;
import vip.xiaonuo.biz.modular.certificate.param.BizCertificateEditParam;
import vip.xiaonuo.biz.modular.certificate.param.BizCertificateIdParam;
import vip.xiaonuo.biz.modular.certificate.param.BizCertificatePageParam;
import vip.xiaonuo.biz.modular.certificate.service.BizCertificateService;

import java.util.List;

/**
 * 证件信息 Service接口实现类
 *
 * @author yong
 * @date  2025/02/28 11:03
 **/
@Service
public class BizCertificateServiceImpl extends ServiceImpl<BizCertificateMapper, BizCertificate> implements BizCertificateService {

    @Resource
    private BizOAFileService bizOAFileService;

    @Override
    public Page<BizCertificate> page(BizCertificatePageParam bizCertificatePageParam) {
        QueryWrapper<BizCertificate> queryWrapper = new QueryWrapper<BizCertificate>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizCertificatePageParam.getCertificateOwner())) {
            queryWrapper.lambda().like(BizCertificate::getCertificateOwner, bizCertificatePageParam.getCertificateOwner());
        }
        if(ObjectUtil.isNotEmpty(bizCertificatePageParam.getCertificateName())) {
            queryWrapper.lambda().like(BizCertificate::getCertificateName, bizCertificatePageParam.getCertificateName());
        }
        if(ObjectUtil.isNotEmpty(bizCertificatePageParam.getCertificateType())) {
            queryWrapper.lambda().like(BizCertificate::getCertificateType, bizCertificatePageParam.getCertificateType());
        }
        if(ObjectUtil.isNotEmpty(bizCertificatePageParam.getIssueUnit())) {
            queryWrapper.lambda().like(BizCertificate::getIssueUnit, bizCertificatePageParam.getIssueUnit());
        }
        if(ObjectUtil.isNotEmpty(bizCertificatePageParam.getCertificateNumber())) {
            queryWrapper.lambda().like(BizCertificate::getCertificateNumber, bizCertificatePageParam.getCertificateNumber());
        }
        if(ObjectUtil.isNotEmpty(bizCertificatePageParam.getCertificateStatus())) {
            queryWrapper.lambda().eq(BizCertificate::getCertificateStatus, bizCertificatePageParam.getCertificateStatus());
        }
        if(ObjectUtil.isAllNotEmpty(bizCertificatePageParam.getSortField(), bizCertificatePageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizCertificatePageParam.getSortOrder());
            queryWrapper.orderBy(true, bizCertificatePageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizCertificatePageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizCertificate::getId);
        }

        Page<BizCertificate> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);
        page.getRecords().forEach(item -> {
            List<BizOAFile> attachment = bizOAFileService.listByParentId(item.getId());
            if (CollUtil.isNotEmpty(attachment)){
                item.setAttachment(attachment);
            }
        });
        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizCertificateAddParam bizCertificateAddParam) {
        BizCertificate bizCertificate = BeanUtil.toBean(bizCertificateAddParam, BizCertificate.class);
        this.save(bizCertificate);

        if (ObjectUtil.isNotEmpty(bizCertificateAddParam.getAttachment())){
            for (BizOAFile bizOAFile : bizCertificateAddParam.getAttachment()) {
                bizOAFile.setParentId(bizCertificate.getId());
                bizOAFile.setId(null);
            }
            bizOAFileService.saveBatch(bizCertificateAddParam.getAttachment());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizCertificateEditParam bizCertificateEditParam) {
        BizCertificate bizCertificate = this.queryEntity(bizCertificateEditParam.getId());
        BeanUtil.copyProperties(bizCertificateEditParam, bizCertificate);
        this.updateById(bizCertificate);
        if (CollUtil.isNotEmpty(bizCertificateEditParam.getAttachment())){
            bizOAFileService.removeByParentId(bizCertificate.getId());
            for (BizOAFile oaFile : bizCertificateEditParam.getAttachment()) {
                oaFile.setParentId(bizCertificate.getId());
                oaFile.setId(null);
            }
            bizOAFileService.saveBatch(bizCertificateEditParam.getAttachment());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizCertificateIdParam> bizCertificateIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizCertificateIdParamList, BizCertificateIdParam::getId));
    }

    @Override
    public BizCertificate detail(BizCertificateIdParam bizCertificateIdParam) {
        return this.queryEntity(bizCertificateIdParam.getId());
    }

    @Override
    public BizCertificate queryEntity(String id) {
        BizCertificate bizCertificate = this.getById(id);
        if(ObjectUtil.isEmpty(bizCertificate)) {
            throw new CommonException("证件信息 不存在，id值为：{}", id);
        }
        return bizCertificate;
    }

    public List<BizCertificate> list(BizCertificatePageParam bizCertificatePageParam){
        QueryWrapper<BizCertificate> queryWrapper = new QueryWrapper<BizCertificate>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizCertificatePageParam.getCertificateOwner())) {
            queryWrapper.lambda().like(BizCertificate::getCertificateOwner, bizCertificatePageParam.getCertificateOwner());
        }
        if(ObjectUtil.isNotEmpty(bizCertificatePageParam.getCertificateName())) {
            queryWrapper.lambda().like(BizCertificate::getCertificateName, bizCertificatePageParam.getCertificateName());
        }
        if(ObjectUtil.isNotEmpty(bizCertificatePageParam.getCertificateType())) {
            queryWrapper.lambda().like(BizCertificate::getCertificateType, bizCertificatePageParam.getCertificateType());
        }
        if(ObjectUtil.isNotEmpty(bizCertificatePageParam.getIssueUnit())) {
            queryWrapper.lambda().like(BizCertificate::getIssueUnit, bizCertificatePageParam.getIssueUnit());
        }
        if(ObjectUtil.isNotEmpty(bizCertificatePageParam.getCertificateNumber())) {
            queryWrapper.lambda().like(BizCertificate::getCertificateNumber, bizCertificatePageParam.getCertificateNumber());
        }
        if(ObjectUtil.isNotEmpty(bizCertificatePageParam.getCertificateStatus())) {
            queryWrapper.lambda().eq(BizCertificate::getCertificateStatus, bizCertificatePageParam.getCertificateStatus());
        }
        if(ObjectUtil.isAllNotEmpty(bizCertificatePageParam.getSortField(), bizCertificatePageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizCertificatePageParam.getSortOrder());
            queryWrapper.orderBy(true, bizCertificatePageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizCertificatePageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizCertificate::getId);
        }
        return this.list(queryWrapper);
    }
}
