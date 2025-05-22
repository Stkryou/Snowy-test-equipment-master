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
package vip.xiaonuo.crm.modular.crmbusinessgoods.service.impl;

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
import vip.xiaonuo.crm.modular.crmbusinessgoods.entity.CrmBusinessGoods;
import vip.xiaonuo.crm.modular.crmbusinessgoods.mapper.CrmBusinessGoodsMapper;
import vip.xiaonuo.crm.modular.crmbusinessgoods.param.CrmBusinessGoodsAddParam;
import vip.xiaonuo.crm.modular.crmbusinessgoods.param.CrmBusinessGoodsEditParam;
import vip.xiaonuo.crm.modular.crmbusinessgoods.param.CrmBusinessGoodsIdParam;
import vip.xiaonuo.crm.modular.crmbusinessgoods.param.CrmBusinessGoodsPageParam;
import vip.xiaonuo.crm.modular.crmbusinessgoods.service.CrmBusinessGoodsService;

import java.math.BigDecimal;
import java.util.List;

/**
 * 商机产品Service接口实现类
 *
 * @author wsx
 * @date  2025/02/22 17:13
 **/
@Service
public class CrmBusinessGoodsServiceImpl extends ServiceImpl<CrmBusinessGoodsMapper, CrmBusinessGoods> implements CrmBusinessGoodsService {


    @Override
    public Page<CrmBusinessGoods> page(CrmBusinessGoodsPageParam crmBusinessGoodsPageParam) {
        QueryWrapper<CrmBusinessGoods> queryWrapper = new QueryWrapper<CrmBusinessGoods>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(crmBusinessGoodsPageParam.getBusinessId())) {
            queryWrapper.lambda().eq(CrmBusinessGoods::getBusinessId, crmBusinessGoodsPageParam.getBusinessId());
        }else {
//            return new Page<>();
        }
        if(ObjectUtil.isAllNotEmpty(crmBusinessGoodsPageParam.getSortField(), crmBusinessGoodsPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(crmBusinessGoodsPageParam.getSortOrder());
            queryWrapper.orderBy(true, crmBusinessGoodsPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(crmBusinessGoodsPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(CrmBusinessGoods::getId);
        }
        Page<CrmBusinessGoods> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);
        page.getRecords().forEach(x->{
            if (ObjectUtil.isNotEmpty(x.getGoodsNum()) && ObjectUtil.isNotEmpty(x.getSellPrice())){
                x.setTotalPrice(x.getSellPrice().multiply(new BigDecimal(x.getGoodsNum())));
            }else {
                x.setTotalPrice(BigDecimal.ZERO);
            }
        });
        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(List<CrmBusinessGoodsAddParam> crmBusinessGoodsAddParamList) {
        List<CrmBusinessGoods> crmBusinessGoodsList = BeanUtil.copyToList(crmBusinessGoodsAddParamList, CrmBusinessGoods.class);
        this.saveBatch(crmBusinessGoodsList);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(CrmBusinessGoodsEditParam crmBusinessGoodsEditParam) {
        CrmBusinessGoods crmBusinessGoods = this.queryEntity(crmBusinessGoodsEditParam.getId());
        BeanUtil.copyProperties(crmBusinessGoodsEditParam, crmBusinessGoods);
        this.updateById(crmBusinessGoods);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<CrmBusinessGoodsIdParam> crmBusinessGoodsIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(crmBusinessGoodsIdParamList, CrmBusinessGoodsIdParam::getId));
    }

    @Override
    public CrmBusinessGoods detail(CrmBusinessGoodsIdParam crmBusinessGoodsIdParam) {
        return this.queryEntity(crmBusinessGoodsIdParam.getId());
    }

    @Override
    public CrmBusinessGoods queryEntity(String id) {
        CrmBusinessGoods crmBusinessGoods = this.getById(id);
        if(ObjectUtil.isEmpty(crmBusinessGoods)) {
            throw new CommonException("商机产品不存在，id值为：{}", id);
        }
        return crmBusinessGoods;
    }

    @Override
    public List<CrmBusinessGoods> listByBusinessId(String businessId) {
        QueryWrapper<CrmBusinessGoods> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CrmBusinessGoods::getBusinessId, businessId);
        return this.list(queryWrapper);
    }

}
