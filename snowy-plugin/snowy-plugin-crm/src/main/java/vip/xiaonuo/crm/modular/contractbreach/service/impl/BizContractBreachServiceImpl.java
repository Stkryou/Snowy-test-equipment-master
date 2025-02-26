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
package vip.xiaonuo.crm.modular.contractbreach.service.impl;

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
import vip.xiaonuo.biz.modular.contractbreach.entity.BizContractBreach;
import vip.xiaonuo.biz.modular.contractbreach.mapper.BizContractBreachMapper;
import vip.xiaonuo.biz.modular.contractbreach.param.BizContractBreachAddParam;
import vip.xiaonuo.biz.modular.contractbreach.param.BizContractBreachEditParam;
import vip.xiaonuo.biz.modular.contractbreach.param.BizContractBreachIdParam;
import vip.xiaonuo.biz.modular.contractbreach.param.BizContractBreachPageParam;
import vip.xiaonuo.biz.modular.contractbreach.service.BizContractBreachService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.crm.modular.crmrelation.service.CrmRelationService;
import vip.xiaonuo.crm.modular.oafile.entity.BizOAFile;
import vip.xiaonuo.crm.modular.oafile.service.CrmOAFileService;

import java.util.List;

/**
 * 合同违约Service接口实现类
 *
 * @author yjy
 * @date  2025/02/26 11:11
 **/
@Service
public class BizContractBreachServiceImpl extends ServiceImpl<BizContractBreachMapper, BizContractBreach> implements BizContractBreachService {

    @Resource
    CrmRelationService crmRelationService;

    @Resource
    CrmOAFileService crmOAFileService;

    @Override
    public Page<BizContractBreach> page(BizContractBreachPageParam bizContractBreachPageParam) {
        QueryWrapper<BizContractBreach> queryWrapper = new QueryWrapper<BizContractBreach>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizContractBreachPageParam.getContractId())) {
            queryWrapper.lambda().like(BizContractBreach::getContractId, bizContractBreachPageParam.getContractId());
        }
        if(ObjectUtil.isAllNotEmpty(bizContractBreachPageParam.getSortField(), bizContractBreachPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizContractBreachPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizContractBreachPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizContractBreachPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizContractBreach::getId);
        }
        Page<BizContractBreach> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);
        page.getRecords().stream().forEach(x->{
            x.setAttchment(crmOAFileService.listByParentId(x.getId()));
        });

        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizContractBreachAddParam bizContractBreachAddParam) {
        String idStr = IdWorker.getIdStr();
        BizContractBreach bizContractBreach = BeanUtil.toBean(bizContractBreachAddParam, BizContractBreach.class);
        bizContractBreach.setId(idStr);
        this.save(bizContractBreach);
        for (BizOAFile oaFile : bizContractBreachAddParam.getAttchment()) {
            oaFile.setParentId(idStr);
        }
        crmOAFileService.saveBatch(bizContractBreachAddParam.getAttchment());
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizContractBreachEditParam bizContractBreachEditParam) {
        BizContractBreach bizContractBreach = this.queryEntity(bizContractBreachEditParam.getId());
        BeanUtil.copyProperties(bizContractBreachEditParam, bizContractBreach);
        this.updateById(bizContractBreach);
        if (CollUtil.isNotEmpty(bizContractBreachEditParam.getAttchment())){
            crmOAFileService.removeByParentId(bizContractBreach.getId());
            for (BizOAFile oaFile : bizContractBreachEditParam.getAttchment()) {
                oaFile.setParentId(bizContractBreach.getId());
                oaFile.setId(null);
            }
            crmOAFileService.saveBatch(bizContractBreachEditParam.getAttchment());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizContractBreachIdParam> bizContractBreachIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizContractBreachIdParamList, BizContractBreachIdParam::getId));
    }

    @Override
    public BizContractBreach detail(BizContractBreachIdParam bizContractBreachIdParam) {
        return this.queryEntity(bizContractBreachIdParam.getId());
    }

    @Override
    public BizContractBreach queryEntity(String id) {
        BizContractBreach bizContractBreach = this.getById(id);
        if(ObjectUtil.isEmpty(bizContractBreach)) {
            throw new CommonException("合同违约不存在，id值为：{}", id);
        }
        return bizContractBreach;
    }

}
