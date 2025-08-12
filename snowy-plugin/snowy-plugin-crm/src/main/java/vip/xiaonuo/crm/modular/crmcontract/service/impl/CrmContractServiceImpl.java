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
package vip.xiaonuo.crm.modular.crmcontract.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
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
import vip.xiaonuo.crm.modular.crmcontract.entity.CrmContract;
import vip.xiaonuo.crm.modular.crmcontract.mapper.CrmContractMapper;
import vip.xiaonuo.crm.modular.crmcontract.param.*;
import vip.xiaonuo.crm.modular.crmcontract.service.CrmContractService;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * CRM合同管理Service接口实现类
 *
 * @author wsx
 * @date  2025/02/22 19:26
 **/
@Service
public class CrmContractServiceImpl extends ServiceImpl<CrmContractMapper, CrmContract> implements CrmContractService {

    @Resource
    private BizAutoinsApi bizAutoinsApi;

    @Override
    public Page<CrmContract> page(CrmContractPageParam crmContractPageParam) {
        QueryWrapper<CrmContract> queryWrapper = new QueryWrapper<CrmContract>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(crmContractPageParam.getContractName())) {
            queryWrapper.lambda().like(CrmContract::getContractName, crmContractPageParam.getContractName());
        }
        if(ObjectUtil.isNotEmpty(crmContractPageParam.getContractNumber())) {
            queryWrapper.lambda().like(CrmContract::getContractNumber, crmContractPageParam.getContractNumber());
        }
        if(ObjectUtil.isNotEmpty(crmContractPageParam.getStartSigningTime()) && ObjectUtil.isNotEmpty(crmContractPageParam.getEndSigningTime())) {
            queryWrapper.lambda().between(CrmContract::getSigningTime, crmContractPageParam.getStartSigningTime(), crmContractPageParam.getEndSigningTime());
        }
        if(ObjectUtil.isNotEmpty(crmContractPageParam.getStartStartTime()) && ObjectUtil.isNotEmpty(crmContractPageParam.getEndStartTime())) {
            queryWrapper.lambda().between(CrmContract::getStartTime, crmContractPageParam.getStartStartTime(), crmContractPageParam.getEndStartTime());
        }
        if(ObjectUtil.isNotEmpty(crmContractPageParam.getStartEndTime()) && ObjectUtil.isNotEmpty(crmContractPageParam.getEndEndTime())) {
            queryWrapper.lambda().between(CrmContract::getEndTime, crmContractPageParam.getStartEndTime(), crmContractPageParam.getEndEndTime());
        }
        if(ObjectUtil.isAllNotEmpty(crmContractPageParam.getSortField(), crmContractPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(crmContractPageParam.getSortOrder());
            queryWrapper.orderBy(true, crmContractPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(crmContractPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(CrmContract::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(CrmContractAddParam crmContractAddParam) {
        CrmContract crmContract = BeanUtil.toBean(crmContractAddParam, CrmContract.class);
        crmContract.setContractNumber(bizAutoinsApi.getAutoIns("CRMHT"));
        this.save(crmContract);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(CrmContractEditParam crmContractEditParam) {
        CrmContract crmContract = this.queryEntity(crmContractEditParam.getId());
        BeanUtil.copyProperties(crmContractEditParam, crmContract);
        this.updateById(crmContract);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<CrmContractIdParam> crmContractIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(crmContractIdParamList, CrmContractIdParam::getId));
    }

    @Override
    public CrmContract detail(CrmContractIdParam crmContractIdParam) {
        return this.queryEntity(crmContractIdParam.getId());
    }

    @Override
    public CrmContract queryEntity(String id) {
        CrmContract crmContract = this.getById(id);
        if(ObjectUtil.isEmpty(crmContract)) {
            throw new CommonException("CRM合同管理不存在，id值为：{}", id);
        }
        return crmContract;
    }

    public List<CrmContract> list(CrmContractPageParam crmContractPageParam){
        QueryWrapper<CrmContract> queryWrapper = new QueryWrapper<CrmContract>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(crmContractPageParam.getContractName())) {
            queryWrapper.lambda().like(CrmContract::getContractName, crmContractPageParam.getContractName());
        }
        if(ObjectUtil.isNotEmpty(crmContractPageParam.getContractNumber())) {
            queryWrapper.lambda().like(CrmContract::getContractNumber, crmContractPageParam.getContractNumber());
        }
        if(ObjectUtil.isNotEmpty(crmContractPageParam.getStartSigningTime()) && ObjectUtil.isNotEmpty(crmContractPageParam.getEndSigningTime())) {
            queryWrapper.lambda().between(CrmContract::getSigningTime, crmContractPageParam.getStartSigningTime(), crmContractPageParam.getEndSigningTime());
        }
        if(ObjectUtil.isNotEmpty(crmContractPageParam.getStartStartTime()) && ObjectUtil.isNotEmpty(crmContractPageParam.getEndStartTime())) {
            queryWrapper.lambda().between(CrmContract::getStartTime, crmContractPageParam.getStartStartTime(), crmContractPageParam.getEndStartTime());
        }
        if(ObjectUtil.isNotEmpty(crmContractPageParam.getStartEndTime()) && ObjectUtil.isNotEmpty(crmContractPageParam.getEndEndTime())) {
            queryWrapper.lambda().between(CrmContract::getEndTime, crmContractPageParam.getStartEndTime(), crmContractPageParam.getEndEndTime());
        }
        if(ObjectUtil.isAllNotEmpty(crmContractPageParam.getSortField(), crmContractPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(crmContractPageParam.getSortOrder());
            queryWrapper.orderBy(true, crmContractPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(crmContractPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(CrmContract::getId);
        }
        return this.list(queryWrapper);
    }

    @Override
    public List<CrmContractNameCodeResult> getContractName() {
        QueryWrapper<CrmContract> queryWrapper = new QueryWrapper<CrmContract>().checkSqlInjection();
        List<CrmContract> contractList = this.list(queryWrapper);
        System.out.println(contractList);
        return contractList.stream().map(contract -> {
            CrmContractNameCodeResult result = new CrmContractNameCodeResult();
            result.setContractNumber(contract.getContractNumber());
            result.setContractName(contract.getContractName());
            return result;
        }).collect(Collectors.toList());
    }

}
