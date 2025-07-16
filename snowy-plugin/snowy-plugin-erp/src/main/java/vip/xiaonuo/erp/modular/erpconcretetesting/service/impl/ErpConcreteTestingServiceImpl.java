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
package vip.xiaonuo.erp.modular.erpconcretetesting.service.impl;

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
import vip.xiaonuo.erp.modular.erpconcretetesting.entity.ErpConcreteTesting;
import vip.xiaonuo.erp.modular.erpconcretetesting.mapper.ErpConcreteTestingMapper;
import vip.xiaonuo.erp.modular.erpconcretetesting.param.ErpConcreteTestingAddParam;
import vip.xiaonuo.erp.modular.erpconcretetesting.param.ErpConcreteTestingEditParam;
import vip.xiaonuo.erp.modular.erpconcretetesting.param.ErpConcreteTestingIdParam;
import vip.xiaonuo.erp.modular.erpconcretetesting.param.ErpConcreteTestingPageParam;
import vip.xiaonuo.erp.modular.erpconcretetesting.service.ErpConcreteTestingService;

import java.util.List;

/**
 * ERP混凝土检验记录Service接口实现类
 *
 * @author zhangp
 * @date  2025/07/11 18:22
 **/
@Service
public class ErpConcreteTestingServiceImpl extends ServiceImpl<ErpConcreteTestingMapper, ErpConcreteTesting> implements ErpConcreteTestingService {


    @Override
    public Page<ErpConcreteTesting> page(ErpConcreteTestingPageParam erpConcreteTestingPageParam) {
        QueryWrapper<ErpConcreteTesting> queryWrapper = new QueryWrapper<ErpConcreteTesting>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(erpConcreteTestingPageParam.getStartSamplingDate()) && ObjectUtil.isNotEmpty(erpConcreteTestingPageParam.getEndSamplingDate())) {
            queryWrapper.lambda().between(ErpConcreteTesting::getSamplingDate, erpConcreteTestingPageParam.getStartSamplingDate(), erpConcreteTestingPageParam.getEndSamplingDate());
        }
        if(ObjectUtil.isNotEmpty(erpConcreteTestingPageParam.getProjectName())) {
            queryWrapper.lambda().like(ErpConcreteTesting::getProjectName, erpConcreteTestingPageParam.getProjectName());
        }
        if(ObjectUtil.isAllNotEmpty(erpConcreteTestingPageParam.getSortField(), erpConcreteTestingPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(erpConcreteTestingPageParam.getSortOrder());
            queryWrapper.orderBy(true, erpConcreteTestingPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(erpConcreteTestingPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ErpConcreteTesting::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ErpConcreteTestingAddParam erpConcreteTestingAddParam) {
        ErpConcreteTesting erpConcreteTesting = BeanUtil.toBean(erpConcreteTestingAddParam, ErpConcreteTesting.class);
        this.save(erpConcreteTesting);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ErpConcreteTestingEditParam erpConcreteTestingEditParam) {
        ErpConcreteTesting erpConcreteTesting = this.queryEntity(erpConcreteTestingEditParam.getId());
        BeanUtil.copyProperties(erpConcreteTestingEditParam, erpConcreteTesting);
        this.updateById(erpConcreteTesting);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ErpConcreteTestingIdParam> erpConcreteTestingIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(erpConcreteTestingIdParamList, ErpConcreteTestingIdParam::getId));
    }

    @Override
    public ErpConcreteTesting detail(ErpConcreteTestingIdParam erpConcreteTestingIdParam) {
        return this.queryEntity(erpConcreteTestingIdParam.getId());
    }

    @Override
    public ErpConcreteTesting queryEntity(String id) {
        ErpConcreteTesting erpConcreteTesting = this.getById(id);
        if(ObjectUtil.isEmpty(erpConcreteTesting)) {
            throw new CommonException("ERP混凝土检验记录不存在，id值为：{}", id);
        }
        return erpConcreteTesting;
    }

}
