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
package vip.xiaonuo.crm.modular.crmcontractgoods.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.crm.modular.crmcontractgoods.entity.CrmContractGoods;
import vip.xiaonuo.crm.modular.crmcontractgoods.mapper.CrmContractGoodsMapper;
import vip.xiaonuo.crm.modular.crmcontractgoods.param.CrmContractGoodsAddParam;
import vip.xiaonuo.crm.modular.crmcontractgoods.param.CrmContractGoodsEditParam;
import vip.xiaonuo.crm.modular.crmcontractgoods.param.CrmContractGoodsIdParam;
import vip.xiaonuo.crm.modular.crmcontractgoods.param.CrmContractGoodsPageParam;
import vip.xiaonuo.crm.modular.crmcontractgoods.service.CrmContractGoodsService;

import java.util.List;

/**
 * 合同产品Service接口实现类
 *
 * @author wsx
 * @date  2025/02/22 19:28
 **/
@Service
public class CrmContractGoodsServiceImpl extends ServiceImpl<CrmContractGoodsMapper, CrmContractGoods> implements CrmContractGoodsService {


    @Override
    public Page<CrmContractGoods> page(CrmContractGoodsPageParam crmContractGoodsPageParam) {
        QueryWrapper<CrmContractGoods> queryWrapper = new QueryWrapper<CrmContractGoods>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(crmContractGoodsPageParam.getContractId())) {
            queryWrapper.lambda().eq(CrmContractGoods::getContractId, crmContractGoodsPageParam.getContractId());
        }
        if(ObjectUtil.isAllNotEmpty(crmContractGoodsPageParam.getSortField(), crmContractGoodsPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(crmContractGoodsPageParam.getSortOrder());
            queryWrapper.orderBy(true, crmContractGoodsPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(crmContractGoodsPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(CrmContractGoods::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(CrmContractGoodsAddParam crmContractGoodsAddParam) {
        CrmContractGoods crmContractGoods = BeanUtil.toBean(crmContractGoodsAddParam, CrmContractGoods.class);
        this.save(crmContractGoods);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(CrmContractGoodsEditParam crmContractGoodsEditParam) {
        CrmContractGoods crmContractGoods = this.queryEntity(crmContractGoodsEditParam.getId());
        BeanUtil.copyProperties(crmContractGoodsEditParam, crmContractGoods);
        this.updateById(crmContractGoods);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<CrmContractGoodsIdParam> crmContractGoodsIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(crmContractGoodsIdParamList, CrmContractGoodsIdParam::getId));
    }

    @Override
    public CrmContractGoods detail(CrmContractGoodsIdParam crmContractGoodsIdParam) {
        return this.queryEntity(crmContractGoodsIdParam.getId());
    }

    @Override
    public CrmContractGoods queryEntity(String id) {
        CrmContractGoods crmContractGoods = this.getById(id);
        if(ObjectUtil.isEmpty(crmContractGoods)) {
            throw new CommonException("合同产品不存在，id值为：{}", id);
        }
        return crmContractGoods;
    }

}
