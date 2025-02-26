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
package vip.xiaonuo.srm.modular.purchasecontract.service.impl;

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
import vip.xiaonuo.biz.api.BizAutoinsApi;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.srm.modular.oafile.entity.BizOAFile;
import vip.xiaonuo.srm.modular.oafile.service.SrmOAFileService;
import vip.xiaonuo.srm.modular.purchasecontract.entity.PurchaseContract;
import vip.xiaonuo.srm.modular.purchasecontract.mapper.PurchaseContractMapper;
import vip.xiaonuo.srm.modular.purchasecontract.param.PurchaseContractAddParam;
import vip.xiaonuo.srm.modular.purchasecontract.param.PurchaseContractEditParam;
import vip.xiaonuo.srm.modular.purchasecontract.param.PurchaseContractIdParam;
import vip.xiaonuo.srm.modular.purchasecontract.param.PurchaseContractPageParam;
import vip.xiaonuo.srm.modular.purchasecontract.service.PurchaseContractService;

import java.util.List;

/**
 * 采购合同管理表Service接口实现类
 *
 * @author wsx
 * @date  2025/02/26 16:24
 **/
@Service
public class PurchaseContractServiceImpl extends ServiceImpl<PurchaseContractMapper, PurchaseContract> implements PurchaseContractService {

    @Resource
    private SrmOAFileService srmOAFileService;

    @Resource
    private BizAutoinsApi bizAutoinsApi;

    @Override
    public Page<PurchaseContract> page(PurchaseContractPageParam purchaseContractPageParam) {
        QueryWrapper<PurchaseContract> queryWrapper = new QueryWrapper<PurchaseContract>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(purchaseContractPageParam.getContractName())) {
            queryWrapper.lambda().like(PurchaseContract::getContractName, purchaseContractPageParam.getContractName());
        }
        if(ObjectUtil.isNotEmpty(purchaseContractPageParam.getContractNo())) {
            queryWrapper.lambda().like(PurchaseContract::getContractNo, purchaseContractPageParam.getContractNo());
        }
        if(ObjectUtil.isAllNotEmpty(purchaseContractPageParam.getSortField(), purchaseContractPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(purchaseContractPageParam.getSortOrder());
            queryWrapper.orderBy(true, purchaseContractPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(purchaseContractPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(PurchaseContract::getId);
        }
        Page<PurchaseContract> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);
        page.getRecords().forEach(item -> {
            List<BizOAFile> attachment = srmOAFileService.listByParentId(item.getId());
            if (CollUtil.isNotEmpty(attachment)){
                item.setAttachment(attachment);
            }
        });
        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(PurchaseContractAddParam purchaseContractAddParam) {
        PurchaseContract purchaseContract = BeanUtil.toBean(purchaseContractAddParam, PurchaseContract.class);
        purchaseContract.setContractNo(bizAutoinsApi.getAutoIns("HT",true));
        this.save(purchaseContract);
        if (ObjectUtil.isNotEmpty(purchaseContractAddParam.getAttachment())){
            for (BizOAFile bizOAFile : purchaseContractAddParam.getAttachment()) {
                bizOAFile.setParentId(purchaseContract.getId());
                bizOAFile.setId(null);
            }
            srmOAFileService.saveBatch(purchaseContractAddParam.getAttachment());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(PurchaseContractEditParam purchaseContractEditParam) {
        PurchaseContract purchaseContract = this.queryEntity(purchaseContractEditParam.getId());
        BeanUtil.copyProperties(purchaseContractEditParam, purchaseContract);
        this.updateById(purchaseContract);
        if (CollUtil.isNotEmpty(purchaseContractEditParam.getAttachment())){
            srmOAFileService.removeByParentId(purchaseContract.getId());
            for (BizOAFile oaFile : purchaseContractEditParam.getAttachment()) {
                oaFile.setParentId(purchaseContract.getId());
                oaFile.setId(null);
            }
            srmOAFileService.saveBatch(purchaseContractEditParam.getAttachment());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<PurchaseContractIdParam> purchaseContractIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(purchaseContractIdParamList, PurchaseContractIdParam::getId));
    }

    @Override
    public PurchaseContract detail(PurchaseContractIdParam purchaseContractIdParam) {
        return this.queryEntity(purchaseContractIdParam.getId());
    }

    @Override
    public PurchaseContract queryEntity(String id) {
        PurchaseContract purchaseContract = this.getById(id);
        if(ObjectUtil.isEmpty(purchaseContract)) {
            throw new CommonException("采购合同管理表不存在，id值为：{}", id);
        }
        return purchaseContract;
    }

    @Override
    public List<PurchaseContract> list(PurchaseContractPageParam purchaseContractPageParam){
        QueryWrapper<PurchaseContract> queryWrapper = new QueryWrapper<PurchaseContract>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(purchaseContractPageParam.getContractName())) {
            queryWrapper.lambda().like(PurchaseContract::getContractName, purchaseContractPageParam.getContractName());
        }
        if(ObjectUtil.isNotEmpty(purchaseContractPageParam.getContractNo())) {
            queryWrapper.lambda().like(PurchaseContract::getContractNo, purchaseContractPageParam.getContractNo());
        }
        if(ObjectUtil.isAllNotEmpty(purchaseContractPageParam.getSortField(), purchaseContractPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(purchaseContractPageParam.getSortOrder());
            queryWrapper.orderBy(true, purchaseContractPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(purchaseContractPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(PurchaseContract::getId);
        }
        return this.list(queryWrapper);
    }
}
