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
package vip.xiaonuo.biz.modular.bxsqledger.service.impl;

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
import vip.xiaonuo.biz.modular.bxsqledger.entity.BizBxsqLedger;
import vip.xiaonuo.biz.modular.bxsqledger.mapper.BizBxsqLedgerMapper;
import vip.xiaonuo.biz.modular.bxsqledger.param.BizBxsqLedgerAddParam;
import vip.xiaonuo.biz.modular.bxsqledger.param.BizBxsqLedgerEditParam;
import vip.xiaonuo.biz.modular.bxsqledger.param.BizBxsqLedgerIdParam;
import vip.xiaonuo.biz.modular.bxsqledger.param.BizBxsqLedgerPageParam;
import vip.xiaonuo.biz.modular.bxsqledger.service.BizBxsqLedgerService;

import java.util.List;

/**
 * 报销台账Service接口实现类
 *
 * @author anran
 * @date  2025/08/28 10:53
 **/
@Service
public class BizBxsqLedgerServiceImpl extends ServiceImpl<BizBxsqLedgerMapper, BizBxsqLedger> implements BizBxsqLedgerService {


    @Override
    public Page<BizBxsqLedger> page(BizBxsqLedgerPageParam bizBxsqLedgerPageParam) {
        QueryWrapper<BizBxsqLedger> queryWrapper = new QueryWrapper<BizBxsqLedger>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizBxsqLedgerPageParam.getSortField(), bizBxsqLedgerPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizBxsqLedgerPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizBxsqLedgerPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizBxsqLedgerPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizBxsqLedger::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizBxsqLedgerAddParam bizBxsqLedgerAddParam) {
        BizBxsqLedger bizBxsqLedger = BeanUtil.toBean(bizBxsqLedgerAddParam, BizBxsqLedger.class);
        this.save(bizBxsqLedger);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizBxsqLedgerEditParam bizBxsqLedgerEditParam) {
        BizBxsqLedger bizBxsqLedger = this.queryEntity(bizBxsqLedgerEditParam.getId());
        BeanUtil.copyProperties(bizBxsqLedgerEditParam, bizBxsqLedger);
        this.updateById(bizBxsqLedger);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizBxsqLedgerIdParam> bizBxsqLedgerIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizBxsqLedgerIdParamList, BizBxsqLedgerIdParam::getId));
    }

    @Override
    public BizBxsqLedger detail(BizBxsqLedgerIdParam bizBxsqLedgerIdParam) {
        return this.queryEntity(bizBxsqLedgerIdParam.getId());
    }

    @Override
    public BizBxsqLedger queryEntity(String id) {
        BizBxsqLedger bizBxsqLedger = this.getById(id);
        if(ObjectUtil.isEmpty(bizBxsqLedger)) {
            throw new CommonException("报销台账不存在，id值为：{}", id);
        }
        return bizBxsqLedger;
    }

}
