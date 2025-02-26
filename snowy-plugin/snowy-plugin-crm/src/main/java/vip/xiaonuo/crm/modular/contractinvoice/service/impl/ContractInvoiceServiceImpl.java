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
package vip.xiaonuo.crm.modular.contractinvoice.service.impl;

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
import vip.xiaonuo.crm.modular.contractbreach.entity.BizContractBreach;
import vip.xiaonuo.crm.modular.contractinvoice.entity.ContractInvoice;
import vip.xiaonuo.crm.modular.contractinvoice.mapper.ContractInvoiceMapper;
import vip.xiaonuo.crm.modular.contractinvoice.param.ContractInvoiceAddParam;
import vip.xiaonuo.crm.modular.contractinvoice.param.ContractInvoiceEditParam;
import vip.xiaonuo.crm.modular.contractinvoice.param.ContractInvoiceIdParam;
import vip.xiaonuo.crm.modular.contractinvoice.param.ContractInvoicePageParam;
import vip.xiaonuo.crm.modular.contractinvoice.service.ContractInvoiceService;
import vip.xiaonuo.crm.modular.oafile.entity.BizOAFile;
import vip.xiaonuo.crm.modular.oafile.service.CrmOAFileService;

import java.util.List;

/**
 * 合同发票Service接口实现类
 *
 * @author wsx
 * @date  2025/02/26 15:45
 **/
@Service
public class ContractInvoiceServiceImpl extends ServiceImpl<ContractInvoiceMapper, ContractInvoice> implements ContractInvoiceService {

    @Resource
    private CrmOAFileService crmOAFileService;

    @Override
    public Page<ContractInvoice> page(ContractInvoicePageParam contractInvoicePageParam) {
        QueryWrapper<ContractInvoice> queryWrapper = new QueryWrapper<ContractInvoice>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(contractInvoicePageParam.getIssuerName())){
            queryWrapper.lambda().like(ContractInvoice::getIssuerName, contractInvoicePageParam.getIssuerName());
        }

        if(ObjectUtil.isNotEmpty(contractInvoicePageParam.getContractName())){
            queryWrapper.and(i -> i.apply("EXISTS (SELECT 1 FROM BIZ_CRM_CONTRACT C WHERE C.ID = BIZ_CONTRACT_INVOICE.CONTRACT_ID AND C.CONTRACT_NAME LIKE '%" + contractInvoicePageParam.getContractName() + "%')"));
        }


        if(ObjectUtil.isAllNotEmpty(contractInvoicePageParam.getSortField(), contractInvoicePageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(contractInvoicePageParam.getSortOrder());
            queryWrapper.orderBy(true, contractInvoicePageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(contractInvoicePageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ContractInvoice::getId);
        }
        Page<ContractInvoice> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);
        page.getRecords().stream().forEach(x->{
            x.setAttachment(crmOAFileService.listByParentId(x.getId()));
        });
        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ContractInvoiceAddParam contractInvoiceAddParam) {
        ContractInvoice contractInvoice = BeanUtil.toBean(contractInvoiceAddParam, ContractInvoice.class);
        this.save(contractInvoice);
        if (ObjectUtil.isNotEmpty(contractInvoiceAddParam.getAttachment())){
            for (BizOAFile bizOAFile : contractInvoiceAddParam.getAttachment()) {
                bizOAFile.setParentId(contractInvoice.getId());
                bizOAFile.setId(null);
            }
            crmOAFileService.saveBatch(contractInvoiceAddParam.getAttachment());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ContractInvoiceEditParam contractInvoiceEditParam) {
        ContractInvoice contractInvoice = this.queryEntity(contractInvoiceEditParam.getId());
        BeanUtil.copyProperties(contractInvoiceEditParam, contractInvoice);
        this.updateById(contractInvoice);
        if (CollUtil.isNotEmpty(contractInvoiceEditParam.getAttachment())){
            crmOAFileService.removeByParentId(contractInvoice.getId());
            for (BizOAFile oaFile : contractInvoiceEditParam.getAttachment()) {
                oaFile.setParentId(contractInvoice.getId());
                oaFile.setId(null);
            }
            crmOAFileService.saveBatch(contractInvoiceEditParam.getAttachment());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ContractInvoiceIdParam> contractInvoiceIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(contractInvoiceIdParamList, ContractInvoiceIdParam::getId));
    }

    @Override
    public ContractInvoice detail(ContractInvoiceIdParam contractInvoiceIdParam) {
        return this.queryEntity(contractInvoiceIdParam.getId());
    }

    @Override
    public ContractInvoice queryEntity(String id) {
        ContractInvoice contractInvoice = this.getById(id);
        if(ObjectUtil.isEmpty(contractInvoice)) {
            throw new CommonException("合同发票不存在，id值为：{}", id);
        }
        return contractInvoice;
    }

}
