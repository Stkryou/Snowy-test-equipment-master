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
package vip.xiaonuo.biz.modular.official.service.impl;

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
import vip.xiaonuo.biz.modular.official.entity.BizOfficial;
import vip.xiaonuo.biz.modular.official.mapper.BizOfficialMapper;
import vip.xiaonuo.biz.modular.official.param.BizOfficialAddParam;
import vip.xiaonuo.biz.modular.official.param.BizOfficialEditParam;
import vip.xiaonuo.biz.modular.official.param.BizOfficialIdParam;
import vip.xiaonuo.biz.modular.official.param.BizOfficialPageParam;
import vip.xiaonuo.biz.modular.official.service.BizOfficialService;

import java.util.List;

/**
 * 发文管理Service接口实现类
 *
 * @author anran
 * @date  2025/08/27 15:20
 **/
@Service
public class BizOfficialServiceImpl extends ServiceImpl<BizOfficialMapper, BizOfficial> implements BizOfficialService {


    @Override
    public Page<BizOfficial> page(BizOfficialPageParam bizOfficialPageParam) {
        QueryWrapper<BizOfficial> queryWrapper = new QueryWrapper<BizOfficial>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizOfficialPageParam.getSortField(), bizOfficialPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizOfficialPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizOfficialPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizOfficialPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizOfficial::getSortCode);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizOfficialAddParam bizOfficialAddParam) {
        BizOfficial bizOfficial = BeanUtil.toBean(bizOfficialAddParam, BizOfficial.class);
        this.save(bizOfficial);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizOfficialEditParam bizOfficialEditParam) {
        BizOfficial bizOfficial = this.queryEntity(bizOfficialEditParam.getId());
        BeanUtil.copyProperties(bizOfficialEditParam, bizOfficial);
        this.updateById(bizOfficial);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizOfficialIdParam> bizOfficialIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizOfficialIdParamList, BizOfficialIdParam::getId));
    }

    @Override
    public BizOfficial detail(BizOfficialIdParam bizOfficialIdParam) {
        return this.queryEntity(bizOfficialIdParam.getId());
    }

    @Override
    public BizOfficial queryEntity(String id) {
        BizOfficial bizOfficial = this.getById(id);
        if(ObjectUtil.isEmpty(bizOfficial)) {
            throw new CommonException("发文管理不存在，id值为：{}", id);
        }
        return bizOfficial;
    }

}
