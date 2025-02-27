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
package vip.xiaonuo.srm.modular.flowpurchaserequestform.service.impl;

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
import vip.xiaonuo.srm.modular.flowpurchaserequestform.entity.FlowPurchaserequestform;
import vip.xiaonuo.srm.modular.flowpurchaserequestform.mapper.FlowPurchaserequestformMapper;
import vip.xiaonuo.srm.modular.flowpurchaserequestform.param.FlowPurchaserequestformAddParam;
import vip.xiaonuo.srm.modular.flowpurchaserequestform.param.FlowPurchaserequestformEditParam;
import vip.xiaonuo.srm.modular.flowpurchaserequestform.param.FlowPurchaserequestformIdParam;
import vip.xiaonuo.srm.modular.flowpurchaserequestform.param.FlowPurchaserequestformPageParam;
import vip.xiaonuo.srm.modular.flowpurchaserequestform.service.FlowPurchaserequestformService;

import java.util.List;

/**
 * 采购需求申请表Service接口实现类
 *
 * @author yjy
 * @date  2025/02/27 10:21
 **/
@Service
public class FlowPurchaserequestformServiceImpl extends ServiceImpl<FlowPurchaserequestformMapper, FlowPurchaserequestform> implements FlowPurchaserequestformService {


    @Override
    public Page<FlowPurchaserequestform> page(FlowPurchaserequestformPageParam flowPurchaserequestformPageParam) {
        QueryWrapper<FlowPurchaserequestform> queryWrapper = new QueryWrapper<FlowPurchaserequestform>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(flowPurchaserequestformPageParam.getMaterialName())) {
            queryWrapper.lambda().like(FlowPurchaserequestform::getMaterialName, flowPurchaserequestformPageParam.getMaterialName());
        }
        if(ObjectUtil.isNotEmpty(flowPurchaserequestformPageParam.getPurchaseType())) {
            queryWrapper.lambda().like(FlowPurchaserequestform::getPurchaseType, flowPurchaserequestformPageParam.getPurchaseType());
        }
        if(ObjectUtil.isAllNotEmpty(flowPurchaserequestformPageParam.getSortField(), flowPurchaserequestformPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(flowPurchaserequestformPageParam.getSortOrder());
            queryWrapper.orderBy(true, flowPurchaserequestformPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(flowPurchaserequestformPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(FlowPurchaserequestform::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(FlowPurchaserequestformAddParam flowPurchaserequestformAddParam) {
        FlowPurchaserequestform flowPurchaserequestform = BeanUtil.toBean(flowPurchaserequestformAddParam, FlowPurchaserequestform.class);
        this.save(flowPurchaserequestform);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(FlowPurchaserequestformEditParam flowPurchaserequestformEditParam) {
        FlowPurchaserequestform flowPurchaserequestform = this.queryEntity(flowPurchaserequestformEditParam.getId());
        BeanUtil.copyProperties(flowPurchaserequestformEditParam, flowPurchaserequestform);
        this.updateById(flowPurchaserequestform);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<FlowPurchaserequestformIdParam> flowPurchaserequestformIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(flowPurchaserequestformIdParamList, FlowPurchaserequestformIdParam::getId));
    }

    @Override
    public FlowPurchaserequestform detail(FlowPurchaserequestformIdParam flowPurchaserequestformIdParam) {
        return this.queryEntity(flowPurchaserequestformIdParam.getId());
    }

    @Override
    public FlowPurchaserequestform queryEntity(String id) {
        FlowPurchaserequestform flowPurchaserequestform = this.getById(id);
        if(ObjectUtil.isEmpty(flowPurchaserequestform)) {
            throw new CommonException("采购需求申请表不存在，id值为：{}", id);
        }
        return flowPurchaserequestform;
    }

}
