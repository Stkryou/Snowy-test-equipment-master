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
package vip.xiaonuo.biz.modular.autoins.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.autoins.entity.BizAutoins;
import vip.xiaonuo.biz.modular.autoins.mapper.BizAutoinsMapper;
import vip.xiaonuo.biz.modular.autoins.param.BizAutoinsAddParam;
import vip.xiaonuo.biz.modular.autoins.param.BizAutoinsEditParam;
import vip.xiaonuo.biz.modular.autoins.param.BizAutoinsIdParam;
import vip.xiaonuo.biz.modular.autoins.param.BizAutoinsPageParam;
import vip.xiaonuo.biz.modular.autoins.service.BizAutoinsService;

import java.util.List;

/**
 * 流水号表Service接口实现类
 *
 * @author wsx
 * @date  2024/12/30 14:55
 **/
@Service
public class BizAutoinsServiceImpl extends ServiceImpl<BizAutoinsMapper, BizAutoins> implements BizAutoinsService {


    @Override
    public Page<BizAutoins> page(BizAutoinsPageParam bizAutoinsPageParam) {
        QueryWrapper<BizAutoins> queryWrapper = new QueryWrapper<BizAutoins>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizAutoinsPageParam.getSortField(), bizAutoinsPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizAutoinsPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizAutoinsPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizAutoinsPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizAutoins::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizAutoinsAddParam bizAutoinsAddParam) {
        BizAutoins bizAutoins = BeanUtil.toBean(bizAutoinsAddParam, BizAutoins.class);
        this.save(bizAutoins);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizAutoinsEditParam bizAutoinsEditParam) {
        BizAutoins bizAutoins = this.queryEntity(bizAutoinsEditParam.getId());
        BeanUtil.copyProperties(bizAutoinsEditParam, bizAutoins);
        this.updateById(bizAutoins);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizAutoinsIdParam> bizAutoinsIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizAutoinsIdParamList, BizAutoinsIdParam::getId));
    }

    @Override
    public BizAutoins detail(BizAutoinsIdParam bizAutoinsIdParam) {
        return this.queryEntity(bizAutoinsIdParam.getId());
    }

    @Override
    public BizAutoins queryEntity(String id) {
        BizAutoins bizAutoins = this.getById(id);
        if(ObjectUtil.isEmpty(bizAutoins)) {
            throw new CommonException("流水号表不存在，id值为：{}", id);
        }
        return bizAutoins;
    }


    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public String getAutoIns(String insName) {
        return this.getBaseMapper().getAutoIns(insName);
    }
}
