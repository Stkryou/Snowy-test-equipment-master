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
package vip.xiaonuo.erp.modular.erpproductworkreporting.service.impl;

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
import vip.xiaonuo.erp.modular.erpproductworkreporting.entity.ErpProductWorkReporting;
import vip.xiaonuo.erp.modular.erpproductworkreporting.mapper.ErpProductWorkReportingMapper;
import vip.xiaonuo.erp.modular.erpproductworkreporting.param.ErpProductWorkReportingAddParam;
import vip.xiaonuo.erp.modular.erpproductworkreporting.param.ErpProductWorkReportingEditParam;
import vip.xiaonuo.erp.modular.erpproductworkreporting.param.ErpProductWorkReportingIdParam;
import vip.xiaonuo.erp.modular.erpproductworkreporting.param.ErpProductWorkReportingPageParam;
import vip.xiaonuo.erp.modular.erpproductworkreporting.service.ErpProductWorkReportingService;

import java.util.List;

/**
 * ERP生产管理生产报工表Service接口实现类
 *
 * @author zhangp
 * @date  2025/04/28 17:39
 **/
@Service
public class ErpProductWorkReportingServiceImpl extends ServiceImpl<ErpProductWorkReportingMapper, ErpProductWorkReporting> implements ErpProductWorkReportingService {


    @Override
    public Page<ErpProductWorkReporting> page(ErpProductWorkReportingPageParam erpProductWorkReportingPageParam) {
        QueryWrapper<ErpProductWorkReporting> queryWrapper = new QueryWrapper<ErpProductWorkReporting>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(erpProductWorkReportingPageParam.getReportingNumber())) {
            queryWrapper.lambda().eq(ErpProductWorkReporting::getReportingNumber, erpProductWorkReportingPageParam.getReportingNumber());
        }
        if(ObjectUtil.isAllNotEmpty(erpProductWorkReportingPageParam.getSortField(), erpProductWorkReportingPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(erpProductWorkReportingPageParam.getSortOrder());
            queryWrapper.orderBy(true, erpProductWorkReportingPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(erpProductWorkReportingPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ErpProductWorkReporting::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ErpProductWorkReportingAddParam erpProductWorkReportingAddParam) {
        ErpProductWorkReporting erpProductWorkReporting = BeanUtil.toBean(erpProductWorkReportingAddParam, ErpProductWorkReporting.class);
        this.save(erpProductWorkReporting);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ErpProductWorkReportingEditParam erpProductWorkReportingEditParam) {
        ErpProductWorkReporting erpProductWorkReporting = this.queryEntity(erpProductWorkReportingEditParam.getId());
        BeanUtil.copyProperties(erpProductWorkReportingEditParam, erpProductWorkReporting);
        this.updateById(erpProductWorkReporting);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ErpProductWorkReportingIdParam> erpProductWorkReportingIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(erpProductWorkReportingIdParamList, ErpProductWorkReportingIdParam::getId));
    }

    @Override
    public ErpProductWorkReporting detail(ErpProductWorkReportingIdParam erpProductWorkReportingIdParam) {
        return this.queryEntity(erpProductWorkReportingIdParam.getId());
    }

    @Override
    public ErpProductWorkReporting queryEntity(String id) {
        ErpProductWorkReporting erpProductWorkReporting = this.getById(id);
        if(ObjectUtil.isEmpty(erpProductWorkReporting)) {
            throw new CommonException("ERP生产管理生产报工表不存在，id值为：{}", id);
        }
        return erpProductWorkReporting;
    }

}
