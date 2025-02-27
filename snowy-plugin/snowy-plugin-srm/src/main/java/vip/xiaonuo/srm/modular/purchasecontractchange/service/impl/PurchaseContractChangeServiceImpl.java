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
package vip.xiaonuo.srm.modular.purchasecontractchange.service.impl;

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
import vip.xiaonuo.srm.modular.oafile.entity.BizOAFile;
import vip.xiaonuo.srm.modular.oafile.service.SrmOAFileService;
import vip.xiaonuo.srm.modular.purchasecontractchange.entity.PurchaseContractChange;
import vip.xiaonuo.srm.modular.purchasecontractchange.mapper.PurchaseContractChangeMapper;
import vip.xiaonuo.srm.modular.purchasecontractchange.param.PurchaseContractChangeAddParam;
import vip.xiaonuo.srm.modular.purchasecontractchange.param.PurchaseContractChangeEditParam;
import vip.xiaonuo.srm.modular.purchasecontractchange.param.PurchaseContractChangeIdParam;
import vip.xiaonuo.srm.modular.purchasecontractchange.param.PurchaseContractChangePageParam;
import vip.xiaonuo.srm.modular.purchasecontractchange.service.PurchaseContractChangeService;

import java.util.List;

/**
 * 采购合同变更管理表Service接口实现类
 *
 * @author wsx
 * @date  2025/02/26 16:43
 **/
@Service
public class PurchaseContractChangeServiceImpl extends ServiceImpl<PurchaseContractChangeMapper, PurchaseContractChange> implements PurchaseContractChangeService {


    @Resource
    private SrmOAFileService srmOAFileService;
    @Override
    public Page<PurchaseContractChange> page(PurchaseContractChangePageParam purchaseContractChangePageParam) {
        QueryWrapper<PurchaseContractChange> queryWrapper = new QueryWrapper<PurchaseContractChange>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(purchaseContractChangePageParam.getContractId())) {
            queryWrapper.lambda().eq(PurchaseContractChange::getContractId, purchaseContractChangePageParam.getContractId());
        }

        if(ObjectUtil.isNotEmpty(purchaseContractChangePageParam.getContractName())) {
            queryWrapper.and(i -> i.apply("EXISTS (SELECT 1 FROM BIZ_PURCHASE_CONTRACT C WHERE C.ID = BIZ_PURCHASE_CONTRACT_CHANGE.CONTRACT_ID AND C.CONTRACT_NAME LIKE '%" + purchaseContractChangePageParam.getContractName() + "%')"));
        }
        if(ObjectUtil.isAllNotEmpty(purchaseContractChangePageParam.getSortField(), purchaseContractChangePageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(purchaseContractChangePageParam.getSortOrder());
            queryWrapper.orderBy(true, purchaseContractChangePageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(purchaseContractChangePageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(PurchaseContractChange::getId);
        }
        Page<PurchaseContractChange> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);
        for (PurchaseContractChange purchaseContractChange : page.getRecords()) {
            List<BizOAFile> bizOAFileList = srmOAFileService.listByParentId(purchaseContractChange.getId());
            if (CollUtil.isNotEmpty(bizOAFileList)){
                purchaseContractChange.setAttachment(bizOAFileList);
            }
        }
        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(PurchaseContractChangeAddParam purchaseContractChangeAddParam) {
        PurchaseContractChange purchaseContractChange = BeanUtil.toBean(purchaseContractChangeAddParam, PurchaseContractChange.class);
        this.save(purchaseContractChange);
        if(ObjectUtil.isNotEmpty(purchaseContractChangeAddParam.getAttachment())) {
            for (BizOAFile bizOAFile : purchaseContractChangeAddParam.getAttachment()) {
                bizOAFile.setParentId(purchaseContractChange.getId());
            }
            srmOAFileService.saveBatch(purchaseContractChangeAddParam.getAttachment());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(PurchaseContractChangeEditParam purchaseContractChangeEditParam) {
        PurchaseContractChange purchaseContractChange = this.queryEntity(purchaseContractChangeEditParam.getId());
        BeanUtil.copyProperties(purchaseContractChangeEditParam, purchaseContractChange);
        this.updateById(purchaseContractChange);
        if (CollUtil.isNotEmpty(purchaseContractChangeEditParam.getAttachment())) {
            srmOAFileService.removeByParentId(purchaseContractChange.getId());
            for (BizOAFile bizOAFile : purchaseContractChangeEditParam.getAttachment()) {
                bizOAFile.setParentId(purchaseContractChange.getId());
                bizOAFile.setId(null);
            }
            srmOAFileService.saveBatch(purchaseContractChangeEditParam.getAttachment());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<PurchaseContractChangeIdParam> purchaseContractChangeIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(purchaseContractChangeIdParamList, PurchaseContractChangeIdParam::getId));
    }

    @Override
    public PurchaseContractChange detail(PurchaseContractChangeIdParam purchaseContractChangeIdParam) {
        return this.queryEntity(purchaseContractChangeIdParam.getId());
    }

    @Override
    public PurchaseContractChange queryEntity(String id) {
        PurchaseContractChange purchaseContractChange = this.getById(id);
        if(ObjectUtil.isEmpty(purchaseContractChange)) {
            throw new CommonException("采购合同变更管理表不存在，id值为：{}", id);
        }
        return purchaseContractChange;
    }

}
