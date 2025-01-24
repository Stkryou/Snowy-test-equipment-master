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
package vip.xiaonuo.biz.modular.officesupplies.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.modular.officesupplies.param.*;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.officesupplies.entity.BizOfficeSupplies;
import vip.xiaonuo.biz.modular.officesupplies.mapper.BizOfficeSuppliesMapper;
import vip.xiaonuo.biz.modular.officesupplies.service.BizOfficeSuppliesService;

import java.util.List;

/**
 * 办公用品Service接口实现类
 *
 * @author wsx
 * @date  2025/01/23 11:41
 **/
@Service
public class BizOfficeSuppliesServiceImpl extends ServiceImpl<BizOfficeSuppliesMapper, BizOfficeSupplies> implements BizOfficeSuppliesService {


    @Override
    public Page<BizOfficeSupplies> page(BizOfficeSuppliesPageParam bizOfficeSuppliesPageParam) {
        QueryWrapper<BizOfficeSupplies> queryWrapper = new QueryWrapper<BizOfficeSupplies>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizOfficeSuppliesPageParam.getSortField(), bizOfficeSuppliesPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizOfficeSuppliesPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizOfficeSuppliesPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizOfficeSuppliesPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizOfficeSupplies::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizOfficeSuppliesAddParam bizOfficeSuppliesAddParam) {
        BizOfficeSupplies bizOfficeSupplies = BeanUtil.toBean(bizOfficeSuppliesAddParam, BizOfficeSupplies.class);
        this.save(bizOfficeSupplies);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizOfficeSuppliesEditParam bizOfficeSuppliesEditParam) {
        BizOfficeSupplies bizOfficeSupplies = this.queryEntity(bizOfficeSuppliesEditParam.getId());
        BeanUtil.copyProperties(bizOfficeSuppliesEditParam, bizOfficeSupplies);
        this.updateById(bizOfficeSupplies);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizOfficeSuppliesIdParam> bizOfficeSuppliesIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizOfficeSuppliesIdParamList, BizOfficeSuppliesIdParam::getId));
    }

    @Override
    public BizOfficeSupplies detail(BizOfficeSuppliesIdParam bizOfficeSuppliesIdParam) {
        return this.queryEntity(bizOfficeSuppliesIdParam.getId());
    }

    @Override
    public BizOfficeSupplies queryEntity(String id) {
        BizOfficeSupplies bizOfficeSupplies = this.getById(id);
        if(ObjectUtil.isEmpty(bizOfficeSupplies)) {
            throw new CommonException("办公用品不存在，id值为：{}", id);
        }
        return bizOfficeSupplies;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void operateStock(String id, Integer operateType, Integer operateNum) {
        BizOfficeSupplies bizOfficeSupplies = queryEntity(id);
        if (bizOfficeSupplies.getStatus() == 0){
            throw new CommonException(bizOfficeSupplies.getSuppliesName() +"已停用，请先启用");
        }
        if (operateType == 1){
            bizOfficeSupplies.setNum(bizOfficeSupplies.getNum() + operateNum);
        }else {
            if (bizOfficeSupplies.getNum() < operateNum){
                throw new CommonException(bizOfficeSupplies.getSuppliesName() +"库存不足。");
            }
            bizOfficeSupplies.setNum(bizOfficeSupplies.getNum() - operateNum);
        }
        this.updateById(bizOfficeSupplies);
    }

    @Override
    public List<BizOfficeSupplies> list(BizOfficeSuppliesListParam bizOfficeSuppliesListParam) {
        QueryWrapper<BizOfficeSupplies> bizOfficeSuppliesQueryWrapper = new QueryWrapper<>();
        if (ObjectUtil.isNotEmpty(bizOfficeSuppliesListParam.getName())) {
            bizOfficeSuppliesQueryWrapper.lambda().eq(BizOfficeSupplies::getSuppliesName, bizOfficeSuppliesListParam.getName());
        }
        return this.list(bizOfficeSuppliesQueryWrapper);
    }

}
