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
package vip.xiaonuo.erp.modular.erpsaleout.service.impl;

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
import vip.xiaonuo.erp.modular.erpsaleout.entity.ErpSaleOut;
import vip.xiaonuo.erp.modular.erpsaleout.mapper.ErpSaleOutMapper;
import vip.xiaonuo.erp.modular.erpsaleout.param.ErpSaleOutAddParam;
import vip.xiaonuo.erp.modular.erpsaleout.param.ErpSaleOutEditParam;
import vip.xiaonuo.erp.modular.erpsaleout.param.ErpSaleOutIdParam;
import vip.xiaonuo.erp.modular.erpsaleout.param.ErpSaleOutPageParam;
import vip.xiaonuo.erp.modular.erpsaleout.service.ErpSaleOutService;

import java.util.List;

/**
 * ERP销售出库表Service接口实现类
 *
 * @author zhangp
 * @date  2025/04/28 17:47
 **/
@Service
public class ErpSaleOutServiceImpl extends ServiceImpl<ErpSaleOutMapper, ErpSaleOut> implements ErpSaleOutService {


    @Override
    public Page<ErpSaleOut> page(ErpSaleOutPageParam erpSaleOutPageParam) {
        QueryWrapper<ErpSaleOut> queryWrapper = new QueryWrapper<ErpSaleOut>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(erpSaleOutPageParam.getNumber())) {
            queryWrapper.lambda().eq(ErpSaleOut::getNumber, erpSaleOutPageParam.getNumber());
        }
        if(ObjectUtil.isAllNotEmpty(erpSaleOutPageParam.getSortField(), erpSaleOutPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(erpSaleOutPageParam.getSortOrder());
            queryWrapper.orderBy(true, erpSaleOutPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(erpSaleOutPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ErpSaleOut::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ErpSaleOutAddParam erpSaleOutAddParam) {
        ErpSaleOut erpSaleOut = BeanUtil.toBean(erpSaleOutAddParam, ErpSaleOut.class);
        this.save(erpSaleOut);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ErpSaleOutEditParam erpSaleOutEditParam) {
        ErpSaleOut erpSaleOut = this.queryEntity(erpSaleOutEditParam.getId());
        BeanUtil.copyProperties(erpSaleOutEditParam, erpSaleOut);
        this.updateById(erpSaleOut);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ErpSaleOutIdParam> erpSaleOutIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(erpSaleOutIdParamList, ErpSaleOutIdParam::getId));
    }

    @Override
    public ErpSaleOut detail(ErpSaleOutIdParam erpSaleOutIdParam) {
        return this.queryEntity(erpSaleOutIdParam.getId());
    }

    @Override
    public ErpSaleOut queryEntity(String id) {
        ErpSaleOut erpSaleOut = this.getById(id);
        if(ObjectUtil.isEmpty(erpSaleOut)) {
            throw new CommonException("ERP销售出库表不存在，id值为：{}", id);
        }
        return erpSaleOut;
    }

}
