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
package vip.xiaonuo.biz.modular.equipmentresult.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.modular.equipmentresultdetail.entity.BizEquipmentResultDetail;
import vip.xiaonuo.biz.modular.equipmentresultdetail.service.BizEquipmentResultDetailService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.equipmentresult.entity.BizEquipmentResult;
import vip.xiaonuo.biz.modular.equipmentresult.mapper.BizEquipmentResultMapper;
import vip.xiaonuo.biz.modular.equipmentresult.param.BizEquipmentResultAddParam;
import vip.xiaonuo.biz.modular.equipmentresult.param.BizEquipmentResultEditParam;
import vip.xiaonuo.biz.modular.equipmentresult.param.BizEquipmentResultIdParam;
import vip.xiaonuo.biz.modular.equipmentresult.param.BizEquipmentResultPageParam;
import vip.xiaonuo.biz.modular.equipmentresult.service.BizEquipmentResultService;

import java.util.List;

/**
 * 检查结果Service接口实现类
 *
 * @author wsx
 * @date  2024/12/28 13:53
 **/
@Service
public class BizEquipmentResultServiceImpl extends ServiceImpl<BizEquipmentResultMapper, BizEquipmentResult> implements BizEquipmentResultService {

    @Resource
    private BizEquipmentResultDetailService bizEquipmentResultDetailService;

    @Override
    public Page<BizEquipmentResult> page(BizEquipmentResultPageParam bizEquipmentResultPageParam) {
        QueryWrapper<BizEquipmentResult> queryWrapper = new QueryWrapper<BizEquipmentResult>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizEquipmentResultPageParam.getSortField(), bizEquipmentResultPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizEquipmentResultPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizEquipmentResultPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizEquipmentResultPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizEquipmentResult::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizEquipmentResultAddParam bizEquipmentResultAddParam) {
        BizEquipmentResult bizEquipmentResult = BeanUtil.toBean(bizEquipmentResultAddParam, BizEquipmentResult.class);
        this.save(bizEquipmentResult);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizEquipmentResultEditParam bizEquipmentResultEditParam) {
        BizEquipmentResult bizEquipmentResult = this.queryEntity(bizEquipmentResultEditParam.getId());
        BeanUtil.copyProperties(bizEquipmentResultEditParam, bizEquipmentResult);
        this.updateById(bizEquipmentResult);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizEquipmentResultIdParam> bizEquipmentResultIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizEquipmentResultIdParamList, BizEquipmentResultIdParam::getId));
    }

    @Override
    public BizEquipmentResult detail(BizEquipmentResultIdParam bizEquipmentResultIdParam) {
        BizEquipmentResult bizEquipmentResult = this.queryEntity(bizEquipmentResultIdParam.getId());
        List<BizEquipmentResultDetail> list = bizEquipmentResultDetailService.list(new QueryWrapper<BizEquipmentResultDetail>().lambda().eq(BizEquipmentResultDetail::getResultId, bizEquipmentResult.getId()));
        if (CollUtil.isNotEmpty(list)){
            bizEquipmentResult.setBizEquipmentResultDetailList(list);
        }
        return bizEquipmentResult;
    }

    @Override
    public BizEquipmentResult queryEntity(String id) {
        BizEquipmentResult bizEquipmentResult = this.getById(id);
        if(ObjectUtil.isEmpty(bizEquipmentResult)) {
            throw new CommonException("检查结果不存在，id值为：{}", id);
        }
        return bizEquipmentResult;
    }

}
