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
package vip.xiaonuo.crm.modular.crmbusiness.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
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
import vip.xiaonuo.crm.modular.crmbusiness.entity.CrmBusiness;
import vip.xiaonuo.crm.modular.crmbusiness.mapper.CrmBusinessMapper;
import vip.xiaonuo.crm.modular.crmbusiness.param.CrmBusinessAddParam;
import vip.xiaonuo.crm.modular.crmbusiness.param.CrmBusinessEditParam;
import vip.xiaonuo.crm.modular.crmbusiness.param.CrmBusinessIdParam;
import vip.xiaonuo.crm.modular.crmbusiness.param.CrmBusinessPageParam;
import vip.xiaonuo.crm.modular.crmbusiness.service.CrmBusinessService;
import vip.xiaonuo.crm.modular.crmbusinessgoods.entity.CrmBusinessGoods;
import vip.xiaonuo.crm.modular.crmbusinessgoods.service.CrmBusinessGoodsService;
import vip.xiaonuo.crm.modular.crmcontract.entity.CrmContract;
import vip.xiaonuo.crm.modular.crmcontract.service.CrmContractService;
import vip.xiaonuo.crm.modular.crmcontractgoods.entity.CrmContractGoods;
import vip.xiaonuo.crm.modular.crmcontractgoods.service.CrmContractGoodsService;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 商机管理Service接口实现类
 *
 * @author wsx
 * @date  2025/02/22 19:21
 **/
@Service
public class CrmBusinessServiceImpl extends ServiceImpl<CrmBusinessMapper, CrmBusiness> implements CrmBusinessService {

    @Resource
    private CrmContractService crmContractService;
    @Resource
    private CrmBusinessGoodsService crmBusinessGoodsService;
    @Resource
    private CrmContractGoodsService crmContractGoodsService;

    @Resource
    private BizAutoinsApi bizAutoinsApi;

    @Override
    public Page<CrmBusiness> page(CrmBusinessPageParam crmBusinessPageParam) {
        QueryWrapper<CrmBusiness> queryWrapper = new QueryWrapper<CrmBusiness>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(crmBusinessPageParam.getBusinessName())) {
            queryWrapper.lambda().like(CrmBusiness::getBusinessName, crmBusinessPageParam.getBusinessName());
        }
        if(ObjectUtil.isNotEmpty(crmBusinessPageParam.getBusinessStatus())) {
            queryWrapper.lambda().eq(CrmBusiness::getBusinessStatus, crmBusinessPageParam.getBusinessStatus());
        }
        if(ObjectUtil.isAllNotEmpty(crmBusinessPageParam.getSortField(), crmBusinessPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(crmBusinessPageParam.getSortOrder());
            queryWrapper.orderBy(true, crmBusinessPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(crmBusinessPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(CrmBusiness::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(CrmBusinessAddParam crmBusinessAddParam) {
        CrmBusiness crmBusiness = BeanUtil.toBean(crmBusinessAddParam, CrmBusiness.class);
        this.save(crmBusiness);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(CrmBusinessEditParam crmBusinessEditParam) {
        CrmBusiness crmBusiness = this.queryEntity(crmBusinessEditParam.getId());
        BeanUtil.copyProperties(crmBusinessEditParam, crmBusiness);
        this.updateById(crmBusiness);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<CrmBusinessIdParam> crmBusinessIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(crmBusinessIdParamList, CrmBusinessIdParam::getId));
    }

    @Override
    public CrmBusiness detail(CrmBusinessIdParam crmBusinessIdParam) {
        return this.queryEntity(crmBusinessIdParam.getId());
    }

    @Override
    public CrmBusiness queryEntity(String id) {
        CrmBusiness crmBusiness = this.getById(id);
        if(ObjectUtil.isEmpty(crmBusiness)) {
            throw new CommonException("商机管理不存在，id值为：{}", id);
        }
        return crmBusiness;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void createContract(CrmBusinessIdParam crmBusinessIdParam) {
        CrmBusiness crmBusiness = queryEntity(crmBusinessIdParam.getId());
        CrmContract crmContract = new CrmContract();
        crmContract.setBusinessId(crmBusiness.getId());
        crmContract.setContractName(crmBusiness.getBusinessName());
        crmContract.setCustomerId(crmBusiness.getCustomerId());
        crmContract.setId(IdUtil.getSnowflakeNextIdStr());
        crmContract.setContractNumber(bizAutoinsApi.getAutoIns("CRMHT"));
        BigDecimal totalAmount = new BigDecimal(BigInteger.ZERO);
        List<CrmBusinessGoods> crmBusinessGoods = crmBusinessGoodsService.listByBusinessId(crmBusiness.getId());
        if (CollUtil.isNotEmpty(crmBusinessGoods)){
            List<CrmContractGoods> crmContractGoodsList = crmBusinessGoods.stream().map(crmBusinessGoods1 -> {
                CrmContractGoods crmContractGoods = new CrmContractGoods();
                crmContractGoods.setContractId(crmContract.getId());
                crmContractGoods.setGoodsId(crmBusinessGoods1.getGoodsId());
                crmContractGoods.setGoodsName(crmBusinessGoods1.getGoodsName());
                crmContractGoods.setGoodsNumber(crmBusinessGoods1.getGoodsNumber());
                crmContractGoods.setGoodsNum(crmBusinessGoods1.getGoodsNum());
                crmContractGoods.setSpecification(crmBusinessGoods1.getSpecification());
                crmContractGoods.setGoodsUnit(crmBusinessGoods1.getGoodsUnit());
                crmContractGoods.setSellPrice(crmBusinessGoods1.getSellPrice());
                crmContractGoods.setStandardUnitPrice(crmBusinessGoods1.getStandardUnitPrice());
                return crmContractGoods;
            }).toList();
            for (CrmContractGoods crmContractGoods : crmContractGoodsList) {
                if (ObjectUtil.isNotEmpty(crmContractGoods.getSellPrice()) && ObjectUtil.isNotEmpty(crmContractGoods.getGoodsNum())){
                    totalAmount = totalAmount.add(crmContractGoods.getSellPrice().multiply(new BigDecimal(crmContractGoods.getGoodsNum())));
                }
            }
            crmContract.setTotalAmount(totalAmount);
            crmContractService.save(crmContract);
            crmContractGoodsService.saveBatch(crmContractGoodsList);
        }else {
            throw new CommonException("商机管理不存在商品，id值为：{}", crmBusinessIdParam.getId());
        }

    }

}
