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
package vip.xiaonuo.biz.modular.systemmanagement.service.impl;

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
import vip.xiaonuo.biz.modular.systemmanagement.entity.BizSystemManagement;
import vip.xiaonuo.biz.modular.systemmanagement.mapper.BizSystemManagementMapper;
import vip.xiaonuo.biz.modular.systemmanagement.param.BizSystemManagementAddParam;
import vip.xiaonuo.biz.modular.systemmanagement.param.BizSystemManagementEditParam;
import vip.xiaonuo.biz.modular.systemmanagement.param.BizSystemManagementIdParam;
import vip.xiaonuo.biz.modular.systemmanagement.param.BizSystemManagementPageParam;
import vip.xiaonuo.biz.modular.systemmanagement.service.BizSystemManagementService;

import java.util.List;

/**
 * 制度管理Service接口实现类
 *
 * @author anran
 * @date  2025/08/28 14:54
 **/
@Service
public class BizSystemManagementServiceImpl extends ServiceImpl<BizSystemManagementMapper, BizSystemManagement> implements BizSystemManagementService {


    @Override
    public Page<BizSystemManagement> page(BizSystemManagementPageParam bizSystemManagementPageParam) {
        QueryWrapper<BizSystemManagement> queryWrapper = new QueryWrapper<BizSystemManagement>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizSystemManagementPageParam.getSortField(), bizSystemManagementPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizSystemManagementPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizSystemManagementPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizSystemManagementPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizSystemManagement::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizSystemManagementAddParam bizSystemManagementAddParam) {
        BizSystemManagement bizSystemManagement = BeanUtil.toBean(bizSystemManagementAddParam, BizSystemManagement.class);
        this.save(bizSystemManagement);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizSystemManagementEditParam bizSystemManagementEditParam) {
        BizSystemManagement bizSystemManagement = this.queryEntity(bizSystemManagementEditParam.getId());
        BeanUtil.copyProperties(bizSystemManagementEditParam, bizSystemManagement);
        this.updateById(bizSystemManagement);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizSystemManagementIdParam> bizSystemManagementIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizSystemManagementIdParamList, BizSystemManagementIdParam::getId));
    }

    @Override
    public BizSystemManagement detail(BizSystemManagementIdParam bizSystemManagementIdParam) {
        return this.queryEntity(bizSystemManagementIdParam.getId());
    }

    @Override
    public BizSystemManagement queryEntity(String id) {
        BizSystemManagement bizSystemManagement = this.getById(id);
        if(ObjectUtil.isEmpty(bizSystemManagement)) {
            throw new CommonException("制度管理不存在，id值为：{}", id);
        }
        return bizSystemManagement;
    }

}
