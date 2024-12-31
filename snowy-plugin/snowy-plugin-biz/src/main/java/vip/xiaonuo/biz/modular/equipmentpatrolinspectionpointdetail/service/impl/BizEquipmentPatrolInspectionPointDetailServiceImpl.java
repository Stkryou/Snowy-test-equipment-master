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
package vip.xiaonuo.biz.modular.equipmentpatrolinspectionpointdetail.service.impl;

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
import vip.xiaonuo.biz.modular.equipmentpatrolinspectionpointdetail.entity.BizEquipmentPatrolInspectionPointDetail;
import vip.xiaonuo.biz.modular.equipmentpatrolinspectionpointdetail.mapper.BizEquipmentPatrolInspectionPointDetailMapper;
import vip.xiaonuo.biz.modular.equipmentpatrolinspectionpointdetail.param.BizEquipmentPatrolInspectionPointDetailAddParam;
import vip.xiaonuo.biz.modular.equipmentpatrolinspectionpointdetail.param.BizEquipmentPatrolInspectionPointDetailEditParam;
import vip.xiaonuo.biz.modular.equipmentpatrolinspectionpointdetail.param.BizEquipmentPatrolInspectionPointDetailIdParam;
import vip.xiaonuo.biz.modular.equipmentpatrolinspectionpointdetail.param.BizEquipmentPatrolInspectionPointDetailPageParam;
import vip.xiaonuo.biz.modular.equipmentpatrolinspectionpointdetail.service.BizEquipmentPatrolInspectionPointDetailService;

import java.util.List;

/**
 * 设备巡检点巡检详情Service接口实现类
 *
 * @author wsx
 * @date  2024/12/28 13:52
 **/
@Service
public class BizEquipmentPatrolInspectionPointDetailServiceImpl extends ServiceImpl<BizEquipmentPatrolInspectionPointDetailMapper, BizEquipmentPatrolInspectionPointDetail> implements BizEquipmentPatrolInspectionPointDetailService {


    @Override
    public Page<BizEquipmentPatrolInspectionPointDetail> page(BizEquipmentPatrolInspectionPointDetailPageParam bizEquipmentPatrolInspectionPointDetailPageParam) {
        QueryWrapper<BizEquipmentPatrolInspectionPointDetail> queryWrapper = new QueryWrapper<BizEquipmentPatrolInspectionPointDetail>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizEquipmentPatrolInspectionPointDetailPageParam.getSortField(), bizEquipmentPatrolInspectionPointDetailPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizEquipmentPatrolInspectionPointDetailPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizEquipmentPatrolInspectionPointDetailPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizEquipmentPatrolInspectionPointDetailPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizEquipmentPatrolInspectionPointDetail::getId);
        }
        if (ObjectUtil.isNotEmpty(bizEquipmentPatrolInspectionPointDetailPageParam.getPointId())){
            queryWrapper.lambda().eq(BizEquipmentPatrolInspectionPointDetail::getPointId, bizEquipmentPatrolInspectionPointDetailPageParam.getPointId());
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizEquipmentPatrolInspectionPointDetailAddParam bizEquipmentPatrolInspectionPointDetailAddParam) {
        BizEquipmentPatrolInspectionPointDetail bizEquipmentPatrolInspectionPointDetail = BeanUtil.toBean(bizEquipmentPatrolInspectionPointDetailAddParam, BizEquipmentPatrolInspectionPointDetail.class);
        this.save(bizEquipmentPatrolInspectionPointDetail);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizEquipmentPatrolInspectionPointDetailEditParam bizEquipmentPatrolInspectionPointDetailEditParam) {
        BizEquipmentPatrolInspectionPointDetail bizEquipmentPatrolInspectionPointDetail = this.queryEntity(bizEquipmentPatrolInspectionPointDetailEditParam.getId());
        BeanUtil.copyProperties(bizEquipmentPatrolInspectionPointDetailEditParam, bizEquipmentPatrolInspectionPointDetail);
        this.updateById(bizEquipmentPatrolInspectionPointDetail);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizEquipmentPatrolInspectionPointDetailIdParam> bizEquipmentPatrolInspectionPointDetailIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizEquipmentPatrolInspectionPointDetailIdParamList, BizEquipmentPatrolInspectionPointDetailIdParam::getId));
    }

    @Override
    public BizEquipmentPatrolInspectionPointDetail detail(BizEquipmentPatrolInspectionPointDetailIdParam bizEquipmentPatrolInspectionPointDetailIdParam) {
        return this.queryEntity(bizEquipmentPatrolInspectionPointDetailIdParam.getId());
    }

    @Override
    public BizEquipmentPatrolInspectionPointDetail queryEntity(String id) {
        BizEquipmentPatrolInspectionPointDetail bizEquipmentPatrolInspectionPointDetail = this.getById(id);
        if(ObjectUtil.isEmpty(bizEquipmentPatrolInspectionPointDetail)) {
            throw new CommonException("设备巡检点巡检详情不存在，id值为：{}", id);
        }
        return bizEquipmentPatrolInspectionPointDetail;
    }

}
